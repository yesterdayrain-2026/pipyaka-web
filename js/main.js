import { TICK_MS, TILE, DEBUG } from './const.js';
import { loadCore, loadMap, resolveMap } from './data.js';
import { preload } from './assets.js';
import { initInput, moveDir, consumeDirRelease, wasPressed, endTick } from './input.js';
import { buildWorld, tileBlocked, interactAhead } from './world.js';
import { Entity } from './entity.js';
import { AI } from './ai.js';
import { createLoadout, cycleWeapon } from './weapons.js';
import { updateProjectiles } from './projectile.js';
import { updateFx } from './fx.js';
import { updateSpawners, updateTriggers, updateRespawn, onDeath } from './campaign.js';
import { updatePickups, useItem } from './items.js';
import { Camera } from './camera.js';
import { setupCanvas, render } from './render.js';
import { initFont } from './font.js';
import { hudPaths } from './hud.js';
import { tickHpPods } from './hpbar.js';
import { createAudio } from './audio.js';
import { createWeather, weatherPaths } from './weather.js';
import { createMenu } from './menu.js';
import { createInventory } from './inventory.js';
import { createTestTools } from './test-tools.js';
import { initTouchControls } from './touch.js';
import { initMultiplayer, updateMultiplayer, restartMultiplayerRound } from './modes.js';
import { initNet, applyNetHostInputs, pumpNetClient, applyClientPrediction, pumpNetHost, netDebug, netHudText, netHudLevel } from './net.js';
import { DEFAULT_SETTINGS, loadSave, persistSave } from './save.js';
const canvas = document.getElementById('game');
const boot = document.getElementById('boot');
// ?demo=1：主菜单背景用的"演示模式"。本地玩家也交给 AI 托管，不吃键盘输入、不出声、
// 不写存档、不画 HUD，回合打完自动重开；画布尺寸按地图自动缩放，保证四周不露黑边。
const DEMO = new URLSearchParams(location.search).has('demo');
if (DEMO) {
  for (const id of ['build-tag', 'net-tag']) {
    const el = document.getElementById(id);
    if (el) el.style.display = 'none';
  }
} else {
  setupCanvas(canvas);
}
initInput();

const settings = { ...DEFAULT_SETTINGS };

const CORE_ASSETS = [
  'ground_grass.png', 'trails.png', 'walls.png', 'wood_walls.png', 'gates.png',
  'house_bottom.png', 'house_top.png', 'bombaka_house_bottom.png', 'bombaka_house_top.png',
  'tree_stubs.png', 'tree_crowns.png', 'tree_shadow.png', 'well.png', 'well_bail.png', 'box.png',
  'stones_20.png', 'stones_30.png', 'bushes_big.png', 'bushes_bananas.png',
  'telega_bricks.png', 'ridge.png', 'fx/map_overlay.png', 'chars/pipyaka.png',
  'chars/bombaka.png', 'chars/slonyaka.png', 'chars/ulityaka.png', 'chars/cannon.png', 'chars/spider.png',
  'chars/death/pipyaka_explosion.png', 'chars/death/pipyaka_parts.png', 'chars/death/pipyaka_skulls.png', 'chars/death/pipyaka_tortilla.png',
  'chars/death/bombaka_flow.png', 'chars/death/bombaka_parts.png', 'chars/death/bombaka_skulls.png',
  'chars/death/cannon.png', 'chars/death/cannon_parts.png', 'chars/death/ulityaka_shell.png', 'chars/death/spider_exploding.png',
  'chars/skins/bombaka_kamikadze.png', 'chars/skins/bombaka_rocketman.png', 'chars/skins/bombaka_miner.png',
  'fx/shadows/shadow_small.png', 'fx/shadows/shadow_medium.png', 'fx/shadows/shadow_big.png', 'fx/shadows/shadow_medium2.png',
  'weapons/melon.png', 'weapons/melon_hard.png', 'weapons/brick.png', 'weapons/melon_thr.png', 'weapons/melon_thr_hard.png',
  'weapons/rabber_melon.png', 'weapons/rabber_melon_hard.png', 'weapons/ananas.png', 'weapons/ananas_hard.png',
  'weapons/sock.png', 'weapons/banana_skin.png', 'weapons/rake.png', 'weapons/bomb.png', 'weapons/mine.png',
  'weapons/melon_explosion.png', 'weapons/melon_explosion_hard.png', 'weapons/brick_explosion.png',
  'fx/ctf_flag.png', 'fx/ctf_flag_base.png', 'fx/ctf_flag_thread.png', 'fx/flash_blue.png', 'fx/flash_red.png', 'fx/team_pods.png',
  'weapons/melon_parts.png', 'weapons/melon_parts_hard.png', 'weapons/ananas_parts.png', 'weapons/ananas_parts_hard.png', 'weapons/bomb_parts.png',
  'weapons/bomb_explosion.png', 'weapons/ananas_exploding.png', 'weapons/ananas_exploding_hard.png',
  'weapons/melon_crater.png', 'weapons/bomb_crater.png', 'fx/explosion_fire.png', 'fx/flash_yellow.png', 'fx/flash_red.png', 'fx/spark.png',
  'trampoline.png', 'items/banana.png', 'items/berserker.png', 'items/carrot.png', 'items/invisible.png', 'items/kaska.png', 'items/sock.png', 'items/bag.png',
  'menu/pointer_circle.png',
  'weapons/np/spittle_gum.png', 'weapons/np/spittle_gum_explosion.png', 'weapons/np/cannon_core.png', 'weapons/np/rocket.png', 'fx/cloud_black_medium.png', 'fx/cloud_green_medium.png',
];

async function main() {
  boot.textContent = '加载核心数据…';
  const core = await loadCore();
  const save = loadSave(core.values);
  Object.assign(settings, save.settings);
  save.settings = settings;
  const audio = createAudio(settings);
  let userInteracted = false;
  if (!DEMO) {
    audio.preload().catch(e => console.warn('audio preload:', e.message));
    const unlockAudio = () => { userInteracted = true; audio.unlock().catch(e => console.warn('audio unlock:', e.message)); };
    addEventListener('keydown', unlockAudio, { capture: true });
    addEventListener('pointerdown', unlockAudio, { capture: true });
    addEventListener('visibilitychange', () => document.hidden ? audio.suspend() : audio.resume());
  }
  boot.textContent = '加载素材…';
  await preload([...CORE_ASSETS, ...hudPaths(), ...weatherPaths]);
  boot.textContent = '加载字体…';
  await initFont();
  boot.textContent = '构建关卡…';
  const params = new URLSearchParams(location.search);
  const mapEntry = resolveMap(params, save, core.manifest);
  const campaignMaps = core.manifest
    .filter(m => m.mode === 'campaign')
    .sort((a, b) => Number(a.name.replace(/\D/g, '')) - Number(b.name.replace(/\D/g, '')));
  const level = mapEntry.mode === 'campaign' ? campaignMaps.indexOf(mapEntry) : -1;
  const map = await loadMap(mapEntry.name);
  // 联机图复用：原版菜单允许在 DM / TM / CTF 模式下选用不同子集的地图。
  // ?mode=DM|TM|CTF 只覆盖非战役地图的运行模式，不影响剧情关卡。
  const requestedMode = params.get('mode');
  const modeOverride = ['DM', 'TM', 'CTF'].includes(requestedMode) ? requestedMode : null;
  if (mapEntry.mode !== 'campaign' && modeOverride) map.mode = modeOverride;
  const world = buildWorld(map, core.objects, core.walls);
  world.clock = 0;
  if (DEMO) {
    // 演示模式：画布取"地图一定能盖满"的最大尺寸，再由 CSS 拉伸到整个窗口。
    // 这样无论地图比窗口小多少、窗口是横屏还是竖屏，四周都不会露出黑边。
    const sizeDemoCanvas = () => {
      const W = Math.max(64, innerWidth), H = Math.max(64, innerHeight);
      let pick = null;
      for (let s = 1; s > 0.04; s -= 0.02) {
        const cw = Math.max(64, Math.round(W * s)), ch = Math.max(64, Math.round(H * s));
        const z = Math.max(1, Math.min(4, Math.floor(Math.min(cw / 240, ch / 320))));
        if (cw / z <= world.pxW && ch / z <= world.pxH) { pick = { cw, ch }; break; }
      }
      if (!pick) pick = { cw: Math.min(W, 240), ch: Math.min(H, 320) };
      canvas.width = pick.cw;
      canvas.height = pick.ch;
    };
    sizeDemoCanvas();
    addEventListener('resize', sizeDemoCanvas);
  }

  const player = new Entity(world, 0, 0, world.playerSpawn.x, world.playerSpawn.y, { player: true, clock: 0 });
  player.baseMaxHp = 90;
  player.maxHp = player.hp = player.baseMaxHp + save.upgrades[0] * 15;
  const entities = [player];
  if (DEMO) {
    // 演示模式：本地玩家也交给 AI，全场都是电脑在打。
    player.name = 'Bot 0';
    new AI(player, { diff: 2, isBot: true, rerollWeapons: true });
  }
  world.entityById = id => entities.find(e => e.id === id && !e.dead);
  if (DEBUG) {
    // 调试 NPC：验证各类型精灵渲染
    const sx = world.playerSpawn.x, sy = world.playerSpawn.y;
    for (const [t, dx, dy] of [[1, 2, 0], [2, -2, 0], [3, 0, 2], [9, 0, -2]]) {
      const x = sx + dx, y = sy + dy;
      if (x > 0 && y > 0 && x < world.w - 1 && y < world.h - 1 && !world.cells[x][y].aq) {
        entities.push(new Entity(world, t, 1, x, y, { clock: 0 }));
      }
    }
  }
  const state = {
    entities, debugText: '', world, cam: null, player, settings, sfx: audio.play,
    values: core.values, ...createLoadout(core.values), level,
    mapName: mapEntry.name, mapMode: map.mode,
    demo: DEMO,
    items: Array.from(save.items),
    projs: [], traps: [], fx: [], craters: [], dots: [], message: '', messageTicks: 0,
    totalKills: 0,   // 原版 az.f122c：全局击杀计数，wave-clear 判据用
    respawnTimer: 0,
  };
  state.ammo.set(save.ammo);
  state.upgrades.set(save.upgrades);
  state.curWeapon = save.currentWeapon;
  state.primaryWeapon = save.primarySlot;
  state.secondaryWeapon = save.secondarySlot;
  if (mapEntry.mode === 'campaign' && world.triggers.some(t => t.sub === 10)) {
    state.message = '消灭全部敌人后过关';
    state.messageTicks = 150;
  }
  initMultiplayer(state);
  initNet(state);
  // 退出本局一律回主菜单（联机时由暂停菜单给出「回联机大厅 / 回主菜单」两项）。
  const MODE_LABEL = { DM: '个人竞赛', TM: '团队竞技', CTF: '夺旗战' };
  const inNet = !!state.net?.role;
  const leaveHint = state.net?.role === 'host'
    ? '你是主机：离开后房间结束，其他玩家会掉线'
    : '你会离开这个房间';
  const netMenu = inNet ? {
    info: () => {
      const net = state.net;
      const lines = [`房间号 ${net.room}`, `${MODE_LABEL[state.mapMode] || state.mapMode} · ${state.mapName}`];
      if (net.role === 'host') {
        lines.push(`你是主机 · 玩家 ${1 + net.peers.size} 人`);
        for (const [id, peer] of net.peers) {
          lines.push(`${peer.ent?.name || '玩家' + id}  ${peer.rtt == null ? '--' : Math.round(peer.rtt) + 'ms'}`);
        }
      } else {
        lines.push(`你是客机 · 延迟 ${net.rtt == null ? '--' : Math.round(net.rtt) + 'ms'}`);
      }
      if (net.lag) lines.push(`模拟延迟 ${net.lag.min}~${net.lag.max}ms`);
      return lines;
    },
    quits: [
      { label: '回联机大厅', hint: leaveHint, run: () => { location.href = 'lobby.html?room=' + encodeURIComponent(state.net.room); } },
      { label: '回主菜单', hint: leaveHint, run: () => { location.href = 'menu.html'; } },
    ],
  } : null;
  const quitToMenu = () => { location.href = 'menu.html'; };
  if (DEMO) {
    // 演示模式：不要背包/暂停菜单/触屏按键，也不要任何声音（后台一直在打，出声会吵）。
    state.sfx = () => {};
    audio.play = () => {};
    const stub = {
      handle: () => false, render: () => {}, open() {}, close() {}, pointer() {},
      debug: () => ({ open: false, page: '', selection: 0, tab: 0, notice: '' }),
    };
    state.inventory = stub;
    state.menu = stub;
  } else {
    state.inventory = createInventory(state);
    state.menu = createMenu(state, save, canvas, audio, quitToMenu, '回主菜单', netMenu);
  }
  state.testMode = params.has('test') && !DEMO;
  if (state.testMode) { state.sfx = () => {}; audio.play = () => {}; }
  if (state.testMode) {
    createTestTools(state, core.manifest);
    const testCoins = Number(params.get('coins'));
    if (Number.isSafeInteger(testCoins) && testCoins >= 0) {
      state.ammo.fill(9999);
      state.items.fill(99);
      state.ammo[0] = testCoins;
    }
    window.__testGrantCoins = n => {
      if (!Number.isSafeInteger(n) || n < 0) return false;
      state.ammo[0] = n;
      return state.ammo[0];
    };
  }
  if (!DEMO) initTouchControls(state);
  const cam = new Camera();
  cam.setScreenShake(settings.screenShake);
  state.cam = cam;
  state.viewW = canvas.width / Math.max(1, Math.min(4, Math.floor(Math.min(canvas.width / 240, canvas.height / 320))));
  state.viewH = canvas.height / Math.max(1, Math.min(4, Math.floor(Math.min(canvas.width / 240, canvas.height / 320))));
  state.weather = createWeather(state, settings);
  state.weather.resize(state.viewW, state.viewH);
  world.onDeath = e => { onDeath(state, e); state.sfx(e.type === 4 ? 'egg' : (Math.random() < 0.5 ? 'death1' : 'death2')); };
  world.onHit = e => {
    e.ai?.onHit?.();
    state.sfx(Math.random() < 0.5 ? 'pain1' : 'pain2');
    if (e.isPlayer && userInteracted && settings.vibration && !state.testMode) navigator.vibrate?.(200);
  };
  world.onJump = e => { if (e.isPlayer) state.sfx('jump'); };
  world.onTileEnter = e => { if (e.isPlayer && e.action === 2) state.sfx('step'); };
  canvas.addEventListener('pointerdown', e => state.inventory.pointer(e));
  // 演示模式绝不写存档：后台那局是电脑在打，写进去会把你的进度和金币冲掉。
  if (!DEMO) addEventListener('pagehide', () => { persistSave(state, save); audio.suspend(); });
  if (!DEMO) audio.setLevel(level >= 0 ? level : 0);
  cam.snapTo(player.px, player.py, canvas.width, canvas.height, world);

  boot.remove();
  if (DEMO && window.parent !== window) {
    // 告诉外层主菜单"我已经在渲染了"，它收到后才把这个画面淡入（避免闪一下加载黑屏）。
    requestAnimationFrame(() => requestAnimationFrame(() => window.parent.postMessage({ type: 'demo-ready' }, '*')));
  }
  const ctx = canvas.getContext('2d');
  let last = performance.now(), acc = 0, ticks = 0;
  // 演示模式专用：镜头跟随目标、回合结束后的自动重开计时。
  let demoTarget = player, demoSwitchAt = 0, demoFinishedTicks = 0;
  addEventListener('visibilitychange', () => {
    if (!document.hidden) { last = performance.now(); acc = 0; }
  });

  function tick() {
    world.clock = ticks;
    state.clock = ticks;
    if (ticks % 10 === 0) updateNetTag();
    if (!params.has('test') && !DEMO) audio.schedule();
    const zoom = Math.max(1, Math.min(4, Math.floor(Math.min(canvas.width / 240, canvas.height / 320))));
    state.viewW = canvas.width / zoom; state.viewH = canvas.height / zoom;
    if (state.viewW !== state.weather.debug().vw || state.viewH !== state.weather.debug().vh) state.weather.resize(state.viewW, state.viewH);
    const isNetHost = state.net?.role === 'host';
    const localUiOpen = state.inventory.handle() || state.menu.handle();
    if (localUiOpen && !isNetHost) { endTick(); return; }
    if (state.net?.role === 'join') {
      pumpNetClient(state, ticks);
      applyClientPrediction(state, ticks);
      state.weather.update(ticks);
      if (state.messageTicks > 0) state.messageTicks--;
      cam.update(player, state.viewW, state.viewH, world);
      ticks++;
      endTick();
      return;
    }
    if (state.round?.phase === 'finished') {
      if (DEMO) {
        // 演示模式：打完自动重开，不等任何人按键。
        if (++demoFinishedTicks >= 90) {
          demoFinishedTicks = 0;
          restartMultiplayerRound(state);
        }
      } else if (wasPressed('ok') && state.net?.role !== 'join') {
        restartMultiplayerRound(state);
        pumpNetHost(state, ticks, true);
      }
      endTick();
      return;
    }
    if (state.win || state.lose) {
      if (state.win && !state.resultSaved) { persistSave(state, save); state.resultSaved = true; }
      if (state.win && mapEntry.mode === 'campaign' && level === campaignMaps.length - 1) state.campaignComplete = true;
      if (wasPressed('ok')) {
        if (state.campaignComplete) location.search = '?map=map0';
        else {
          const next = state.win && mapEntry.mode === 'campaign'
            ? campaignMaps[Math.min(campaignMaps.length - 1, level + 1)]
            : mapEntry;
          location.search = '?map=' + next.name;
        }
      }
      endTick();
      return;
    }
    if (!localUiOpen && !DEMO) {
      player.playerInput(moveDir(), consumeDirRelease(), ticks);
      if (wasPressed('interact')) interactAhead(state);
      if (wasPressed('fire')) state.inventory.useEquipped(state.primaryWeapon, ticks);
      if (wasPressed('secondary')) state.inventory.useEquipped(state.secondaryWeapon, ticks);
      if (wasPressed('cycle')) cycleWeapon(state, 'primary');
      for (let i = 0; i < 5; i++) if (wasPressed('item' + i)) useItem(state, player, i);
    }
    applyNetHostInputs(state, ticks);
    if (!DEMO && wasPressed('weather')) {
      settings.weather = !settings.weather;
      state.message = settings.weather ? '天气：开' : '天气：关';
      state.messageTicks = 50;
      persistSave(state, save);
    }
    for (const e of entities) { e.tick(ticks); if (e.ai) e.ai.tick(state, ticks); }
    updateSpawners(state, ticks);
    updateTriggers(state, ticks);
    updateRespawn(state, ticks);
    updatePickups(state, ticks);
    updateProjectiles(state, ticks);
    updateMultiplayer(state);
    updateObjects(world);
    updateFx(state);
    tickHpPods(state);
    state.weather.update(ticks);
    pumpNetHost(state, ticks);
    if (state.messageTicks > 0) state.messageTicks--;
    if (DEMO) {
      // 镜头每隔几秒换一个还活着的人，画面不会一直盯着同一个。
      if (ticks >= demoSwitchAt || !demoTarget || demoTarget.dead) {
        const alive = entities.filter(e => !e.dead);
        demoTarget = alive.length ? alive[Math.floor(Math.random() * alive.length)] : player;
        demoSwitchAt = ticks + 220;
      }
    }
    cam.update(DEMO ? demoTarget : player, state.viewW, state.viewH, world);
    ticks++;
    endTick();
  }

  // 物理物件 c：摩擦/位移/撞墙回退（docs/04 §6）
  function updateObjects(w) {
    for (const o of w.aqs) if (o.interactTicks > 0) o.interactTicks--;
    for (const o of w.groundObjs) {
      if (o.kind !== 'c' || (o.vx === 0 && o.vy === 0)) continue;
      o.vx -= Math.floor(o.vx * o.friction / 100);
      o.vy -= Math.floor(o.vy * o.friction / 100);
      if (Math.abs(o.vx) <= 10) o.vx = 0;
      if (Math.abs(o.vy) <= 10) o.vy = 0;
      const nx = o.x + o.vx / 10, ny = o.y + o.vy / 10;
      const tx = Math.floor(nx / TILE), ty = Math.floor(ny / TILE);
      if (tileBlocked(w, tx, ty)) { o.vx = 0; o.vy = 0; continue; }
      o.x = nx; o.y = ny; o.tx = tx; o.ty = ty;
    }
  }

  function publishDebug() {
    window.__dbg = { player, cam, ticks, world, state, net: state.net, save, menu: state.menu.debug(), inventory: state.inventory.debug(), audio: audio.debug(), audioDebug: audio.debug, settings };
  }

  // 左上角那行联机状态：延迟多少毫秒、是否在模拟延迟。每 10 tick（约 0.4 秒）刷一次。
  const netTag = document.getElementById('net-tag');
  function updateNetTag() {
    if (!netTag) return;
    const text = netHudText(state);
    if (netTag.textContent !== text) netTag.textContent = text;
    const level = netHudLevel(state);
    if (netTag.className !== level) netTag.className = level;
    netTag.style.display = text ? 'block' : 'none';
  }

  function drawFrame() {
    if (DEBUG) state.debugText = `map=${world.name} tick=${ticks} pos=(${player.px.toFixed(0)},${player.py.toFixed(0)}) w=${state.curWeapon} ammo=${state.ammo[state.curWeapon]} hp=${player.hp} projs=${state.projs.length}${netDebug(state) ? ' ' + netDebug(state) : ''}`;
    try {
      render(ctx, canvas, world, cam, state);
    } catch (e) {
      console.error('render error', e);
      state.debugText = 'RENDER ERROR: ' + e.message;
    }
    publishDebug();
  }

  function frame(now) {
    acc += now - last; last = now;
    if (acc > 200) acc = 200;
    while (acc >= TICK_MS) { tick(); acc -= TICK_MS; }
    drawFrame();
    requestAnimationFrame(frame);
  }

  const manualTest = params.has('test') && !params.has('play') && !params.has('coins');
  if (manualTest) {
    window.__pumpFrames = n => {
      const count = Math.max(0, Math.min(10000, Number(n) || 0));
      for (let i = 0; i < count; i++) tick();
      drawFrame();
    };
    drawFrame();
  } else {
    requestAnimationFrame(frame);
  }
}

main().catch(e => { boot.textContent = '加载失败: ' + e.message; console.error(e); });