// 联机回归：客端"看不到自己的武器和弹道"（时钟域 bug）、自己弹体的回执确认、延迟测量。
// 背景：主机页面通常先开，主机时钟比客端本地 tick 大几百。客端判武器冷却时如果拿
// 本地 tick 去减主机写的冷却时间戳，得到的是个大负数 → 永远判"还在冷却" → 本地一颗都
// 扔不出去；而主机的出生事件回来时又被"自己的事件直接跳过"吞掉 → 客端彻底看不到弹道。
import { spawn } from 'node:child_process';
import { readFileSync } from 'node:fs';
import { join } from 'node:path';

const PORT = Number(process.env.PORT || 8643);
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
const { initMultiplayer, updateMultiplayer } = await import('../js/modes.js');
const { initNet, applyNetHostInputs, pumpNetClient, pumpNetHost, applyClientPrediction, hostClock, parseLag, netHudText, netHudLevel } = await import('../js/net.js');
const { setVirtualDirection, virtualPress, virtualRelease, endTick } = await import('../js/input.js');

const values = JSON.parse(readFileSync('./data/values.json', 'utf8'));
const objects = JSON.parse(readFileSync('./data/objects.json', 'utf8'));
const walls = JSON.parse(readFileSync('./data/walls.json', 'utf8'));

let pass = 0, fail = 0;
function check(name, ok, detail = '') {
  if (ok) { pass++; console.log('PASS  ' + name + (detail ? '  · ' + detail : '')); }
  else { fail++; console.log('FAIL  ' + name + (detail ? '  · ' + detail : '')); }
}

function makeState(mapName, { role, name, room, lag = '' }) {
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
  state.localTicks = 0;   // 客端自己的 tick 计数（和 main.js 的 ticks 一个意思）
  globalThis.location.search = `?net=${role}&room=${room}&map=${mapName}&mode=${map.mode}&bots=1&name=${name}&ws=${encodeURIComponent(WS)}${lag ? `&lag=${lag}` : ''}`;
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
  state.localTicks++;
  state.clock = state.localTicks;   // main.js 每帧开头就是这么写的；快照会把它覆盖成主机时钟
  pumpNetClient(state, state.localTicks);
  applyClientPrediction(state, state.localTicks);
  endTick();
}

async function pump(host, guest, ticks) {
  for (let i = 0; i < ticks; i++) { tickGuest(guest); tickHost(host); await sleep(12); }
}

// 边推进边盯一个数字（弹体飞得快，等结束再看就全炸没了）。
async function pumpWatch(host, guest, ticks, watch) {
  let best = 0;
  for (let i = 0; i < ticks; i++) {
    tickGuest(guest); tickHost(host); await sleep(12);
    best = Math.max(best, watch(guest));
  }
  return best;
}

async function waitFor(fn, timeoutMs = 8000) {
  const deadline = Date.now() + timeoutMs;
  while (Date.now() < deadline) { if (fn()) return true; await sleep(20); }
  return false;
}

async function main() {
  // ---- 纯函数：人为延迟参数解析 ----
  check('parseLag 认区间写法', JSON.stringify(parseLag('60-100')) === '{"min":60,"max":100}');
  check('parseLag 认单值写法', JSON.stringify(parseLag('80')) === '{"min":80,"max":80}');
  check('parseLag 认反过来的区间', JSON.stringify(parseLag('100-60')) === '{"min":60,"max":100}');
  check('parseLag 拒绝乱写', parseLag('abc') === null && parseLag('') === null);

  const server = spawn(NODE, [join(process.cwd(), 'server.mjs'), '--port', String(PORT), '--host', '127.0.0.1'],
    { cwd: process.cwd(), stdio: 'ignore', windowsHide: true });
  let host, guest;
  try {
    for (let i = 0; i < 100; i++) {
      try { if ((await fetch(`http://127.0.0.1:${PORT}/healthz`)).ok) break; } catch {}
      await sleep(100);
    }

    host = makeState('dm_crossroad', { role: 'host', name: 'Host', room: 'THROW1' });
    await waitFor(() => host.net?.connected === true, 5000);
    // 关键：主机先跑 400 tick（≈16 秒），模拟"主机页面先开、客端后进"。
    for (let i = 0; i < 400; i++) tickHost(host);

    guest = makeState('dm_crossroad', { role: 'join', name: 'Guest', room: 'THROW1' });
    const joined = await waitFor(() => guest.net?.localSlot > 0 && host.net?.peers?.size === 1);
    check('双方进入同一房间', joined, `slot=${guest.net?.localSlot}`);
    setVirtualDirection('right');
    await pump(host, guest, 25);

    check('客端记下了主机时钟的偏移量', Math.abs(guest.net.clockOffset - (host.clock - guest.localTicks)) < 60,
      `offset=${guest.net.clockOffset} hostClock=${host.clock} local=${guest.localTicks}`);
    check('hostClock 把本地 tick 换算到主机时钟',
      Math.abs(hostClock(guest, guest.localTicks) - host.clock) < 60,
      `hostClock=${hostClock(guest, guest.localTicks)} host=${host.clock}`);

    // ---- 回归：主机时钟领先几百 tick 时，客端按下开火仍然本地立刻出弹体 ----
    guest.primaryWeapon = 3;
    guest.player.primaryWeapon = 3;
    const proxy = host.entities.find(e => e.isRemote);
    if (proxy) { proxy.primaryWeapon = 3; proxy.curWeapon = 3; }
    const before = guest.projs.length;
    virtualPress('fire');
    tickGuest(guest);
    const predicted = guest.projs.filter(p => p.predicted);
    check('主机时钟领先时客端仍能本地出弹体', guest.projs.length > before && predicted.length > 0,
      `projs ${before}→${guest.projs.length} predicted=${predicted.length} cd=${guest.cd[3]}`);
    virtualRelease('fire');

    // ---- 主机的出生事件回来：只当确认，不重复造 ----
    const mine = predicted[0];
    // 本地预测的弹体带 ownerId；照主机事件补造的那颗带 owner。两种都算"我自己的弹道"。
    const ownCount = g => g.projs.filter(p => p.ownerId === g.player.id || p.owner === g.player).length;
    const maxOwn = await pumpWatch(host, guest, 10, ownCount);
    check('自己的弹体拿到主机回执（nid）', Boolean(mine && mine.nid != null), `nid=${mine?.nid}`);
    check('回执不会让客端多出一颗', maxOwn === 1, `同时最多 ${maxOwn} 颗自己的弹体`);

    // ---- 本地那一下被冷却挡住、主机却扔了：照主机事件补一颗 ----
    await pump(host, guest, 40);   // 等冷却过去
    guest.primaryWeapon = 3;
    guest.player.primaryWeapon = 3;
    if (proxy) { proxy.primaryWeapon = 3; proxy.curWeapon = 3; }
    const before2 = guest.projs.length;
    guest.cd[3] = hostClock(guest, guest.localTicks);   // 人为把本地冷却堵死
    virtualPress('fire');
    tickGuest(guest);                                  // 本地：冷却中 → 扔不出去
    const localBlocked = guest.projs.length === before2;
    const logTail = guest.net.throwLog?.[guest.net.throwLog.length - 1];
    virtualRelease('fire');
    const maxOwn2 = await pumpWatch(host, guest, 10, ownCount);
    check('本地被冷却挡住时确实没出弹体', localBlocked && logTail && logTail.ok === false,
      `ok=${logTail?.ok}`);
    check('主机事件回来后客端补出了自己的弹道', maxOwn2 >= 1, `同时最多 ${maxOwn2} 颗`);

    // ---- 延迟测量：客端量主机、主机量每个客端 ----
    const gotRtt = await waitFor(() => guest.net.rtt != null && [...host.net.peers.values()].every(p => p.rtt != null), 6000);
    check('客端量到了和主机的往返延迟', gotRtt && guest.net.rtt > 0, `rtt=${guest.net.rtt?.toFixed(1)}ms`);
    const peer = [...host.net.peers.values()][0];
    check('主机量到了客端的往返延迟', peer && peer.rtt > 0, `rtt=${peer?.rtt?.toFixed(1)}ms`);
    check('界面文字里有延迟', netHudText(guest).includes('延迟'), `text="${netHudText(guest)}"`);
    check('界面文字里有对方名字（主机侧）', netHudText(host).includes('Guest'), `text="${netHudText(host)}"`);
    check('延迟分级：低延迟不加警告色', netHudLevel(guest) === '' || netHudLevel(guest) === 'warn');
    guest.net.rtt = 400;
    check('延迟分级：400ms 标红', netHudLevel(guest) === 'bad');
    guest.net.rtt = 200;
    check('延迟分级：200ms 标黄', netHudLevel(guest) === 'warn');

    host.net.ws.close();
    guest.net.ws.close();

    // ---- 人为延迟（?lag=60-100）：收发双向都加，且严格保序 ----
    const host2 = makeState('dm_crossroad', { role: 'host', name: 'Host2', room: 'THROW2', lag: '60-100' });
    await waitFor(() => host2.net?.connected === true, 5000);
    const guest2 = makeState('dm_crossroad', { role: 'join', name: 'Guest2', room: 'THROW2', lag: '60-100' });
    const joined2 = await waitFor(() => guest2.net?.localSlot > 0 && host2.net?.peers?.size === 1);
    check('模拟延迟下双方仍能进同一房间', joined2, `slot=${guest2.net?.localSlot}`);
    check('模拟延迟参数记进了状态', guest2.net.lag?.min === 60 && guest2.net.lag?.max === 100);
    let backwards = 0, lastClock = -1, lastCount = guest2.net.snapshotCount;
    for (let i = 0; i < 60; i++) {
      tickGuest(guest2); tickHost(host2); await sleep(12);
      // 只在"刚收到新快照"时取样：这时 state.clock 才是主机时钟（每帧开头会被本地 tick 覆盖）。
      if (guest2.net.snapshotCount === lastCount) continue;
      lastCount = guest2.net.snapshotCount;
      const seen = guest2.clock;   // 保序的话只会往前走
      if (seen < lastClock) backwards++;
      lastClock = Math.max(lastClock, seen);
    }
    const gotRtt2 = await waitFor(() => guest2.net.rtt != null, 6000);
    check('模拟延迟下快照照常到达', guest2.net.snapshotCount > 5, `snaps=${guest2.net.snapshotCount}`);
    check('模拟延迟下消息没有乱序（主机时钟不回退）', backwards === 0, `回退 ${backwards} 次`);
    check('量到的延迟落在两段 60~100ms 的量级', gotRtt2 && guest2.net.rtt >= 100 && guest2.net.rtt <= 320,
      `rtt=${guest2.net.rtt?.toFixed(0)}ms`);
    host2.net.ws.close();
    guest2.net.ws.close();
  } finally {
    server.kill();
  }
  console.log(`\n===== 联机投掷/延迟: ${pass}/${pass + fail} PASS =====`);
  process.exit(fail ? 1 : 0);
}

await main();
