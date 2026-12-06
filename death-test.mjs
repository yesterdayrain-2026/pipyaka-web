import { readFileSync } from 'node:fs';
globalThis.location = { search: '' };
globalThis.Image = class { set src(_) {} };
globalThis.addEventListener = () => {};

const { Entity } = await import('./js/entity.js');
const { addDeathFx, updateFx } = await import('./js/fx.js');
const { onDeath } = await import('./js/campaign.js');
const values = JSON.parse(readFileSync('./data/values.json', 'utf8'));
let pass = 0, fail = 0;

function check(name, condition, detail = '') {
  if (condition) { pass++; console.log('  PASS  ' + name); }
  else { fail++; console.log('  FAIL  ' + name + ' ' + detail); }
}

function makeState() {
  const world = {
    w: 20, h: 20, mode: 'campaign', clock: 0,
    cells: Array.from({ length: 20 }, () => Array.from({ length: 20 }, () => ({ aq: null, da: [-1, -1, -1], db: [-1, -1, -1] }))),
    trails: Array.from({ length: 20 }, () => Array(20).fill(0)),
    occ: new Int16Array(400), entityById: null,
    groundObjs: [], brs: [], weaponSpawns: [], aqs: [], spawners: [], triggers: [], flagBases: [],
    pxW: 600, pxH: 600, onDeath: () => {}, onHit: () => {}, onJump: () => {},
  };
  const state = {
    world, entities: [], projs: [], traps: [], dots: [], fx: [], craters: [],
    values, upgrades: new Int32Array(11), ammo: new Int32Array(14), items: new Int32Array(5),
    sfx: () => {}, clock: 0, totalKills: 0, respawnTimer: 0,
  };
  world.entityById = id => state.entities.find(e => e.id === id && !e.dead);
  world.onDeath = e => onDeath(state, e);
  return state;
}

for (const [type, sheet] of [[0, 'pipyaka_explosion'], [1, 'bombaka_flow'], [4, 'cannon'], [9, 'spider_exploding']]) {
  const s = makeState();
  const e = new Entity(s.world, type, 1, 5, 5, { clock: 0 });
  s.entities.push(e);
  e.die();
  check(`类型 ${type} 死亡生成动画`, s.fx.some(f => f.sheet?.includes(sheet)), JSON.stringify(s.fx.map(f => f.sheet)));
  if (type !== 9) check(`类型 ${type} 死亡生成碎块或骷髅`, s.fx.some(f => f.kind === 'debris' || f.kind === 'skull'));
}

{
  const s = makeState();
  const e = new Entity(s.world, 0, 0, 5, 5, { player: true, clock: 0 });
  s.entities.push(e);
  e.die();
  check('玩家死亡留下地面尸体', s.craters.some(c => c.sheet.includes('pipyaka_tortilla')));
  const explosion = s.fx.find(f => f.sheet.includes('pipyaka_explosion'));
  updateFx(s); updateFx(s);
  check('死亡爆炸按原版延迟播帧', explosion.frame === 0);
  updateFx(s);
  check('死亡爆炸第 3 tick 推进一帧', explosion.frame === 1);
  for (let i = 0; i < 30; i++) updateFx(s);
  check('死亡爆炸播完自动清理', !s.fx.includes(explosion));
  check('地面尸体保留时间长于爆炸', s.craters.some(c => c.sheet.includes('pipyaka_tortilla')));
}

console.log(`\n===== DEATH: ${pass} PASS / ${fail} FAIL =====`);
if (fail) process.exitCode = 1;
