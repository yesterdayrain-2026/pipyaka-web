// 纯 Node 联机集成测试：不开浏览器，直接跑真实的 net.js + modes.js，
// 通过真实 WebSocket 中继把「主机」和「客端」两个游戏状态接起来。
//
//   node tools/mp-sim-test.mjs
//
// 覆盖：连接/席位、客端移动预测与主机同步、客端开火弹道、夺旗、回合结算/重开。
import { spawn } from 'node:child_process';
import { readFileSync } from 'node:fs';
import { join } from 'node:path';

const NODE = process.execPath;
const PORT = 8600 + Math.floor(Math.random() * 200);
const WS = `ws://127.0.0.1:${PORT}/ws`;
const sleep = ms => new Promise(r => setTimeout(r, ms));

// const.js 在导入时就会读 location，所以先放好浏览器环境的最小替身。
globalThis.location = {
  search: '', host: `127.0.0.1:${PORT}`, hostname: '127.0.0.1', protocol: 'http:', origin: `http://127.0.0.1:${PORT}`,
};
globalThis.addEventListener = () => {};

const { buildWorld } = await import('../js/world.js');
const { Entity } = await import('../js/entity.js');
const { createLoadout } = await import('../js/weapons.js');
const { updateProjectiles } = await import('../js/projectile.js');
const { updateFx } = await import('../js/fx.js');
const { initMultiplayer, updateMultiplayer, restartMultiplayerRound, reconcileBots } = await import('../js/modes.js');
const {
  initNet, applyNetHostInputs, pumpNetClient, applyClientPrediction, pumpNetHost,
} = await import('../js/net.js');
const { setVirtualDirection, virtualPress, virtualRelease, endTick } = await import('../js/input.js');

const values = JSON.parse(readFileSync('./data/values.json', 'utf8'));
const objects = JSON.parse(readFileSync('./data/objects.json', 'utf8'));
const walls = JSON.parse(readFileSync('./data/walls.json', 'utf8'));

const results = [];
function check(name, pass, detail = '') {
  results.push({ name, pass: !!pass, detail });
  console.log(`${pass ? 'PASS' : 'FAIL'}  ${name}${detail ? '  · ' + detail : ''}`);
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
  for (let i = 0; i < ticks; i++) {
    tickGuest(guest);
    tickHost(host);
    await sleep(12);
  }
}

async function waitFor(fn, timeoutMs = 5000) {
  const deadline = Date.now() + timeoutMs;
  while (Date.now() < deadline) {
    if (fn()) return true;
    await sleep(20);
  }
  return false;
}

async function connect(host, guest) {
  // 注意：主机只有 tick 时才发快照，所以这里只等席位/房间建立，不等快照。
  return waitFor(() => guest.net?.localSlot > 0 && host.net?.peers?.size === 1, 8000);
}

function startServer() {
  return spawn(NODE, [join(process.cwd(), 'server.mjs'), '--port', String(PORT), '--host', '127.0.0.1'], {
    cwd: process.cwd(), stdio: 'ignore', windowsHide: true,
  });
}

async function main() {
  const server = startServer();
  let host, guest;
  try {
    for (let i = 0; i < 100; i++) {
      try { if ((await fetch(`http://127.0.0.1:${PORT}/healthz`)).ok) break; } catch {}
      await sleep(100);
    }

    // ---------------- DM：连接 + 移动 + 开火 + 回合 ----------------
    host = makeState('dm_crossroad', { role: 'host', name: 'Host', room: 'SIMDM' });
    await waitFor(() => host.net?.connected === true, 5000);
    guest = makeState('dm_crossroad', { role: 'join', name: 'Guest', room: 'SIMDM' });
    check('DM 双方连上房间并分配席位', await connect(host, guest),
      `hostPeers=${host.net?.peers?.size} slot=${guest.net?.localSlot}`);

    for (let i = 0; i < 40; i++) { tickHost(host); tickGuest(guest); await sleep(15); }
    const guestEnt = host.entities.find(e => e.isRemote);
    check('主机生成客端角色', !!guestEnt, `remote=${!!guestEnt}`);
    check('客端分到红队', guest.player.team === 1, `team=${guest.player.team}`);
    check('客端收到快照', guest.net.snapshotCount > 5, `snapshots=${guest.net.snapshotCount}`);
    check('客端看到主机/Bot', guest.entities.length >= 3, `entities=${guest.entities.length}`);

    // qoder 线的 Bot 会在出生点附近开火；先让双方满血，避免“角色已死所以不动”被误判成移动失败。
    for (const e of [guestEnt, guest.player]) {
      if (!e) continue;
      e.dead = false; e.deathAt = 0; e.respawnAt = 0; e.hp = e.maxHp;
      e.stunTicks = 0; e.inputLock = 0; e.action = 0; e.vz = 0; e.air = 0;
    }
    // 移动测试不需要 Bot 干扰；保留 Bot 只为上面的“看得到主机/Bot”断言。
    host.settings.bots = 0; guest.settings.bots = 0; reconcileBots(host);
    tickHost(host); tickGuest(guest);
    await sleep(30);

    // 选一个能走的方向（避免正对墙）
    const directions = [
      { dir: 3, action: 'right', name: '右' }, { dir: 0, action: 'down', name: '下' },
      { dir: 1, action: 'left', name: '左' }, { dir: 2, action: 'up', name: '上' },
    ];
    let chosen = null;
    const startGuest = { x: guest.player.fx, y: guest.player.fy };
    for (const cand of directions) {
      setVirtualDirection(cand.action);
      const before = { x: guest.player.fx, y: guest.player.fy };
      await pump(host, guest, 16);
      if (Math.hypot(guest.player.fx - before.x, guest.player.fy - before.y) > 30) { chosen = cand; break; }
    }
    check('客端角色能移动', !!chosen, chosen ? `方向=${chosen.name}` : '四面都被挡');
    await pump(host, guest, 12);
    const hostRemote = host.entities.find(e => e.isRemote);
    const guestPos = { x: guest.player.fx, y: guest.player.fy };
    const remotePos = hostRemote ? { x: hostRemote.fx, y: hostRemote.fy } : { x: 0, y: 0 };
    check('客端预测位置与主机一致', Math.hypot(remotePos.x - guestPos.x, remotePos.y - guestPos.y) < 120,
      `客端(${guestPos.x},${guestPos.y}) 主机(${remotePos.x},${remotePos.y})`);
    check('主机看到客端位移', hostRemote && Math.hypot(hostRemote.fx - startGuest.x, hostRemote.fy - startGuest.y) > 30,
      `start=(${startGuest.x},${startGuest.y}) now=(${hostRemote?.fx},${hostRemote?.fy})`);

    setVirtualDirection(null);
    await pump(host, guest, 4);
    const projsBefore = host.projs.length;
    virtualPress('fire');
    await pump(host, guest, 6);
    virtualRelease('fire');
    const remoteProjs = host.projs.filter(p => p.owner && p.owner.isRemote).length;
    check('客端开火 → 主机弹道', host.projs.length > projsBefore && remoteProjs > 0,
      `projs=${host.projs.length} remoteOwned=${remoteProjs}`);

    // DM 回合：qoder 线按队伍比分结算，不是单角色 kills。
    host.teamScores[1] = host.round.targetScore;
    tickHost(host);
    check('DM 达到击杀目标后回合结束', host.round.phase === 'finished', `phase=${host.round.phase} winner=${host.round.winner}`);
    for (let i = 0; i < 8; i++) { tickHost(host); tickGuest(guest); await sleep(15); }
    check('客端收到回合结束', guest.round.phase === 'finished', `phase=${guest.round.phase}`);
    restartMultiplayerRound(host);
    tickHost(host);
    check('主机按 Enter 重开一局', host.round.phase === 'playing' && host.teamScores[0] === 0,
      `phase=${host.round.phase} score=${host.teamScores}`);
    host.net.ws.close();
    guest.net.ws.close();

    // ---------------- CTF：夺旗 + 交旗 ----------------
    await sleep(200);
    host = makeState('ctf_headphones', { role: 'host', name: 'Host', room: 'SIMCTF' });
    await waitFor(() => host.net?.connected === true, 5000);
    guest = makeState('ctf_headphones', { role: 'join', name: 'Guest', room: 'SIMCTF' });
    check('CTF 双方连上房间', await connect(host, guest), `slot=${guest.net?.localSlot}`);
    for (let i = 0; i < 10; i++) { tickHost(host); tickGuest(guest); await sleep(15); }
    check('CTF 初始化两面旗', host.ctfFlags.length === 2 && guest.ctfFlags.length === 2,
      `host=${host.ctfFlags.length} guest=${guest.ctfFlags.length}`);

    const carrier = host.entities.find(e => e.isRemote);
    const enemyFlag = host.ctfFlags.find(f => f.team !== carrier.team);
    const ownFlag = host.ctfFlags.find(f => f.team === carrier.team);
    carrier.teleport(enemyFlag.x, enemyFlag.y);
    for (let i = 0; i < 4; i++) tickHost(host);
    check('客端踩到敌旗 → 扛旗', enemyFlag.carrier === carrier && !enemyFlag.atBase,
      `carrier=${enemyFlag.carrier?.name} atBase=${enemyFlag.atBase}`);

    carrier.teleport(ownFlag.baseX, ownFlag.baseY);
    for (let i = 0; i < 4; i++) tickHost(host);
    check('扛旗回己方基地 → 得分', host.teamScores[carrier.team] === 1,
      `scores=${host.teamScores} flagAtBase=${enemyFlag.atBase}`);

    host.teamScores[carrier.team] = host.round.targetScore;
    tickHost(host);
    check('CTF 达到夺旗目标后回合结束', host.round.phase === 'finished' && host.round.winner === carrier.team,
      `phase=${host.round.phase} winner=${host.round.winner}`);
    host.net.ws.close();
    guest.net.ws.close();
  } catch (error) {
    check('测试执行', false, error.stack || error.message);
  } finally {
    try { host?.net?.ws?.close(); } catch {}
    try { guest?.net?.ws?.close(); } catch {}
    try { server.kill(); } catch {}
  }

  const passed = results.filter(r => r.pass).length;
  console.log(`\n===== 联机模拟集成: ${passed}/${results.length} PASS =====`);
  process.exit(passed === results.length ? 0 : 1);
}

main();
