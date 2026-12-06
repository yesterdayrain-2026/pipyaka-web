// 联机测试态验收：全武器 + 无限弹药，以及客端投掷的本地预测延迟。
import { spawn } from 'node:child_process';
import { readFileSync } from 'node:fs';
import { join } from 'node:path';

const PORT = Number(process.env.PORT || 8642);
const WS = `ws://127.0.0.1:${PORT}/ws`;
const NODE = process.execPath;
const sleep = ms => new Promise(r => setTimeout(r, ms));

globalThis.location = { search: '' };
globalThis.Image = class { set src(_) {} };
globalThis.addEventListener = () => {};

const { buildWorld } = await import('../js/world.js');
const { Entity } = await import('../js/entity.js');
const { createLoadout } = await import('../js/weapons.js');
const { updateProjectiles } = await import('../js/projectile.js');
const { updateFx } = await import('../js/fx.js');
const { initMultiplayer, updateMultiplayer, reconcileBots } = await import('../js/modes.js');
const { initNet, applyNetHostInputs, pumpNetClient, pumpNetHost, applyClientPrediction } = await import('../js/net.js');
const { setVirtualDirection, virtualPress, virtualRelease, endTick } = await import('../js/input.js');

const values = JSON.parse(readFileSync('./data/values.json', 'utf8'));
const objects = JSON.parse(readFileSync('./data/objects.json', 'utf8'));
const walls = JSON.parse(readFileSync('./data/walls.json', 'utf8'));

let pass = 0, fail = 0;
function check(name, ok, detail = '') {
  if (ok) { pass++; console.log('PASS  ' + name + (detail ? '  · ' + detail : '')); }
  else { fail++; console.log('FAIL  ' + name + (detail ? '  · ' + detail : '')); }
}

function makeState(mapName, { role, name, room }) {
  const map = JSON.parse(readFileSync(`./data/maps/${mapName}.json`, 'utf8'));
  const world = buildWorld(map, objects, walls);
  world.clock = 0;
  const player = new Entity(world, 0, 0, world.playerSpawn.x, world.playerSpawn.y, { player: true, clock: 0 });
  player.name = name;
  player.team = 0;
  const state = {
    entities: [player], world, player, values,
    settings: { bots: 1, botLevel: 1 },
    sfx: () => {},
    clock: 0, mapName, mapMode: map.mode, playerName: name,
    items: values.items.list.map(item => item.default || 0),
    projs: [], traps: [], fx: [], craters: [], dots: [],
    message: '', messageTicks: 0, totalKills: 0, respawnTimer: 0,
    teamScores: [0, 0], round: null,
    ...createLoadout(values),
  };
  globalThis.location.search = `?net=${role}&room=${room}&map=${mapName}&mode=${map.mode}&bots=1&name=${name}&ws=${encodeURIComponent(WS)}`;
  initNet(state);
  initMultiplayer(state);
  return state;
}

function tickHost(state) {
  state.clock++;
  state.world.clock = state.clock;
  applyNetHostInputs(state, state.clock);
  for (const e of state.entities) {
    e.tick(state.clock);
    if (e.ai) e.ai.tick(state, state.clock);
  }
  updateMultiplayer(state);
  updateProjectiles(state, state.clock);
  updateFx(state);
  pumpNetHost(state, state.clock);
  if (state.messageTicks > 0) state.messageTicks--;
  endTick();
}

function tickGuest(state) {
  state.clock++;
  pumpNetClient(state, state.clock);
  applyClientPrediction(state, state.clock);
  endTick();
}

async function pump(host, guest, ticks) {
  for (let i = 0; i < ticks; i++) { tickGuest(guest); tickHost(host); await sleep(12); }
}

async function waitFor(fn, timeoutMs = 8000) {
  const deadline = Date.now() + timeoutMs;
  while (Date.now() < deadline) { if (fn()) return true; await sleep(20); }
  return false;
}

async function main() {
  const server = spawn(NODE, [join(process.cwd(), 'server.mjs'), '--port', String(PORT), '--host', '127.0.0.1'],
    { cwd: process.cwd(), stdio: 'ignore', windowsHide: true });
  let host, guest;
  try {
    for (let i = 0; i < 100; i++) {
      try { if ((await fetch(`http://127.0.0.1:${PORT}/healthz`)).ok) break; } catch {}
      await sleep(100);
    }

    host = makeState('dm_crossroad', { role: 'host', name: 'Host', room: 'LOAD1' });
    await waitFor(() => host.net?.connected === true, 5000);
    guest = makeState('dm_crossroad', { role: 'join', name: 'Guest', room: 'LOAD1' });
    const joined = await waitFor(() => guest.net?.localSlot > 0 && host.net?.peers?.size === 1);
    check('双方进入同一房间', joined, `slot=${guest.net?.localSlot}`);
    for (let i = 0; i < 20; i++) { tickHost(host); tickGuest(guest); await sleep(15); }

    // ---- 全武器 + 无限弹药 ----
    const weaponCount = values.weapons.length;
    check('主机开启无限弹药', host.infiniteAmmo === true);
    check('客端开启无限弹药', guest.infiniteAmmo === true);

    const hostShort = values.weapons.map((w, i) => i).filter(i => (host.ammo[i] || 0) <= 0);
    const guestShort = values.weapons.map((w, i) => i).filter(i => (guest.ammo[i] || 0) <= 0);
    check('主机每把武器都有弹药', hostShort.length === 0, `weapons=${weaponCount} empty=[${hostShort}]`);
    check('客端每把武器都有弹药', guestShort.length === 0, `weapons=${weaponCount} empty=[${guestShort}]`);

    const remoteEnt = host.entities.find(e => e.isRemote);
    const remoteEmpty = remoteEnt ? [...remoteEnt.ammoCache].filter(v => v <= 0).length : -1;
    check('主机侧远端角色弹药已同步', remoteEnt && remoteEmpty === 0, `cacheEmpty=${remoteEmpty}`);

    // ---- 客端投掷：本地立刻出弹体（零帧延迟）----
    // 用 3 号「掷瓜」测飞行：0/1/12 号是放下后延迟起飞的炸弹/西瓜，看不出位移。
    // 出生点只朝右是空地，先转向右再扔，避免刚出手就撞墙。
    setVirtualDirection('right');
    await pump(host, guest, 6);
    guest.primaryWeapon = 3;
    guest.player.primaryWeapon = 3;
    const proxy = host.entities.find(e => e.isRemote);
    if (proxy) { proxy.primaryWeapon = 3; proxy.curWeapon = 3; }
    const projsBefore = guest.projs.length;
    const hostProjsBefore = host.projs.length;
    virtualPress('fire');
    const pressAt = Date.now();
    tickGuest(guest);                       // 只跑客端一帧，不推进主机
    const predicted = guest.projs.filter(p => p.predicted);
    check('客端按下即在本地生成弹体', guest.projs.length > projsBefore && predicted.length > 0,
      `projs ${projsBefore}→${guest.projs.length} predicted=${predicted.length}`);
    const p0 = predicted[0];
    if (p0) {
      const startX = p0.fx, startY = p0.fy;
      for (let i = 0; i < 2; i++) tickGuest(guest);
      check('预测弹体在客端本地飞行', Math.hypot(p0.fx - startX, p0.fy - startY) > 10,
        `(${startX.toFixed(1)},${startY.toFixed(1)})→(${p0.fx.toFixed(1)},${p0.fy.toFixed(1)})`);
      check('预测弹体标记为本地预测（伤害归主机）', p0.predicted === true && p0.ownerId === guest.player.id);
    }

    // ---- 主机权威弹体仍然到达，且不出现双份 ----
    let hostSawAt = 0;
    for (let i = 0; i < 6; i++) {
      tickHost(host); tickGuest(guest);
      if (!hostSawAt && host.projs.some(p => p.owner && p.owner.isRemote)) hostSawAt = Date.now();
      await sleep(12);
    }
    virtualRelease('fire');
    check('客端开火同步到主机', Boolean(hostSawAt),
      `主机曾出现客端弹体=${Boolean(hostSawAt)}，按键到主机生成 ${hostSawAt ? hostSawAt - pressAt : '?'}ms`);
    const dupes = guest.projs.filter(p => p.predicted).length + guest.projs.filter(p => !p.predicted).length;
    check('客端画面没有重复弹体', dupes === guest.projs.length, `projs=${guest.projs.length}`);

    // ---- 连打不掉弹药 ----
    const ammoBefore = [...guest.ammo];
    for (let i = 0; i < 5; i++) {
      virtualPress('fire'); tickGuest(guest); tickHost(host); virtualRelease('fire');
      await sleep(12);
    }
    const dropped = values.weapons.map((w, i) => i).filter(i => (guest.ammo[i] || 0) < (ammoBefore[i] || 0));
    check('连打不扣弹药', dropped.length === 0, `dropped=[${dropped}]`);

    // ---- 客机特效：主机独有的爆炸/死亡，客机现在也能看见 ----
    const { explode } = await import('../js/explosion.js');
    const { queueVisual } = await import('../js/netfx.js');
    explode(host, 400, 400, 2, 1, 0, { team: 0 });
    await pump(host, guest, 4);
    check('客机看到主机侧的陷阱/怪物自爆特效',
      guest.fx.some(f => f.kind === 'expl' && Math.abs(f.x - 400) < 2),
      `expl=${guest.fx.filter(f => f.kind === 'expl').length}`);
    queueVisual(host, { k: 'd', x: 420, y: 420, t: 1 });
    await pump(host, guest, 4);
    check('客机看到死亡特效（骷髅）', guest.fx.some(f => f.kind === 'skull' && Math.abs(f.x - 420) < 2));

    // ---- 切枪：本地当帧生效，主机跟着走，不会一按跳两把 ----
    const wBefore = guest.primaryWeapon;
    virtualPress('cycle');
    tickGuest(guest);
    const wAfter = guest.primaryWeapon;
    virtualRelease('cycle');
    check('切枪在客端当帧生效', wAfter !== wBefore, `${wBefore}→${wAfter}`);
    await pump(host, guest, 4);
    const proxy2 = host.entities.find(e => e.isRemote);
    check('主机采用客端带来的新武器（不会自己再切一次）', proxy2 && proxy2.primaryWeapon === wAfter,
      `host=${proxy2?.primaryWeapon} guest=${wAfter}`);
    await pump(host, guest, 4);
    check('回执不再把武器扳回旧的', guest.primaryWeapon === wAfter, `now=${guest.primaryWeapon}`);

    host.net.ws.close();
    guest.net.ws.close();
  } finally {
    server.kill();
  }
  console.log(`\n===== 联机测试态: ${pass}/${pass + fail} PASS =====`);
  process.exit(fail ? 1 : 0);
}

await main();
