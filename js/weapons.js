import { Proj, Trap } from './projectile.js';
import { DIR_DX, DIR_DY } from './const.js';
import { tileBlocked } from './world.js';

export function createLoadout(values) {
  const ammo = new Int32Array(14);
  for (const w of values.weapons) ammo[w.id] = w.defaultAmmo;
  return {
    ammo,
    upgrades: new Int32Array(11),
    cd: new Float64Array(14).fill(-1e9),
    curWeapon: 0,
    primaryWeapon: 0,
    secondaryWeapon: -1,
  };
}

export function weaponDamage(state, w) {
  const d = w.damage;
  let dmg = d.base + (d.perLevel || 0) * (state.upgrades[d.upgradeIdx || 0] || 0);
  if (d.hardMul && d.hardMul !== 1) dmg = Math.floor(dmg * d.hardMul);
  return dmg;
}

export function cooldownTicks(state, w) {
  const c = w.cooldownTicks;
  if (typeof c === 'number') return c;
  if (!c) return 0;
  return Math.max(0, c.base + c.perLevel * (state.upgrades[c.upgradeIdx] || 0));
}

export function liveCap(state, w) {
  const c = w.liveCap;
  if (typeof c === 'number') return c;
  if (!c) return -1;
  return c.base + c.perLevel * (state.upgrades[c.upgradeIdx] || 0);
}

function liveCount(state, owner, id) {
  let n = 0;
  for (const p of state.projs) if (!p.dead && p.owner === owner && p.id === id) n++;
  for (const t of state.traps) if (!t.dead && t.owner === owner && t.id === id) n++;
  return n;
}

// 原版 bq.m112a/m113b：非陷阱武器不能投在已有活动弹体或静态陷阱/武器的格子。
function throwTileBlocked(state, x, y) {
  for (const p of state.projs) {
    if (!p.dead && Math.floor(p.fx / 300) === x && Math.floor(p.fy / 300) === y) return true;
  }
  for (const t of state.traps) {
    if (!t.dead && t.x === x && t.y === y) return true;
  }
  return false;
}

function planBouncePath(world, x, y, dir) {
  const path = [];
  for (let segment = 0; segment < 5; segment++) {
    let nx = x + DIR_DX[dir], ny = y + DIR_DY[dir];
    while (!tileBlocked(world, nx, ny)) {
      x = nx; y = ny;
      nx = x + DIR_DX[dir]; ny = y + DIR_DY[dir];
    }
    const candidates = [(dir + 3) % 4, (dir + 1) % 4, (dir + 2) % 4];
    const next = candidates.find(d => !tileBlocked(world, x + DIR_DX[d], y + DIR_DY[d]));
    if (next === undefined) break;
    path.push(next);
    dir = next;
  }
  return path;
}

export function tryFire(state, ent, id, clock) {
  const w = state.values.weapons[id];
  if (!w) return false;
  if (ent.berserkTicks > 0 || ent.action === 1) { state.sfx?.('denied'); return false; }  // 狂暴、转身禁投
  if (state.ammo[id] <= 0) { state.sfx?.('denied'); return false; }
  if (clock - state.cd[id] < cooldownTicks(state, w)) return false;
  const cap = liveCap(state, w);
  if (cap >= 0 && liveCount(state, ent, id) >= cap) return false;
  const isTrap = w.kind === 'trap' || w.kind === 'trap_melee';
  if (!isTrap && throwTileBlocked(state, ent.j, ent.k)) { state.sfx?.('denied'); return false; }

  const dmg = weaponDamage(state, w);
  if (isTrap) {
    state.traps.push(new Trap(state, ent, w, ent.j, ent.k, dmg));
  } else {
    let range = 5;
    if (w.v0 && w.v0.formula) {
      // 原版菠萝扫描只被实体截断，墙体本身不缩短定速距离。
      let d = 1;
      while (d < 9) {
        const x = ent.j + DIR_DX[ent.dir] * d, y = ent.k + DIR_DY[ent.dir] * d;
        if (state.entities.some(e => !e.dead && e !== ent && e.j === x && e.k === y)) break;
        d++;
      }
      range = d + 1;
    }
    const path = id === 5 || id === 6 ? planBouncePath(state.world, ent.j, ent.k, ent.dir) : null;
    state.projs.push(new Proj(state, ent, w, ent.dir, { damage: dmg, range, path }));
    ent.jump(40, 8);   // 投掷后坐 a(40,8)
  }
  if (!state.infiniteAmmo) state.ammo[id]--;
  state.cd[id] = clock;
  state.sfx?.(isTrap ? 'put' : 'throw');
  return true;
}

// 原版快捷栏顺序（docs/06）：不是武器 ID 的数字顺序。
const WEAPON_ORDER = [1, 4, 3, 6, 5, 8, 7, 2, 9, 12, 0, 13, 11, 10];

export function cycleWeapon(state, which = 'primary') {
  const key = which === 'secondary' ? 'secondaryWeapon' : 'primaryWeapon';
  const other = which === 'secondary' ? state.primaryWeapon : state.secondaryWeapon;
  const current = Number.isInteger(state[key]) && state[key] >= 0 && state[key] < 14 ? state[key] : state.curWeapon;
  const at = Math.max(0, WEAPON_ORDER.indexOf(current));
  for (let i = 1; i <= WEAPON_ORDER.length; i++) {
    const id = WEAPON_ORDER[(at + i) % WEAPON_ORDER.length];
    if (id !== other && state.ammo[id] > 0) {
      state[key] = id;
      state.curWeapon = id;
      return id;
    }
  }
  return current;
}