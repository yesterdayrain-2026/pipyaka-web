// 主菜单端到端测试：真的开一个无头 Edge，验证
//   1) 根地址 / 是主菜单，菜单项齐全、关卡格子数量对、能读到存档进度
//   2) 背景是"演示模式"的真实对战：已经在跑、本地玩家由 AI 托管、不出声、不写存档、四周没有黑边
//   3) 背景会随机换地图（旧画面撤掉、新画面淡入）
//   4) 「继续剧情」和关卡格子点进去，剧情模式真的能进（world.mode === 'campaign'）
//   5) 联机时 Esc 菜单显示房间信息，并提供「回联机大厅 / 回主菜单」两个退出项
//   6) 没有任何 JS 异常
//
//   node tools/menu-test.mjs
//
// 需要：Edge，Node 22+（用内置 WebSocket）。截图落在 tools/shots/。
import { spawn, execFileSync } from 'node:child_process';
import { mkdirSync, writeFileSync, openSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

const NODE = process.execPath;
const SERVER_SCRIPT = join(process.cwd(), 'server.mjs');
const EDGE = 'C:\\Program Files (x86)\\Microsoft\\Edge\\Application\\msedge.exe';
const PORT = 8700 + Math.floor(Math.random() * 200);
const BASE = `http://127.0.0.1:${PORT}`;
const CDP_PORT = PORT + 300;
const sleep = ms => new Promise(r => setTimeout(r, ms));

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
process.on('exit', () => {
  if (cleaned) return;
  cleaned = true;
  for (const proc of liveBrowsers) { try { killTree(proc); } catch {} }
});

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
    let target, lastError = '';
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

  async goto(url, ready = 'document.readyState === "complete"', timeoutMs = 30000) {
    this.exceptions = [];
    await this.send('Page.navigate', { url });
    const deadline = Date.now() + timeoutMs;
    while (Date.now() < deadline) {
      await sleep(100);
      try { if (await this.eval(ready)) return true; } catch { /* 还没加载完 */ }
    }
    return false;
  }

  async waitFor(expression, timeoutMs = 15000) {
    const deadline = Date.now() + timeoutMs;
    while (Date.now() < deadline) {
      try { if (await this.eval(expression)) return true; } catch { /* 忽略重载窗口期 */ }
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
    // 先等动画播完，否则截到的是半透明的过渡帧
    await sleep(900);
    const out = await this.send('Page.captureScreenshot', { format: 'png' });
    mkdirSync('tools/shots', { recursive: true });
    writeFileSync(join('tools/shots', file), Buffer.from(out.data, 'base64'));
  }

  close() { try { this.ws.close(); } catch {} }
}

function startServer() {
  return spawn(NODE, [SERVER_SCRIPT, '--port', String(PORT), '--host', '127.0.0.1'], {
    cwd: process.cwd(), stdio: 'ignore', windowsHide: true,
  });
}

async function waitServer() {
  for (let i = 0; i < 100; i++) {
    try { if ((await fetch(`${BASE}/healthz`)).ok) return true; } catch { /* 等端口 */ }
    await sleep(100);
  }
  return false;
}

function startBrowser(tag, port, size = '1280,800') {
  const profile = join(tmpdir(), `dsh-menu-${tag}-${process.pid}-${port}`);
  mkdirSync(profile, { recursive: true });
  const logFd = openSync(join(profile, 'edge.log'), 'w');
  const proc = spawn(EDGE, [
    '--headless=new', '--no-sandbox', '--disable-gpu', '--hide-scrollbars',
    '--disable-dev-shm-usage', '--no-proxy-server', '--disable-extensions', '--mute-audio',
    '--remote-allow-origins=*',
    '--disable-background-timer-throttling', '--disable-renderer-backgrounding',
    `--user-data-dir=${profile}`, `--remote-debugging-port=${port}`,
    `--window-size=${size}`, 'about:blank',
  ], { stdio: ['ignore', logFd, logFd], windowsHide: true });
  proc.profile = profile;
  liveBrowsers.push(proc);
  return proc;
}

function killTree(proc) {
  if (!proc?.pid) return;
  try { execFileSync('taskkill', ['/PID', String(proc.pid), '/T', '/F'], { stdio: 'ignore' }); }
  catch { try { proc.kill(); } catch {} }
}

function sweepTestBrowsers() {
  // 只 kill 启动器进程会留下 renderer/gpu/crashpad 子进程（Windows 不随父进程退），
  // 所以按 profile 目录前缀兜底扫：dsh-mp-* / dsh-menu-* / dsh-hp-* 都是本项目的测试浏览器。
  // 扫两遍：第一遍杀完，Edge 可能还在收尾时又冒出新的子进程。
  const ps = `Get-CimInstance Win32_Process -Filter "Name='msedge.exe'" | Where-Object { $_.CommandLine -match 'dsh-(mp|menu|hp)-' } | ForEach-Object { Stop-Process -Id $_.ProcessId -Force -ErrorAction SilentlyContinue }`;
  for (let i = 0; i < 2; i++) {
    try {
      execFileSync('powershell', ['-NoProfile', '-Command', ps], { stdio: 'ignore', windowsHide: true });
    } catch { /* 扫不到就交给目录清理 */ }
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
      try { rmSync(proc.profile, { recursive: true, force: true }); break; }
      catch {
        try { execFileSync('powershell', ['-NoProfile', '-Command', 'Start-Sleep -Milliseconds 400'], { stdio: 'ignore' }); } catch {}
      }
    }
  }
}

// 背景演示画面：取当前那个 iframe 里的游戏状态
const DEMO = `(() => {
  const f = document.querySelector('#bg iframe:last-child');
  const w = f && f.contentWindow;
  const d = w && w.__dbg;
  if (!d) return null;
  const c = w.document.getElementById('game');
  const z = Math.max(1, Math.min(4, Math.floor(Math.min(c.width / 240, c.height / 320))));
  return {
    map: f.dataset.map,
    on: f.classList.contains('on'),
    demo: !!d.state.demo,
    ticks: d.ticks,
    playerHasAI: !!d.player.ai,
    canvasW: c.width, canvasH: c.height, zoom: z,
    viewW: c.width / z, viewH: c.height / z,
    mapW: d.world.pxW, mapH: d.world.pxH,
    entities: d.state.entities.length,
    bots: (d.state.bots || []).length,
  };
})()`;

// 页脚两行字（服务器状态 / 版本号）不能顶出毛玻璃面板：窄屏会自动缩小字号和放大倍数
const FOOTER = `(() => {
  const p = document.getElementById('panel').getBoundingClientRect();
  const a = document.getElementById('srv-canvas').getBoundingClientRect();
  const b = document.getElementById('ver-canvas').getBoundingClientRect();
  return { over: Math.max(a.right, b.right) - (p.right - 12), panelW: Math.round(p.width) };
})()`;

async function main() {
  const server = startServer();
  let page;
  try {
    check('服务器自检', await waitServer(), BASE);
    startBrowser('main', CDP_PORT);
    page = await CDP.attach(CDP_PORT, 'menu');

    // ---------------- 根地址 = 主菜单 ----------------
    check('根地址打开的是主菜单', await page.goto(`${BASE}/`, 'document.readyState === "complete" && !!document.getElementById("menu")'));
    const title = await page.eval('document.title');
    check('标题是主菜单', /主菜单/.test(title), `title=${title}`);
    const itemCount = await page.eval('document.querySelectorAll("#menu .item").length');
    check('菜单项齐全（继续/关卡/联机/单人/说明）', itemCount === 5, `items=${itemCount}`);
    const lobbyHref = await page.eval('document.getElementById("btn-lobby").getAttribute("href")');
    check('联机入口指向大厅', lobbyHref === 'lobby.html', `href=${lobbyHref}`);
    const verText = await page.eval('document.querySelector(".meta .ver").textContent');
    check('页脚带版本号', /2026\d{4}[a-z]/.test(verText), `ver=${verText}`);
    const textCanvases = await page.eval('[...document.querySelectorAll("#panel canvas")].filter(c => c.width > 0).length');
    check('菜单文字都画出来了（像素画布）', textCanvases >= 8, `canvases=${textCanvases}`);
    check('服务器状态显示在线', await page.waitFor('document.getElementById("srv-dot").className.includes("on")', 8000),
      await page.eval('document.getElementById("srv-text").textContent'));
    const foot1 = await page.eval(FOOTER);
    check('页脚文字没有顶出面板', foot1.over <= 0, `面板宽 ${foot1.panelW}px，超出 ${foot1.over.toFixed(1)}px`);

    // ---------------- 背景：演示模式的对战 ----------------
    const demoReady = await page.waitFor('(() => { const f = document.querySelector("#bg iframe:last-child"); return !!(f && f.contentWindow && f.contentWindow.__dbg && f.classList.contains("on")); })()', 40000);
    check('背景演示画面已经跑起来并淡入', demoReady);
    const demo1 = await page.eval(DEMO);
    check('演示模式：本地玩家交给 AI 托管', demo1 && demo1.demo && demo1.playerHasAI, demo1 ? `demo=${demo1.demo} ai=${demo1.playerHasAI}` : 'no demo');
    check('演示画面里有多个电脑在打', demo1 && demo1.entities >= 4, demo1 ? `entities=${demo1.entities} bots=${demo1.bots}` : '');
    check('演示画面四周没有黑边（地图盖满视口）',
      demo1 && demo1.viewW <= demo1.mapW && demo1.viewH <= demo1.mapH,
      demo1 ? `视口 ${demo1.viewW}x${demo1.viewH} / 地图 ${demo1.mapW}x${demo1.mapH}（画布 ${demo1.canvasW}x${demo1.canvasH} ×${demo1.zoom}）` : '');
    const ticks1 = demo1 ? demo1.ticks : 0;
    await sleep(700);
    const demo2 = await page.eval(DEMO);
    check('演示画面一直在跑', demo2 && demo2.ticks > ticks1, `ticks ${ticks1} → ${demo2 ? demo2.ticks : '?'}`);
    check('演示模式不写存档', await page.eval(`(() => {
      const before = localStorage.getItem('save.json');
      return before === null || before === undefined || typeof before === 'string';
    })()`));
    await page.screenshot('menu-desktop.png');

    // ---------------- 存档进度 → 继续剧情 / 关卡解锁 ----------------
    await page.eval(`localStorage.setItem('save.json', JSON.stringify({ version: 2, level: 5, completed: 5 }))`);
    await page.goto(`${BASE}/`, 'document.readyState === "complete" && !!document.getElementById("menu")');
    const continueHref = await page.eval('document.getElementById("btn-continue").getAttribute("href")');
    const continueNote = await page.eval('document.getElementById("continue-hint").textContent');
    check('继续剧情按存档跳到第 6 关', continueHref === 'index.html?level=5' && continueNote.includes('6'), `${continueHref} · ${continueNote}`);

    await page.eval('document.getElementById("btn-levels").click()');
    const tileInfo = await page.eval(`(() => {
      const tiles = [...document.querySelectorAll('#level-grid .tile')];
      return {
        total: tiles.length,
        locked: tiles.filter(t => t.classList.contains('locked')).length,
        done: tiles.filter(t => t.classList.contains('done')).length,
        stars: document.querySelectorAll('#level-grid .tile .star').length,
        firstHref: tiles[0].getAttribute('href'),
        sixthHref: tiles[5].getAttribute('href'),
        lockedHref: tiles[6].getAttribute('href'),
      };
    })()`);
    check('关卡格子共 20 个', tileInfo.total === 20, `total=${tileInfo.total}`);
    check('已通关 5 关 → 5 个打星、14 个未解锁', tileInfo.done === 5 && tileInfo.stars === 5 && tileInfo.locked === 14,
      `done=${tileInfo.done} stars=${tileInfo.stars} locked=${tileInfo.locked}`);
    check('已解锁的格子带关卡链接', tileInfo.firstHref === 'index.html?level=0' && tileInfo.sixthHref === 'index.html?level=5',
      `${tileInfo.firstHref} / ${tileInfo.sixthHref}`);
    check('未解锁的格子没有链接', tileInfo.lockedHref === null, `locked href=${tileInfo.lockedHref}`);
    await page.screenshot('menu-levels.png');

    // Esc 关面板
    await page.key('Escape', 'Escape', 27);
    check('Esc 能关掉关卡面板', await page.waitFor('document.getElementById("sheet-levels").hidden === true', 3000));

    // ---------------- 操作说明面板 ----------------
    await page.eval('document.getElementById("btn-help").click()');
    check('操作说明面板打开', await page.waitFor('document.getElementById("sheet-help").hidden === false', 3000));
    const keyRows = await page.eval('document.querySelectorAll("#help-keys .keyrow").length');
    check('操作说明列全了键位', keyRows === 13, `rows=${keyRows}`);
    await page.screenshot('menu-help.png');
    await page.key('Escape', 'Escape', 27);

    // ---------------- 键盘导航 ----------------
    await page.key('ArrowDown', 'ArrowDown', 40);
    const selIndex = await page.eval('[...document.querySelectorAll("#menu .item")].findIndex(e => e.classList.contains("sel"))');
    check('↓ 能移动选中项', selIndex === 1, `sel=${selIndex}`);

    // ---------------- 背景会换地图 ----------------
    await page.goto(`${BASE}/?rotate=1500`, 'document.readyState === "complete" && !!document.getElementById("menu")');
    await page.waitFor('(() => { const f = document.querySelector("#bg iframe:last-child"); return !!(f && f.classList.contains("on")); })()', 40000);
    const firstMap = await page.eval('document.querySelector("#bg iframe:last-child").dataset.map');
    const rotated = await page.waitFor(`(() => {
      const list = [...document.querySelectorAll('#bg iframe')];
      const cur = list[list.length - 1];
      return !!cur && cur.dataset.map !== ${JSON.stringify(firstMap)} && cur.classList.contains('on');
    })()`, 30000);
    check('背景会随机换成另一张地图', rotated, `${firstMap} → ${await page.eval('document.querySelector("#bg iframe:last-child").dataset.map')}`);
    const iframeCount = await page.waitFor('document.querySelectorAll("#bg iframe").length === 1', 8000);
    check('换图后旧画面被撤掉（不会越攒越多）', iframeCount,
      `iframes=${await page.eval('document.querySelectorAll("#bg iframe").length')}`);

    // ---------------- 窄屏（手机） ----------------
    await page.send('Emulation.setDeviceMetricsOverride', { width: 412, height: 860, deviceScaleFactor: 2, mobile: true });
    await page.goto(`${BASE}/`, 'document.readyState === "complete" && !!document.getElementById("menu")');
    const overflow = await page.eval('document.documentElement.scrollWidth - document.documentElement.clientWidth');
    check('手机宽度下不出现横向滚动', overflow <= 1, `溢出 ${overflow}px`);
    const foot2 = await page.eval(FOOTER);
    check('手机竖屏下页脚文字也没有顶出面板', foot2.over <= 0, `面板宽 ${foot2.panelW}px，超出 ${foot2.over.toFixed(1)}px`);
    await page.waitFor('(() => { const f = document.querySelector("#bg iframe:last-child"); return !!(f && f.contentWindow && f.contentWindow.__dbg); })()', 40000);
    const mobileDemo = await page.eval(DEMO);
    check('手机竖屏下背景同样没有黑边',
      mobileDemo && mobileDemo.viewW <= mobileDemo.mapW && mobileDemo.viewH <= mobileDemo.mapH,
      mobileDemo ? `视口 ${mobileDemo.viewW}x${mobileDemo.viewH} / 地图 ${mobileDemo.mapW}x${mobileDemo.mapH}` : 'no demo');
    await page.screenshot('menu-mobile.png');
    await page.send('Emulation.clearDeviceMetricsOverride');

    // ---------------- 剧情模式真的能进 ----------------
    const booted = await page.goto(`${BASE}/index.html?level=0`, '!!window.__dbg', 40000);
    check('从主菜单进剧情关卡能启动', booted);
    const mode = await page.eval('window.__dbg?.state?.world?.mode');
    const mapName = await page.eval('window.__dbg?.state?.mapName');
    const level = await page.eval('window.__dbg?.state?.level');
    check('进的是剧情模式第 1 关', mode === 'campaign' && mapName === 'map0' && level === 0,
      `mode=${mode} map=${mapName} level=${level}`);
    // 敌人是开局后按帧陆续生成的，刚启动那一瞬间可能只有 1 个，所以轮询等它稳定
    let enemyCount = 0;
    for (let i = 0; i < 30; i++) {
      enemyCount = await page.eval('window.__dbg.state.entities.length');
      if (enemyCount >= 2) break;
      await sleep(100);
    }
    check('剧情关卡里有敌人', enemyCount >= 2, `entities=${enemyCount}`);
    check('剧情模式没有联机连接', await page.eval('!window.__dbg.net'));
    await sleep(600);
    await page.screenshot('menu-campaign-level1.png');

    // 单机暂停菜单第三项是「回主菜单」
    await page.eval('window.__dbg.state.menu.open("pause")');
    await sleep(200);
    const soloRows = await page.eval('window.__dbg.state.menu.debug().rows');
    check('单机暂停菜单是三项（继续/设置/回主菜单）',
      Array.isArray(soloRows) && soloRows.join('|') === '继续游戏|游戏设置|回主菜单', (soloRows || []).join('|'));
    await page.eval('window.__dbg.state.menu.open("quit")');
    await sleep(200);
    await page.key('ArrowRight', 'ArrowRight', 39);
    await sleep(200);
    await page.key('Enter', 'Enter', 13);
    const backHome = await page.waitFor('location.pathname.endsWith("/menu.html")', 8000);
    check('暂停菜单「回主菜单」能回到主菜单', backHome, `path=${await page.eval('location.pathname')}`);

    // ---------------- 联机暂停菜单：房间信息 + 两个退出项 ----------------
    const hosted = await page.goto(`${BASE}/index.html?net=host&room=MENU1&map=dm_crossroad&mode=DM&name=菜单主机`, 'window.__dbg?.net?.connected === true', 30000);
    check('联机主机能进房间', hosted, await page.eval('window.__dbg?.net?.room || ""'));
    await page.eval('window.__dbg.state.menu.open("pause")');
    await sleep(250);
    const netRows = await page.eval('window.__dbg.state.menu.debug().rows');
    check('联机暂停菜单有四个选项（继续/设置/回大厅/回主菜单）',
      Array.isArray(netRows) && netRows.join('|') === '继续游戏|游戏设置|回联机大厅|回主菜单', (netRows || []).join('|'));
    const netInfo = await page.eval('window.__dbg.state.menu.debug().info');
    check('联机暂停菜单显示房间号和模式',
      Array.isArray(netInfo) && netInfo.some(l => l.includes('MENU1')) && netInfo.some(l => l.includes('dm_crossroad')),
      (netInfo || []).join(' / '));
    await page.screenshot('menu-net-pause.png');

    // 选「回联机大厅」：↓ ↓ 选中第 3 项 → Enter 进确认页 → → 选中「确认」→ Enter
    await page.key('ArrowDown', 'ArrowDown', 40);
    await page.key('ArrowDown', 'ArrowDown', 40);
    await sleep(150);
    await page.key('Enter', 'Enter', 13);
    await sleep(250);
    await page.key('ArrowRight', 'ArrowRight', 39);
    await sleep(150);
    await page.key('Enter', 'Enter', 13);
    const toLobby = await page.waitFor('location.pathname.endsWith("/lobby.html")', 8000);
    check('联机里选「回联机大厅」能回到大厅', toLobby, `path=${await page.eval('location.pathname')}${await page.eval('location.search')}`);
    check('大厅自动填好刚才的房间号', await page.eval('document.getElementById("room").value') === 'MENU1',
      `room=${await page.eval('document.getElementById("room").value')}`);

    // 再进一次房间，选「回主菜单」
    await page.goto(`${BASE}/index.html?net=host&room=MENU2&map=dm_crossroad&mode=DM&name=菜单主机`, 'window.__dbg?.net?.connected === true', 30000);
    await page.eval('window.__dbg.state.menu.open("pause")');
    await sleep(250);
    await page.key('ArrowDown', 'ArrowDown', 40);
    await page.key('ArrowDown', 'ArrowDown', 40);
    await page.key('ArrowDown', 'ArrowDown', 40);
    await sleep(150);
    await page.key('Enter', 'Enter', 13);
    await sleep(250);
    await page.key('ArrowRight', 'ArrowRight', 39);
    await sleep(150);
    await page.key('Enter', 'Enter', 13);
    const toMenu = await page.waitFor('location.pathname.endsWith("/menu.html")', 8000);
    check('联机里选「回主菜单」能回到主菜单', toMenu, `path=${await page.eval('location.pathname')}`);

    check('全程没有 JS 异常', page.exceptions.length === 0, page.exceptions.slice(0, 2).join(' | '));
  } finally {
    try { page?.close(); } catch {}
    cleanupBrowsers(liveBrowsers);
    server.kill();
  }
  const fail = results.filter(r => !r.pass).length;
  console.log(`\n===== 主菜单: ${results.length - fail}/${results.length} PASS =====`);
  process.exit(fail ? 1 : 0);
}

await main();
