import { addExplosionFx, knockDebris } from './fx.js';
import { queueVisual } from './netfx.js';

// 原版 aj.mo30a:175-181：amp = base × (100 - floor(dist*100/diag)) / 100，
// diag = hypot(screenW, screenH)；持续 max(5, amp) tick。
function roundShake(type, dmg, dist, diag) {
  const base = type === 2 ? 10 : (type === 5 || type === 7) ? 14 : dmg >= 30 ? 20 : 10;
  return Math.floor(base * (100 - Math.floor(dist * 100 / diag)) / 100);
}

function inside(world, x, y) {
  return x >= 0 && y >= 0 && x < world.w && y < world.h;
}

function damageMatrix(world, cx, cy, radius, damage) {
  const size = radius << 1;
  const matrix = Array.from({ length: size }, () => Array(size).fill(0));
  matrix[radius][radius] = damage;
  if (radius === 1) return matrix;

  const reduced = damage - Math.floor(damage * 25 / 100);
  const step = Math.floor(reduced / radius);
  const blocked = [false, false, false, false];
  for (let k = 1; k < radius; k++) {
    for (let dir = 0; dir < 4; dir++) {
      if (blocked[dir]) continue;
      let x = cx, y = cy;
      if (dir === 0) y += k;
      else if (dir === 1) x -= k;
      else if (dir === 2) y -= k;
      else x += k;
      if (!inside(world, x, y)) { blocked[dir] = true; continue; }
      matrix[radius + x - cx][radius + y - cy] = k === 1 ? damage : (radius + 1 - k) * step;
      if (world.cells[x][y].aq) blocked[dir] = true;
    }
  }

  for (const sx of [-1, 1]) for (const sy of [-1, 1]) {
    const x = cx + sx, y = cy + sy;
    if (!inside(world, x, y)) continue;
    if (!world.cells[x][y].aq) {
      matrix[radius + sx][radius + sy] = (radius - 1) * step;
      if (radius > 5) {
        const x2 = cx + sx * 2, y2 = cy + sy * 2;
        if (inside(world, x2, y2) && !world.cells[x2][y2].aq) matrix[radius + sx * 2][radius + sy] = (radius - 2) * step;
        const x3 = cx + sx, y3 = cy + sy * 2;
        if (inside(world, x3, y3) && !world.cells[x3][y3].aq) matrix[radius + sx][radius + sy * 2] = (radius - 2) * step;
      }
    } else {
      matrix[radius + sx][radius + sy] = sx === 1 ? damage : (radius + 1 - sx) * step;
    }
  }
  return matrix;
}

// 原版 aj：轴向传播遇首墙停止，斜角按独立修正项扩展（docs/06 §3.4）。
export function explode(state, x, y, type, radius, dmg, opts = {}) {
  const world = state.world;
  const tx = Math.floor(x / 30), ty = Math.floor(y / 30);
  const D = dmg;
  const B = Math.max(1, Math.floor(radius));

  const visual = type > 0 && type !== 3;
  if (visual) {
    addExplosionFx(state, x, y, type, opts.weaponId, opts.height || 0);
    if (!opts.silent) state.sfx?.(type === 2 ? 'rake' : 'explosion');  // 原版砖块走 be.t = rake.wav
    // 弹体爆炸客端会自己复算，不必广播；陷阱/怪物自爆这类只在主机发生的爆炸必须发一条，
    // 否则客机只看到地雷消失、看不到爆炸。
    if (!opts.replicated) {
      queueVisual(state, {
        k: 'x', x: Math.round(x), y: Math.round(y), t: type,
        w: opts.weaponId ?? null, h: Math.round(opts.height || 0),
      });
    }
  }
  const cam = state.cam;
  if (visual && cam) {
    const p = state.player;
    const vw = state.viewW || 240, vh = state.viewH || 320;
    const diag = Math.hypot(vw, vh);
    // 原版按屏幕中心到爆心的距离算，不是玩家位置；相机中心近似屏幕中心。
    const sx = cam.x + vw / 2, sy = cam.y + vh / 2;
    const dist = Math.hypot(sx - x, sy - y);
    const amp = Math.max(0, roundShake(type, D, dist, diag));
    if (amp > 0) cam.shake(amp, Math.max(5, amp));
  }

  // 原版 aj.mo30a：爆炸会给半径内已有的 c 残片施加速度使其飞出（只与相对位置/质量有关）。
  knockDebris(state, x, y, B);

  const matrix = damageMatrix(world, tx, ty, B, D);
  for (let iy = 0; iy < matrix.length; iy++) for (let ix = 0; ix < matrix.length; ix++) {
    const cellDmg = matrix[ix][iy];
    if (cellDmg <= 0) continue;
    const cx = tx + ix - B, cy = ty + iy - B;
    if (!inside(world, cx, cy)) continue;
    const cell = world.cells[cx][cy];
    const aq = cell.aq;
    // 测试面板只用于观察怪：不让测试召唤物的爆炸拆掉场景，否则镜头/地图会被炸得认不出来。
    if (!state.testMode && aq && !aq.invisible && (aq.type === 0 || aq.type === 1) && aq.hp > 0) {
      aq.hp -= cellDmg;
      if (aq.hp <= 0) {
        cell.aq = null;
        const i = world.aqs.indexOf(aq);
        if (i >= 0) world.aqs.splice(i, 1);
        state.sfx?.('open');
        // 物件被打碎只在主机发生：客端物件表靠 objects 差量同步，会晚一拍才知道东西没了，
        // 所以这里单独发一条"碎了"的事件，让客机同一时刻出火花和声音。
        queueVisual(state, { k: 'o', x: cx * 30 + 15, y: cy * 30 + 15, ot: aq.type });
      } else if (aq.type === 0 && aq.destroyBase >= 0) {
        const pct = Math.max(0, Math.floor(100 * aq.hp / aq.maxHp) - 1);
        aq.p1 = aq.destroyBase + (3 - Math.floor(pct / 25));
      }
    }
    for (const idx of [...cell.da, ...cell.db]) {
      if (idx === -1) continue;
      const o = world.groundObjs[idx];
      if (o.kind !== 'c' || !o.weight) continue;
      const ox = o.x - x, oy = o.y - y;
      const len = Math.hypot(ox, oy) || 1;
      o.vx += Math.round(cellDmg * (ox / len) * 1000 / o.weight);
      o.vy += Math.round(cellDmg * (oy / len) * 1000 / o.weight);
    }
    for (const e of state.entities) {
      if (e.dead || e.j !== cx || e.k !== cy) continue;
      if (opts.team !== undefined && e.team === opts.team && !(opts.includeOwner && e === opts.owner)) continue;
      let d = cellDmg;
      if (opts.brick && !e.lFlag) d = Math.floor(d / 3);
      e.queueDamage(d, opts.owner || null);
      const slonyakaStunnable = e.type !== 2 || (e.ai && e.ai.diff <= 1);
      if (opts.brick && opts.stun > 0 && e.stunTicks <= 0 && e.lFlag && e.type !== 4 && slonyakaStunnable && e.berserkTicks <= 0 && e.armorTicks <= 0) {
        e.stunTicks = opts.stun * 25;
      }
    }
  }
  state.onExplode?.(x, y, type, B);
}
