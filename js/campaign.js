import { Entity } from './entity.js';
import { AI } from './ai.js';
import { explode } from './explosion.js';
import { addDeathFx } from './fx.js';
import { queueVisual } from './netfx.js';

// 刷怪巢 o：每 10 tick 尝试，冷却 f6*25，同巢存活上限 f5（docs/18/02 §2.3）
export function updateSpawners(state, clock) {
  if (clock % 10 !== 0) return;
  for (const s of state.world.spawners) {
    if (s.enemy === 0) continue;              // subtype0 = 玩家出生点
    if (!s.enabled || s.spawned >= s.total) continue;
    if (s.cd > 0) { s.cd -= 10; continue; }
    if (s.alive >= s.cap) continue;
    const e = spawnAt(state, s.enemy, s.x, s.y, s.team, clock);
    if (!e) continue;
    e.nest = s;
    s.spawned++; s.alive++;
    s.cd = s.interval;
    new AI(e, { diff: s.diff, aiParam: s.aiParam, rerollWeapons: state.mapMode !== 'campaign' });
  }
}

function spawnAt(state, type, x, y, team, clock) {
  const world = state.world;
  // 空位扫描：本格优先，否则随机有效邻格（docs/18/03 §3 出生点简化）
  const spots = [[x, y]];
  for (const [dx, dy] of [[1, 0], [-1, 0], [0, 1], [0, -1]]) spots.push([x + dx, y + dy]);
  const empty = spots.filter(([sx, sy]) =>
    sx > 0 && sy > 0 && sx < world.w - 1 && sy < world.h - 1 &&
    !world.cells[sx][sy].aq && world.occ[sy * world.w + sx] === 0
  );
  if (empty.length === 0) return null;
  const [sx, sy] = empty[Math.floor(Math.random() * empty.length)];
  const e = new Entity(world, type, team, sx, sy, { clock });
  state.entities.push(e);
  return e;
}

// 触发器 ay（原版 ay.java 逐条对齐）
// 原版每 2 game tick 更新一次（bi.java:3420）。
export function updateTriggers(state, clock) {
  if (clock % 2 !== 0) return;
  const world = state.world;
  for (const t of world.triggers) {
    if (t.exhausted) continue;                    // 原版 f95a：耗尽后永久移除
    if (t.timer > 0) {
      t.timer -= 2;                               // 原版 f102a 每 2tick 减 2
      if (t.timer <= 0) { t.timer = 0; fireTrigger(state, t, t.locked || state.player, clock); }
      continue;
    }
    if (!t.enabled || t.done) continue;
    if (t.sub === 10) { fireTrigger(state, t, null, clock); continue; }  // wave 自检，无条件

    // 原版锁定实体机制 f94b：已锁定则验证仍在区域内；否则捕获第一个 filter 匹配且在区域内的实体。
    if (t.locked && !entityInRegion(t, t.locked)) t.locked = null;
    if (!t.locked) {
      const candidate = findCandidate(state, t);
      if (candidate) {
        t.locked = candidate;
        // 原版：bit2/bit3 抑制立即触发；否则捕获即执行。
        // 兼容修复：sub5（任务标记）即使带 bit3 也执行——map0(30,10)/map1(14,12)
        // 的 mask=9 需要靠 sub5 的链式启用胜利出口，否则两关无法通关（见 docs/21 §5.2）。
        const suppressed = (t.bitHold || t.bitFacing) && t.sub !== 5;
        if (!suppressed) {
          if (t.delay > 0) { t.timer = t.delay; t.locked = candidate; }
          else fireTrigger(state, t, candidate, clock);
        }
      }
    }
  }
}

// 原版 ay.m32a：filter 选实体。0=仅本地玩家，1=死值，2=任意，3..6=队号条件。
function filterMatch(filter, e, state) {
  if (!e || e.dead) return false;
  if (filter === 0) return e === state.player;
  if (filter === 1) return false;                 // 死值：永不匹配（map6 死触发器）
  if (filter === 2) return true;
  if (filter === 3) return e.team >= 0;
  if (filter === 4) return e.team < 0;
  if (filter === 5) return e.team === 0;
  if (filter === 6) return e.team === 1;
  return false;
}

// 原版 ay.a(int,int)：半开矩形 [x,x+w)×[y,y+h)。bit3 时判定实体面朝的前一格（ay.b(az)）。
function entityInRegion(t, e) {
  if (!e) return false;
  let px = e.j, py = e.k;
  // 兼容：sub5 任务标记按实体自身格判定（docs/21 map0/map1 通关链依赖踩格）。
  if (t.bitFacing && t.sub !== 5) {
    if (e.dir === 0) py += 1; else if (e.dir === 2) py -= 1;
    else if (e.dir === 1) px -= 1; else if (e.dir === 3) px += 1;
  }
  return px >= t.x && px < t.x + Math.max(1, t.w) && py >= t.y && py < t.y + Math.max(1, t.h);
}

function findCandidate(state, t) {
  // 原版按实体向量顺序取第一个；玩家优先（通常也是第一个）。
  const order = [state.player, ...state.entities.filter(e => e !== state.player)];
  for (const e of order) {
    if (filterMatch(t.filter, e, state) && entityInRegion(t, e)) return e;
  }
  return null;
}

function consumeTrigger(t) {
  // 原版 f100i：repeats=0 无限；否则 l-- 到 0 设 f95a 移除。
  if (t.infinite) return;
  t.activations = (t.activations || 0) + 1;
  if (t.activations >= t.repeats) t.exhausted = true;
}

function enableTrigger(t) {
  // 原版只置 f93f=true，不重置 l/activations。
  t.enabled = true;
  t.timer = 0;
}

function fireTrigger(state, t, entity, clock) {
  const world = state.world;
  const at = (x, y) => world.triggers.filter(o => o.x === x && o.y === y);
  const chainTargets = () => at(t.tx, t.ty).filter(o => o !== t);
  switch (t.sub) {
    case 1:                                        // 仅启用目标
      consumeTrigger(t);
      for (const o of chainTargets()) enableTrigger(o);
      break;
    case 2:                                        // 递归执行目标动作
      consumeTrigger(t);
      for (const o of chainTargets()) fireTrigger(state, o, entity, clock);
      break;
    case 8:                                        // 清目标延迟 + 递归执行
      consumeTrigger(t);
      for (const o of chainTargets()) { o.timer = 0; fireTrigger(state, o, entity, clock); }
      break;
    case 3:                                        // 胜利（无条件）
      consumeTrigger(t);
      state.win = true;
      break;
    case 4:                                        // 失败
      consumeTrigger(t);
      state.lose = true;
      break;
    case 5:                                        // 任务标记（不移动玩家）
      // 原版 ay.java:221-225 只做一件事：把玩家 HUD 的目标箭头指到 (tx,ty)。
      // 它不启用、不触发任何触发器；开关门是收尾块沿 (tx2,ty2) 干的活。
      consumeTrigger(t);
      if (t.tx !== 255 && t.ty !== 255) {
        world.objective = { x: t.tx, y: t.ty };
      }
      break;
    case 6:                                        // 清除任务标记
      consumeTrigger(t);
      world.objective = null;
      break;
    case 7:                                        // 对捕获实体扣当前 HP 的一半
      consumeTrigger(t);
      if (entity && entity.queueDamage) {
        const dmg = Math.max(1, Math.floor(entity.hp / 2));
        entity.queueDamage(dmg);
        entity.lastDamage = dmg;
      }
      break;
    case 9:                                        // 启用 (tx,ty) 处刷怪巢
      consumeTrigger(t);
      for (const s of world.spawners) if (s.x === t.tx && s.y === t.ty) s.enabled = true;
      break;
    case 10: {                                     // wave-clear：全图 Σ初始总数 == 全局击杀数，稳定 50 tick
      // 原版 ay.java:293-314。达成时做两件事：
      //   1) 启用 (tx,ty) 处的触发器（304-309，无条件 f=true）
      //   2) 置自身“已触发”，于是收尾块（343-355）沿 (tx2,ty2) 走：
      //      bit1 为真就递归执行，否则只启用。
      // 后者是通关的本体：map10/12/14/16/18 的次目标是 sub3，递归进去就是 case3 判胜；
      // map15/19 的次目标是 sub5，递归进去先把 HUD 箭头指到出口，再启用出口。
      const total = world.spawners.reduce((a, s) => a + s.total, 0);
      const kills = state.totalKills || 0;
      if (total - kills !== 0) {
        t.lastUnbalancedTick = clock;
      } else if (clock - (t.lastUnbalancedTick || 0) >= 50) {
        world.waveHud = false;
        consumeTrigger(t);
        for (const o of at(t.tx, t.ty)) {
          if (o !== t) enableTrigger(o);
        }
        for (const o of at(t.tx2, t.ty2)) {
          if (o === t) continue;
          if (t.bitChain) fireTrigger(state, o, entity, clock); else enableTrigger(o);
        }
      }
      break;
    }
    default:
      consumeTrigger(t);
  }
  // 原版收尾：次目标 (tx2,ty2) 按 bit1 决定递归执行还是仅启用。
  // 注意 1：原版先执行链式再处理 f95a 耗尽，所以 exhausted 不阻止链式。
  // 注意 2：原版 ay 构造器对 subtype 10 置 j=false（ay.java:86-89），
  //         收尾块整体受 if (this.j) 保护（ay.java:343），所以 wave-clear 不会
  //         在条件未满足时递归触发目标。合并版把这里写成无条件执行，导致
  //         map10/map12/map14/map16/map18 一进图就把 sub10 的次目标（胜利点）
  //         直接触发，出现「进入后秒过关」。
  if (t.sub !== 10 && t.chain && t.tx2 !== 255 && t.ty2 !== 255) {
    for (const o of at(t.tx2, t.ty2)) {
      if (o === t) continue;
      if (t.bitChain) fireTrigger(state, o, entity, clock); else enableTrigger(o);
    }
  }
}

function dropCarriedFlags(state, e) {
  const clock = state.clock ?? 0;
  for (const flag of state.ctfFlags || []) {
    if (flag.carrier !== e) continue;
    flag.x = e.j;
    flag.y = e.k;
    flag.carrier = null;
    flag.atBase = false;
    flag.droppedAt = clock;
  }
}

// 死亡钩子：全局击杀计数（az.f122c）/ 巢存活 / 蜘蛛 4 向自爆 / 玩家重生。
export function onDeath(state, e) {
  addDeathFx(state, e);
  // 死亡特效只在主机这边生成；广播一条给客端重放，否则客机只听到音效、看不到爆炸和骷髅。
  queueVisual(state, { k: 'd', x: Math.round(e.px), y: Math.round(e.py), t: e.type });
  if (!e.isPlayer) state.totalKills = (state.totalKills || 0) + 1;   // 原版 az.f122c：任意敌人死亡都计数
  dropCarriedFlags(state, e);
  // 联机模式计分（web-next 保留行为）：DM/TM 按击杀归属累加队伍分。
  if (state.world.mode !== 'campaign') {
    e.deaths = (e.deaths || 0) + 1;
    const attacker = e.lastAttacker;
    if (attacker && attacker !== e && !attacker.dead) {
      attacker.kills = (attacker.kills || 0) + 1;
      if ((state.world.mode === 'TM' || state.world.mode === 'DM') && state.teamScores) {
        state.teamScores[attacker.team] = (state.teamScores[attacker.team] || 0) + 1;
      }
    }
  }
  if (e.nest) { e.nest.alive--; e.nest.kills = (e.nest.kills || 0) + 1; }
  if (e.type === 9) {
    for (const [dx, dy] of [[1, 0], [-1, 0], [0, 1], [0, -1]]) {
      explode(state, e.px + dx * 30, e.py + dy * 30, 6, 2, 30, {});
    }
  }
  // 战役 50 tick 复活；联机玩家与 Bot 统一 200 tick。
  if (state.world.mode === 'campaign') {
    if (e.isPlayer) state.respawnTimer = 50;
  } else if (e.isPlayer || e.isRemote || e.isAI) {
    e.respawnAt = (state.clock ?? 0) + 200;
  }
}

export function respawnEntity(state, e, clock) {
  const spawns = state.world.mode === 'campaign'
    ? [state.world.playerSpawn]
    : state.world.playerSpawns.filter(s => s.team === e.team);
  const list = spawns.length ? spawns : state.world.playerSpawns;
  const spawn = list[Math.floor(Math.random() * list.length)] || state.world.playerSpawn;
  e.dead = false;
  e.hp = e.maxHp;
  e.pendingFlag = false;
  e.pendingHp = null;
  e.lastAttacker = null;
  e.protUntil = clock + 125;
  e.hitShieldUntil = -1;
  e.stunTicks = 0;
  if (e.type !== 2) e.berserkTicks = 0;
  e.invisTicks = 0;
  e.armorTicks = 0;
  e.burning = false; e.burnBudget = 0; e.burnWeapon = -1;
  e.clearInfection?.();
  e.inputLock = false;
  e.teleport(spawn.x, spawn.y);
  e.action = 0;
  e.jump(0, 12, false);
  e.e = 3200; e.air = true;
  e.respawnAt = null;
  if (e.ai) { e.ai.target = null; e.ai.delay = 10; e.ai.scanning = e.type !== 2; }
}

export function updateRespawn(state, clock) {
  if (state.world.mode === 'campaign' && state.respawnTimer > 0) {
    state.respawnTimer--;
    if (state.respawnTimer === 0) respawnEntity(state, state.player, clock);
  }
  if (state.world.mode !== 'campaign') {
    for (const e of state.entities) {
      if (!e.dead || !Number.isFinite(e.respawnAt)) continue;
      if (clock < e.respawnAt) continue;
      respawnEntity(state, e, clock);
    }
  }
}