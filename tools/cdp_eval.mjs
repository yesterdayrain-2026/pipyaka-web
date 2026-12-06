// 极简 Chrome DevTools Protocol 执行器（无第三方依赖，Node >= 22）。
// 用法: node tools/cdp_eval.mjs <url> <script.js> [out.json]
// 脚本内容会作为 async 函数体执行，返回值写入 out.json。
import { readFileSync, writeFileSync, mkdirSync } from 'node:fs';
import { spawn } from 'node:child_process';
import { tmpdir } from 'node:os';
import { join, dirname, resolve } from 'node:path';

const edge = 'C:\\Program Files (x86)\\Microsoft\\Edge\\Application\\msedge.exe';
const [url, scriptPath, outPath, shotPath] = process.argv.slice(2);
if (!url || !scriptPath) {
  console.error('usage: node tools/cdp_eval.mjs <url> <script.js> [out.json]');
  process.exit(2);
}
const port = 9300 + Math.floor(Math.random() * 300);
const profile = join(tmpdir(), `dsh-edge-${process.pid}-${port}`);
mkdirSync(profile, { recursive: true });
const windowSize = process.env.CDP_WINDOW || '960,540';
const proc = spawn(edge, [
  '--headless=new', '--no-sandbox', '--disable-gpu', '--hide-scrollbars',
  '--disable-dev-shm-usage', '--no-proxy-server', '--disable-extensions',
  `--user-data-dir=${profile}`, `--remote-debugging-port=${port}`,
  `--window-size=${windowSize}`, 'about:blank',
], { stdio: 'ignore' });

const sleep = ms => new Promise(r => setTimeout(r, ms));
let target;
for (let i = 0; i < 100; i++) {
  try {
    const list = await (await fetch(`http://127.0.0.1:${port}/json`)).json();
    target = list.find(t => t.type === 'page');
    if (target) break;
  } catch {}
  await sleep(100);
}
if (!target) { proc.kill(); throw new Error('Edge CDP not ready'); }

const ws = new WebSocket(target.webSocketDebuggerUrl);
await new Promise((res, rej) => { ws.onopen = res; ws.onerror = rej; });
let id = 0;
const pending = new Map();
const events = [];
ws.onmessage = ev => {
  const msg = JSON.parse(ev.data);
  if (msg.id && pending.has(msg.id)) {
    const { res, rej } = pending.get(msg.id); pending.delete(msg.id);
    if (msg.error) rej(new Error(JSON.stringify(msg.error))); else res(msg.result);
  } else if (msg.method) events.push(msg);
};
function send(method, params = {}) {
  const mid = ++id;
  ws.send(JSON.stringify({ id: mid, method, params }));
  return new Promise((res, rej) => pending.set(mid, { res, rej }));
}
await send('Page.enable');
await send('Runtime.enable');
await send('Log.enable');
await send('Page.navigate', { url });
// 等待 __dbg 就绪（test 模式下 manualTest 会立即 drawFrame）
let ready = false;
for (let i = 0; i < 300; i++) {
  await sleep(100);
  try {
    const r = await send('Runtime.evaluate', { expression: '!!window.__dbg', returnByValue: true });
    if (r.result?.value) { ready = true; break; }
  } catch {}
}
if (!ready) {
  const body = await send('Runtime.evaluate', { expression: 'document.body?.innerText', returnByValue: true });
  console.error('page did not boot:', body.result?.value);
  for (const ev of events) {
    if (ev.method === 'Runtime.exceptionThrown') console.error('EXCEPTION:', JSON.stringify(ev.params.exceptionDetails));
    else if (ev.method === 'Runtime.consoleAPICalled') console.error('CONSOLE:', ev.params.type, ev.params.args?.map(a => a.value ?? a.description).join(' '));
    else if (ev.method === 'Log.entryAdded') console.error('LOG:', JSON.stringify(ev.params.entry));
  }
  ws.close(); proc.kill(); process.exit(1);
}
const source = readFileSync(scriptPath, 'utf8').trim();
// 兼容两种脚本形态：完整的 `async () => { ... }` 函数，或直接可执行的语句块。
const expr = /^async\s*\(\s*\)\s*=>\s*\{/.test(source)
  ? `(${source})()`
  : `(async () => {\n${source}\n})()`;
const out = await send('Runtime.evaluate', {
  expression: expr, awaitPromise: true, returnByValue: true,
  userGesture: true,
});
const value = out.result?.value ?? null;
if (value && outPath) writeFileSync(outPath, JSON.stringify(value, null, 2));
console.log(JSON.stringify(value, null, 2));
if (out.exceptionDetails) console.error('EXCEPTION', JSON.stringify(out.exceptionDetails, null, 2));
if (shotPath) {
  const shot = await send('Page.captureScreenshot', { format: 'png' });
  writeFileSync(shotPath, Buffer.from(shot.data, 'base64'));
  console.log('screenshot:', shotPath);
}
ws.close();
proc.kill();
process.exit(out.exceptionDetails ? 1 : 0);
