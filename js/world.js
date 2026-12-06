import { TILE, DIR_DX, DIR_DY } from './const.js';

// tag4 cat3 subtype → br 类型（docs/03 §5.4）
const CAT3_BR = [2, 3, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 15];
// br 重生秒（values.items.pickupsBr.respawnSecById）
const BR_RESPAWN_SEC = [0, 0, 60, 90, 90, 60, 0, 60, 60, 60, 90, 60, 60, 60, 60, 60, 0];

function decodeTeam(f8) {
  // o.java:36-40：0=队0、1=-1、≥2 减 2
  if (f8 === 1) return -1;
  if (f8 >= 2) return f8 - 2;
  return 0;
}

function resolvePlayerSpawn(cells, w, h, preferred, candidates) {
  const open = (x, y) => x > 0 && y > 0 && x < w - 1 && y < h - 1 && !cells[x][y].aq;
  if (open(preferred.x, preferred.y)) return preferred;
  for (const candidate of candidates) if (open(candidate.x, candidate.y)) return candidate;
  for (let radius = 1; radius < Math.max(w, h); radius++) {
    for (let dx = -radius; dx <= radius; dx++) {
      for (let dy = -radius; dy <= radius; dy++) {
        if (Math.abs(dx) !== radius && Math.abs(dy) !== radius) continue;
        const x = preferred.x + dx, y = preferred.y + dy;
        if (open(x, y)) return { x, y };
      }
    }
  }
  throw new Error('地图没有可用玩家出生点');
}

export function buildWorld(map, objectsTable, wallsTable, opts = {}) {
  const w = map.w, h = map.h;
  const cells = [];
  for (let x = 0; x < w; x++) {
    cells[x] = [];
    for (let y = 0; y < h; y++) cells[x][y] = { aq: null, da: [-1, -1, -1], db: [-1, -1, -1] };
  }

  const rnd = opts.rng || Math.random;
  const aqs = [];
  for (const t of map.tileObjects) {
    const cell = cells[t.x][t.y];
    if (t.t === -1) {
      const o = { type: -1, x: t.x, y: t.y, invisible: true };
      cell.aq = o; aqs.push(o);
      continue;
    }
    const cfg = wallsTable[t.t] || {};
    const [p1, p2, p3] = t.p;
    // 抖动：通用 -1..0，树 -5..+4（IMPL_SPEC_V2 P1）
    const jx = t.t === 4 ? Math.floor(rnd() * 10) - 5 : -Math.floor(rnd() * 2);
    const jy = t.t === 4 ? Math.floor(rnd() * 10) - 5 : -Math.floor(rnd() * 2);
    const o = {
      type: t.t, p1, p2, p3, x: t.x, y: t.y,
      px: t.x * TILE, py: t.y * TILE,
      dx: (cfg.delta ? cfg.delta[0] : 0) + jx,
      dy: (cfg.delta ? cfg.delta[1] : 0) + jy,
      sprite: cfg.file, frames: cfg.frames || 1,
      // 完整石墙（p1 0..4）不可破坏；只有预损坏石墙与木墙有耐久。
      hp: t.t === 0 ? (p1 >= 5 ? 60 * (p1 <= 8 ? 9 - p1 : 13 - p1) : 0) : t.t === 1 ? 30 : 0,
      maxHp: t.t === 0 ? 240 : t.t === 1 ? 30 : 0,
      baseFrame: p1,
      destroyBase: t.t === 0 && p1 >= 5 ? (p1 <= 8 ? 5 : 9) : -1,
      stage: 0,
      interactTicks: 0,
    };
    cell.aq = o; aqs.push(o);
  }

  // tag3 地面物件（pickups 字段实为装饰/物理物件，docs/03 §4）
  const groundObjs = [];
  for (const p of map.pickups) {
    if (p.type === 6) continue;
    const grp = objectsTable[p.type];
    if (!grp || !grp.entries[p.param]) continue;
    const e = grp.entries[p.param];
    const tx = Math.floor(p.x_px / TILE), ty = Math.floor(p.y_px / TILE);
    if (tx <= 0 || ty <= 0 || tx >= w - 1 || ty >= h - 1) continue;
    const cell = cells[tx][ty];
    const o = {
      kind: e.layer === 0 ? 'c' : 'ax',
      type: p.type, param: p.param,
      x: p.x_px, y: p.y_px, tx, ty,
      sprite: grp.sprite, fw: grp.frameW, fh: grp.frameH,
      weight: e.weight, friction: e.friction,
      collChars: e.collision === 1 || e.collision === 3,
      collExpl: e.collision >= 2,
      vx: 0, vy: 0,
    };
    const idx = groundObjs.length;
    groundObjs.push(o);
    if (e.layer === 1) {
      let hadBlocker = false;
      if (o.collChars && !cell.aq) {
        cell.aq = { type: -1, x: tx, y: ty, invisible: true };
        hadBlocker = true;
      }
      const slots = (p.y_px % TILE >= 22 || hadBlocker) ? cell.db : cell.da;
      for (let i = 0; i < 3; i++) if (slots[i] === -1) { slots[i] = idx; break; }
    }
  }

  // tag4
  const spawners = [], triggers = [], brs = [], weaponSpawns = [], playerSpawns = [], flagBases = [];
  let playerSpawn = null;
  for (const e of map.entities) {
    const cat = e.category;
    if (cat === 0) {
      if (e.subtype === 0) {
        playerSpawns.push({ x: e.x, y: e.y, team: decodeTeam(e.f8) });
        if (!playerSpawn) playerSpawn = { x: e.x, y: e.y };
      }
      spawners.push({
        x: e.x, y: e.y, enemy: e.subtype,
        total: e.f4, cap: e.f5 > 0 ? e.f5 : Infinity,
        interval: Math.max(0, e.f6) * 25,
        aiParam: e.f7, team: decodeTeam(e.f8),
        enabled: e.flag !== 1, diff: e.f10,
        spawned: 0, cd: 0, alive: 0,
      });
    } else if (cat === 1 && !opts.replay) {
      weaponSpawns.push({
        x: e.x, y: e.y, weapon: e.subtype === 0 ? 11 : 10,
        respawnSec: e.subtype === 0 ? 60 : 30, active: true, cd: 0,
      });
    } else if (cat === 2) {
      brs.push({ br: 1, x: e.x, y: e.y, active: true, cd: 0, respawn: 0 });
    } else if (cat === 3 && !opts.replay) {
      const br = CAT3_BR[e.subtype];
      if (br !== undefined) brs.push({ br, x: e.x, y: e.y, active: true, cd: 0, respawn: BR_RESPAWN_SEC[br] * 25 });
    } else if (cat === 4) {
      flagBases.push({ x: e.x, y: e.y, team: 0 });
    } else if (cat === 5) {
      flagBases.push({ x: e.x, y: e.y, team: 1 });
    } else if (cat === 7) {
      // f11 位掩码（be.m78a）：bit0=启用、bit1=次目标递归执行、bit2=抑制立即触发、
      // bit3=朝向格判定。字段名沿用 web-workbuudy 的 campaign.js 语义。
      const mask = e.f11;
      triggers.push({
        x: e.x, y: e.y, sub: e.subtype,
        filter: e.f4 === 1 ? 1 : e.f4,   // 原版非战役 f4=1 会改 3；战役 f4=1 为死值
        w: e.f5, h: e.f6,
        tx: e.f7, ty: e.f8, tx2: e.flag, ty2: e.f10,
        mask, repeats: e.f12, delay: e.f13 * 25,
        enabled: (mask & 1) !== 0, chain: e.flag !== 255 && e.f10 !== 255,
        bitChain: (mask & 2) !== 0, bitHold: (mask & 4) !== 0, bitFacing: (mask & 8) !== 0,
        infinite: e.f12 === 0,
        done: false, activations: 0, timer: 0, locked: null,
        lastUnbalancedTick: 0,
      });
    }
  }

  if (!playerSpawn) playerSpawn = { x: 2, y: 2 };
  const resolvedSpawn = resolvePlayerSpawn(cells, w, h, playerSpawn, playerSpawns);

  const exits = triggers.filter(t => t.sub === 3);

  return {
    name: map.name, mode: map.mode, w, h,
    ground: map.ground, trails: map.trails, trailer: map.trailer,
    cells, aqs, groundObjs, spawners, triggers, brs, weaponSpawns, flagBases,
    playerSpawn: resolvedSpawn, playerSpawns, exits,
    objective: null,
    pxW: w * TILE, pxH: h * TILE,
    occ: new Int16Array(w * h),   // 实体占位（id+1，0=空）
  };
}

export function cellAt(world, x, y) {
  if (x < 0 || y < 0 || x >= world.w || y >= world.h) return null;
  return world.cells[x][y];
}

export function interactAhead(state, e = state.player) {
  if (e.dead || e.inputLock || e.action === 3) return false;
  const x = e.j + DIR_DX[e.dir], y = e.k + DIR_DY[e.dir];
  const object = cellAt(state.world, x, y)?.aq;
  if (!object || object.interactTicks > 0) return false;
  if (object.type === 5 && object.p2 > 0) {
    if (e.hp >= e.maxHp) {
      state.message = '生命已满';
      state.messageTicks = 50;
      state.sfx?.('denied');
      return false;
    }
    e.hp = e.maxHp;
    object.interactTicks = object.p3 * 25;
    state.message = '井水恢复了生命';
    state.messageTicks = 50;
    state.sfx?.('heal');
    return true;
  }
  if (object.type === 7) {
    state.menu.open('shop');
    return true;
  }
  return false;
}

// 弹道/碎片碰撞：任何占据格子的 scenery 都会阻挡。
export function tileBlocked(world, x, y) {
  if (x < 0 || y < 0 || x >= world.w || y >= world.h) return true;
  return world.cells[x][y].aq !== null;
}

// 角色移动碰撞。
// 原版 aq 的碰撞位是 `f606a.a = !f65d && f73c == 0`（bi.java:2142）：
// 只有“井”例外放行，其余占据格都挡人。这条不能一刀切「有 aq 就挡」——
// map0 的通关链要求玩家踩到 (30,10)，那一格正是 well.png（walls.json type 5）。
export function movementBlocked(world, x, y) {
  if (!Number.isFinite(x) || !Number.isFinite(y)) return true;
  if (x < 0 || y < 0 || x >= world.w || y >= world.h) return true;
  const aq = world.cells[x][y].aq;
  if (!aq) return false;
  if (aq.type === 5) return false;                 // 井：可以走上去
  return true;
}