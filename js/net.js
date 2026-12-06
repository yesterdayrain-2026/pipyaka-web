import { Entity } from './entity.js';
import { tryFire, cycleWeapon } from './weapons.js';
import { Proj, SpecialProj, tickDotVisuals } from './projectile.js';
import { updateFx, addExplosionFx, addDeathFx, addSpark } from './fx.js';
import { moveDir, consumeDirRelease, wasPressed } from './input.js';
import { interactAhead, movementBlocked } from './world.js';
import { useItem } from './items.js';
import { reconcileBots } from './modes.js';
import { tickHpPods } from './hpbar.js';

const PROTOCOL = 1;
export { PROTOCOL, hostSnapshot, applySnapshot };
// 本地玩家"身体"这套字段由客户端预测自己管：主机的值落后一个往返，
// 直接抄过来就是把玩家往回拽（观感=发飘、每帧一顿）。走位改由 reconcileSelf 重放对账。
const MOVEMENT_FIELDS = new Set([
  'j', 'k', 's', 't', 'fx', 'fy', 'dir', 'action', 'animFrame',
]);
const ENTITY_FIELDS = [
  'id', 'type', 'team', 'j', 'k', 's', 't', 'fx', 'fy', 'dir', 'action', 'animFrame',
  'hp', 'maxHp', 'e', 'vz', 'air', 'invisTicks', 'berserkTicks', 'armorTicks',
  'stunTicks', 'dead', 'lean', 'hitShowTicks', 'damageRoll', 'hitShieldUntil',
  'isPlayer', 'isRemote', 'isAI', 'name', 'kills', 'deaths', 'respawnAt',
  'primaryWeapon', 'secondaryWeapon', 'curWeapon',
];

function send(ws, obj) {
  if (ws?.readyState !== WebSocket.OPEN) return;
  const text = JSON.stringify(obj);
  if (lagSim.max <= 0) { ws.send(text); return; }
  // 人为延迟：每条消息各自随机延迟，但**严格保持先后顺序**——WebSocket 本身有序，
  // 各自随机延迟会让后发的先到，客端就会看到"快照倒退"。
  // 队列按连接分开存：一条连接关了、换一条新的（重连），旧队列里的消息不能发到新连接上。
  let q = lagOut.get(ws);
  if (!q) { q = { queue: [], timer: 0 }; lagOut.set(ws, q); }
  const last = q.queue[q.queue.length - 1];
  q.queue.push({ at: Math.max(last ? last.at : 0, performance.now() + lagDelay()), text });
  pumpLagQueue(q, t => { if (ws.readyState === WebSocket.OPEN) ws.send(t); });
}

// ---------------------------------------------------------------------------
// 本地测试用的"人为延迟"：网址加 ?lag=60-100（毫秒，区间内随机波动）。
// 只加在**发出去的包**上：真实网络里一个包从 A 到 B 只被耽搁一次，
// 主机和客机各自延迟自己发出去的包，一来一回正好各一次 —— 不会重复计算。
// 本机直连测不出手感问题，加了这一段就能模拟跨省联机的延迟。
// ---------------------------------------------------------------------------
const lagSim = { min: 0, max: 0 };
const lagOut = new WeakMap();   // 连接 → 它自己的待发队列

export function parseLag(text) {
  if (!text) return null;
  const m = String(text).trim().match(/^(\d+)(?:\s*-\s*(\d+))?$/);
  if (!m) return null;
  const a = Number(m[1]);
  const b = m[2] === undefined ? a : Number(m[2]);
  return { min: Math.max(0, Math.min(a, b)), max: Math.max(a, b) };
}

function lagDelay() {
  return lagSim.min + Math.random() * (lagSim.max - lagSim.min);
}

// q = { queue: [{at, text}], timer }；到点按顺序放行，放完再看下一条。
function pumpLagQueue(q, deliver) {
  if (q.timer) return;
  const head = q.queue[0];
  if (!head) return;
  const wait = Math.max(0, head.at - performance.now());
  q.timer = setTimeout(() => {
    q.timer = 0;
    const now = performance.now();
    while (q.queue.length && q.queue[0].at <= now) deliver(q.queue.shift().text);
    pumpLagQueue(q, deliver);
  }, wait);
}

function ensureAmmo(e) {
  if (!e.ammoCache) e.ammoCache = new Int32Array(14);
  if (!e.cdCache) e.cdCache = new Float64Array(14).fill(-1e9);
  return e;
}

function addRemoteEntity(state, peerId, team) {
  const spawns = state.world.playerSpawns.filter(s => s.team === team);
  const list = spawns.length ? spawns : state.world.playerSpawns;
  const spawn = list[(peerId - 2) % list.length] || list[0];
  const ent = new Entity(state.world, 0, team, spawn.x, spawn.y, { clock: state.clock });
  ent.id = 1000 + peerId;
  ent.remoteId = peerId;
  ent.isPlayer = false;
  ent.isRemote = true;
  ent.isAI = false;
  ent.name = `玩家 ${peerId}`;
  ent.primaryWeapon = 0;
  ent.secondaryWeapon = 2;
  ent.curWeapon = 0;
  ensureAmmo(ent);
  ent.ammoCache.fill(9999);
  state.entities.push(ent);
  return ent;
}

function removeRemoteEntity(state, peerId) {
  const index = state.entities.findIndex(e => e.remoteId === peerId);
  if (index < 0) return;
  state.entities[index].clearOcc();
  state.entities.splice(index, 1);
}

// 角色快照只发「和上次比变了的字段」。原来每个角色每帧 350 字节，其中一半是
// 12 把武器的弹药/冷却数组——四平八稳地用不上，纯属白烧带宽。
function entitySnapshot(state, e) {
  const net = state.net;
  net.entSent = net.entSent || new Map();
  const full = { id: e.id };
  for (const key of ENTITY_FIELDS) full[key] = e[key];
  // 回执：这个角色的这一次位置，是主机收到第几条输入之后算出来的。
  // 客机靠它知道"从哪一 tick 开始要重放我自己没被确认的输入"。
  if (e.remoteId != null) {
    const peer = net.peers?.get?.(e.remoteId);
    if (peer) full.lastSeq = peer.lastSeq || 0;
  }
  full.ammo = e.ammoCache ? Array.from(e.ammoCache) : null;
  full.cd = e.cdCache ? Array.from(e.cdCache) : null;
  const prev = net.entSent.get(e.id);
  if (!prev) {
    net.entSent.set(e.id, full);
    return full;
  }
  const delta = { id: e.id };
  for (const key of Object.keys(full)) {
    if (key === 'id') continue;
    const now = full[key];
    const before = prev[key];
    const changed = Array.isArray(now)
      ? (!Array.isArray(before) || now.length !== before.length || now.some((v, i) => v !== before[i]))
      : now !== before;
    if (changed) { delta[key] = now; prev[key] = now; }
  }
  return delta;
}

function trapSnapshot(t) {
  return { x: t.x, y: t.y, frame: t.frame, weaponId: t.w?.id ?? t.id, armed: t.armed, dead: t.dead };
}

function hostSnapshot(state) {
  const net = state.net;
  net.projSeq = net.projSeq || 0;
  net.evts = net.evts || [];
  // 弹体不再每帧发坐标，只在出生时发一条「事件」：谁、什么武器、从哪、初速多少、走哪条路。
  // 之后每条端各自用同一套物理把轨迹跑完——轨迹是算出来的，不是网络对齐出来的。
  for (const p of state.projs) {
    if (p.nid != null) continue;
    p.nid = ++net.projSeq;
    net.evts.push({
      k: 'p', nid: p.nid, id: p.id, wid: p.w?.id ?? p.id,
      x: Math.round(p.fx), y: Math.round(p.fy), dir: p.dir,
      vx: p.vx, vy: p.vy, vz: p.vz, q: p.q, fz: p.fuse,
      oid: p.owner?.id ?? null, tid: p.owner?.team ?? 0,
      pt: p.path ? Array.from(p.path) : null,
    });
  }
  const snap = {
    type: 'snapshot',
    protocol: PROTOCOL,
    snapshotSeq: ++net.snapshotSeq,
    clock: state.clock,
    entities: state.entities.map(e => entitySnapshot(state, e)),
    traps: state.traps.map(trapSnapshot),
    craters: state.craters.map(c => ({ x: c.x, y: c.y, sheet: c.sheet, fw: c.fw, fh: c.fh, frame: c.frame, life: c.life })),
    dots: state.dots.map(d => ({
      x: d.x, y: d.y, ticks: d.ticks, dmg: d.dmg, team: d.team,
      ownerId: d.owner?.id ?? null, targetId: d.target?.id ?? null,
      radius: d.radius, sockShadow: d.sockShadow, puffTimer: d.puffTimer,
    })),
    scores: state.teamScores,
  };
  if (net.evts.length) { snap.evts = net.evts; net.evts = []; }
  // 客端自己复算不出来的特效（陷阱爆炸/死亡/物件碎/毒云）排在另一个小队列里，并进同一批事件。
  if (net.fxq?.length) { snap.evts = (snap.evts || []).concat(net.fxq); net.fxq.length = 0; }
  // 地图物件 62 个、2.7KB，占快照 64%，但几分钟才变一次。只在变化时发。
  const objSig = state.world.aqs.map(o => `${o.x}:${o.y}:${o.hp}:${o.p1}:${o.stage}`).join(',');
  if (objSig !== net.objSig) {
    net.objSig = objSig;
    snap.objects = state.world.aqs.map(o => ({ x: o.x, y: o.y, type: o.type, hp: o.hp, p1: o.p1, stage: o.stage }));
  }
  const roundSig = JSON.stringify(state.round || null);
  if (roundSig !== net.roundSig) { net.roundSig = roundSig; snap.round = state.round; }
  if (state.ctfFlags) {
    snap.flags = state.ctfFlags.map(f => ({
      team: f.team, x: f.x, y: f.y, baseX: f.baseX, baseY: f.baseY,
      carrierId: f.carrier?.id ?? null, atBase: f.atBase,
      droppedAt: f.droppedAt, renderX: f.renderX, renderY: f.renderY,
      height: f.height, swing: f.swing, thread: f.thread,
    }));
  }
  return snap;
}

// 客端收到「出生事件」后，用和主机一模一样的参数在本地造一颗弹体。
// 同一套物理、同一组参数 → 轨迹逐帧一致，所以永远不会漂移或闪现。
function applyNetEvent(state, ev) {
  // 主机发生的、客端复算不出来的特效：照原样在本地重放一遍（只有画面和声音，不含伤害）。
  if (ev.k === 'x') { addExplosionFx(state, ev.x, ev.y, ev.t, ev.w, ev.h || 0); return; }
  if (ev.k === 'd') { addDeathFx(state, { type: ev.t, px: ev.x, py: ev.y }); return; }
  if (ev.k === 'o') { state.sfx?.('open'); addSpark(state, ev.x, ev.y); return; }
  if (ev.k !== 'p') return;
  // 自己扔的那颗本地已经生成了，主机回执只当作确认，不重复造。
  if (ev.oid != null && ev.oid === state.net.localSlot) {
    if (confirmOwnThrow(state, ev)) return;
    // 本地那一下确实没扔出去（被冷却 / 弹药 / 转身禁投挡住了），但主机判定扔了：
    // 照主机的出生事件补一颗，不然客端"看不到自己的弹道"，主机却看得见。
  }
  if (state.projs.some(p => p.nid === ev.nid)) return;
  const owner = state.entities.find(e => e.id === ev.oid);
  if (!owner) return;
  // 特殊弹体（蜘蛛口水 -4 / 炮台核心 -5 / 火箭 -6）在武器表里没有对应项，
  // 以前会被兜底成 0 号西瓜，客端看到的就是一颗走错路的西瓜。
  if (typeof ev.wid === 'number' && ev.wid < 0) {
    if (ev.wid === -6) return;   // 追踪弹落点由主机的 'x' 事件广播
    const special = new SpecialProj(state, owner, ev.wid, ev.dir, null);
    special.nid = ev.nid;
    special.fx = ev.x; special.fy = ev.y;
    special.vx = ev.vx; special.vy = ev.vy; special.vz = ev.vz;
    special.ghost = true;
    state.projs.push(special);
    return;
  }
  const w = state.values.weapons[ev.wid] || state.values.weapons[0];
  const proj = new Proj(state, owner, w, ev.dir, {
    damage: ev.q,
    path: ev.pt ? Int8Array.from(ev.pt) : null,
  });
  proj.nid = ev.nid;
  proj.fx = ev.x; proj.fy = ev.y;
  proj.vx = ev.vx; proj.vy = ev.vy; proj.vz = ev.vz;
  if (typeof ev.fz === 'number') proj.fuse = ev.fz;
  proj.ghost = true;          // 本地模拟、伤害为 0，判定归主机
  state.projs.push(proj);
}

// ---------------------------------------------------------------------------
// 本地玩家对账
// 主机快照里的"我"，位置是它 3~6 个 tick 之前的样子（一个往返还多一点）。
// 只要我在走，这个位置就必然落后我十几到几十像素——那是提前量，不是错误。
// 老代码每次快照都拿它把我往回压 50%，于是走两步被拽回一步，眼睛看到的就是
// "发飘 + 一顿一顿"。现在：走着的时候一点都不动我（同一套物理、同一串输入，
// 本地预测就是准的）；站定了才对账；只有提前量解释不了的偏差才硬拉回来。
// ---------------------------------------------------------------------------
const DEEP_DRIFT = 900;   // 90px（3 格）：不可能是网络提前量 → 真失步
const STOP_TOL = 30;      // 站定后 3px 以内的残差不理，省得眼睛看到跳一下

// 客端自己的 tick 计数和主机不是同一个起点（主机可能早开了几分钟）。
// state.cd 里的冷却时间戳是**主机时钟**的，所以本地判冷却必须换算过去，
// 否则 `本地tick - 主机冷却戳` 是个大负数 → 永远判"还在冷却" → 客端本地一颗都扔不出去，
// 而主机那边照常扔 —— 现象就是"客端看不到自己的武器和弹道，主机端正常"。
export function hostClock(state, ticks) {
  return ticks + (state.net?.clockOffset || 0);
}

// 主机的出生事件回来了：把 nid 挂到本地预测的那颗上（当作确认）。
// 返回 true = 这条事件已经处理完，不要再补造；false = 本地那一下没扔出去，需要照事件补一颗。
function confirmOwnThrow(state, ev) {
  const log = state.net.throwLog;
  if (!log) return true;
  for (let i = log.length - 1; i >= 0; i--) {
    const attempt = log[i];
    if (attempt.used || attempt.id !== ev.id) continue;
    attempt.used = true;
    if (!attempt.ok) return false;
    const proj = state.net.throwProj?.get(attempt);
    if (proj && !proj.dead) proj.nid = ev.nid;
    return true;
  }
  // 找不到对应的本地尝试（主机多发的、或很久以前的残留）：不补，免得凭空多一颗。
  return true;
}

function snapPlayerToHost(state, ent, data, hx, hy) {
  ent.fx = hx;
  ent.fy = hy;
  ent.j = Math.floor(hx / 300);
  ent.k = Math.floor(hy / 300);
  ent.s = ent.j;
  ent.t = ent.k;
  ent.H = 0;
  ent.F = 0;
  ent.vx = 0;
  ent.vy = 0;
  ent.stop = false;
  if (data.dir !== undefined) ent.dir = data.dir;
  if (data.action !== undefined) ent.action = data.action;
  if (data.animFrame !== undefined) ent.animFrame = data.animFrame;
  ent.register(ent.j, ent.k);
  state.net.stopTicks = 0;
  state.net.driftSnaps = (state.net.driftSnaps || 0) + 1;
}

function reconcileSelf(state, ent, data) {
  const net = state.net;
  // 增量快照不带的轴 = 主机没变，沿用上一次记下的主机坐标。
  if (Number.isFinite(data.fx)) net.lastHostFx = data.fx;
  if (Number.isFinite(data.fy)) net.lastHostFy = data.fy;
  const hx = net.lastHostFx, hy = net.lastHostFy;
  if (!Number.isFinite(hx) || !Number.isFinite(hy)) return;
  const err = Math.hypot(ent.fx - hx, ent.fy - hy);
  net.drift = err;   // 诊断数：真机联机时看 __dbg.state.net.drift 就知道有没有失步
  if (ent.stunTicks > 0 || data.action === 3) { snapPlayerToHost(state, ent, data, hx, hy); return; }
  if (err > DEEP_DRIFT) { snapPlayerToHost(state, ent, data, hx, hy); return; }
  if (ent.action !== 0) { net.stopTicks = 0; return; }   // 还在走（含转身）：不动
  net.stopTicks = (net.stopTicks || 0) + 1;
  // 刚停的那几秒，主机还在"追"我停之前走过的路（它手里的我还是一个往返之前的我），
  // 这时候对账就是把我往后拽。等 6 份快照（≈0.5 秒，够 400ms 的单程延迟）再对，
  // 那会儿两边都真站定了，残差自己会收敛到 0，多数情况下这里根本不需要动手。
  if (net.stopTicks < 6) return;
  if (err > STOP_TOL) snapPlayerToHost(state, ent, data, hx, hy);
}

function applySnapshot(state, snap) {
  if (snap.protocol !== PROTOCOL) {
    state.net.error = `协议版本不匹配（${snap.protocol} / ${PROTOCOL}）`;
    state.message = `联机错误：${state.net.error}`;
    state.messageTicks = 250;
    return;
  }
  state.clock = snap.clock;
  if (state.net && Number.isFinite(snap.clock)) {
    // 记下"主机时钟 - 我自己的 tick 计数"，凡是和主机时间戳比较的地方都靠它换算。
    state.net.clockOffset = snap.clock - (state.net.localTick ?? snap.clock);
  }
  // 客端两次快照之间实际走了多少个逻辑 tick（12.5Hz 快照 + 25Hz 逻辑 ≈ 2），
  // 拿它当插值时长，远端角色的速度才和真实移动速度对得上。
  if (state.net) {
    state.net.snapSpan = Math.max(1, Math.min(6, state.net.ticksSinceSnap || 2));
    state.net.ticksSinceSnap = 0;
  }
  state.teamScores = snap.scores || [0, 0];
  state.round = snap.round || state.round;
  const oldPositions = new Map(state.entities.map(e => [e.id, { fx: e.fx, fy: e.fy, j: e.j, k: e.k }]));
  const seen = new Set();
  for (const data of snap.entities) {
    seen.add(data.id);
    let ent = state.entities.find(e => e.id === data.id);
    const existed = !!ent;
    const wasDead = ent?.dead;
    const old = oldPositions.get(data.id);
    // 快照是增量：没变的字段不会出现，缺字段就用本地现值。
    let safeJ = Math.max(1, Math.min(state.world.w - 2, data.j ?? ent?.j ?? 0));
    let safeK = Math.max(1, Math.min(state.world.h - 2, data.k ?? ent?.k ?? 0));
    if (movementBlocked(state.world, safeJ, safeK)) {
      // 增量快照下 ent 的位置可能还没拿到过，必须确认是有限数再用，否则落到出生点。
      const prevJ = Number.isFinite(ent?.j) ? ent.j : NaN;
      const prevK = Number.isFinite(ent?.k) ? ent.k : NaN;
      const fallback = Number.isFinite(prevJ) && Number.isFinite(prevK)
        && !movementBlocked(state.world, prevJ, prevK)
        ? { j: prevJ, k: prevK }
        : state.world.playerSpawn;
      safeJ = Number.isFinite(fallback?.j) ? fallback.j : 1;
      safeK = Number.isFinite(fallback?.k) ? fallback.k : 1;
      data.fx = (safeJ * 30 + 15) * 10;
      data.fy = (safeK * 30 + 15) * 10;
    }
    data.j = safeJ;
    data.k = safeK;
    if (!ent) {
      // 理论上新玩家加入时主机已重置增量基线、会重发全量；真收不到 type 就先不造，
      // 宁可这一帧少一个角色，也不要造一个站在出生点不动的幽灵。
      if (data.type === undefined) continue;
      ent = new Entity(state.world, data.type, data.team, data.j, data.k, { clock: snap.clock });
      ent.id = data.id;
      state.entities.push(ent);
    }
    const isMe = state.net?.localSlot === data.id;
    const copyMove = !existed || !isMe || wasDead || ent.dead;
    for (const key of ENTITY_FIELDS) {
      if (data[key] === undefined) continue;
      if (!copyMove && MOVEMENT_FIELDS.has(key)) continue;
      ent[key] = data[key];
    }
    if (existed && !wasDead && ent.dead) {
      state.sfx?.(ent.type === 4 ? 'egg' : (Math.random() < 0.5 ? 'death1' : 'death2'));
    }
    if (data.ammo) ent.ammoCache = Int32Array.from(data.ammo);
    if (data.cd) ent.cdCache = Float64Array.from(data.cd);
    ent.isPlayer = data.id === state.net.localSlot;
    // 客端视角：主机自己那台机不会把自己标成 remote，但它对客机来说就是别人。
    // 不这样判，客机会把主机玩家当成"既不是自己也不是别人的东西"，位置永远不跟。
    ent.isRemote = !ent.isPlayer && !ent.isAI;
    if (ent.isPlayer) {
      state.player = ent;
      if (data.ammo) state.ammo.set(data.ammo);
      if (data.cd) state.cd.set(data.cd);
      // 切枪已经本地先切了，主机回执要到下一个往返才追上；这段时间先不听主机的旧值，
      // 否则刚切过去的武器会被在途的旧快照打回来一下（观感就是"点了没反应"）。
      if (state.net.weaponLock > 0) {
        state.net.weaponLock--;
        ent.primaryWeapon = state.primaryWeapon;
        ent.curWeapon = state.curWeapon;
      } else {
        state.primaryWeapon = data.primaryWeapon ?? state.primaryWeapon ?? ent.primaryWeapon;
        state.secondaryWeapon = data.secondaryWeapon ?? state.secondaryWeapon ?? ent.secondaryWeapon;
        state.curWeapon = data.curWeapon ?? state.curWeapon ?? ent.curWeapon;
      }
      if (data.lastSeq !== undefined) state.net.lastAcked = data.lastSeq;
      // 复位/重生这一帧会直接抄主机坐标，缓存的"主机眼中的我"也要跟着换，
      // 否则下一次对账会拿着死亡地点当成我的位置，把角色往原地拽。
      if (Number.isFinite(data.fx)) state.net.lastHostFx = data.fx;
      if (Number.isFinite(data.fy)) state.net.lastHostFy = data.fy;
      if (old && existed && !wasDead && !ent.dead) reconcileSelf(state, ent, data);
      ent.netFrom = null;
      ent.netTarget = null;
    } else {
      // 增量快照只会带"变了的轴"：横着走就只有 fx，fy 得用本地现值补。
      const tfx = data.fx ?? old?.fx;
      const tfy = data.fy ?? old?.fy;
      const jump = Number.isFinite(tfx) && Number.isFinite(tfy) && old
        ? Math.hypot(old.fx - tfx, old.fy - tfy) : Infinity;
      if (old && !ent.dead && !data.dead && jump < 2) {
        // 没动（或已经走到头）：直接钉在主机说的位置上，避免插值残差攒成永久偏移。
        ent.fx = tfx; ent.fy = tfy;
        ent.netFrom = null;
        ent.netTarget = null;
      } else if (old && !ent.dead && !data.dead && jump < 240) {
        // 远端角色：从「这一帧画面上实际看到的位置」出发，用两次快照之间的时长匀速走过去。
        // 起点必须是 old（字段覆盖之前的旧位置）；拿刚抄过来的新位置当起点等于先瞬移一下，
        // 那正是"闪现"的来源。
        ent.netFrom = { fx: old.fx, fy: old.fy, j: old.j, k: old.k };
        ent.netTarget = { fx: tfx, fy: tfy, j: data.j ?? old.j, k: data.k ?? old.k };
        ent.netDur = state.net.snapSpan || 2;
        ent.netAge = 0;
        // 上面抄字段时已经把 ent 扳到新位置了，这里退回旧位置，从旧位置开始匀速走过去。
        ent.fx = old.fx; ent.fy = old.fy; ent.j = old.j; ent.k = old.k;
      } else {
        // 复活、传送这类大跨度位置直接落位，不做插值（否则会看着像"滑"过去）。
        ent.netFrom = null;
        ent.netTarget = null;
        if (Number.isFinite(tfx) && Number.isFinite(tfy)) { ent.fx = tfx; ent.fy = tfy; }
      }
    }
  }
  for (let i = state.entities.length - 1; i >= 0; i--) {
    const ent = state.entities[i];
    if (!seen.has(ent.id) && ent.id !== state.net.localSlot) {
      ent.clearOcc();
      state.entities.splice(i, 1);
    }
  }

  state.ctfFlags = (snap.flags || []).map(f => ({
    ...f,
    carrier: state.entities.find(e => e.id === f.carrierId) || null,
  }));
  // 弹体不跟随快照：只接收出生事件，然后各端本地跑同一套物理。
  for (const ev of snap.evts || []) applyNetEvent(state, ev);
  state.traps = (snap.traps || []).map(t => ({ ...t, w: state.values.weapons[t.weaponId] || state.values.weapons[0] }));
  state.craters = snap.craters || [];
  state.dots = snap.dots || [];

  if (snap.objects) {
    const hostObjects = new Map(snap.objects.map(o => [`${o.x},${o.y}`, o]));
    for (const o of [...state.world.aqs]) {
      const data = hostObjects.get(`${o.x},${o.y}`);
      if (!data) {
        state.world.cells[o.x][o.y].aq = null;
        const index = state.world.aqs.indexOf(o);
        if (index >= 0) state.world.aqs.splice(index, 1);
        continue;
      }
      o.hp = data.hp; o.p1 = data.p1; o.stage = data.stage;
      hostObjects.delete(`${o.x},${o.y}`);
    }
    for (const data of hostObjects.values()) {
      const cell = state.world.cells[data.x]?.[data.y];
      if (!cell || cell.aq) continue;
      const object = { ...data, px: data.x * 30, py: data.y * 30, dx: 0, dy: 0, frames: 1, interactTicks: 0 };
      cell.aq = object;
      state.world.aqs.push(object);
    }
  }
  const winner = state.round?.winner ?? null;
  state.win = winner !== null && winner === state.player?.team;
  state.lose = winner !== null && winner !== state.player?.team;
  state.net.snapshotCount++;
}

export function initNet(state) {
  const params = new URLSearchParams(location.search);
  const role = params.get('net');
  if (!role) return;
  if (role !== 'host' && role !== 'join') return;
  if (state.world.mode === 'campaign') {
    state.message = '联机请选择 CTF / DM / TM 地图';
    state.messageTicks = 250;
    return;
  }
  const room = (params.get('room') || 'PIPYAKA').toUpperCase().slice(0, 16);
  const defaultWs = location.protocol === 'https:'
    ? `wss://${location.host}/ws`
    : `ws://${location.host}/ws`;
  const ws = new WebSocket(params.get('ws') || defaultWs);
  state.net = {
    role, room, ws, id: null, localSlot: null, connected: false,
    peers: new Map(), snapshotCount: 0, snapshotSeq: 0, lastInputTick: -1,
    inputSeq: 0, lastDirRelease: false, error: '',
  };
  // ?lag=60-100：本机测试时人为加一段延迟（收发双向、保序），用来模拟跨省联机的手感。
  const lag = parseLag(params.get('lag'));
  if (lag) {
    lagSim.min = lag.min;
    lagSim.max = lag.max;
    state.net.lag = lag;
  }
  ws.addEventListener('open', () => send(ws, { type: 'hello', role, room, protocol: PROTOCOL, name: params.get('name') || '玩家' }));
  ws.addEventListener('message', event => onNetMessage(state, role, room, params, event.data));
  ws.addEventListener('close', () => {
    state.net.connected = false;
    if (!state.net.error) state.message = '联机连接已关闭';
  });
  ws.addEventListener('error', () => {
    state.net.error = 'WebSocket connection failed';
    state.message = `联机错误：${state.net.error}`;
    state.messageTicks = 250;
  });
  addEventListener('pagehide', () => ws.close());
}

function onNetMessage(state, role, room, params, text) {
  const ws = state.net.ws;
  let msg;
  try { msg = JSON.parse(text); } catch { return; }
  if (msg.type === 'np' || msg.type === 'nq') { onPingMessage(state, msg); return; }
  if (msg.type === 'welcome') {
    state.net.id = msg.id;
    state.net.connected = true;
    state.message = role === 'host' ? `主机房间 ${room}` : `已加入房间 ${room}`;
    state.messageTicks = 150;
    if (role === 'host') {
      send(ws, {
        type: 'room-meta',
        mode: params.get('mode') || state.world.mode || 'DM',
        map: params.get('map') || '',
        bots: Number(params.get('bots') || 0),
      });
    }
    return;
  }
  if (msg.type === 'error') {
    state.net.error = msg.message || 'connection error';
    state.message = `联机错误：${state.net.error}`;
    state.messageTicks = 250;
    return;
  }
  if (role === 'host' && msg.type === 'peer-joined') {
    if (state.net.peers.has(msg.id)) return;
    const blueHumans = 1 + [...state.net.peers.values()].filter(p => p.team === 0).length;
    const redHumans = [...state.net.peers.values()].filter(p => p.team === 1).length;
    const team = blueHumans <= redHumans ? 0 : 1;
    const ent = addRemoteEntity(state, msg.id, team);
    if (msg.name) ent.name = String(msg.name).slice(0, 16);
    state.net.peers.set(msg.id, {
      ent, team, dir: -1, released: false, pressed: new Set(), lastSeq: 0,
      primaryWeapon: 0, secondaryWeapon: 2, curWeapon: 0, rtt: null,
    });
    reconcileBots(state);
    // 关键：增量基线是"发给所有人的"，新玩家进来时这套基线对他毫无意义——
    // 他会收到只有"变化字段"的增量，实体缺 type/team/j/k，于是变成一个站在
    // 出生点不动的幽灵（还顶着 bot 的身份）。清掉基线，下一帧给全场重发全量。
    state.net.entSent = new Map();
    state.net.objSig = null;
    state.net.roundSig = null;
    send(ws, { type: 'net-ready', to: msg.id, slot: ent.id, team, protocol: PROTOCOL });
    return;
  }
  if (role === 'host' && msg.type === 'peer-left') {
    removeRemoteEntity(state, msg.id);
    state.net.peers.delete(msg.id);
    reconcileBots(state);
    return;
  }
  if (role === 'host' && msg.type === 'input') {
    const peer = state.net.peers.get(msg.from);
    if (!peer || !Number.isSafeInteger(msg.seq) || msg.seq <= peer.lastSeq) return;
    peer.lastSeq = msg.seq;
    peer.dir = Number.isInteger(msg.dir) ? msg.dir : -1;
    peer.released = !!msg.released;
    // 客端已经在本地切好枪，把结果随输入带过来；主机照单收下即可。
    if (Number.isInteger(msg.primaryWeapon)) {
      peer.primaryWeapon = msg.primaryWeapon;
      peer.curWeapon = msg.primaryWeapon;
    }
    if (Number.isInteger(msg.secondaryWeapon)) peer.secondaryWeapon = msg.secondaryWeapon;
    for (const action of msg.pressed || []) peer.pressed.add(action);
    return;
  }
  if (role === 'join' && msg.type === 'net-ready' && msg.to === state.net.id) {
    state.net.localSlot = msg.slot;
    state.player.id = msg.slot;
    state.player.remoteId = state.net.id;
    state.player.team = msg.team;
    state.player.isRemote = false;
    state.player.isPlayer = true;
    return;
  }
  if (role === 'join' && msg.type === 'snapshot') applySnapshot(state, msg);
  if (msg.type === 'host-left') {
    state.net.connected = false;
    state.message = '主机已离开';
    state.messageTicks = 250;
  }
}

export function applyNetHostInputs(state, clock) {
  if (state.net?.role !== 'host') return;
  for (const peer of state.net.peers.values()) {
    const e = peer.ent;
    if (!e) continue;
    e.primaryWeapon = peer.primaryWeapon;
    e.secondaryWeapon = peer.secondaryWeapon;
    e.curWeapon = peer.curWeapon;
    if (e.dead) { peer.pressed.clear(); continue; }
    e.playerInput(peer.dir, peer.released, clock);
    peer.released = false;
    const proxy = Object.create(state);
    proxy.ammo = e.ammoCache;
    proxy.cd = e.cdCache;
    proxy.primaryWeapon = peer.primaryWeapon;
    proxy.secondaryWeapon = peer.secondaryWeapon;
    proxy.curWeapon = peer.curWeapon;
    for (const action of peer.pressed) {
      if (action === 'fire') tryFire(proxy, e, peer.primaryWeapon, clock);
      else if (action === 'secondary') tryFire(proxy, e, peer.secondaryWeapon, clock);
      else if (action === 'interact') interactAhead(state, e);
      // 不处理 'cycle'：客端已经本地切好，并把新武器号写进了这次输入，
      // 主机若再切一次就会一按跳两把。
      else if (action.startsWith('item')) {
        const slot = Number(action.slice(4));
        if (Number.isInteger(slot) && slot >= 0 && slot < 5) useItem(proxy, e, slot);
      }
    }
    peer.primaryWeapon = proxy.primaryWeapon;
    peer.secondaryWeapon = proxy.secondaryWeapon;
    peer.curWeapon = proxy.curWeapon;
    e.primaryWeapon = peer.primaryWeapon;
    e.secondaryWeapon = peer.secondaryWeapon;
    e.curWeapon = peer.curWeapon;
    peer.pressed.clear();
  }
}

export function pumpNetClient(state, clock) {
  if (state.net?.role !== 'join') return;
  state.net.localTick = clock;
  const pressed = [];
  for (const action of ['fire', 'secondary', 'interact', 'cycle', 'item0', 'item1', 'item2', 'item3', 'item4']) {
    if (wasPressed(action)) pressed.push(action);
  }
  const released = consumeDirRelease();
  state.net.lastDirRelease = released;
  // 切枪本地先切：拿哪把武器是我自己的选择，没有作弊空间，等主机点头只会白等一个往返。
  // 切完立刻随这次的输入把新武器号一起发过去，主机照单收下，不再自己再切一遍。
  if (pressed.includes('cycle')) {
    cycleWeapon(state, 'primary');
    state.net.weaponLock = 4;   // 接下来 4 帧快照内不接受主机的旧武器值（回执追上为止）
  }
  // 本地先扔一颗（视觉/音效/手感），主机权威结果随后用快照对齐。
  for (const action of pressed) {
    const slot = action === 'fire' ? state.primaryWeapon : action === 'secondary' ? state.secondaryWeapon : -1;
    if (slot >= 0) predictLocalThrow(state, slot, clock);
  }
  if (clock % 25 === 0) sendPing(state);
  const dir = moveDir();
  // 换方向要立刻发。原来固定 2 tick 一包，换向最多被拖后 2 tick（80ms）才传到主机，
  // 主机那边看到的就是"按了方向之后人要愣一下才动"。
  const dirChanged = dir !== state.net.lastSentDir;
  if (clock - state.net.lastInputTick >= 2 || pressed.length || released || dirChanged) {
    state.net.lastInputTick = clock;
    state.net.lastSentDir = dir;
    const seq = ++state.net.inputSeq;
    const log = (state.net.inputLog ||= []);
    log.push({ seq, dir, released, tick: clock });
    if (log.length > 40) log.splice(0, log.length - 40);
    send(state.net.ws, {
      type: 'input', seq, dir, released, pressed,
      primaryWeapon: state.primaryWeapon, secondaryWeapon: state.secondaryWeapon,
    });
  }
}

function predictLocalThrow(state, id, localClock) {
  const player = state.player;
  const net = state.net;
  const before = state.projs.length;
  // 冷却判定必须用主机时钟：state.cd 里的时间戳是主机写的（见 hostClock 的注释）。
  const ok = !!player && !player.dead && tryFire(state, player, id, hostClock(state, localClock));
  const proj = ok && state.projs.length > before ? state.projs[state.projs.length - 1] : null;
  if (proj) {
    proj.predicted = true;
    proj.ownerId = player.id;
    proj.spawnClock = localClock;
  }
  // 记一笔：主机的出生事件回来时靠它判断"这一下我到底扔出去没有"，
  // 没扔出去就得照主机的事件补一颗（见 confirmOwnThrow）。
  // 弹体对象放在 Map 里而不是直接挂在记录上：__dbg.net 会被调试工具整个序列化，
  // 挂上去的话一颗弹体能把整个 state 拖进去，序列化直接爆掉。
  const log = (net.throwLog ||= []);
  const entry = { id, ok, used: false };
  log.push(entry);
  if (proj) (net.throwProj ||= new Map()).set(entry, proj);
  if (log.length > 24) {
    for (const old of log.splice(0, log.length - 24)) net.throwProj?.delete(old);
  }
  return ok;
}

// ---------------------------------------------------------------------------
// 延迟测量：每秒发一次 np，对方原样回 nq（带我的时间戳），收到就能算出往返时间。
// 走的是游戏自己的消息通道（不是服务器那个 ping），所以量到的就是"我和对方之间"的延迟，
// 人为加的 ?lag= 也会算进去——本机测试时看到的数字就是模拟后的真实手感。
// ---------------------------------------------------------------------------
function sendPing(state) {
  const net = state.net;
  if (!net?.connected) return;
  const t = performance.now();
  const seq = (net.pingSeq = (net.pingSeq || 0) + 1);
  const sent = (net.pingSent ||= new Map());
  sent.set(seq, t);
  if (sent.size > 16) sent.delete(sent.keys().next().value);
  if (net.role === 'join') send(net.ws, { type: 'np', t, seq });
  else for (const id of net.peers.keys()) send(net.ws, { type: 'np', t, seq, to: id });
}

function onPingMessage(state, msg) {
  const net = state.net;
  if (msg.to != null && msg.to !== net.id) return;   // 主机广播的，别人的那份
  if (msg.type === 'np') {
    // 原样回执。to 指向发问的那一方；中继会补上 from。
    send(net.ws, { type: 'nq', t: msg.t, seq: msg.seq, to: msg.from });
    return;
  }
  const sent = net.pingSent?.get(msg.seq);
  if (sent == null) return;
  net.pingSent.delete(msg.seq);
  const rtt = performance.now() - sent;
  if (net.role === 'join') {
    net.rttRaw = rtt;
    net.rtt = net.rtt == null ? rtt : net.rtt * 0.7 + rtt * 0.3;
  } else {
    const peer = net.peers.get(msg.from);
    if (!peer) return;
    peer.rttRaw = rtt;
    peer.rtt = peer.rtt == null ? rtt : peer.rtt * 0.7 + rtt * 0.3;
  }
}

// 界面左上角那行小字：我的延迟 / 对方延迟 / 是否在模拟延迟
export function netHudText(state) {
  const net = state.net;
  if (!net || !net.connected) return '';
  const ms = v => (v == null ? '--' : `${Math.round(v)}ms`);
  const parts = [];
  if (net.role === 'join') {
    parts.push(`延迟 ${ms(net.rtt)}`);
  } else if (!net.peers.size) {
    parts.push('等待玩家加入');
  } else {
    for (const [id, peer] of net.peers) {
      parts.push(`${peer.ent?.name || `玩家${id}`} ${ms(peer.rtt)}`);
    }
  }
  if (net.lag) parts.push(`模拟延迟 ${net.lag.min}~${net.lag.max}ms`);
  return parts.join(' · ');
}

export function netHudLevel(state) {
  const net = state.net;
  if (!net) return '';
  let worst = 0;
  if (net.role === 'join') worst = net.rtt || 0;
  else for (const peer of net.peers.values()) worst = Math.max(worst, peer.rtt || 0);
  if (worst >= 300) return 'bad';
  if (worst >= 150) return 'warn';
  return '';
}

export function applyClientPrediction(state, clock) {
  if (state.net?.role !== 'join') return;
  state.net.ticksSinceSnap = (state.net.ticksSinceSnap || 0) + 1;
  const p = state.player;
  if (p && !p.dead) {
    p.playerInput(moveDir(), state.net.lastDirRelease, clock);
    p.tick(clock);
  }
  state.net.lastDirRelease = false;
  // 所有弹体都在本地跑：自己扔的（predicted）和别人扔的（ghost）用同一套物理。
  for (const proj of state.projs) if (!proj.dead) proj.tick(clock);
  state.projs = state.projs.filter(proj => !proj.dead);
  tickDotVisuals(state);
  updateFx(state);
  tickHpPods(state);
  // 远端角色：按快照间隔匀速插值；快照稍微迟到时沿原方向续一小段，避免一卡一顿。
  for (const e of state.entities) {
    if (e.isPlayer || e.dead || !e.netTarget) continue;
    const target = e.netTarget;
    const dur = Math.max(1, Number.isFinite(e.netDur) ? e.netDur : (state.net.snapSpan || 2));
    e.netAge = (e.netAge || 0) + 1;
    // 1 = 正好走到主机说的那个位置。宁可走完就停一帧等下一份快照，也不要顺着方向滑过去再被拉回来
    // （滑过头再回弹，眼睛看到的就是"闪现"）。
    const alpha = Math.min(1, e.netAge / dur);
    const nx = e.netFrom.fx + (target.fx - e.netFrom.fx) * alpha;
    const ny = e.netFrom.fy + (target.fy - e.netFrom.fy) * alpha;
    if (movementBlocked(state.world, Math.floor(nx / 300), Math.floor(ny / 300))) {
      e.netFrom = null; e.netTarget = null;
      continue;
    }
    e.fx = nx;
    e.fy = ny;
    e.j = Math.floor(e.fx / 300);
    e.k = Math.floor(e.fy / 300);
  }
}

export function pumpNetHost(state, clock, force = false) {
  if (state.net?.role !== 'host' || !state.net.connected) return;
  if (clock % 25 === 0) sendPing(state);
  // 25Hz 逻辑下每 2 tick 发一次 ≈ 12.5 次/秒；原来是 5 tick（5 次/秒），客端看起来一卡一卡。
  if (force || clock % 2 === 0) send(state.net.ws, hostSnapshot(state));
}

export function netDebug(state) {
  const net = state.net;
  if (!net) return '';
  const rtt = net.role === 'join' ? net.rtt : [...net.peers.values()].map(p => p.rtt).find(v => v != null);
  return `net=${net.role} room=${net.room} ${net.connected ? 'online' : 'offline'} peers=${net.peers.size} snaps=${net.snapshotCount} rtt=${rtt == null ? '-' : Math.round(rtt)}`;
}
