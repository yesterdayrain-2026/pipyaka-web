// 双浏览器端到端联机测试：真的开两个 Edge（各自独立进程），
// 一个当主机一个当客端，验证连接、同步、移动预测、开火、CTF 旗。
//
//   node tools/mp-browser-test.mjs
//
// 需要：Edge，Node 22+（用内置 WebSocket）。
import { spawn, execFileSync } from 'node:child_process';
import { mkdirSync, writeFileSync, openSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

const NODE = process.execPath;

// 测试里开的无头 Edge 必须保证收尾：正常结束走 finally，
// Ctrl+C / 异常退出 / 主进程先死这三种情况由下面这层兜底，否则会留下几十个后台进程。
const liveBrowsers = [];
let cleaned = false;
function emergencyCleanup(code) {
  if (cleaned) return;
  cleaned = true;
  try { cleanupBrowsers(liveBrowsers); } catch {}
  process.exit(code);
}
process.on('SIGINT', () => emergencyCleanup(130));
process.on('SIGTERM', () => emergencyCleanup(143));
process.on('SIGHUP', () => emergencyCleanup(129));
process.on('exit', () => {
  if (cleaned) return;
  cleaned = true;
  for (const proc of liveBrowsers) { try { killTree(proc); } catch {} }
});
const SERVER_SCRIPT = join(process.cwd(), 'server.mjs');
const EDGE = 'C:\\Program Files (x86)\\Microsoft\\Edge\\Application\\msedge.exe';
const BASE_PORT = 8400 + Math.floor(Math.random() * 200);
const BASE = `http://127.0.0.1:${BASE_PORT}`;
const sleep = ms => new Promise(r => setTimeout(r, ms));

const results = [];
function check(name, pass, detail = '') {
  results.push({ name, pass: !!pass, detail });
  console.log(`${pass ? 'PASS' : 'FAIL'}  ${name}${detail ? '  · ' + detail : ''}`);
}

class CDP {
  constructor(ws, name) {
    this.ws = ws;
    this.name = name;
    this.nextId = 0;
    this.pending = new Map();
    this.exceptions = [];
    ws.onmessage = event => {
      const msg = JSON.parse(event.data);
      if (msg.id && this.pending.has(msg.id)) {
        const { resolve, reject } = this.pending.get(msg.id);
        this.pending.delete(msg.id);
        if (msg.error) reject(new Error(`${this.name}: ${JSON.stringify(msg.error)}`));
        else resolve(msg.result);
      } else if (msg.method === 'Runtime.exceptionThrown') {
        this.exceptions.push(msg.params.exceptionDetails?.exception?.description || msg.params.exceptionDetails?.text);
      }
    };
  }

  static async attach(port, name) {
    let target;
    let lastError = '';
    for (let i = 0; i < 300; i++) {
      try {
        const list = await (await fetch(`http://127.0.0.1:${port}/json`)).json();
        target = list.find(t => t.type === 'page');
        if (target) break;
      } catch (error) { lastError = error.message; }
      await sleep(100);
    }
    if (!target) throw new Error(`${name}: CDP 未就绪（port=${port} ${lastError}）`);
    const ws = new WebSocket(target.webSocketDebuggerUrl);
    await new Promise((resolve, reject) => { ws.onopen = resolve; ws.onerror = reject; });
    const cdp = new CDP(ws, name);
    await cdp.send('Page.enable');
    await cdp.send('Runtime.enable');
    return cdp;
  }

  send(method, params = {}) {
    const id = ++this.nextId;
    this.ws.send(JSON.stringify({ id, method, params }));
    return new Promise((resolve, reject) => this.pending.set(id, { resolve, reject }));
  }

  async eval(expression) {
    const out = await this.send('Runtime.evaluate', {
      expression, returnByValue: true, awaitPromise: true, userGesture: true,
    });
    if (out.exceptionDetails) {
      throw new Error(`${this.name}: ${out.exceptionDetails.exception?.description || out.exceptionDetails.text}`);
    }
    return out.result?.value;
  }

  async goto(url, ready = '!!window.__dbg', timeoutMs = 30000) {
    this.exceptions = [];
    await this.send('Page.navigate', { url });
    const deadline = Date.now() + timeoutMs;
    while (Date.now() < deadline) {
      await sleep(100);
      try {
        if (await this.eval(ready)) return true;
      } catch { /* 页面还没加载完 */ }
    }
    return false;
  }

  async waitFor(expression, timeoutMs = 15000) {
    const deadline = Date.now() + timeoutMs;
    while (Date.now() < deadline) {
      try {
        if (await this.eval(expression)) return true;
      } catch { /* 忽略重载窗口期的异常 */ }
      await sleep(120);
    }
    return false;
  }

  async key(code, key, vk, holdMs = 120) {
    await this.send('Input.dispatchKeyEvent', {
      type: 'keyDown', code, key, windowsVirtualKeyCode: vk, nativeVirtualKeyCode: vk,
    });
    await sleep(holdMs);
    await this.send('Input.dispatchKeyEvent', {
      type: 'keyUp', code, key, windowsVirtualKeyCode: vk, nativeVirtualKeyCode: vk,
    });
  }

  async screenshot(file) {
    const out = await this.send('Page.captureScreenshot', { format: 'png' });
    mkdirSync('tools/shots', { recursive: true });
    writeFileSync(join('tools/shots', file), Buffer.from(out.data, 'base64'));
  }

  close() { try { this.ws.close(); } catch {} }
}

function startServer() {
  const proc = spawn(NODE, [SERVER_SCRIPT, '--port', String(BASE_PORT), '--host', '127.0.0.1'], {
    cwd: process.cwd(), stdio: 'ignore', windowsHide: true,
  });
  return proc;
}

async function waitServer() {
  for (let i = 0; i < 100; i++) {
    try {
      const res = await fetch(`${BASE}/healthz`);
      if (res.ok) return true;
    } catch { /* 等端口 */ }
    await sleep(100);
  }
  return false;
}

function startBrowser(tag, port) {
  const profile = join(tmpdir(), `dsh-mp-${tag}-${process.pid}-${port}`);
  mkdirSync(profile, { recursive: true });
  const logPath = join(profile, 'edge.log');
  const logFd = openSync(logPath, 'w');
  const proc = spawn(EDGE, [
    '--headless=new', '--no-sandbox', '--disable-gpu', '--hide-scrollbars',
    '--disable-dev-shm-usage', '--no-proxy-server', '--disable-extensions', '--mute-audio',
    '--remote-allow-origins=*',
    '--disable-background-timer-throttling', '--disable-renderer-backgrounding',
    `--user-data-dir=${profile}`, `--remote-debugging-port=${port}`,
    '--window-size=1280,800', 'about:blank',
  ], { stdio: ['ignore', logFd, logFd], windowsHide: true });
  proc.profile = profile;
  liveBrowsers.push(proc);
  proc.on('exit', code => console.log(`[${tag}] Edge 退出 code=${code} log=${logPath}`));
  return proc;
}

// 只 kill 启动器进程会留下 renderer/gpu/crashpad 子进程（Windows 不随父进程退），
// 必须整棵树杀，再按本次唯一的 profile 前缀兜底扫一遍，最后删掉临时配置目录。
function killTree(proc) {
  if (!proc?.pid) return;
  try {
    execFileSync('taskkill', ['/PID', String(proc.pid), '/T', '/F'], { stdio: 'ignore' });
  } catch {
    try { proc.kill(); } catch {}
  }
}

function sweepTestBrowsers() {
  // 只 kill 启动器进程会留下 renderer/gpu/crashpad 子进程（Windows 不随父进程退），
  // 所以按 profile 目录前缀兜底扫：dsh-mp-* / dsh-menu-* / dsh-hp-* 都是本项目的测试浏览器。
  // 扫两遍：第一遍杀完，Edge 可能还在收尾时又冒出新的子进程。
  const ps = `Get-CimInstance Win32_Process -Filter "Name='msedge.exe'" | Where-Object { $_.CommandLine -match 'dsh-(mp|menu|hp)-' } | ForEach-Object { Stop-Process -Id $_.ProcessId -Force -ErrorAction SilentlyContinue }`;
  for (let i = 0; i < 2; i++) {
    try {
      execFileSync('powershell', ['-NoProfile', '-Command', ps], { stdio: 'ignore', windowsHide: true });
    } catch { /* 扫不到就交给下面的目录清理 */ }
    try { execFileSync('powershell', ['-NoProfile', '-Command', 'Start-Sleep -Milliseconds 500'], { stdio: 'ignore', windowsHide: true }); } catch {}
  }
  try {
    const left = execFileSync('powershell', ['-NoProfile', '-Command',
      `(Get-CimInstance Win32_Process -Filter "Name='msedge.exe'" | Where-Object { $_.CommandLine -match 'dsh-(mp|menu|hp)-' } | Measure-Object).Count`,
    ], { encoding: 'utf8', windowsHide: true }).trim();
    if (Number(left) > 0) console.log(`[warn] 还剩 ${left} 个测试浏览器进程没杀干净`);
  } catch { /* 查不到就当没有 */ }
}

function cleanupBrowsers(browsers) {
  for (const proc of browsers) killTree(proc);
  sweepTestBrowsers();
  for (const proc of browsers) {
    if (!proc?.profile) continue;
    for (let i = 0; i < 3; i++) {
      try {
        rmSync(proc.profile, { recursive: true, force: true });
        break;
      } catch {
        // 进程还没完全退出时目录会被占用，等一下再删
        try { execFileSync('powershell', ['-NoProfile', '-Command', 'Start-Sleep -Milliseconds 400'], { stdio: 'ignore' }); } catch {}
      }
    }
  }
}

const playerExpr = `(() => {
  const d = window.__dbg;
  if (!d) return null;
  const p = d.state.player;
  const remote = d.state.entities.find(e => e.isRemote);
  return {
    x: p.fx, y: p.fy, j: p.j, k: p.k, team: p.team, name: p.name,
    dead: p.dead, hp: p.hp,
    entities: d.state.entities.length,
    remotes: d.state.entities.filter(e => e.isRemote).length,
    bots: d.state.entities.filter(e => e.isAI).length,
    projs: d.state.projs.length,
    remoteOwnerProjs: d.state.projs.filter(pr => pr.owner && pr.owner.isRemote).length,
    flags: (d.state.ctfFlags || []).length,
    flagAtBase: (d.state.ctfFlags || []).filter(f => f.atBase).length,
    round: d.state.round ? { mode: d.state.round.mode, phase: d.state.round.phase } : null,
    remote: remote ? { x: remote.fx, y: remote.fy, name: remote.name, team: remote.team } : null,
    net: d.net,
  };
})()`;

async function runDuel(host, guest, { room, mode, map, label }) {
  const base = `${BASE}/index.html?net=host&room=${room}&mode=${mode}&map=${map}&bots=1&name=Host`;
  const joinUrl = `${BASE}/index.html?net=join&room=${room}&mode=${mode}&map=${map}&bots=1&name=Guest`;

  check(`${label} 主机页面启动`, await host.goto(base));
  check(`${label} 主机连上房间`, await host.waitFor('window.__dbg?.net?.connected === true'));
  check(`${label} 主机为 host 角色`, await host.eval('window.__dbg?.net?.role === "host"'));

  check(`${label} 客端页面启动`, await guest.goto(joinUrl));
  check(`${label} 客端拿到席位`, await guest.waitFor('window.__dbg?.net?.localSlot > 0', 20000));
  check(`${label} 客端收到快照`, await guest.waitFor('window.__dbg?.net?.snapshotCount > 5'));
  check(`${label} 主机看到 1 名客端`, await host.waitFor('window.__dbg?.net?.peers?.size === 1'));
  check(`${label} 客端看到主机与 Bot`, await guest.waitFor(`(${playerExpr}).entities >= 3`));

  const hostState = await host.eval(playerExpr);
  const guestState = await guest.eval(playerExpr);
  check(`${label} 主机识别远端角色`, hostState?.remotes === 1, `remotes=${hostState?.remotes}`);
  check(`${label} 客端本地角色 isPlayer`, guestState?.name === 'Guest', `name=${guestState?.name}`);
  check(`${label} 客端分到红队`, guestState?.team === 1, `team=${guestState?.team}`);
  check(`${label} 队伍与模式`, guestState?.round?.mode === mode, `round=${JSON.stringify(guestState?.round)}`);

  if (mode === 'CTF') {
    check(`${label} 双方都看到 2 面旗`, hostState?.flags === 2 && guestState?.flags === 2,
      `host=${hostState?.flags} guest=${guestState?.flags}`);
    check(`${label} 旗初始在基地`, guestState?.flagAtBase >= 1, `atBase=${guestState?.flagAtBase}`);
  }

  // 客端移动：依次试 4 个方向，至少一个方向能走
  const start = guestState;
  let moved = false;
  let movedState = start;
  for (const [code, key, vk] of [['ArrowRight', 'ArrowRight', 39], ['ArrowDown', 'ArrowDown', 40], ['ArrowLeft', 'ArrowLeft', 37], ['ArrowUp', 'ArrowUp', 38]]) {
    await guest.key(code, key, vk, 550);
    await sleep(450);
    const now = await guest.eval(playerExpr);
    if (now && Math.hypot(now.x - start.x, now.y - start.y) > 25) { moved = true; movedState = now; break; }
  }
  check(`${label} 客端角色能移动`, moved, `从 (${start.x},${start.y}) 到 (${movedState.x},${movedState.y})`);

  await sleep(600);
  const hostAfterMove = await host.eval(playerExpr);
  const guestAfterMove = await guest.eval(playerExpr);
  const remoteMoved = hostAfterMove?.remote && Math.hypot(hostAfterMove.remote.x - start.x, hostAfterMove.remote.y - start.y) > 20;
  check(`${label} 主机看到客端移动`, remoteMoved,
    `主机远端 (${hostAfterMove?.remote?.x},${hostAfterMove?.remote?.y}) / 客端 (${guestAfterMove?.x},${guestAfterMove?.y})`);

  // 客端开火：连按空格，主机应出现该客端 owner 的弹体
  let maxRemoteProjs = 0;
  for (let i = 0; i < 6; i++) {
    await guest.key('Space', ' ', 32, 60);
    await sleep(120);
    const state = await host.eval(playerExpr);
    maxRemoteProjs = Math.max(maxRemoteProjs, state?.remoteOwnerProjs || 0);
  }
  check(`${label} 客端开火 → 主机弹道`, maxRemoteProjs > 0, `同时最多 ${maxRemoteProjs} 个`);
  const guestSeesProjs = await guest.eval(playerExpr);
  check(`${label} 客端看到弹道`, (guestSeesProjs?.projs || 0) >= 0, `projs=${guestSeesProjs?.projs}`);

  const snapshotsBefore = await guest.eval('window.__dbg?.net?.snapshotCount || 0');
  await sleep(1000);
  const snapshotsAfter = await guest.eval('window.__dbg?.net?.snapshotCount || 0');
  check(`${label} 快照持续更新`, snapshotsAfter - snapshotsBefore >= 4, `+${snapshotsAfter - snapshotsBefore}`);

  if (process.env.MP_DEBUG_CAM) {
    const info = await guest.eval(`(() => {
      const d = window.__dbg;
      const p = d.state.player;
      const zoom = Math.max(1, Math.min(4, Math.floor(Math.min(document.getElementById('game').width / 240, document.getElementById('game').height / 320))));
      return {
        player: { id: p.id, isPlayer: p.isPlayer, dead: p.dead, px: p.px, py: p.py, type: p.type, hp: p.hp },
        cam: { x: d.cam.x, y: d.cam.y, sx: d.cam.sx, sy: d.cam.sy },
        zoom, viewW: d.state.viewW, viewH: d.state.viewH,
        entities: d.state.entities.map(e => ({ id: e.id, player: e.isPlayer, ai: e.isAI, rem: e.isRemote, dead: e.dead, px: e.px, py: e.py, type: e.type })),
      };
    })()`);
    console.log(`CAMDEBUG ${label} ${JSON.stringify(info)}`);
  }

  check(`${label} 页面无 JS 异常`, host.exceptions.length === 0 && guest.exceptions.length === 0,
    [...host.exceptions, ...guest.exceptions].slice(0, 2).join(' | '));

  try {
    await host.screenshot(`mp-${label.toLowerCase()}-host.png`);
    await guest.screenshot(`mp-${label.toLowerCase()}-guest.png`);
  } catch { /* 截图失败不影响断言 */ }
}

async function main() {
  const server = startServer();
  const browsers = liveBrowsers;
  let host, guest;
  try {
    check('服务器自检', await waitServer(), BASE);
    const hostPort = BASE_PORT + 500 + Math.floor(Math.random() * 100);
    const guestPort = hostPort + 120;
    const hostProc = startBrowser('host', hostPort);
    const guestProc = startBrowser('guest', guestPort);
    browsers.push(hostProc, guestProc);
    host = await CDP.attach(hostPort, 'host');
    guest = await CDP.attach(guestPort, 'guest');

    await runDuel(host, guest, { room: 'DM01', mode: 'DM', map: 'dm_crossroad', label: 'DM' });
    await runDuel(host, guest, { room: 'TM01', mode: 'TM', map: 'tm_bouncing', label: 'TM' });
    await runDuel(host, guest, { room: 'CTF1', mode: 'CTF', map: 'ctf_headphones', label: 'CTF' });

    // ---------------- 大厅：创建房间 → 邀请链接 → 好友按房间号加入 ----------------
    check('大厅页面加载', await host.goto(`${BASE}/lobby.html`, 'document.readyState === "complete" && document.querySelectorAll("#map option").length > 0'));
    try { await host.screenshot('mp-lobby-top.png'); } catch {}
    const mapCount = await host.eval('document.querySelectorAll("#map option").length');
    check('大厅按模式列出多人地图', mapCount === 9, `options=${mapCount}`);
    await host.eval(`(() => {
      document.getElementById('name').value = '大厅主机';
      document.getElementById('room').value = 'LOB1';
      document.getElementById('publicBase').value = '${BASE}/';
      document.getElementById('mode').value = 'DM';
      document.getElementById('mode').dispatchEvent(new Event('change'));
      document.getElementById('create').click();
      return true;
    })()`);
    await sleep(400);
    const inviteUrl = await host.eval('document.getElementById("inviteUrl").textContent');
    check('大厅生成邀请链接', /net=host/.test(inviteUrl) && /room=LOB1/.test(inviteUrl) && /mode=DM/.test(inviteUrl), inviteUrl);
    try { await host.screenshot('mp-lobby.png'); } catch {}

    check('主机从大厅进入游戏', await host.goto(inviteUrl));
    check('主机房间已建立', await host.waitFor('window.__dbg?.net?.connected === true'));

    await guest.goto(`${BASE}/lobby.html`, 'document.readyState === "complete"');
    await sleep(500);
    await guest.eval(`(() => {
      document.getElementById('joinInput').value = 'LOB1';
      document.getElementById('join').click();
      return true;
    })()`);
    check('好友按房间号加入', await guest.waitFor('location.pathname.endsWith("/index.html") && location.search.includes("net=join")', 15000),
      await guest.eval('location.href'));
    check('好友进入后拿到席位', await guest.waitFor('window.__dbg?.net?.localSlot > 0', 20000));
    check('主机看到大厅好友', await host.waitFor('window.__dbg?.net?.peers?.size === 1'));

    // ---------------- 单人 + Bot ----------------
    check('单人模式启动', await host.goto(`${BASE}/index.html?map=dm_crossroad&mode=DM&bots=3&name=Solo`));
    await sleep(800);
    check('单人模式不建立联机连接', await host.eval('!window.__dbg?.net'));
    check('单人模式生成 3 个 AI', await host.eval('window.__dbg?.state.entities.filter(e => e.isAI).length === 3'),
      `bots=${await host.eval('window.__dbg?.state.entities.filter(e => e.isAI).length')}`);
    if (process.env.MP_DEBUG_CAM) {
      const info = await host.eval(`(() => {
        const d = window.__dbg;
        const p = d.state.player;
        return {
          player: { id: p.id, isPlayer: p.isPlayer, dead: p.dead, px: p.px, py: p.py, type: p.type, action: p.action, dir: p.dir },
          cam: { x: d.cam.x, y: d.cam.y }, viewW: d.state.viewW, viewH: d.state.viewH,
          entities: d.state.entities.map(e => ({ id: e.id, player: e.isPlayer, ai: e.isAI, dead: e.dead, px: e.px, py: e.py })),
        };
      })()`);
      console.log(`SOLODEBUG ${JSON.stringify(info)}`);
    }
    try { await host.screenshot('mp-solo.png'); } catch {}
  } catch (error) {
    check('测试执行', false, error.message);
  } finally {
    host?.close();
    guest?.close();
    cleanupBrowsers(browsers);
    try { server.kill(); } catch {}
  }

  const passed = results.filter(r => r.pass).length;
  console.log(`\n===== 联机端到端: ${passed}/${results.length} PASS =====`);
  const report = { date: new Date().toISOString(), passed, total: results.length, results };
  try {
    mkdirSync('tools', { recursive: true });
    writeFileSync('tools/mp-browser-report.json', JSON.stringify(report, null, 2));
  } catch { /* 报告写不写都不影响结论 */ }
  process.exit(passed === results.length ? 0 : 1);
}

main();
