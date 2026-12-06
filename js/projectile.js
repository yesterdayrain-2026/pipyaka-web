import { DIR_DX, DIR_DY } from './const.js';
import { tileBlocked } from './world.js';
import { explode } from './explosion.js';
import { addSpark } from './fx.js';

const HOMING = new Set([0, 1, 12]);
const BOUNCE = new Set([5, 6]);

// 弹体 = 原版 class c 的水平/垂直分离物理（docs/18/04 §2）
export class Proj {
  constructor(state, owner, w, dir, opts = {}) {
    this.state = state;
    this.owner = owner;
    this.w = w;                 // values.weapons 条目
    this.id = w.id;
    this.dir = dir;
    this.fx = owner.fx; this.fy = owner.fy;
    this.e = 0;
    this.pendingLaunch = this.id === 0 || this.id === 1 || this.id === 12;
    this.launched = !this.pendingLaunch;
    this.verticalActive = !this.pendingLaunch;
    this.placedTile = { x: owner.j, y: owner.k };
    this.ownerLeft = false;
    this.vz = this.pendingLaunch ? 0 : (typeof w.vz === 'number' ? w.vz : Math.floor(Math.random() * 5) * 10);
    let v0 = typeof w.v0 === 'number' ? w.v0 : 60;
    if (w.v0 && w.v0.formula) {
      const dist = opts.range ?? 5;
      v0 = Math.max(2, Math.min(9, dist)) * 6;
    }
    this.vx = this.pendingLaunch ? 0 : DIR_DX[dir] * v0;
    this.vy = this.pendingLaunch ? 0 : DIR_DY[dir] * v0;
    this.grav = 3;
    this.q = opts.damage;       // 伤害累加器（弹跳 +30）
    // 原版 id9 飞行无时限：250 是爆炸后毒云 aj.f49a 的寿命，不是弹体引信。
    // 弹体 f536n 递减受 f533h(已爆炸)门控，飞行阶段永不递减。
    this.fuse = this.id === 9 ? -1 : w.fuseTicks;
    this.bounces = 0;
    this.armed = false;
    this.target = null;
    this.lockTick = 0;
    this.frame = typeof w.frame.start === 'number' ? w.frame.start : Math.floor(Math.random() * w.frame.n);
    this.spin = 0;
    this.dead = false;
    this.grounded = false;
    this.path = opts.path || null;
    this.pathIndex = 0;
    this.detonateNextTick = false;
    this.centerAlign = false;
    this.kickReady = (state.clock || 0) + 10;   // 炸弹/西瓜放下后短暂不可被自己立刻踢回
  }

  get px() { return this.fx / 10; }
  get py() { return this.fy / 10; }

  detonate(x, y, half) {
    if (this.dead) return;
    this.dead = true;
    const ex = this.w.explosion;
    if (this.id === 9) {
      // 原版 case3 爆炸：aj 不创建任何精灵（云永远不可见），仅设置 250 tick 引信 + 初始目标。
      // 命中人时 f531c=被命中者 → 云跟随；撞墙/落地时 f531c=null → 云固定 + 地面袜影(bp粒子)。
      const target = this.target || null;
      this.state.dots.push({
        x, y, ticks: ex.durationTicks || 250, dmg: (this.predicted || this.ghost) ? 0 : this.q,
        team: this.owner.team, owner: this.owner, target,
        radius: ex.radius,       // d=2 → 遍历 -1..1 的 3×3 九宫格
        sockShadow: !target,     // 无目标才在爆心生成 bp 绿云袜影
        puffTimer: 0,
      });
      if (!target) {
        // f531c==null 时在爆心生成 bp 袜影：items/sock.png 静止 + 每 20 tick 喷绿云粒。
        this.state.craters.push({ x, y, sheet: 'items/sock.png', fw: 28, fh: 18, frame: Math.floor(Math.random() * 3), life: 250 });
      }
      return;
    }
    const radius = half && ex.radiusAfterFlight ? ex.radiusAfterFlight : ex.radius;
    // 客端本地模拟的弹体（自己扔的 predicted / 别人扔的 ghost）只做视觉/音效，伤害由主机权威结算。
    const ghost = this.predicted || this.ghost;
    const dmg = ghost ? 0 : (half ? Math.floor(this.q / 2) : this.q);
    const fxBefore = ghost ? this.state.fx.length : 0;
    explode(this.state, x, y, ex.type, radius, dmg, {
      brick: this.id === 2,
      team: this.owner.team,
      owner: this.owner,
      includeOwner: [0, 1, 5, 6, 12].includes(this.id),
      stun: this.w.stun ? this.w.stun.base + this.w.stun.perLevel * (this.state.upgrades[this.w.stun.upgradeIdx] || 0) : 0,
      weaponId: this.id,
      height: this.e / 10,
      replicated: true,   // 客端也拿着这颗弹的出生事件，会自己炸，不需要主机再广播一次特效
    });
    // 本地模拟的爆炸粒子打上 local 标记：快照不会把它们冲掉。
    if (ghost) for (let i = fxBefore; i < this.state.fx.length; i++) this.state.fx[i].local = true;
  }

  // 原版地面炸弹/西瓜可被角色踢飞：同格角色按其朝向重新赋予水平速度。
  tryKick(clock) {
    if (this.dead || clock < this.kickReady) return;
    // bq.a(byte,az) 开头 f537b=true 直接 return：踢飞/发射过一次后不能再改向。
    if (this.launched) return;
    const tx = Math.floor(this.fx / 300), ty = Math.floor(this.fy / 300);
    for (const e of this.state.entities) {
      // 原版 a(az) 排除 f530a（主人）自己，只能由别人靠近触发。
      if (e.dead || e === this.owner || e.j !== tx || e.k !== ty) continue;
      this.dir = e.dir;
      const speed = this.w.launchSpeed ?? (typeof this.w.v0 === 'number' ? this.w.v0 : 60);
      this.vx = DIR_DX[this.dir] * speed;
      this.vy = DIR_DY[this.dir] * speed;
      this.vz = Math.max(this.vz, 20);
      this.pendingLaunch = false;
      this.launched = true;
      this.verticalActive = true;
      this.armed = true;
      this.kickReady = clock + 8;
      return;
    }
  }

  tick(clock) {
    if (this.dead) return;
    if (this.detonateNextTick) { this.detonate(this.px, this.py, false); return; }
    const world = this.state.world;
    if (this.id === 12) this.tryKick(clock);

    // 西瓜/炸弹先放在脚下；只有主人离开后返回，或近距离目标靠近时才发射。
    if (this.pendingLaunch && this.owner) {
      if (this.owner.j !== this.placedTile.x || this.owner.k !== this.placedTile.y) this.ownerLeft = true;
      const nearby = this.state.entities.find(e => !e.dead && e !== this.owner && Math.hypot(e.fx - this.fx, e.fy - this.fy) < 200);
      const returned = this.owner.j === this.placedTile.x && this.owner.k === this.placedTile.y;
      if ((this.ownerLeft && returned) || nearby) {
        this.dir = this.owner.action === 3 ? this.owner.knockDir : this.owner.dir;
        const speed = this.w.launchSpeed ?? (typeof this.w.v0 === 'number' ? this.w.v0 : 100);
        this.vx = DIR_DX[this.dir] * speed;
        this.vy = DIR_DY[this.dir] * speed;
        this.vz = this.w.launchHeight === 'rand(5)*10'
          ? Math.floor(Math.random() * 5) * 10
          : (this.w.launchVz ?? (typeof this.w.vz === 'number' ? this.w.vz : 30));
        this.pendingLaunch = false;
        this.launched = true;
        this.verticalActive = true;
        return;
      }
      if (this.fuse > 0) {
        this.fuse--;
        if (this.fuse <= 0) { this.detonate(this.px, this.py, false); return; }
      }
    }
    if (!this.launched) return;

    if (this.centerAlign && BOUNCE.has(this.id)) {
      const cx = Math.floor(this.fx / 300) * 300 + 150;
      const cy = Math.floor(this.fy / 300) * 300 + 150;
      if (Math.abs(this.vy) > Math.abs(this.vx)) {
        if (this.fx > cx) this.fx -= 5; else if (this.fx < cx) this.fx += 5;
        if (this.fx === cx) this.centerAlign = false;
      } else {
        if (this.fy > cy) this.fy -= 5; else if (this.fy < cy) this.fy += 5;
        if (this.fy === cy) this.centerAlign = false;
      }
    }

    // 垂直
    this.vz -= this.grav;
    this.e += this.vz;
    const landed = this.e <= 0;
    if (landed) { this.e = 0; }

    // 原版 c.mo30a：普通抛射全程摩擦；菠萝/炸弹仅接近地面时摩擦。
    const groundFrictionOnly = this.id === 7 || this.id === 8 || this.id === 12;
    if (!groundFrictionOnly || this.e < 15) {
      const f = this.w.frictionPct || 0;
      this.vx -= Math.trunc(this.vx * f / 100);
      this.vy -= Math.trunc(this.vy * f / 100);
      if (Math.abs(this.vx) <= 10) this.vx = 0;
      if (Math.abs(this.vy) <= 10) this.vy = 0;
    }

    // 撞墙（按轴反射/回退）
    const nx = this.fx + this.vx, ny = this.fy + this.vy;
    const tx = Math.floor(nx / 300), ty = Math.floor(ny / 300);
    const hitX = this.vx !== 0 && tileBlocked(world, tx, Math.floor(this.fy / 300));
    const hitY = this.vy !== 0 && tileBlocked(world, Math.floor(this.fx / 300), ty);
    const wallHit = hitX || hitY;
    // 原版 bq 对弹力瓜每 tick 的“撞墙或落地”只加一次伤害；bounceContactCap=null 表示无次数上限。
    if (BOUNCE.has(this.id) && (wallHit || landed)) {
      this.q += this.w.bounceDamagePerContact ?? 30;
    }
    if (wallHit) {
      if (this.id === 7 || this.id === 8) {
        this.fx = nx; this.fy = ny;
      } else if (this.id === 12) {
        // 炸弹撞墙后停在原地，继续垂直运动并等待引信。
      } else if (BOUNCE.has(this.id)) {
        // c.a()：两轴整拍回退，命中轴反射，再由 bq 做 1/3 速度补偿。
        this.fx -= this.vx;
        this.fy -= this.vy;
        if (hitX) this.vx = -this.vx;
        if (hitY) this.vy = -this.vy;
        this.fx += hitX ? Math.trunc(this.vx / 3) : 0;
        this.fy += hitY ? Math.trunc(this.vy / 3) : 0;
        this.centerAlign = true;
        this.bounces++;
        if (this.path && this.pathIndex < this.path.length) {
          this.dir = this.path[this.pathIndex++];
          const speed = Math.abs(this.w.v0);
          this.vx = DIR_DX[this.dir] * speed;
          this.vy = DIR_DY[this.dir] * speed;
          if (this.pathIndex >= this.path.length || !this.armed) this.detonateNextTick = true;
        } else {
          this.detonate(this.px, this.py, false);
          return;
        }
      } else {
        if (this.id === 9) { this.vx = 0; this.vy = 0; }
        this.detonateNextTick = true;
        return;
      }
    } else {
      this.fx = nx; this.fy = ny;
    }

    // 落地分支
    if (landed) {
      if (BOUNCE.has(this.id)) {
        this.e = 0;
        this.vz = 35;                       // bq 落地后固定重置垂直速度 35
        this.bounces++;
        this.grounded = false;
      } else if (this.id === 0 || this.id === 1 || this.id === 12) {
        this.e = 0;
        this.vz = Math.trunc((-this.vz) * (this.w.bouncePct || 1) / 100);
        this.grounded = false;
      } else if (this.id === 7 || this.id === 8) {
        this.e = 0;
        this.vz = 0;
        this.detonateNextTick = true;
      } else if (this.id === 9) {
        // 原版 bq：撞墙或落地都立即在当前格爆炸生成毒云（f531c 保持命中目标或 null）。
        this.e = 0;
        this.detonate(this.px, this.py, false);
        return;
      } else if (this.vz <= 0) {
        if (this.w.explosion.radiusAfterFlight) { this.detonate(this.px, this.py, true); return; }
        if (this.w.kind === 'fuse') { this.grounded = true; this.vz = 0; }
        else { this.detonate(this.px, this.py, false); return; }
      }
    } else {
      this.grounded = false;
    }

    // 引信只在武装后递减；贴墙未武装的炸弹会一直等待。
    // id12 的 fuseFromPlacement=true：从放置那刻开始计时，不等离开主人。
    if ((this.armed || this.id === 12) && this.fuse > 0) {
      this.fuse--;
      if (this.fuse <= 0) { this.detonate(this.px, this.py, false); return; }
    }

    // 武装：离投掷者 ≥20px 后开始命中/追踪判定
    if (!this.armed) {
      const tileChanged = this.owner.j !== Math.floor(this.fx / 300) || this.owner.k !== Math.floor(this.fy / 300);
      if (tileChanged && Math.hypot(this.fx - this.owner.fx, this.fy - this.owner.fy) >= 200) this.armed = true;
    }
    if (this.armed) {
      // 菠萝只靠墙/落地引爆，原版物理分支明确跳过实体直击与追踪。
      // 炸弹 id12 是引信弹，只能被踢/等引信，不应贴到角色就秒爆。
      if (this.id !== 7 && this.id !== 8 && this.id !== 12) {
        for (const e of this.state.entities) {
          if (e.dead || e === this.owner) continue;
          // 原版命中选目标不按队伍过滤（az.a(...,2,null) 只按模式/存活过滤），
          // 同队可被选为云目标，但云伤害阶段会跳过同队扣血。
          if (this.id !== 9 && e.team === this.owner.team) continue;
          if (Math.hypot(e.fx - this.fx, e.fy - this.fy) <= 200) {
            if (this.id === 9) this.target = e;   // f531c = 被命中者 → 云跟随
            this.detonate(this.px, this.py, false);
            return;
          }
        }
      }
      // 追踪：每 2 tick 重锁最近目标，<20px 引爆、>=20px 脱锁，不转向。
      if (this.id !== 12 && HOMING.has(this.id) && clock % 2 === 0) {
        let best = null, bd = 1e9;
        for (const e of this.state.entities) {
          if (e.dead || e === this.owner || e.team === this.owner.team) continue;
          const d = Math.hypot(e.fx - this.fx, e.fy - this.fy);
          if (d < bd) { bd = d; best = e; }
        }
        this.target = best;
        if (best && bd < 200) {
          this.detonate(this.px, this.py, false);
          return;
        }
        if (!best || bd >= 200) this.target = null;
      }
    }

    // 旋转帧
    this.spin++;
    if (this.spin >= 2) {
      this.spin = 0;
      this.frame = this.w.frame.start === 'rand' ? this.frame : (this.frame + 1) % this.w.frame.n;
    }
  }
}

// 陷阱（香蕉皮/耙子/地雷）：放置于格，踩中触发
export class Trap {
  constructor(state, owner, w, x, y, damage) {
    this.state = state; this.owner = owner; this.w = w; this.id = w.id;
    this.x = x; this.y = y;
    this.damage = damage;
    this.frame = w.id === 11 ? 0 : Math.floor(Math.random() * w.frame.n);
    this.dead = false;
    this.dir = owner?.dir ?? 0;
    this.armed = !owner;
    this.cooldown = -1;
    this.triggered = false;
    this.durability = w.id === 11 ? 3 + (state.upgrades[7] || 0) : 0;
    this.age = 0;
  }
  tick() {
    if (this.dead) return;
    if (this.id === 11) {
      this.tickRake();
      return;
    }
    if (!this.armed) {
      if (this.owner && (this.owner.j !== this.x || this.owner.k !== this.y)) this.armed = true;
      else return;
    }
    for (const e of this.state.entities) {
      const entering = e.action === 2 && e.s === this.x && e.t === this.y;
      if (e.dead || (!entering && (e.j !== this.x || e.k !== this.y))) continue;
      if (this.id !== 10 && this.id !== 13 && (e === this.owner || e.team === this.owner.team)) continue;
      if (e.type === 2 || (this.id !== 10 && (e.air || e.e > 0))) continue;
      this.dead = true;
      if (this.id === 10) {
        const surface = this.state.world.trails?.[e.j]?.[e.k] ?? 0;
        const level = surface > 0 && surface <= 16 ? 3 : 0;
        e.startKnock(e.dir, 6, false, false, {
          speed: 80 + 10 * level, slide: true,
          wallDamage: 15, wallStun: 50, enemyOnly: true,
        });
        this.state.sfx?.('boink');
      } else {
        explode(this.state, this.x * 30 + 15, this.y * 30 + 15, this.w.explosion.type, this.w.explosion.radius, this.damage, {
          team: this.owner.team, owner: this.owner, includeOwner: this.id === 13,
        });
      }
      return;
    }
  }
  tickRake() {
    if (!this.owner) return;
    this.age++;
    const idle = [12, 11, 10, 9, 8, 7, 6, 5, 4, 6, 6, 6, 5, 4];
    if (!this.triggered) this.frame = this.age < 5 ? this.frame : idle[Math.floor((this.age - 5) / 4) % idle.length];
    const occupied = () => this.state.entities.some(e => !e.dead && e.j === this.x && e.k === this.y);
    if (!this.armed) {
      if (this.owner && (this.owner.j !== this.x || this.owner.k !== this.y)) this.armed = true;
      return;
    }
    if (this.triggered) {
      if (occupied()) return;
      this.triggered = false;
      this.cooldown = -1;
      return;
    }
    const target = this.state.entities.find(e => !e.dead && e.stepped && e.e < 20 && e.j === this.x && e.k === this.y);
    if (!target) return;
    let damage = this.damage;
    if (target.team === this.owner.team) damage = Math.floor(damage / 2);
    if (target.type === 2 || target.e >= 20) damage = target.hp;
    this.cooldown = target.type === 2 ? 0 : -1;
    this.durability--;
    if (this.durability <= 0 || target.type === 2 || target.e >= 20) this.dead = true;
    this.triggered = true;
    this.frame = 10;
    explode(this.state, this.x * 30 + 15, this.y * 30 + 15, this.w.explosion.type, Math.max(1, this.w.explosion.radius), damage);
    this.state.sfx?.('rake');
  }
}

// 客端只跑毒云的"长相"：袜影按主机同步过来的 puffTimer 继续喷绿云粒，不结算伤害。
// 云本身永不绘制，所以客机缺的不是伤害判定，而是这层冒泡的粒子。
export function tickDotVisuals(state) {
  for (const d of state.dots) {
    if (!d.sockShadow || typeof d.puffTimer !== 'number') continue;
    d.puffTimer--;
    if (d.puffTimer > 0) continue;
    state.fx.push({
      kind: 'cloud', x: d.x + (Math.random() * 20 - 10), y: d.y + (Math.random() * 12 - 6),
      sheet: 'fx/cloud_green_medium.png', fw: 30, fh: 30,
      age: 0, hold: 15 + Math.floor(Math.random() * 26), frame: 4,
    });
    d.puffTimer = 20;
  }
}

export function updateProjectiles(state, clock) {
  for (const p of state.projs) p.tick(clock);
  state.projs = state.projs.filter(p => !p.dead);
  for (const t of state.traps) t.tick();
  state.traps = state.traps.filter(t => !t.dead);
  // 原版 aj.mo30a type3 静默毒云逐 tick：
  //  1) f49a--；2) 有目标则跟随其格中心，目标死亡立即销毁、腾空则本 tick 不结算；
  //  3) 引信 <0 销毁；4) 9 格范围内给"未灼烧"的实体建立灼烧状态（6 参入口），
  //     不直接扣血；5) 云本身永不绘制，无目标的 bp 袜影每 20 tick 喷绿云粒。
  for (const d of state.dots) {
    if (d.sockShadow) {
      d.puffTimer--;
      if (d.puffTimer <= 0) {
        state.fx.push({
          kind: 'cloud', x: d.x + (Math.random() * 20 - 10), y: d.y + (Math.random() * 12 - 6),
          sheet: 'fx/cloud_green_medium.png', fw: 30, fh: 30,
          age: 0, hold: 15 + Math.floor(Math.random() * 26), frame: 4,
        });
        d.puffTimer = 20;   // bp period = 20 tick
      }
    }
    if (d.target) {
      if (d.target.dead) { d.ticks = -1; continue; }
      // 跟随目标格中心 (j*30+15, k*30+15)，不是像素中心。
      d.x = d.target.j * 30 + 15;
      d.y = d.target.k * 30 + 15;
      if (d.target.e >= 20) continue;   // 目标腾空：云保留但不结算伤害
    }
    d.ticks--;
    if (d.ticks < 0) { d.ticks = -1; continue; }

    const cx = Math.floor(d.x / 30), cy = Math.floor(d.y / 30);
    const radius = Math.max(1, Math.floor(d.radius));  // d=2 → 遍历 [-1,1]，但 |dx|+|dy|<=2 恒成立
    for (let dy = -(radius - 1); dy < radius; dy++) {
      for (let dx = -(radius - 1); dx < radius; dx++) {
        if (Math.abs(dx) + Math.abs(dy) > radius) continue;
        const x = cx + dx, y = cy + dy;
        if (x < 0 || y < 0 || x >= state.world.w || y >= state.world.h) continue;
        // 该格需有实体占位（az.f107a != 0）。墙不阻止云（毒气穿透），由实体过滤决定。
        for (const e of state.entities) {
          if (e.dead || e.j !== x || e.k !== y) continue;
          if (e === d.owner) continue;             // owner 永不伤自己
          if (e.burning) continue;                  // f124c：已灼烧则不重建预算
          if (e.type === 2 || e.type === 4) continue;  // slonyaka/炮台免疫（6 参入口 d==4 直接返回）
          if (e.e >= 20) continue;                  // 腾空实体不结算（az.a(...,2,null) 过滤）
          const direct = e === d.target;
          const sameTeam = e.team === d.owner.team; // 非直击同队 → 挂状态但不扣血
          // 单人模式下只有 owner 自己被排除；团队模式按队伍号进一步过滤。
          e.applyBurn(d.dmg, d.owner.team, 9, direct, sameTeam && !direct);
        }
      }
    }
  }
  state.dots = state.dots.filter(d => d.ticks >= 0);
}

// ---- 特殊弹体 -4/-5/-6（docs/06 §2.4）----
const SPECIAL_W = {
  '-4': { asset: 'weapons/np/spittle_gum.png', frame: { w: 15, h: 15, n: 4, start: 0 } },
  '-5': { asset: 'weapons/np/cannon_core.png', frame: { w: 30, h: 30, n: 4, start: 0 } },
  '-6': { asset: 'weapons/np/rocket.png', frame: { w: 18, h: 18, n: 1, start: 0 } },
};

export class SpecialProj {
  constructor(state, owner, kind, dir, target) {
    this.state = state; this.owner = owner; this.id = kind;
    this.w = SPECIAL_W[String(kind)];
    this.dir = dir;
    this.fx = owner.fx; this.fy = owner.fy;
    this.e = 0; this.dead = false; this.frame = 0;
    this.target = target;
    if (kind === -4) { this.vx = DIR_DX[dir] * 150; this.vy = DIR_DY[dir] * 150; this.vz = 20; this.dmg = 5; this.radius = 0; this.type = 2; }
    if (kind === -5) { this.vx = DIR_DX[dir] * 100; this.vy = DIR_DY[dir] * 100; this.vz = 30; this.dmg = 30; this.radius = 2; this.type = 4; this.trail = []; }
    if (kind === -6) { this.vx = 0; this.vy = 0; this.vz = 60; this.dmg = 45; this.radius = 3; this.type = 6; this.phase = 0; }
    this.grav = 3;
  }
  get px() { return this.fx / 10; }
  get py() { return this.fy / 10; }
  boom() {
    this.dead = true;
    const dmg = this.ghost ? 0 : this.dmg;
    if (this.id === -4) {
      // 原版 default 爆炸：无精灵/音效/弹坑，伤害环钳为 1 格。
      explode(this.state, this.px, this.py, 0, 1, dmg, { team: this.owner.team, height: this.e / 10, replicated: true });
      return;
    }
    // -6（火箭兵的空袭弹）在主机上追着主机本地玩家走，客端没法复算出同一个落点，
    // 所以这一种不标 replicated：由主机广播一条爆炸事件过去。
    explode(this.state, this.px, this.py, this.type, this.radius, dmg, {
      silent: this.id === -5, team: this.owner.team, weaponId: this.id,
      height: this.e / 10, replicated: this.id !== -6,
    });
  }
  tick(clock) {
    if (this.dead) return;
    const world = this.state.world;
    if (this.id === -6) {
      if (this.phase === 0) {
        // 原版 -6：从火箭兵脚下垂直上升，f603e 从 60 每 tick -3；
        // 速度降到 <=10 时瞬移到玩家上方，再以 -20 落下。
        this.vz -= 3;
        this.e += this.vz;
        if (this.vz <= 10) {
          this.phase = 1;
          addSpark(this.state, this.px, this.py);
          const p = this.state.player;
          this.fx = p.fx; this.fy = p.fy;
          this.e = 300;
          this.vz = -20; this.frame = 1;
        }
        return;
      }
      this.e += this.vz;
      if (this.e <= 0) { this.e = 0; this.boom(); }
      return;
    }
    this.vz -= this.grav; this.e += this.vz;
    if (this.id === -4 || this.e < 15) {
      const friction = this.id === -4 ? 5 : 100;
      this.vx -= Math.trunc(this.vx * friction / 100);
      this.vy -= Math.trunc(this.vy * friction / 100);
      if (Math.abs(this.vx) <= 10) this.vx = 0;
      if (Math.abs(this.vy) <= 10) this.vy = 0;
    }
    const nx = this.fx + this.vx, ny = this.fy + this.vy;
    if (tileBlocked(world, Math.floor(nx / 300), Math.floor(ny / 300))) { this.boom(); return; }
    this.fx = nx; this.fy = ny;
    if (this.id === -5) {
      this.trail.push({ x: this.px, y: this.py, age: 0 });
      if (this.trail.length > 30) this.trail.shift();
      for (const t of this.trail) t.age++;
    }
    if (this.e <= 0) { this.boom(); return; }
    for (const e of this.state.entities) {
      if (e.dead || e === this.owner) continue;
      if (Math.hypot(e.fx - this.fx, e.fy - this.fy) <= 200) { this.boom(); return; }
    }
  }
}