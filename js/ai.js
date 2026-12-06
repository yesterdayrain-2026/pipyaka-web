import { DIR_DX, DIR_DY } from './const.js';
import { tryFire } from './weapons.js';
import { SpecialProj } from './projectile.js';
import { explode } from './explosion.js';
import { tileBlocked, movementBlocked } from './world.js';

// 原版 bq.f 默认携带的可抽取武器集合（bq.java:1419-1434）：
// 排除 {1,4,6,8,12}，其余 9 种等概率。
const POOL_IDS = [0, 2, 3, 5, 7, 9, 10, 11, 13];
const EXPLOSIVE_IDS = new Set([0, 1, 5, 6, 7, 8, 12]);
const TRAP_IDS = new Set([10, 11, 13]);
const ENEMY_SPECIAL_TYPES = new Set([2, 3, 5, 6, 8, 9]);
const NORMAL_THROW_TYPES = new Set([0, 1, 7]);
const SPECIAL_RANGE = { 3: 5, 5: 1, 6: 7, 8: 7, 9: 3 };
const SPECIAL_CD = { 3: 50, 4: 25, 5: 25, 6: 100, 8: 25, 9: 50 };

export function pickWeapon(rng = Math.random) {
  return POOL_IDS[Math.min(POOL_IDS.length - 1, Math.floor(rng() * POOL_IDS.length))];
}

function manhattan(a, b) {
  return Math.abs(a.j - b.j) + Math.abs(a.k - b.k);
}

// 原版 b.a(byte,byte,byte,byte)：先比 x 轴，再比 y 轴。
// 返回 0=下 1=左 2=上 3=右，-1=同格。
function dirToward(a, b) {
  if (a.j > b.j) return 1;
  if (b.j > a.j) return 3;
  if (a.k > b.k) return 2;
  return b.k > a.k ? 0 : -1;
}

function inMap(world, x, y) {
  return x > 0 && y > 0 && x < world.w - 1 && y < world.h - 1;
}

// 原版 b.a(az,az)：DM 全互敌；TM/CTF 同队默认不敌，开友伤才互敌。
function isHostile(state, self, other) {
  if (!other || other === self || other.dead) return false;
  if (other.invisTicks > 0) return false;
  if (state.world.mode === 'campaign') return self.team !== other.team;
  if (state.world.mode === 'DM') return true;
  if (self.team !== other.team) return true;
  return !!state.settings?.friendlyFire;
}

function findCtfPath(state, goal, self) {
  const w = state.world.w, h = state.world.h;
  if (!inMap(state.world, goal.x, goal.y)) return null;
  const start = self.k * w + self.j;
  const target = goal.y * w + goal.x;
  if (start === target) return [];
  const prev = new Int32Array(w * h).fill(-2);
  const queue = [start];
  prev[start] = -1;
  for (let head = 0; head < queue.length; head++) {
    const id = queue[head];
    const x = id % w, y = (id / w) | 0;
    for (let dir = 0; dir < 4; dir++) {
      const nx = x + DIR_DX[dir], ny = y + DIR_DY[dir];
      if (!inMap(state.world, nx, ny)) continue;
      const ni = ny * w + nx;
      if (prev[ni] !== -2 || movementBlocked(state.world, nx, ny)) continue;
      prev[ni] = id;
      if (ni === target) {
        const path = [];
        let cursor = target;
        while (cursor !== start) {
          const from = prev[cursor];
          const fx = from % w, fy = (from / w) | 0;
          const tx = cursor % w, ty = (cursor / w) | 0;
          path.push(fx < tx ? 3 : fx > tx ? 1 : fy < ty ? 0 : 2);
          cursor = from;
        }
        return path.reverse();
      }
      queue.push(ni);
    }
  }
  return null;
}

export class AI {
  constructor(ent, opts = {}) {
    this.e = ent;
    this.diff = Math.max(1, Math.min(10, opts.diff ?? 1));
    this.aiParam = opts.aiParam ?? 0;
    this.isBot = !!opts.isBot;
    this.scanning = ent.type !== 2;       // slonyaka 初始关闭索敌
    this.target = null;
    this.visible = false;
    this.dist = 0;
    this.q = this.aiParam === 1 ? -1 : this.aiParam === 2 ? 4 : this.aiParam === 3 ? 5 : 0;
    this.initialMode = this.aiParam;
    this.age = 0;
    this.delay = 10;                      // 原版初始行动延迟 10 tick
    this.fireCd = 0;
    this.wanderCd = 0;
    this.specialReadyAt = 0;
    this.teleportAt = -1;
    this.teleportTarget = null;
    this.rageUntil = 0;
    this.guardX = ent.j; this.guardY = ent.k; this.guardRadius = 3;
    this.stuck = 0;
    this.ctfBlockedTicks = 0;
    this.ctfPath = null;
    this.ctfGoalKey = '';
    this.ctfExpected = null;
    this.lastX = ent.j; this.lastY = ent.k;
    this.infectSeen = new WeakSet();

    // d1 强制主武器 12（炸弹）；d7 强制副武器 13（地雷）。
    this.weapon = ent.type === 1 ? 12 : pickWeapon();
    this.secondary = ent.type === 7 ? 13 : (opts.secondary ?? -1);
    this.specialCooldown = SPECIAL_CD[ent.type] ?? 25;

    ent.ai = this;
    ent.weapon = this.weapon;
    if (ent.type === 2) ent.berserkTicks = Infinity;
  }

  rerollWeapon() {
    this.weapon = this.e.type === 1 ? 12 : pickWeapon();
    this.e.weapon = this.weapon;
  }

  onHit() {
    // 原版 d2：被攻击后开启索敌 500 tick（b.java:628-631, 643-649）。
    if (this.e.type === 2) {
      this.scanning = true;
      this.rageUntil = this.age + 500;
    }
  }

  inRegion(t) {
    return this.e.j >= t.x && this.e.j < t.x + Math.max(1, t.w)
      && this.e.k >= t.y && this.e.k < t.y + Math.max(1, t.h);
  }

  setTarget(t) {
    this.target = t;
    if (!t) { this.visible = false; this.dist = 0; if (this.q === 1) this.q = 0; return; }
    this.dist = manhattan(this.e, t);
    this.visible = this.e.type === 6 || this.e.type === 8
      ? true
      : this.hasLineOfSight(t, true);
    // 原版 f209l=false 时目标会被 h() 丢弃；不要隔着墙一路追到墙边。
    if (!this.visible && this.e.type !== 6 && this.e.type !== 8) {
      this.target = null;
      this.dist = 0;
      if (this.q === 1) this.q = 0;
      return;
    }
    this.q = 1;
  }

  // 原版 b.a(byte,byte,boolean)：同排/同列、逐格静态物件阻挡；limitRange 时最远 8。
  hasLineOfSight(t, limitRange = true) {
    const e = this.e;
    if (!t || t.dead) return false;
    if (e.j !== t.j && e.k !== t.k) return false;
    const d = Math.abs(t.j - e.j) + Math.abs(t.k - e.k);
    if (d <= 1) return true;
    if (limitRange && d > 8) return false;
    const dir = dirToward(e, t);
    if (dir < 0) return true;
    for (let i = 1; i < d; i++) {
      if (tileBlocked(e.world, e.j + DIR_DX[dir] * i, e.k + DIR_DY[dir] * i)) return false;
    }
    return true;
  }

  // 原版两轮扫描：4 方向 1..7 格，距离优先、方向 0..3 次之。
  acquireTarget(state) {
    const e = this.e;
    const contact = state.entities.find(o => o !== e && o.j === e.j && o.k === e.k && isHostile(state, e, o));
    if (contact) return contact;
    let best = null, bestDist = 99, bestDir = 4;
    for (let dir = 0; dir < 4; dir++) {
      for (let dist = 1; dist < 8; dist++) {
        const x = e.j + DIR_DX[dir] * dist, y = e.k + DIR_DY[dir] * dist;
        if (!inMap(state.world, x, y)) continue;
        for (const o of state.entities) {
          if (o.j !== x || o.k !== y || !isHostile(state, e, o)) continue;
          if (e.type === 2 && o.type === 4) continue;   // slonyaka 不索敌炮台
          if (dist < bestDist || (dist === bestDist && dir < bestDir)) {
            best = o; bestDist = dist; bestDir = dir;
          }
        }
      }
    }
    return best;
  }

  face(dir) {
    const e = this.e;
    if (dir < 0) return false;
    if (e.dir === dir) return true;
    if (e.action !== 0 || e.stunTicks > 0 || e.inputLock) return false;
    // 原版 m51a -> az.a(dir,true)：朝向立即改变，攻击安排到下一 tick，
    // 不做 180° 蓄力；这里返回 false 消耗当前 tick，下一 tick 才允许开火。
    e.turnToward(dir, true);
    return false;
  }

  stopForAttack() {
    const e = this.e;
    if (e.action === 2) {
      e.stop = true;
      e.hardStop();
    }
  }

  tick(state, clock) {
    const e = this.e;
    if (e.dead || e.stunTicks > 0) return;
    this.age++;
    if (this.isBot && this.age % 375 === 0 && this.diff >= 0) this.rerollWeapon();

    // d2 狂暴/索敌窗口结束。
    if (e.type === 2 && this.scanning && this.rageUntil && this.age >= this.rageUntil) {
      this.scanning = false;
    }

    // d8 瞬移落点：原版 M=25，20ms 后落点；这里下一 tick 执行。
    if (this.teleportAt >= 0) {
      this.teleportAt--;
      if (this.teleportAt < 0 && this.teleportTarget) {
        const { j, k } = this.teleportTarget;
        if (inMap(e.world, j, k) && !movementBlocked(e.world, j, k)) {
          e.teleport(j, k);
          e.hardStop();
        }
        this.teleportTarget = null;
      }
    }

    // 目标重扫：每 2 tick 一次。
    if (this.scanning && clock % 2 === 0) {
      const t = this.acquireTarget(state);
      this.setTarget(t);
    }
    if (this.target && this.target.dead) this.setTarget(null);

    if (this.delay > 0) { this.delay--; return; }
    if (this.fireCd > 0) this.fireCd--;
    if (NORMAL_THROW_TYPES.has(e.type)) this.maybeBlindThrow(state, clock);

    // 原版 CTF 任务优先：满足夺旗/回防条件后直接导航，不被普通追击覆盖。
    const mission = this.isBot && e.type === 0 && state.world.mode === 'CTF'
      ? this.ctfMission(state)
      : null;
    if (mission && mission.kind !== 'chase') {
      this.q = 6;
      this.ctfOrWander(state, mission, clock);
      return;
    }

    const t = this.target;
    if (t && t.dead) { this.setTarget(null); }

    // 贴脸/接触技能与各类型行为。
    if (e.type === 2) {
      // slonyaka 接触感染：同格/相邻即传染，首次附加最大 HP 一半伤害。
      if (!this.infectSeen) this.infectSeen = new WeakSet();
      for (const o of state.entities) {
        if (o.dead || o === e || !isHostile(state, e, o)) continue;
        if (manhattan(e, o) > 1) continue;
        if (o.infect) o.infect(500, e);
        if (!this.infectSeen.has(o)) {
          this.infectSeen.add(o);
          const dmg = Math.max(50, Math.floor((o.maxHp ?? o.hp) / 2));
          o.queueDamage(dmg, e);
        }
      }
      if (t) this.moveToward(t, false);
      else this.ctfOrWander(state, mission, clock);
      return;
    }

    if (e.type === 5) {
      if (t) {
        if (this.dist <= 1 && this.hasLineOfSight(t, true)) {
          this.stopForAttack();
          if (this.face(dirToward(e, t))) { this.selfDestruct(state); return; }
        }
        this.moveToward(t, false);
      } else this.ctfOrWander(state, mission, clock);
      return;
    }

    if (e.type === 9) {
      const contact = state.entities.find(o => !o.dead && o !== e && isHostile(state, e, o) && o.j === e.j && o.k === e.k);
      if (contact) { this.spiderBurst(state); return; }
      if (t) {
        if (this.dist > 3) {
          this.moveToward(t, this.diff >= 4);
          return;
        }
        // 已进入扑击距离：停在原地等冷却，不要继续贴脸。
        this.stopForAttack();
        if (this.face(dirToward(e, t)) && clock >= this.specialReadyAt) {
          e.startLunge(this.dist);
          this.specialReadyAt = clock + this.specialCooldown;
        }
      } else this.ctfOrWander(state, mission, clock);
      return;
    }

    if (e.type === 4) {
      if (t && this.hasLineOfSight(t, true) && clock >= this.specialReadyAt) {
        this.stopForAttack();
        if (this.face(dirToward(e, t))) {
          state.projs.push(new SpecialProj(state, e, -5, e.dir, t));
          e.lean = 10;
          this.specialReadyAt = clock + this.specialCooldown;
          state.sfx?.('move');
        }
      }
      return;
    }

    if (e.type === 3) {
      if (t) {
        // 原版 d3 的攻击状态 q=t：距离 > 5 才靠近；进入 5 格后停下面向，
        // 冷却好了才吐痰，冷却期间保持距离，不会无脑贴脸。
        if (this.dist > 5) {
          this.moveToward(t, this.diff >= 4);
          return;
        }
        this.stopForAttack();
        if (this.face(dirToward(e, t)) && clock >= this.specialReadyAt) {
          state.projs.push(new SpecialProj(state, e, -4, e.dir, t));
          e.jump(30, 8, false);
          this.specialReadyAt = clock + this.specialCooldown;
          state.sfx?.('throw');
        }
      } else this.ctfOrWander(state, mission, clock);
      return;
    }

    if (e.type === 6) {
      if (t) {
        if (this.dist <= 7) {
          if (clock >= this.specialReadyAt) {
            this.stopForAttack();
            if (this.face(dirToward(e, t))) {
              state.projs.push(new SpecialProj(state, e, -6, e.dir, t));
              this.specialReadyAt = clock + this.specialCooldown;
            }
          }
        } else this.moveToward(t, this.diff >= 4);
      } else this.ctfOrWander(state, mission, clock);
      return;
    }

    if (e.type === 8) {
      if (t) {
        if (this.dist <= 7 && clock >= this.specialReadyAt) {
          this.teleportTarget = { j: t.j, k: t.k };
          this.teleportAt = 0;
          this.specialReadyAt = clock + this.specialCooldown;
          return;
        }
        this.moveToward(t, this.diff >= 4);
      } else this.ctfOrWander(state, mission, clock);
      return;
    }

    // d1/d7 与玩家型联机 bot：扔武器。
    if (t) {
      if (this.tryNormalAttack(state, t, clock)) return;
      this.moveToward(t, this.diff >= 4);
      return;
    }
    this.ctfOrWander(state, mission, clock);
  }

  ctfMission(state) {
    if (state.world.mode !== 'CTF' || !state.ctfFlags) return null;
    const e = this.e;
    const flags = state.ctfFlags;
    const carried = flags.find(f => f.carrier === e);
    const ownBase = state.world.flagBases.find(b => b.team === e.team);
    if (carried && ownBase) return { x: ownBase.x, y: ownBase.y, kind: 'return' };
    const ownFlag = flags.find(f => f.team === e.team);
    const enemyFlag = flags.find(f => f.team !== e.team);
    if (ownFlag?.carrier && ownFlag.carrier.team !== e.team) {
      return { x: ownFlag.carrier.j, y: ownFlag.carrier.k, kind: 'chase', target: ownFlag.carrier };
    }
    if (enemyFlag?.carrier) {
      if (enemyFlag.carrier.team === e.team && ownBase) {
        return { x: ownBase.x, y: ownBase.y, kind: 'escort' };
      }
      return null;
    }
    if (enemyFlag) return { x: enemyFlag.x, y: enemyFlag.y, kind: 'capture' };
    return null;
  }

  ctfOrWander(state, mission, clock) {
    if (mission) {
      this.moveToGoal(state, mission);
      return;
    }
    this.wander(state, clock);
  }

  moveToGoal(state, goal) {
    const e = this.e;
    if (e.action === 2) {
      if (this.ctfExpected && e.j === this.ctfExpected.x && e.k === this.ctfExpected.y) {
        this.ctfPath?.shift();
        this.ctfExpected = null;
        if (!this.ctfPath?.length || this.ctfPath[0] !== e.dir) e.hardStop();
        else this.ctfExpected = { x: e.j + DIR_DX[e.dir], y: e.k + DIR_DY[e.dir] };
      }
      return true;
    }
    if (e.action !== 0) return true;
    if (e.j === goal.x && e.k === goal.y) return true;
    const goalKey = `${goal.kind}:${goal.x},${goal.y}`;
    if (goalKey !== this.ctfGoalKey || !this.ctfPath || !this.ctfPath.length) {
      this.ctfGoalKey = goalKey;
      this.ctfPath = findCtfPath(state, goal, e);
    }
    if (!this.ctfPath) { this.ctfBlockedTicks++; return false; }
    const dir = this.ctfPath[0];
    const atGoal = e.j + DIR_DX[dir] === goal.x && e.k + DIR_DY[dir] === goal.y;
    const allowOccupied = atGoal || this.ctfBlockedTicks > 25;
    if (!e.canWalk(e.j, e.k, dir, allowOccupied)) {
      const nx = e.j + DIR_DX[dir], ny = e.k + DIR_DY[dir];
      const occupiedByOther = state.entities.some(o => o !== e && !o.dead && o.j === nx && o.k === ny);
      if (!occupiedByOther) this.ctfPath = null;
      this.ctfBlockedTicks++;
      return false;
    }
    e.turnToward(dir, true);
    e.tryStart(dir, this.diff >= 4, allowOccupied);
    if (e.action === 2) {
      this.ctfExpected = { x: e.j + DIR_DX[dir], y: e.k + DIR_DY[dir] };
      this.ctfBlockedTicks = 0;
      return true;
    }
    this.ctfPath = null;
    this.ctfBlockedTicks++;
    return false;
  }

  // 原版普通 bot 扔武器（b.java:836-911），条件按武器集合近似。
  tryNormalAttack(state, t, clock) {
    const e = this.e;
    if (e.j !== t.j && e.k !== t.k) return false;
    if (this.diff > 2 && !this.hasLineOfSight(t, false)) return false;
    this.stopForAttack();
    if (!this.face(dirToward(e, t))) return false;
    const dist = manhattan(e, t);

    const canUse = (id) => {
      if (id < 0) return false;
      if (this.diff > 3 && EXPLOSIVE_IDS.has(id) && dist < 3 && t.hp >= 25) return false;
      return true;
    };
    const ids = [this.weapon];
    if (this.secondary >= 0) ids.push(this.secondary);
    for (const id of ids) {
      if (!canUse(id)) continue;
      if (this.tryFireAI(state, e, id, clock)) {
        if (id === 12) this.launchPlacedBomb(state, e);
        if (this.diff < 4) this.fireCd = Math.max(1, 5 - this.diff);
        return true;
      }
    }
    return false;
  }

  // d1 的炸弹是“放到脚下再推出去”，不是原地等引信。
  launchPlacedBomb(state, e) {
    const p = state.projs[state.projs.length - 1];
    if (!p || p.id !== 12 || p.owner !== e || !p.pendingLaunch) return;
    p.dir = e.dir;
    const speed = p.w.launchSpeed ?? (typeof p.w.v0 === 'number' ? p.w.v0 : 60);
    p.vx = DIR_DX[p.dir] * speed;
    p.vy = DIR_DY[p.dir] * speed;
    p.vz = 30;
    p.pendingLaunch = false;
    p.launched = true;
    p.verticalActive = true;
  }

  // 原版 b.java:913-923 的副武器盲扔，保留为保守版本。
  maybeBlindThrow(state, clock) {
    const e = this.e;
    if (this.secondary < 0 || !TRAP_IDS.has(this.secondary)) return;
    if (e.action !== 2) return;
    if (Math.floor(Math.random() * 15) === 0) this.tryFireAI(state, e, this.secondary, clock);
    if (Math.floor(Math.random() * 100) === 0) this.tryFireAI(state, e, this.secondary, clock);
  }

  selfDestruct(state) {
    const e = this.e;
    // 原版 aj.a 五次：上/右/下/左各一格中心 + 自身中心。
    const pts = [[30, 0], [-30, 0], [0, 30], [0, -30]];
    for (const [ox, oy] of pts) explode(state, e.px + ox, e.py + oy, 6, 3, 40, { owner: e, team: e.team });
    explode(state, e.px, e.py, 6, 3, 60, { owner: e, team: e.team });
    e.die();
  }

  spiderBurst(state) {
    const e = this.e;
    explode(state, e.j * 30 + 15, e.k * 30 + 15, 0, 0, 30, { owner: e, team: e.team });
    e.die();
  }

  moveToward(target, running) {
    const e = this.e;
    if (e.action === 3) return;
    // 贴脸时不要再尝试走进目标格：那会被占位判定拒绝，然后每 tick 换方向，
    // 表现就是原地旋转。贴身状态只允许停下、面向目标、交给攻击分支处理。
    if (manhattan(e, target) <= 1) {
      this.stopForAttack();
      this.face(dirToward(e, target));
      return;
    }
    if (e.action !== 0) return;
    const dir = dirToward(e, target);
    if (dir < 0) return;
    const before = e.action;
    const canStep = (d) => inMap(e.world, e.j + DIR_DX[d], e.k + DIR_DY[d]);
    if (canStep(dir)) e.tryStart(dir, running);
    if (e.action === before) {
      this.stuck++;
      const alts = [1, 3, 2, 0].filter(d => d !== dir && canStep(d));
      for (const d of alts) {
        e.tryStart(d, false);
        if (e.action !== before) break;
      }
      // 所有“靠近方向”都撞墙时随机找一个可走方向，避免贴墙卡死。
      if (e.action === before && this.stuck > 1) {
        const open = [0, 1, 2, 3].filter(canStep);
        if (open.length) e.tryStart(open[Math.floor(Math.random() * open.length)], false);
      }
    } else {
      this.stuck = 0;
    }
  }

  wander(state, clock) {
    const e = this.e;
    if (this.aiParam === 1 || this.q === -1) return;
    if (e.action !== 0) return;
    if (this.aiParam === 2 || this.q === 4) {
      if (this.wanderCd > 0) { this.wanderCd--; return; }
      this.wanderCd = (1 + Math.floor(Math.random() * 5)) * 25;
    } else if (this.stuck === 0 && Math.floor(Math.random() * 20) !== 0) {
      return;
    }
    const candidates = [e.dir, ...[0, 1, 2, 3].filter(d => d !== e.dir)];
    for (const d of candidates) {
      if (!e.canWalk(e.j, e.k, d)) continue;
      const nx = e.j + DIR_DX[d], ny = e.k + DIR_DY[d];
      if (!inMap(e.world, nx, ny)) continue;
      if (this.aiParam === 3 && this.q === 5
        && Math.abs(nx - this.guardX) + Math.abs(ny - this.guardY) > this.guardRadius) continue;
      e.tryStart(d, false);
      if (e.action !== 0) { this.stuck = 0; return; }
    }
    this.stuck = Math.min(3, this.stuck + 1);
  }

  tryFireAI(state, e, id, clock) {
    if (!e.ammoCache) e.ammoCache = new Int32Array(14).fill(99);
    if (!e.cdCache) e.cdCache = new Float64Array(14).fill(-1e9);
    const proxy = Object.create(state);
    proxy.ammo = e.ammoCache;
    proxy.cd = e.cdCache;
    return tryFire(proxy, e, id, clock);
  }
}
