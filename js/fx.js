import { img } from './assets.js';
import { tileBlocked } from './world.js';

// 原版 aj.java:320-334 击飞碎片（javap aj.txt:1770-1807 逐指令核实）：
//   iA4 = (radius格 - 格距) * (100/radius格)   ← Java 整数除法
//   vx = trunc(trunc(iA4 * trunc(dx*100/dist)/100) * 1000 / mass)
//   c.a(vx, vy, 0)：覆盖赋值、第三参 0 → 不进入空中态、vz 恒 0。
// 击飞强度只与相对位置和碎片质量有关，与爆炸伤害无关。
export function knockDebris(state, x, y, radius) {
  const R = Math.max(1, Math.floor(radius));
  const cx = Math.floor(x / 30), cy = Math.floor(y / 30);
  for (const f of state.fx) {
    if (f.kind !== 'debris' || f.dead || !f.knockable) continue;
    const tileDist = Math.hypot(Math.floor(f.x / 30) - cx, Math.floor(f.y / 30) - cy);
    const strength = R - tileDist;
    if (strength <= 0) continue;                       // 半径外不推
    const iA4 = strength * Math.floor(100 / R);         // 整数除法
    const dx = (f.x - x) * 10, dy = (f.y - y) * 10;     // 爆心与碎片都换算到定点 1/10px
    let dist = Math.hypot(dx, dy);
    if (dist === 0) dist = 10;                          // 原版重合时置 10
    const ux = Math.trunc(iA4 * Math.trunc(dx * 100 / dist) / 100);
    const uy = Math.trunc(iA4 * Math.trunc(dy * 100 / dist) / 100);
    f.vx = Math.trunc(ux * 1000 / f.mass);              // 覆盖，不累加
    f.vy = Math.trunc(uy * 1000 / f.mass);
    f.vz = 0; f.e = 0; f.airborne = false; f.active = true;  // 第三参 0：贴地滑行
  }
}

// 爆炸贴图表（bi.java 实际加载参数；帧尺寸由图宽/帧宽实测）。
const EXPL = {
  1: { sheet: 'weapons/melon_explosion.png', fw: 60, fh: 60, n: 11 },
  2: { sheet: 'weapons/brick_explosion.png', fw: 45, fh: 45, n: 12 },  // 修正：bi.java:2857 = 45×45
  4: { sheet: 'weapons/bomb_explosion.png', fw: 60, fh: 60, n: 9 },
  5: { sheet: 'weapons/ananas_exploding.png', fw: 60, fh: 60, n: 6 },
  6: { sheet: 'weapons/bomb_explosion.png', fw: 60, fh: 60, n: 9 },   // 修正：地雷走炸弹爆炸贴图（aj case4/6）
  7: { sheet: 'weapons/ananas_exploding_hard.png', fw: 60, fh: 60, n: 6 },
  8: { sheet: 'weapons/melon_explosion_hard.png', fw: 60, fh: 60, n: 11 },
};
const CRATER = {
  melon: { sheet: 'weapons/melon_crater.png', fw: 35, fh: 35, n: 3 },
  bomb: { sheet: 'weapons/bomb_crater.png', fw: 40, fh: 40, n: 2 },
};
const PARTS = {
  melon: { sheet: 'weapons/melon_parts.png', fw: 20, fh: 20, n: 10 },
  melonHard: { sheet: 'weapons/melon_parts_hard.png', fw: 20, fh: 20, n: 10 },
  pineapple: { sheet: 'weapons/ananas_parts.png', fw: 26, fh: 26, n: 7 },
  pineappleHard: { sheet: 'weapons/ananas_parts_hard.png', fw: 26, fh: 26, n: 7 },
  bomb: { sheet: 'weapons/bomb_parts.png', fw: 22, fh: 22, n: 8 },
};

const FLASH_SEQ = [3, 2, 1, 0, 0, 0, 0, 1, 2, 3, 3];

const DEATH_SPECS = {
  0: {
    explosion: { sheet: 'chars/death/pipyaka_explosion.png', fw: 60, fh: 60, n: 9 },
    parts: { sheet: 'chars/death/pipyaka_parts.png', fw: 23, fh: 23, n: 5 },
    skulls: { sheet: 'chars/death/pipyaka_skulls.png', fw: 40, fh: 34, n: 4 },
    corpse: { sheet: 'chars/death/pipyaka_tortilla.png', fw: 36, fh: 36, n: 1 },
  },
  1: {
    explosion: { sheet: 'chars/death/bombaka_flow.png', fw: 30, fh: 30, n: 12 },
    parts: { sheet: 'chars/death/bombaka_parts.png', fw: 22, fh: 22, n: 3 },
    skulls: { sheet: 'chars/death/bombaka_skulls.png', fw: 30, fh: 30, n: 4 },
  },
  3: {
    parts: { sheet: 'chars/death/ulityaka_shell.png', fw: 25, fh: 25, n: 4 },
  },
  4: {
    explosion: { sheet: 'chars/death/cannon.png', fw: 54, fh: 54, n: 2 },
    parts: { sheet: 'chars/death/cannon_parts.png', fw: 23, fh: 23, n: 6 },
    corpse: { sheet: 'chars/death/cannon.png', fw: 54, fh: 54, n: 2 },
  },
  9: {
    explosion: { sheet: 'chars/death/spider_exploding.png', fw: 60, fh: 60, n: 6 },
  },
};
DEATH_SPECS[2] = DEATH_SPECS[1];
DEATH_SPECS[5] = DEATH_SPECS[1];
DEATH_SPECS[6] = DEATH_SPECS[1];
DEATH_SPECS[7] = DEATH_SPECS[1];
DEATH_SPECS[8] = DEATH_SPECS[1];

function deathPart(state, spec, x, y, vx, vy, life = 25) {
  state.fx.push({
    kind: 'debris', sheet: spec.sheet, fw: spec.fw, fh: spec.fh,
    frame: Math.floor(Math.random() * spec.n), x, y, life,
    mass: 400, knockable: false, active: true, airborne: false,
    vx, vy, vz: 0, e: 0, bouncePct: 80, frictionPct: 10, gravity: 3,
  });
}

export function addDeathFx(state, e) {
  const spec = DEATH_SPECS[e.type];
  if (!spec) return;
  const x = e.px, y = e.py;
  if (spec.explosion) {
    state.fx.push({
      kind: 'expl', ...spec.explosion, frame: 0,
      seq: Array.from({ length: spec.explosion.n }, (_, i) => i),
      frameDelay: 3, x, y: y - 10,
    });
  }
  if (spec.parts) {
    if (e.type === 4) {
      for (let i = 0; i < 6; i++) {
        const angle = i * Math.PI * 2 / 5;
        const distance = 5 + Math.random() * 30;
        deathPart(state, spec.parts,
          x + Math.cos(angle) * distance, y + Math.sin(angle) * distance,
          (Math.random() * 10 - Math.random() * 10) * 10,
          (Math.random() * 10 - Math.random() * 10) * 10);
      }
    } else if (e.type === 3) {
      deathPart(state, spec.parts, x, y,
        (Math.random() * 5 - Math.random() * 5) * 50,
        (Math.random() * 5 - Math.random() * 5) * 50, 125);
    } else {
      deathPart(state, spec.parts, x - 8, y + 4, -50, 0);
      deathPart(state, spec.parts, x + 7, y + 4, 50, 0);
    }
  }
  if (spec.skulls) {
    state.fx.push({
      kind: 'skull', ...spec.skulls, frame: Math.floor(Math.random() * spec.skulls.n),
      x, y, vx: 0, vy: -10, life: 25, maxLife: 25,
    });
  }
  if (spec.corpse) {
    state.craters.push({
      x, y: y + 4, ...spec.corpse,
      frame: Math.floor(Math.random() * spec.corpse.n), life: 200,
    });
  }
}

// 原版 bi.a(c,boolean)（bi.java:1042-1072）在精灵入格时按当前物理精灵数缩短寿命：
//   i3=(当前数*100)/be.Z（be.Z=16，be.java:284/bi.java:2687）；
//   i4=寿命-(寿命*i3)/100，i3>120 时下限 3，否则下限 15。
// 原版只对恰好等于 be.ac/ad/ae（100/200/300）的寿命生效。
export function crowdAdjustLife(debrisCount, life) {
  if (!debrisCount || ![100, 200, 300].includes(life)) return life;
  const ratio = Math.floor(debrisCount * 100 / 16);
  const shortened = life - Math.floor(life * ratio / 100);
  return Math.max(ratio > 120 ? 3 : 15, shortened);
}

// 原版 aj.mo30a 碎片：type 1/4/5/7/8 才生成，数量 4（炸弹 2）。
// 帧：主范围 [5, g-1]；约 50% 概率覆盖为 [0,4]（最多 3 块）；菠萝 ≤1 帧有特判。
// 寿命：rand(5)!=0 → 250+rand(100)，否则 200。生成后静止（可被后续爆炸击飞）。
function partSpecForType(type) {
  switch (type) {
    case 1: return { key: 'melon', last: 9 };
    case 8: return { key: 'melonHard', last: 9 };
    case 5: return { key: 'pineapple', last: 6 };
    case 7: return { key: 'pineappleHard', last: 6 };
    case 4: return { key: 'bomb', last: 7 };
    default: return null;
  }
}

export function addExplosionFx(state, x, y, type, weaponId, height = 0) {
  const spec = EXPL[type];
  if (spec) state.fx.push({ kind: 'expl', x, y: y - height, ...spec, frame: 0 });

  // 碎片按爆炸 type 决定（aj.java:182），不是按武器 id；-5 炮弹走 type4、同样出残片。
  const ps = partSpecForType(type);
  if (ps) {
    const part = PARTS[ps.key];
    const count = type === 4 ? 2 : 4;
    let smallUsed = 0, smallSeen = false;
    for (let i = 0; i < count; i++) {
      const angle = (Math.PI * 2) * i / count;
      const distance = 5 + Math.random() * 30;    // 原版 5 + rand(30) → 5..34（含端点）
      let frame = 5 + Math.floor(Math.random() * (part.n - 5));
      if (smallUsed < 3 && Math.floor(Math.random() * 2) === 0) {
        frame = Math.floor(Math.random() * 5);
        smallUsed++;
      }
      if (frame <= 1 && (type === 5 || type === 7)) {
        if (smallSeen) frame = 2 + Math.floor(Math.random() * 5); else smallSeen = true;
      }
      const rawLife = Math.floor(Math.random() * 5) !== 0 ? 250 + Math.floor(Math.random() * 100) : 200;
      // 原版 bi.f341a.a(cVar,...) → bi.a(c,z)：入格前按当时已有精灵数缩短（bi.java:1049-1071）。
      const crowd = state.fx.reduce((n, f) => n + (f.kind === 'debris' && !f.dead ? 1 : 0), 0);
      const life = crowdAdjustLife(crowd, rawLife);
      // 原版 c.f593a(质量)：帧<5 → 700，否则 400；仅用于后续爆炸击飞的归一化。
      state.fx.push({
        kind: 'debris', x: x + Math.cos(angle) * distance, y: y + Math.sin(angle) * distance,
        ...part, frame, life,
        mass: frame < 5 ? 700 : 400,
        knockable: true, active: false, airborne: false,
        vx: 0, vy: 0, vz: 0, e: 0, bouncePct: 80, frictionPct: 10, gravity: 3,
      });
    }
  }

  // 弹坑（ae）：寿命固定 be.ad=200 tick。melon_crater / bomb_crater 由爆炸类型决定。
  const craterType = [0, 5, 3, 1, 4, 6].includes(weaponId) ? 'melon'
    : [12, 7, -6, -5, 8].includes(weaponId) ? 'bomb'
    : type === 4 ? 'bomb' : null;
  if (craterType) state.craters.push({ x, y, ...CRATER[craterType], frame: Math.floor(Math.random() * CRATER[craterType].n), life: 200 });

  // 闪光：西瓜系/菠萝系=红闪；炸弹/地雷=黄闪；砖块无闪光，仅一层 shadow_medium 帧2、y+8。
  if (type === 2) {
    state.fx.push({ kind: 'flash', x, y: y + 8, sheet: 'fx/shadows/shadow_medium.png', fw: 34, fh: 18, frame: 2, seq: [2] });
  } else {
    const flash = (type === 1 || type === 5 || type === 7 || type === 8) ? 'fx/flash_red.png' : 'fx/flash_yellow.png';
    state.fx.push({ kind: 'flash', x, y, sheet: flash, fw: 120, fh: 100, frame: 0, seq: FLASH_SEQ });
  }

  // 炸弹/地雷（type4/6）额外火焰：ba(bi.au=explosion_fire)，y-10，8 帧循环。
  if (type === 4 || type === 6) {
    state.fx.push({ kind: 'expl', x, y: y - 10, sheet: 'fx/explosion_fire.png', fw: 60, fh: 60, n: 8, frame: 0 });
  }
}

export function addSpark(state, x, y) {
  state.fx.push({ kind: 'expl', x, y, sheet: 'fx/spark.png', fw: 22, fh: 22, n: 5, frame: 0 });
}

// 原版 bi.java:3576-3591：寿命归零并不立即删除，离屏（mo27b）或出界（!c()）才清。
// 无相机环境（Node 测试）时不启用离屏判定，只判出界。
function debrisExpired(state, f) {
  if (f.life > 0) return false;
  const world = state.world;
  const tx = Math.floor(f.x / 30), ty = Math.floor(f.y / 30);
  if (!world || tx < 0 || ty < 0 || tx >= world.w || ty >= world.h) return true;
  const cam = state.cam;
  if (!cam) return false;
  const vw = state.viewW || 240, vh = state.viewH || 320;
  const sx = f.x - (cam.x + (cam.sx || 0)), sy = f.y - (cam.y + (cam.sy || 0));
  const hw = (f.fw || 20) / 2, hh = (f.fh || 20) / 2;
  return sx + hw < 0 || sx - hw > vw || sy + hh < 0 || sy - hh > vh;
}

export function updateFx(state) {
  for (const f of state.fx) {
    if (f.kind === 'debris') {
      // 原版 c.mo30a：击飞第三参=0 → c.i(空中)=false，整段重力/弹跳不执行。
      // 碎片是"贴地水平滑行"：每 tick 10% 摩擦，|v|<=10 归零即停，帧号固定不播动画。
      if (f.life > 0) f.life--;
      if (debrisExpired(state, f)) { f.dead = true; continue; }
      if (!f.active) continue;
      f.vx -= Math.trunc(f.vx * f.frictionPct / 100);
      f.vy -= Math.trunc(f.vy * f.frictionPct / 100);
      if (Math.abs(f.vx) <= 10) f.vx = 0;
      if (Math.abs(f.vy) <= 10) f.vy = 0;
      const world = state.world;
      const px = Math.floor(f.x / 30), py = Math.floor(f.y / 30);
      const nx = f.x + f.vx / 10, ny = f.y + f.vy / 10;
      const tx = Math.floor(nx / 30), ty = Math.floor(ny / 30);
      const crossed = tx !== px || ty !== py;
      if (crossed && world && tileBlocked(world, tx, ty)) {
        // 原版 c.java:220-276：仅跨格时判墙；命中轴按 80% 反弹，角点只回退不翻转。
        f.x -= f.vx / 10; f.y -= f.vy / 10;   // 回退一拍
        if (py === ty && tx !== px) f.vx = -Math.trunc(f.vx * f.bouncePct / 100);
        else if (px === tx && ty !== py) f.vy = -Math.trunc(f.vy * f.bouncePct / 100);
      } else {
        f.x = nx; f.y = ny;
      }
      if (f.vx === 0 && f.vy === 0) f.active = false;   // bi.java:3585：停止则 c.j=false
    } else if (f.kind === 'cloud') {
      f.age++;
      if (f.age < 20) f.frame = 4 + Math.floor(f.age / 5);
      else if (f.age < 20 + f.hold) f.frame = -1;
      else if (f.age < 30 + f.hold) f.frame = 7;
      else f.dead = true;
    } else if (f.kind === 'skull') {
      f.life--;
      f.y += (f.vy || 0) / 10;
      if (f.life <= 0) f.dead = true;
    } else if (f.seq) {
      f.age = (f.age || 0) + 1;
      if (!f.frameDelay || f.age % f.frameDelay === 0) {
        f.frame++;
        if (f.frame >= f.seq.length) f.dead = true;
      }
    } else {
      f.frame++;
      if (f.frame >= f.n) f.dead = true;
    }
  }
  // 原版 bi.java:3600-3611：带精灵的物理碎片总数超过 be.Z=16 时，
  // 按格子扫描顺序淘汰寿命已归零的碎片，直到回落到上限内；寿命未归零的不淘汰。
  let debrisCount = 0;
  for (const f of state.fx) if (f.kind === 'debris' && !f.dead) debrisCount++;
  if (debrisCount > 16) {
    for (const f of state.fx) {
      if (debrisCount <= 16) break;
      if (f.kind === 'debris' && !f.dead && f.life === 0) { f.dead = true; debrisCount--; }
    }
  }
  state.fx = state.fx.filter(f => !f.dead);
  for (const c of state.craters) if (Number.isFinite(c.life) && --c.life <= 0) c.dead = true;
  state.craters = state.craters.filter(c => !c.dead);
  if (state.craters.length > 60) state.craters.splice(0, state.craters.length - 60);
}

export function renderCraters(ctx, state, cx, cy) {
  for (const c of state.craters) {
    const im = img(c.sheet);
    if (im) ctx.drawImage(im, c.frame * c.fw, 0, c.fw, c.fh, Math.round(c.x - c.fw / 2 - cx), Math.round(c.y - c.fh / 2 - cy), c.fw, c.fh);
  }
}

export function renderDebris(ctx, state, cx, cy) {
  const debris = state.fx.filter(f => f.kind === 'debris').sort((a, b) => a.y - b.y);
  for (const f of debris) {
    const im = img(f.sheet);
    if (!im) continue;
    ctx.drawImage(im, f.frame * f.fw, 0, f.fw, f.fh, Math.round(f.x - f.fw / 2 - cx), Math.round(f.y - f.fh / 2 - cy), f.fw, f.fh);
  }
}

export function renderFx(ctx, state, cx, cy) {
  for (const f of state.fx) {
    if (f.kind === 'debris') continue;
    const im = img(f.sheet);
    if (!im) continue;
    const frame = f.seq ? f.seq[f.frame] : f.frame;
    if (frame < 0) continue;
    ctx.save();
    if (f.kind === 'cloud' && f.age >= 20 + f.hold) ctx.globalAlpha = Math.max(0, 1 - (f.age - 20 - f.hold) / 10);
    if (f.kind === 'skull') ctx.globalAlpha = Math.max(0, f.life / f.maxLife);
    ctx.drawImage(im, frame * f.fw, 0, f.fw, f.fh, Math.round(f.x - f.fw / 2 - cx), Math.round(f.y - f.fh / 2 - cy), f.fw, f.fh);
    ctx.restore();
  }
}
