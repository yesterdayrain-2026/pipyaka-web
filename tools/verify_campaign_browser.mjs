// 真实 Edge 浏览器逐关验证：复用同一个浏览器进程，依次加载 20 张战役图并执行
// docs/21 §5.5 的逐格行走自动通关脚本。用途：确认修复在浏览器里也能过关，而不仅是 Node。
import { readFileSync, writeFileSync, mkdirSync } from 'node:fs';
import { spawn } from 'node:child_process';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

const BASE = process.env.BASE_URL || 'http://127.0.0.1:8235/index.html';
const edge = 'C:\\Program Files (x86)\\Microsoft\\Edge\\Application\\msedge.exe';
const port = 9300 + Math.floor(Math.random() * 300);
const profile = join(tmpdir(), `dsh-edge-campaign-${process.pid}-${port}`);
mkdirSync(profile, { recursive: true });
const proc = spawn(edge, [
  '--headless=new', '--no-sandbox', '--disable-gpu', '--hide-scrollbars',
  '--disable-dev-shm-usage', '--no-proxy-server', '--disable-extensions',
  `--user-data-dir=${profile}`, `--remote-debugging-port=${port}`,
  '--window-size=960,540', 'about:blank',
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
let exceptions = [];
ws.onmessage = ev => {
  const msg = JSON.parse(ev.data);
  if (msg.id && pending.has(msg.id)) {
    const { res, rej } = pending.get(msg.id); pending.delete(msg.id);
    if (msg.error) rej(new Error(JSON.stringify(msg.error))); else res(msg.result);
  } else if (msg.method === 'Runtime.exceptionThrown') {
    exceptions.push(msg.params.exceptionDetails?.exception?.description || msg.params.exceptionDetails?.text);
  }
};
function send(method, params = {}) {
  const mid = ++id;
  ws.send(JSON.stringify({ id: mid, method, params }));
  return new Promise((res, rej) => pending.set(mid, { res, rej }));
}
await send('Page.enable');
await send('Runtime.enable');

const manifest = JSON.parse(readFileSync('./data/manifest.json', 'utf8'));
const maps = manifest.filter(m => m.mode === 'campaign');
const autoplay = readFileSync('./tools/campaign_autoplay.browser.js', 'utf8').trim();
const expr = `(${autoplay})()`;
const results = [];
for (const entry of maps) {
  exceptions = [];
  await send('Page.navigate', { url: `${BASE}?test=1&map=${entry.name}` });
  let ready = false;
  for (let i = 0; i < 300; i++) {
    await sleep(100);
    try {
      const r = await send('Runtime.evaluate', { expression: '!!window.__dbg', returnByValue: true });
      if (r.result?.value) { ready = true; break; }
    } catch {}
  }
  if (!ready) {
    results.push({ map: entry.name, pass: false, error: 'browser boot timeout' });
    console.log(`FAIL ${entry.name} boot timeout`);
    continue;
  }
  const out = await send('Runtime.evaluate', {
    expression: expr, awaitPromise: true, returnByValue: true, userGesture: true,
  });
  const value = out.result?.value;
  const rec = value || { map: entry.name, pass: false, error: out.exceptionDetails ? 'exception' : 'no result' };
  if (out.exceptionDetails) rec.error = out.exceptionDetails.exception?.description || out.exceptionDetails.text;
  if (exceptions.length) rec.error = exceptions.join(' | ');
  results.push(rec);
  console.log(`${rec.pass ? 'PASS' : 'FAIL'} ${entry.name.padEnd(8)} chain=${(rec.chain || []).map(c => c.sub + '@' + c.x + ',' + c.y).join(' -> ')} walked=${rec.walked ?? '-'} wells=${rec.wellsUsed ?? '-'} ${rec.error || ''}`);
}
const passed = results.filter(r => r.pass).length;
console.log(`\n===== browser campaign: ${passed}/${results.length} PASS =====`);
writeFileSync('./tools/campaign-browser-report.json', JSON.stringify({ date: new Date().toISOString(), passed, total: results.length, results }, null, 2));
ws.close(); proc.kill();
process.exit(passed === results.length ? 0 : 1);
