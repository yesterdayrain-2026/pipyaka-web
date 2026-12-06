import { DIR_DX, DIR_DY } from './const.js';
import { movementBlocked } from './world.js';

// 基础速度（docs/04 §3.6）：单位 1/10px per tick
const BASE_SPEED = { 0: 40, 1: 40, 2: 20, 3: 30, 4: 0, 5: 40, 6: 40, 7: 40, 8: 40, 9: 40 };
const BASE_HP = { 0: 90, 1: 90, 2: -1, 3: 50, 4: 240, 5: 60, 6: 120, 7: 90, 8: 90, 9: 30 };
// 行走帧表（渲染规格报告）：m0 = down/left/up/right 各 5 帧
const WALK_M0 = [[12, 13, 14, 15, 16], [17, 18, 19, 20, 21], [22, 23, 24, 25, 26], [27, 28, 29, 30, 31]];
const WALK_M1 = [[12, 13, 14, 15], [16, 17, 18, 19], [20, 21, 22, 23], [24, 25, 26, 27]];
const WALK_M2 = [[0, 1, 2, 3, 4, 5], [0, 1, 2, 3, 4, 5], [0, 1, 2, 3, 4, 5], [0, 1, 2, 3, 4, 5]];

let nextId = 1;

export class Entity {
  constructor(world, type, team, x, y, opts = {}) {
    this.id = nextId++;
    this.world = world;
    this.type = type;
    this.team = team;
    this.isPlayer = !!opts.player;
    this.isAI = !this.isPlayer;
    this.dead = false;

    this.j = x; this.k = y;           // 当前格
    this.s = x; this.t = y;           // 目标格
    this.fx = (x * 30 + 15) * 10;     // 定点坐标 1/10px
    this.fy = (y * 30 + 15) * 10;
    this.dir = opts.dir ?? 0;
    this.action = 0;                  // 0 待机 1 转身 2 移动 3 击退
    this.F = 0;                       // 当前速度
    this.G = BASE_SPEED[type] ?? 40;  // 目标速度
    this.H = 0;                       // 位移累加器
    this.I = 0;                       // 击退前速度备份
    this.vx = 0; this.vy = 0;
    this.stop = false;
    this.inputLock = false;
    this.stepped = false;

    // 击退（11 参）
    this.knockDir = 0; this.knockTiles = 0; this.knockPass = false;
    this.impact = false; this.impactTicks = 0;

    // 转身动画
    this.turn = null;
    this.animFrame = this.dir * 3;
    this.walkIdx = 0; this.animTimer = 0;

    // 垂直
    this.e = 0; this.vz = 0; this.grav = 0; this.air = false;

    // HP / 伤害管线
    // 原版 az.m44d：玩家 maxHP = 90 + 15*upgrades[0]。
    this.maxHp = opts.hp ?? (type === 0 ? 90 + 15 * (opts.upgrades?.[0] || 0) : BASE_HP[type] ?? 90);
    this.baseMaxHp = this.maxHp;
    this.hp = this.maxHp;
    this.pendingHp = null;
    this.protUntil = (opts.clock ?? 0) + 125;  // 出生保护 125 tick
    this.hitShieldUntil = -1;
    this.hitAtMs = -1e9; this.lFlag = true;    // l:Z 受击 100ms 标志
    this.lean = 0;
    this.hitShowTicks = 0; this.damageRoll = 0; this.lastDamage = 0; this.lastAttacker = null;

    // 状态倒计时（tick）
    this.stunTicks = 0; this.berserkTicks = 0; this.invisTicks = 0; this.armorTicks = 0;
    this.infectTicks = 0; this.infectTimer = 0; this.infectSource = null;

    // 原版 az 灼烧状态（袜子 type3 的 6 参入口 f124c/z/B/A/f126s/f127t）。
    // 灼烧预算挂在实体上，独立于云存在；每 25 tick 扣 5 点。
    this.burning = false;
    this.burnBudget = 0;
    this.burnTeam = 0;
    this.burnWeapon = -1;
    this.burnSameTeam = false;
    this.burnDirect = false;
    this.burnPuffTimer = 0;

    // z 窗口（300ms 自维持）
    this.lastRelease = -1e9; this.z = false;

    this.register(this.j, this.k);
  }

  get px() { return this.fx / 10; }
  get py() { return this.fy / 10; }

  // ---- 占位登记 ----
  clearOcc() {
    const occ = this.world.occ;
    for (let i = 0; i < occ.length; i++) if (occ[i] === this.id) occ[i] = 0;
  }
  register(x, y) {
    this.clearOcc();
    if (x > 0 && y > 0 && x < this.world.w - 1 && y < this.world.h - 1) {
      const i = y * this.world.w + x;
      if (this.world.occ[i] === 0) this.world.occ[i] = this.id;
    }
  }

  // ---- 可进入（docs/18/03 §3）----
  canWalk(x, y, dir, allowOccupied = false) {
    const nx = x + DIR_DX[dir], ny = y + DIR_DY[dir];
    // AI 必须留在内圈（原版 az 对 b<=0 / b>=w-1 一律阻挡）。
    if (nx <= 0 || ny <= 0 || nx >= this.world.w - 1 || ny >= this.world.h - 1) return false;
    if (movementBlocked(this.world, nx, ny)) return false;
    const occId = this.world.occ[ny * this.world.w + nx];
    if (occId !== 0 && occId !== this.id) {
      if (this.isAI && !allowOccupied) return false;                 // AI 被任何占位阻挡
      const other = this.world.entityById?.(occId);
      if (other && other.type === 4) return false; // 炮台恒阻挡
      // 玩家可穿普通角色；蜘蛛友军规则后续接入
    }
    return true;
  }

  // ---- 地表速度 ----
  recomputeSpeed() {
    const t = this.world.trails[this.j]?.[this.k] ?? 0;
    const surface = (t > 0 && t <= 16) ? 3 : 0;
    this.G = Math.min((BASE_SPEED[this.type] ?? 40) + surface * 10 + (this.berserkTicks > 0 ? 20 : 0), 120);
  }

  // ---- 输入（玩家）----
  playerInput(dir, released, clock) {
    if (released) this.lastRelease = clock;
    if (dir >= 0) {
      this.z = false;
      if ((clock - this.lastRelease) * 40 < 300) { this.lastRelease = clock; this.z = true; }
      // 行走中只在本格结束后转向，避免新方向被 action=2 永久忽略。
      if (this.action === 2) {
        this.stop = dir !== this.dir;
        return;
      }
      if (this.action === 1) return;
      this.tryStart(dir, this.z);
    } else {
      if (this.action === 2) this.stop = true;
    }
  }

  turnToward(dir, z = false) {
    if (this.inputLock || this.action !== 0 || this.stunTicks > 0 || dir < 0 || dir > 3) return false;
    if (dir !== this.dir) {
      const old = this.dir;
      this.dir = dir;
      if (!z && this.type !== 9) {
        let delta = Math.abs(dir - old);
        let steps = delta * 3, reverse = false;
        if (delta === 3) { steps = 3; reverse = true; }
        this.turn = { frame: this.animFrame, left: steps, reverse };
        this.action = 1;
      }
    }
    return true;
  }

  tryStart(dir, z, allowOccupied = false) {
    if (!this.turnToward(dir, z) || this.action === 1) return;
    this.F = z ? this.G : 0;
    if (!this.canWalk(this.j, this.k, this.dir, allowOccupied)) return;
    this.s = this.j + DIR_DX[this.dir];
    this.t = this.k + DIR_DY[this.dir];
    if (!z) this.stop = false;
    this.action = 2;
    this.walkIdx = 0;
    this.register(this.s, this.t);
  }

  // ---- 击退（11 参入口，调用方先传送）----
  startKnock(dir, tiles, pass, strong, opts = {}) {
    this.I = this.G;
    this.dir = dir;
    this.knockDir = dir;
    this.knockTiles = tiles;
    this.knockPass = pass;
    this.slide = !!opts.slide;
    this.knockWallDamage = opts.wallDamage || 0;
    this.knockWallStun = opts.wallStun || 0;
    this.G = opts.speed ?? (strong ? 80 : (pass ? 9 : 5) * (tiles + 1));
    this.F = this.G;
    this.H = 0;
    this.action = 3;
    this.grav = 3;
    this.inputLock = true;
    this.register(this.j, this.k);
  }

  startLunge(distance) {
    this.hardStop();
    this.I = this.G;
    this.knockDir = this.dir;
    this.knockTiles = distance;
    this.knockPass = false;
    this.G = 9 * (distance + 1);
    this.F = 0;
    this.H = 0;
    this.action = 3;
    this.grav = 3;
    this.inputLock = true;
    this.impact = true;
    const ticks = Math.max(1, Math.floor(distance * 300 / this.G));
    this.impactTicks = distance;
    this.jump(Math.floor(ticks * 3 / 2), 3, false);
    this.register(this.j, this.k);
  }

  teleport(x, y) {
    this.j = x; this.k = y; this.s = x; this.t = y;
    this.fx = (x * 30 + 15) * 10;
    this.fy = (y * 30 + 15) * 10;
    this.H = 0;
    this.register(x, y);
  }

  jump(vz, grav, sound = true) {
    this.vz = vz; this.grav = grav; this.air = true;
    if (sound) this.world.onJump?.(this);
  }

  // ---- 伤害（4 参排队入口）----
  queueDamage(dmg, source = null) {
    if (this.dead) return;
    if (source) this.lastAttacker = source;
    const clock = this.world.clock ?? 0;
    if (this.type === 0 && this.world.mode !== 'campaign' && clock <= this.protUntil) return;
    if ((this.berserkTicks > 0 || this.armorTicks > 0) && dmg > 1) dmg = Math.floor(dmg / 2);
    if (dmg <= 0) return;
    this.pendingHp = this.hp - dmg;
    this.pendingFlag = true;
    this.lastDamage = dmg;
  }

  // 原版 az.a(int,int,int,boolean,boolean,boolean)：建立灼烧，不直接扣血。
  // amount=预算(武器全额伤害)，team=攻击方队伍，weapon=武器id，
  // direct=是否云跟随目标，sameTeam=是否同队(同队不扣血但可挂状态)。
  applyBurn(amount, team, weapon, direct = false, sameTeam = false) {
    if (this.dead || this.type === 4 || amount <= 0) return;
    this.burning = true;
    this.burnBudget = amount;
    this.burnTeam = team;
    this.burnWeapon = weapon;
    this.burnDirect = direct;
    this.burnSameTeam = sameTeam;
  }

  infect(damage, source) {
    if (this.dead || this.type === 4 || this.infectTicks > 0 || damage <= 0) return false;
    this.infectTicks = damage;
    this.infectTimer = 0;
    this.infectSource = source || null;
    return true;
  }

  clearInfection() {
    this.infectTicks = 0;
    this.infectTimer = 0;
    this.infectSource = null;
  }

  die() {
    this.dead = true;
    this.hp = 0;
    this.clearOcc();
    this.world.onDeath?.(this);
  }

  hardStop() {
    this.H = 0;
    this.fx = (this.j * 30 + 15) * 10;
    this.fy = (this.k * 30 + 15) * 10;
    if (this.action === 3) {
      this.G = this.I;
      if (this.stunTicks <= 0 || this.impact) this.inputLock = false;
      this.impact = false;
      this.impactTicks = 0;
    }
    this.vx = 0; this.vy = 0; this.F = 0;
    this.action = 0;
    this.animFrame = this.dir * 3;
    this.stop = false;
    this.turn = null;
    this.register(this.j, this.k);
  }

  // ---- 每 tick ----
  tick(clock) {
    if (this.dead) return;

    // 1. 垂直积分
    if (this.air || this.e > 0) {
      this.vz -= this.grav === 0 ? 12 : this.grav;
      this.e += this.vz;
      if (this.e <= 0) { this.e = 0; this.vz = 0; this.air = false; this.grav = 0; }
    }

    // 2. 伤害落地（p==-1 哨兵跳过）
    if (this.pendingFlag) {
      this.pendingFlag = false;
      if (this.hp !== -1) {
        this.hp = Math.max(0, this.pendingHp);
        if (this.hp <= 0) { this.die(); return; }
        this.hitShieldUntil = clock + 125;
        this.hitAtMs = clock * 40;
        this.lFlag = false;
        this.hitShowTicks = 60;
        this.damageRoll = 0;
        this.world.onHit?.(this);
      }
      this.pendingHp = null;
    }
    if (!this.lFlag && clock * 40 - this.hitAtMs >= 100) this.lFlag = true;

    // 3. 状态倒计时
    if (this.stunTicks > 0) {
      this.stunTicks--;
      if (this.stunTicks === 0 && this.action !== 3) this.inputLock = false;
    }
    if (this.berserkTicks > 0) this.berserkTicks--;
    if (this.invisTicks > 0) this.invisTicks--;
    if (this.armorTicks > 0) this.armorTicks--;
    if (this.infectTicks > 0 && clock % 25 === 0) {
      const damage = Math.min(5, this.infectTicks);
      this.infectTicks -= damage;
      this.queueDamage(damage);
      if (this.infectTicks <= 0) this.clearInfection();
    }
    // 原版灼烧：每 25 tick 扣 min(5, 剩余预算)；同队目标不扣血（状态仍会挂）。
    // 灼烧独立于毒云存在，云消散后仍继续扣到预算耗尽。
    if (this.burning && clock % 25 === 0) {
      const amount = Math.min(5, this.burnBudget);
      if (!this.burnSameTeam) this.queueDamage(amount);
      this.burnBudget -= amount;
      if (this.burnBudget <= 0) {
        this.burning = false;
        this.burnWeapon = -1;
        this.burnDirect = false;
        this.burnSameTeam = false;
      }
    }
    if (this.lean > 0) { this.lean = Math.floor(this.lean / 2); if (this.lean < 2) this.lean = 0; }
    if (this.hitShowTicks > 0) { this.hitShowTicks--; this.damageRoll = (this.damageRoll + 1) % 30; }

    // 4. 转身动画
    if (this.action === 1 && this.turn) {
      const step = this.turn.reverse ? -1 : 1;
      this.turn.frame = (this.turn.frame + step + 12) % 12;
      this.animFrame = this.turn.frame;
      this.turn.left--;
      if (this.turn.left <= 0) {
        this.turn = null;
        this.action = 0;
        this.animFrame = this.dir * 3;
      }
      return;
    }

    // 5/6. 移动段（仅 action 2/3）
    if (this.action === 2 || this.action === 3) {
      if (this.action !== 2) this.F = this.G;
      else {
        const a = Math.floor(this.G / 10);
        if (this.F < this.G) this.F = Math.min(this.G, this.F + a);
        else if (this.F > this.G) this.F = Math.max(this.G, this.F - a);
      }
      const d = this.action === 3 ? this.knockDir : this.dir;
      this.vx = d === 1 ? -this.F : d === 3 ? this.F : 0;
      this.vy = d === 0 ? this.F : d === 2 ? -this.F : 0;
      this.H += this.F;
      if (this.H > 300) {
        if (this.action === 3 && this.slide) {
          const nx = this.j + DIR_DX[d], ny = this.k + DIR_DY[d];
          const inBounds = nx > 0 && ny > 0 && nx < this.world.w - 1 && ny < this.world.h - 1;
          const staticBlocked = !inBounds || movementBlocked(this.world, nx, ny);
          if (staticBlocked) {
            if (inBounds && this.knockWallDamage > 0) this.queueDamage(this.knockWallDamage);
            if (inBounds && this.knockWallStun > 0 && this.berserkTicks <= 0 && this.armorTicks <= 0) {
              this.stunTicks = Math.max(this.stunTicks, this.knockWallStun);
            }
            this.stop = true;
          } else if (!this.stop) {
            this.s = nx; this.t = ny;
            this.knockTiles--;
            if (this.knockTiles <= 0) this.stop = true;
          }
        } else {
          if (this.action === 3) {
            if (this.impact) {
              this.impactTicks--;
              if (this.impactTicks <= 0) this.stop = true;
            } else {
              this.knockTiles--;
              if (this.knockTiles <= 0) this.stop = true;
            }
          }
          const nx = this.j + DIR_DX[d], ny = this.k + DIR_DY[d];
          const inBounds = nx > 0 && ny > 0 && nx < this.world.w - 1 && ny < this.world.h - 1;
          if (!inBounds || movementBlocked(this.world, nx, ny)) {
            this.stop = true;
          } else if (!this.knockPass && !this.impact && !this.canWalk(this.j, this.k, d)) {
            this.stop = true;
          }
          if (this.stunTicks > 0) this.stop = true;
          if (!this.stop) { this.s += DIR_DX[d]; this.t += DIR_DY[d]; this.stepped = true; }
        }
        if (this.stop) {
          this.hardStop();
        } else {
          this.H -= 300;
          if (this.action === 2 || (!this.knockPass && !this.impact)) this.register(this.s, this.t);
        }
      }
      if (this.action === 2 || this.action === 3) {
        const pj = this.j, pk = this.k;
        const nextFx = this.fx + this.vx, nextFy = this.fy + this.vy;
        const nextJ = Math.floor(nextFx / 300), nextK = Math.floor(nextFy / 300);
        const crossesTile = nextJ !== pj || nextK !== pk;
        const blocked = crossesTile && (
          nextJ <= 0 || nextK <= 0 || nextJ >= this.world.w - 1 || nextK >= this.world.h - 1
          || movementBlocked(this.world, nextJ, nextK)
        );
        if (blocked) {
          this.hardStop();
        } else {
          this.fx = nextFx; this.fy = nextFy;
          this.j = nextJ; this.k = nextK;
          if (this.action === 2 && (this.j !== pj || this.k !== pk)) {
            this.recomputeSpeed();
            this.world.onTileEnter?.(this);
          }
        }
      }
    }

    // 7. 行走动画
    if (this.action === 2 || this.action === 3) {
      const dur = (this.type === 2 || this.type === 3 || this.type === 4) ? 2 : 1;
      this.animTimer++;
      if (this.animTimer >= dur) {
        this.animTimer = 0;
        const table = this.type === 9 ? WALK_M2 : this.type === 3 ? WALK_M1 : WALK_M0;
        const seq = table[this.dir];
        this.walkIdx = (this.walkIdx + 1) % seq.length;
        this.animFrame = seq[this.walkIdx];
      }
    } else if (this.action === 0) {
      this.animFrame = this.type === 9 ? 0 : this.dir * 3;
    }
  }
}

export function walkTable(type) {
  return type === 9 ? WALK_M2 : type === 3 ? WALK_M1 : WALK_M0;
}