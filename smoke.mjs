// 全武器 + 全敌人类型合成冒烟：500 tick 内无运行时异常，验证系统协同。
globalThis.location = { search: '' };
globalThis.Image = class { set src(_) {} };
globalThis.addEventListener = () => {};
import { readFileSync } from 'node:fs';
const values = JSON.parse(readFileSync('./data/values.json', 'utf8'));
const { Entity } = await import('./js/entity.js');
const { tryFire } = await import('./js/weapons.js');
const { updateProjectiles } = await import('./js/projectile.js');
const { AI } = await import('./js/ai.js');
const { explode } = await import('./js/explosion.js');

const w = 30, h = 30;
const world = {
  w, h, mode: 'campaign', clock: 0,
  cells: Array.from({ length: w }, () => Array.from({ length: h }, () => ({ aq: null, da: [-1, -1, -1], db: [-1, -1, -1] }))),
  trails: Array.from({ length: w }, () => Array(h).fill(0)),
  occ: new Int16Array(w * h), entityById: null, groundObjs: [], brs: [], weaponSpawns: [], aqs: [],
  pxW: w * 30, pxH: h * 30, onDeath: () => {}, onHit: () => {}, onTileEnter: () => {}, onJump: () => {},
};
const state = {
  world, entities: [], projs: [], traps: [], dots: [], fx: [], craters: [],
  upgrades: Array(11).fill(0), ammo: Array(14).fill(999), items: Array(5).fill(9), values,
  cd: new Float64Array(14).fill(-1e9), curWeapon: 0, primaryWeapon: 0, secondaryWeapon: -1,
  sfx: () => {}, viewW: 240, viewH: 320,
};
world.entityById = id => state.entities.find(e => e.id === id && !e.dead);
const player = new Entity(world, 0, 0, 5, 5, { player: true, clock: 0 });
state.entities.push(player);
state.player = player;
// 每种敌人一个，围绕玩家放置
for (let t = 1; t <= 9; t++) {
  const x = 6 + (t % 5), y = 5 + Math.floor(t / 5);
  const e = new Entity(world, t, 1, x, y, { clock: 0 });
  e.protUntil = -1;
  state.entities.push(e);
  e.ai = new AI(e, { diff: 1 });
  e.weapon = e.ai.weapon;
}
let errors = [];
try {
  for (let clock = 0; clock < 500; clock++) {
    world.clock = clock; state.clock = clock;
    // 每 30 tick 用玩家依次开火全部 14 种武器
    if (clock % 30 === 0) {
      const id = Math.floor(clock / 30) % 14;
      tryFire(state, player, id, clock);
    }
    for (const e of state.entities) { e.tick(clock); if (e.ai) e.ai.tick(state, clock); }
    updateProjectiles(state, clock);
    // 过滤死亡实体
    state.entities = state.entities.filter(e => !e.dead);
  }
} catch (e) {
  errors.push(e.stack || e.message);
}
const alive = state.entities.filter(e => !e.dead).length;
console.log('500-tick smoke errors:', errors.length);
if (errors.length) console.log(errors.join('\n'));
console.log('alive entities:', alive, 'projs:', state.projs.length, 'dots:', state.dots.length, 'fx:', state.fx.length);
process.exit(errors.length ? 1 : 0);
