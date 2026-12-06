// 血条验收探针：单人 map0，把玩家打到 45 血，按时间点取样。
//   t+0     刚受伤：血条出现，轨道淡入、格子从淡往深走、掉血那格冒流光
//   t+0.4s  格子动画走完
//   t+1.2s  稳定态：满格帧 0（最黑）、半格帧 8
//   t+5.6s  超时：轨道淡出完，整条消失
// 用法：node tools/probe-hp.mjs
import { spawn, execFileSync } from 'node:child_process';
import { mkdirSync, rmSync, openSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

const BASE = 'http://127.0.0.1:8235';
const EDGE = 'C:/Program Files (x86)/Microsoft/Edge/Application/msedge.exe';
const sleep = ms => new Promise(r => setTimeout(r, ms));
const procs = [];

class CDP {
  constructor(ws) { this.ws = ws; this.id = 0; this.pending = new Map(); this.exceptions = [];
    ws.onmessage = e => { const m = JSON.parse(e.data);
      if (m.id && this.pending.has(m.id)) { const { res, rej } = this.pending.get(m.id); this.pending.delete(m.id); m.error ? rej(new Error(JSON.stringify(m.error))) : res(m.result); }
      else if (m.method === 'Runtime.exceptionThrown') this.exceptions.push(m.params.exceptionDetails?.exception?.description || m.params.exceptionDetails?.text);
    }; }
  send(method, params = {}) { const id = ++this.id; this.ws.send(JSON.stringify({ id, method, params }));
    return new Promise((res, rej) => this.pending.set(id, { res, rej })); }
  async eval(expr) { const r = await this.send('Runtime.evaluate', { expression: expr, returnByValue: true, awaitPromise: true }); return r.result?.value; }
  async waitFor(expr, ms = 20000) { const end = Date.now() + ms; while (Date.now() < end) { try { if (await this.eval(expr)) return true; } catch {} await sleep(150); } return false; }
  async shot(file) { const o = await this.send('Page.captureScreenshot', { format: 'png' }); writeFileSync(join('tools/shots', file), Buffer.from(o.data, 'base64')); }
  // 直接把游戏画布的一块放大后取回来，绕开 captureScreenshot 的 clip 坐标问题
  async zoom(file, sx, sy, sw, sh, k = 10) {
    const url = await this.eval(`(() => {
      const cv = document.querySelector('canvas');
      const out = document.createElement('canvas');
      out.width = ${sw * k}; out.height = ${sh * k};
      const o = out.getContext('2d'); o.imageSmoothingEnabled = false;
      o.drawImage(cv, ${sx}, ${sy}, ${sw}, ${sh}, 0, 0, out.width, out.height);
      return out.toDataURL('image/png');
    })()`);
    writeFileSync(join('tools/shots', file), Buffer.from(String(url).split(',')[1], 'base64'));
  }
}

async function launch(tag, port) {
  const profile = join(tmpdir(), `dsh-hp-${tag}-${process.pid}-${port}`);
  mkdirSync(profile, { recursive: true });
  const log = openSync(join(profile, 'e.log'), 'w');
  const p = spawn(EDGE, ['--headless=new', '--no-sandbox', '--disable-gpu', '--hide-scrollbars', '--mute-audio',
    '--disable-dev-shm-usage', '--no-proxy-server', '--disable-extensions', '--remote-allow-origins=*',
    '--disable-background-timer-throttling', '--disable-renderer-backgrounding',
    `--user-data-dir=${profile}`, `--remote-debugging-port=${port}`, '--window-size=1280,800', 'about:blank'],
    { stdio: ['ignore', log, log], windowsHide: true });
  p.profile = profile; procs.push(p);
  let target; for (let i = 0; i < 200; i++) { try { const l = await (await fetch(`http://127.0.0.1:${port}/json`)).json(); target = l.find(t => t.type === 'page'); if (target) break; } catch {} await sleep(150); }
  const ws = new WebSocket(target.webSocketDebuggerUrl);
  await new Promise((res, rej) => { ws.onopen = res; ws.onerror = rej; });
  const c = new CDP(ws); await c.send('Page.enable'); await c.send('Runtime.enable');
  return c;
}

// 血条在视野坐标里的位置，和 hud.drawHpPod 完全一致
const probe = `(() => {
  const s = window.__dbg?.state; if (!s) return null;
  const me = s.entities.find(e => e.isPlayer && !e.dead);
  if (!me || !me.hpBar) return { ok: false };
  const cam = window.__dbg.cam || { x: 0, y: 0, sx: 0, sy: 0 };
  const cv = document.querySelector('canvas');
  const zoom = cv.width / (s.viewW || cv.width);
  const g = me.hpG, b = me.hpBar;
  let count = 0; for (let i = 0; i < 6 && g[i] !== -1; i++) count++;
  const baseX = Math.round(b.ax - cam.x - (cam.sx||0)) + 1;
  const topY = Math.round(b.ay - cam.y - (cam.sy||0));
  const half = Math.trunc(((count - 2) * 6) / 2);
  return { ok: true, hp: me.hp, max: me.maxHp, zoom, count, on: b.on, until: b.until, clock: s.hpClock,
    podFrame: b.podFrame, cells: g, f: me.hpF, e: me.hpE, flows: s.hpFlows || null,
    left: baseX - half - 7, top: topY - 4, width: 6 * count + 2,
    ax: b.ax, ay: b.ay, px: me.px, py: me.py };
})()`;

await (async () => {
  const c = await launch('s', 9336);
  try {
    await c.send('Page.navigate', { url: `${BASE}/index.html?map=map0` });
    console.log('ready:', await c.waitFor('window.__dbg?.state?.entities?.length > 1', 25000));
    await c.send('Emulation.setDeviceMetricsOverride', { width: 640, height: 480, deviceScaleFactor: 1, mobile: false });
    await c.waitFor('window.__dbg?.cam != null', 8000);
    await sleep(600);

    const dump = async (tag, p) => {
      if (!p?.ok) { console.log(`bar[${tag}] 没有血条状态`); return; }
      const z = p.zoom;
      await c.zoom(`hp-${tag}-bar.png`, Math.max(0, (p.left - 6) * z), Math.max(0, (p.top - 6) * z), 44 * z, 20 * z, 10);
      console.log(`bar[${tag}] on=${p.on} clock=${p.clock} until=${p.until} pod=${p.podFrame} cells=${JSON.stringify(p.cells)} f=${JSON.stringify(p.f)} e=${JSON.stringify(p.e)} flows=${JSON.stringify(p.flows)}`);
    };

    const p0 = await c.eval(probe);
    console.log('满血', JSON.stringify({ on: p0?.on, cells: p0?.cells, f: p0?.f, hp: p0?.hp }));
    await dump('full', p0);

    // 打伤：直接改本地权威 hp，触发血条出现
    await c.eval(`(() => { const s = window.__dbg.state; const me = s.entities.find(e => e.isPlayer && !e.dead); me.hp = 45; return me.hp; })()`);
    await sleep(40);
    await dump('hit', await c.eval(probe));
    await sleep(400);
    await dump('mid', await c.eval(probe));
    await sleep(800);
    await dump('settled', await c.eval(probe));
    await c.shot('hp-hurt-full.png');
    await sleep(4600);
    await dump('timeout', await c.eval(probe));
    console.log('EXC', JSON.stringify(c.exceptions.slice(0, 3)));
  } finally {
    for (const p of procs) { try { execFileSync('taskkill', ['/PID', String(p.pid), '/T', '/F'], { stdio: 'ignore' }); } catch {} }
    // Edge 的 crashpad/gpu 子进程会被重新挂到别的父进程上，光杀启动器杀不干净。
    // 按本次唯一的配置目录名扫一遍，只杀自己开的，不碰用户真浏览器。
    try {
      execFileSync('powershell', ['-NoProfile', '-Command',
        `Get-CimInstance Win32_Process -Filter "Name='msedge.exe'" | Where-Object { $_.CommandLine -like '*dsh-hp-*-${process.pid}-*' } | ForEach-Object { Stop-Process -Id $_.ProcessId -Force -ErrorAction SilentlyContinue }`,
      ], { stdio: 'ignore', windowsHide: true });
    } catch {}
    for (const p of procs) { for (let i = 0; i < 3; i++) { try { rmSync(p.profile, { recursive: true, force: true }); break; } catch { await sleep(300); } } }
  }
})();
process.exit(0);
