import { readFileSync } from 'node:fs';
globalThis.location = { search: '' };
globalThis.Image = class { set src(_) {} };
globalThis.addEventListener = () => {};

const { Entity } = await import('./js/entity.js');
const { PROTOCOL, hostSnapshot, applySnapshot, applyClientPrediction } = await import('./js/net.js');
const { queueVisual } = await import('./js/netfx.js');
const { explode } = await import('./js/explosion.js');
const values = JSON.parse(readFileSync('./data/values.json', 'utf8'));
let pass = 0, fail = 0;

function check(name, condition, detail = '') {
  if (condition) { pass++; console.log('  PASS  ' + name); }
  else { fail++; console.log('  FAIL  ' + name + ' ' + detail); }
}

function openWorld() {
  return {
    w: 20, h: 20, mode: 'CTF',
    cells: Array.from({ length: 20 }, () => Array.from({ length: 20 }, () => ({ aq: null, da: [-1, -1, -1], db: [-1, -1, -1] }))),
    trails: Array.from({ length: 20 }, () => Array(20).fill(0)),
    occ: new Int16Array(400), entityById: null,
    groundObjs: [], brs: [], weaponSpawns: [], aqs: [], spawners: [], triggers: [], flagBases: [],
    playerSpawns: [{ x: 2, y: 2, team: 0 }, { x: 17, y: 17, team: 1 }],
    playerSpawn: { x: 2, y: 2 }, pxW: 600, pxH: 600,
  };
}

const hostWorld = openWorld();
const remote = new Entity(hostWorld, 0, 1, 17, 17, { clock: 10 });
remote.id = 1002;
remote.isRemote = true;
remote.isAI = false;
remote.ammoCache = new Int32Array(14);
remote.ammoCache[0] = 98;
remote.cdCache = new Float64Array(14).fill(-1e9);
remote.cdCache[0] = 10;
remote.primaryWeapon = 0;
remote.secondaryWeapon = 2;
remote.curWeapon = 0;
const weapon = values.weapons[0];
const projectile = {
  id: 0, w: weapon, owner: remote, fx: 5100, fy: 5100, dir: 3, vx: 150, vy: 0, vz: 10,
  q: 20, fuse: 75, e: 20, frame: 1, dead: false, path: null,
  get px() { return this.fx / 10; },
  get py() { return this.fy / 10; },
};
const host = {
  world: hostWorld, clock: 10, entities: [remote], projs: [projectile], traps: [], fx: [], craters: [], dots: [],
  values, teamScores: [1, 0], net: { snapshotSeq: 0, role: 'host' },
  round: { targetScore: 3, timeLimitTicks: 7500, remainingTicks: 7000, phase: 'playing', winner: null, restartNonce: 0 },
  ctfFlags: [{ team: 1, x: 17, y: 17, baseX: 17, baseY: 17, carrier: remote, atBase: false, droppedAt: null, pickupReadyAt: 0, returnAt: null }],
};

const snapshot = hostSnapshot(host);
check('快照带协议版本与序号', snapshot.protocol === PROTOCOL && snapshot.snapshotSeq === 1);
check('快照包含回合与旗帜状态', snapshot.round.remainingTicks === 7000 && snapshot.flags[0].carrierId === 1002);
check('弹体改发一次出生事件，不再逐帧带坐标',
  snapshot.projs === undefined && snapshot.evts?.length === 1
  && snapshot.evts[0].k === 'p' && snapshot.evts[0].wid === 0 && snapshot.evts[0].x === 5100);
const snapshot2 = hostSnapshot(host);
check('没变化的地图物件表不再重发', snapshot2.objects === undefined && snapshot2.evts === undefined);

const clientWorld = openWorld();
const client = {
  world: clientWorld, clock: 0, entities: [], projs: [], traps: [], fx: [], craters: [], dots: [],
  values, ammo: new Int32Array(14), cd: new Float64Array(14).fill(-1e9),
  teamScores: [0, 0], round: null, ctfFlags: [], win: false, lose: false,
  net: { localSlot: 1002, snapshotCount: 0, error: '' },
};
applySnapshot(client, snapshot);
const local = client.entities.find(e => e.id === 1002);
check('客端创建本地玩家实体', !!local && local === client.player && local.isPlayer);
check('客端同步弹药与冷却', client.ammo[0] === 98 && client.cd[0] === 10);
check('客端同步主副武器', client.primaryWeapon === 0 && client.secondaryWeapon === 2);
check('客端旗帜恢复 carrier 引用', client.ctfFlags[0].carrier === local);
check('自己扔的弹体不会因为主机回执再生成一颗', client.projs.length === 0);
check('客端同步回合状态', client.round.remainingTicks === 7000 && client.round.phase === 'playing');

// 换个席位（不是这颗弹体的主人）再吃一次同样的快照：应该本地造出幽灵弹体。
const otherWorld = openWorld();
const other = {
  world: otherWorld, clock: 0, entities: [], projs: [], traps: [], fx: [], craters: [], dots: [],
  values, ammo: new Int32Array(14), cd: new Float64Array(14).fill(-1e9),
  teamScores: [0, 0], round: null, ctfFlags: [], win: false, lose: false,
  net: { localSlot: 2000, snapshotCount: 0, error: '' },
};
applySnapshot(other, snapshot);
check('别人扔的弹体由客端本地生成',
  other.projs.length === 1 && other.projs[0].ghost === true && other.projs[0].px === 510 && other.projs[0].py === 510);
check('客端弹体还原武器与初速',
  other.projs[0].w === weapon && other.projs[0].vx === 150 && other.projs[0].q === 20);

const bad = { ...snapshot, protocol: 999 };
applySnapshot(client, bad);
check('协议不匹配时拒绝快照', client.net.error.includes('协议版本不匹配'));

// ===== 主机侧特效广播 =====
queueVisual(host, { k: 'd', x: 300, y: 300, t: 1 });
queueVisual(host, { k: 'o', x: 60, y: 60, ot: 3 });
const snapshotFx = hostSnapshot(host);
const fxEvts = (snapshotFx.evts || []).filter(ev => ev.k !== 'p');
check('死亡/物件碎进同一批事件且队列被清空',
  fxEvts.length === 2 && fxEvts[0].k === 'd' && fxEvts[0].t === 1 && fxEvts[1].k === 'o'
  && (host.net.fxq || []).length === 0);
check('普通弹体爆炸不再重复广播（客端会自己炸）',
  (snapshotFx.evts || []).filter(ev => ev.k === 'x').length === 0);

// 陷阱炸开走的是「主机独有」路径，必须广播。
explode(host, 400, 400, 2, 1, 0, { team: 0 });
const snapshotTrap = hostSnapshot(host);
check('陷阱爆炸广播给客端', (snapshotTrap.evts || []).some(ev => ev.k === 'x' && ev.x === 400 && ev.t === 2));

const replay = {
  world: openWorld(), clock: 0, entities: [], projs: [], traps: [], fx: [], craters: [], dots: [],
  values, ammo: new Int32Array(14), cd: new Float64Array(14).fill(-1e9),
  teamScores: [0, 0], round: null, ctfFlags: [], win: false, lose: false,
  net: { localSlot: 3000, snapshotCount: 0, error: '', role: 'join' },
};
const sfxLog = [];
replay.sfx = name => sfxLog.push(name);
applySnapshot(replay, snapshotTrap);
applySnapshot(replay, snapshotFx);
check('客机重放爆炸特效（陷阱/怪物自爆）', replay.fx.some(f => f.kind === 'expl' && Math.abs(f.x - 400) < 2));
check('客机重放死亡特效（骷髅）', replay.fx.some(f => f.kind === 'skull' && Math.abs(f.x - 300) < 2));
check('客机听到物件被打碎的声音', sfxLog.includes('open'));

// ===== 远端角色：匀速插值，不再"末段减速 + 一跳一跳" =====
other.net.role = 'join';
other.net.ticksSinceSnap = 0;
const re = other.entities.find(e => e.id === 1002);
applyClientPrediction(other, 1);
applyClientPrediction(other, 2);           // 模拟两次快照之间走了 2 tick
remote.fx = 5140;   // 1 cell = 300 定点单位，半格内的位移视为正常移动
const snapMove = hostSnapshot(host);
const beforeApply = re.fx;
// console.log('DBG before', beforeApply, 'j', re.j, 'k', re.k);
applySnapshot(other, snapMove);
// console.log('DBG after', re.fx, JSON.stringify(re.netFrom), JSON.stringify(re.netTarget), re.netDur);
check('快照到达的瞬间不瞬移（从当前画面位置出发）',
  Math.abs(re.fx - beforeApply) < 1e-6 && re.netTarget?.fx === 5140,
  `fx=${re.fx} target=${re.netTarget?.fx} dur=${re.netDur}`);
const track = [];
for (let i = 0; i < 3; i++) { applyClientPrediction(other, 10 + i); track.push(re.fx); }
const steps = [track[0] - beforeApply, track[1] - track[0], track[2] - track[1]];
check('远端角色匀速插值，且不会滑过头',
  Math.abs(steps[0] - (-55)) < 0.5 && Math.abs(steps[1] - (-55)) < 0.5 && Math.abs(steps[2]) < 0.5,
  `steps=${steps.map(v => v.toFixed(0)).join(',')} dur=${re.netDur}`);

// ===== 切枪：本地先切，主机回执追上来之前不被扳回去 =====
client.primaryWeapon = 3;
client.curWeapon = 3;
client.net.weaponLock = 2;
applySnapshot(client, { ...snapMove, entities: [{ id: 1002, primaryWeapon: 0, curWeapon: 0 }] });
check('切枪后不被在途的旧快照扳回', client.primaryWeapon === 3, `now=${client.primaryWeapon}`);
client.net.weaponLock = 0;
applySnapshot(client, { ...snapMove, entities: [{ id: 1002, primaryWeapon: 0, curWeapon: 0 }] });
check('回执追上后以主机为准', client.primaryWeapon === 0, `now=${client.primaryWeapon}`);
client.primaryWeapon = 5;
applySnapshot(client, { ...snapMove, entities: [{ id: 1002 }] });
check('增量快照缺武器字段时不把武器重置成 0', client.primaryWeapon === 5, `now=${client.primaryWeapon}`);

// ===== 客机自己走路：不被"一个往返之前的我"往回拽 =====
const selfSt = {
  world: openWorld(), clock: 0, entities: [], projs: [], traps: [], fx: [], craters: [], dots: [],
  values, ammo: new Int32Array(14), cd: new Float64Array(14).fill(-1e9),
  teamScores: [0, 0], round: null, ctfFlags: [], win: false, lose: false,
  primaryWeapon: 0, secondaryWeapon: 2, curWeapon: 0,
  net: { localSlot: 9001, snapshotCount: 0, error: '', role: 'join', ticksSinceSnap: 0, snapSpan: 2 },
};
applySnapshot(selfSt, { protocol: PROTOCOL, clock: 0, scores: [0, 0], round: null, entities: [
  { id: 9001, type: 0, team: 0, hp: 90, maxHp: 90, j: 5, k: 10, s: 5, t: 10,
    fx: 1650, fy: 3150, dir: 3, action: 0, animFrame: 9 }] });
const selfEnt = selfSt.player;
check('客机建出本地玩家', !!selfEnt && selfEnt.isPlayer);
const hist = [];
let pulledBack = 0, maxBackToBack = 0, prevFx = selfEnt.fx;
for (let t = 1; t <= 48; t++) {
  selfEnt.playerInput(3, false, t);          // 一直按右
  selfEnt.tick(t);
  hist[t] = selfEnt.fx;
  if (t > 1) maxBackToBack = Math.max(maxBackToBack, prevFx - selfEnt.fx);
  prevFx = selfEnt.fx;
  if (t % 2 === 0 && t > 4) {
    const snapFx = hist[t - 4];              // 主机手里那份我，落后 4 个 tick（≈一个单程）
    const pre = selfEnt.fx;
    applySnapshot(selfSt, { protocol: PROTOCOL, clock: t, scores: [0, 0], round: null, entities: [
      { id: 9001, fx: snapFx, j: Math.floor(snapFx / 300), k: 10, dir: 3, action: 2, lastSeq: t }] });
    pulledBack = Math.min(pulledBack, selfEnt.fx - pre);
    hist[t] = selfEnt.fx;
  }
}
check('走路时不会被滞后一个往返的主机坐标往回拽',
  pulledBack === 0, `往回拽了 ${(-pulledBack).toFixed(0)} 定点单位`);
check('客机自己走路逐 tick 单调向前（没有来回抖）',
  maxBackToBack <= 0, `最大回退 ${maxBackToBack.toFixed(0)} 定点单位`);

// 站定：松手后 hardStop 吸附到格心，主机追上来也会停在同一格心；这时不能被拽来拽去
selfEnt.playerInput(-1, false, 53);
selfEnt.tick(53);
const stopHostFx = selfEnt.fx;               // 主机的我追到终点后就停在这里
let settleBack = 0;
for (let t = 54; t <= 68; t++) {
  selfEnt.playerInput(-1, false, t);
  selfEnt.tick(t);
  const pre = selfEnt.fx;
  applySnapshot(selfSt, { protocol: PROTOCOL, clock: t, scores: [0, 0], round: null, entities: [
    { id: 9001, fx: stopHostFx, j: Math.floor(stopHostFx / 300), k: 10, dir: 3, action: 0, lastSeq: t }] });
  settleBack = Math.min(settleBack, selfEnt.fx - pre);
}
check('站定后不抖：两边都停在格心，对账不该动我',
  Math.abs(selfEnt.fx - stopHostFx) <= 30 && settleBack === 0,
  `end=${selfEnt.fx} host=${stopHostFx} back=${(-settleBack).toFixed(0)}`);

// 真失步（差 3 格以上）必须硬拉回来，不然卡墙/被推会永久错位
applySnapshot(selfSt, { protocol: PROTOCOL, clock: 70, scores: [0, 0], round: null, entities: [
  { id: 9001, fx: stopHostFx + 1200, j: Math.floor((stopHostFx + 1200) / 300), k: 10, dir: 3, action: 0, lastSeq: 70 }] });
check('偏差超过 3 格就硬对齐', Math.abs(selfEnt.fx - (stopHostFx + 1200)) < 1,
  `fx=${selfEnt.fx} host=${stopHostFx + 1200}`);

console.log(`\n===== NET: ${pass} PASS / ${fail} FAIL =====`);
if (fail) process.exitCode = 1;
