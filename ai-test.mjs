// AI 回归：索敌 / 各敌人类型攻击 / CTF bot 任务。
// 用法：node ai-test.mjs
import { readFileSync } from 'node:fs';
globalThis.location = { search: '' };
globalThis.Image = class { set src(_) {} };
globalThis.addEventListener = () => {};
const { Entity } = await import('./js/entity.js');
const { AI } = await import('./js/ai.js');
const { initMultiplayer, updateMultiplayer } = await import('./js/modes.js');
const { updateRespawn, onDeath } = await import('./js/campaign.js');
const { buildWorld } = await import('./js/world.js');
const { Proj } = await import('./js/projectile.js');

const values = JSON.parse(readFileSync('./data/values.json', 'utf8'));
let pass = 0, fail = 0;
function check(name, cond, detail = '') {
  if (cond) { pass++; console.log('  PASS  ' + name); }
  else { fail++; console.log('  FAIL  ' + name + ' ' + detail); }
}

function openWorld(w = 24, h = 24) {
  return {
    w, h, mode: 'campaign',
    cells: Array.from({ length: w }, () => Array.from({ length: h }, () => ({ aq: null, da: [-1, -1, -1], db: [-1, -1, -1] }))),
    trails: Array.from({ length: w }, () => Array(h).fill(0)),
    occ: new Int16Array(w * h), entityById: null,
    groundObjs: [], brs: [], weaponSpawns: [], aqs: [], spawners: [], triggers: [], flagBases: [],
    pxW: w * 30, pxH: h * 30, onDeath: () => {}, onHit: () => {}, onJump: () => {},
  };
}
function stateFor(world) {
  const s = {
    world, entities: [], projs: [], traps: [], dots: [], fx: [], craters: [],
    values, settings: { friendlyFire: false }, sfx: () => {}, clock: 0,
    ctfFlags: [], teamScores: [0, 0], totalKills: 0, player: null,
    upgrades: Array(11).fill(0),
  };
  world.entityById = id => s.entities.find(e => e.id === id && !e.dead);
  return s;
}

console.log('\n=== 1. 索敌与各类型攻击 ===');
for (const [type, name, kind] of [[3, 'Ulityaka', -4], [4, 'Cannon', -5], [6, 'Rocketman', -6]]) {
  const world = openWorld();
  const s = stateFor(world);
  const p = new Entity(world, 0, 0, 10, 10, { player: true, clock: 0 });
  const e = new Entity(world, type, 1, 6, 10, { clock: 0 });
  s.entities.push(p, e); s.player = p;
  const ai = new AI(e, { diff: 5 });
  for (let c = 0; c < 30; c++) ai.tick(s, c);
  check(name + ' 索敌并发射 ' + kind, s.projs.some(pr => pr.owner === e && pr.id === kind), 'projs=' + s.projs.map(pr => pr.id));
}

console.log('\n=== 1b. 炸弹人会把炸弹推向玩家 ===');
{
  const world = openWorld();
  const s = stateFor(world);
  const p = new Entity(world, 0, 0, 8, 10, { player: true, clock: 0 });
  const e = new Entity(world, 1, 1, 5, 10, { clock: 0 });
  s.entities.push(p, e); s.player = p;
  const ai = new AI(e, { diff: 1 });
  for (let c = 0; c < 80; c++) { e.tick(c); ai.tick(s, c); }
  const bomb = s.projs.find(pr => pr.id === 12 && pr.owner === e);
  check('d1 炸弹被推向玩家方向', !!bomb && bomb.vx > 0 && !bomb.pendingLaunch,
    bomb ? `vx=${bomb.vx} pending=${bomb.pendingLaunch}` : 'no bomb');
}

console.log('\n=== 1c. 炸弹只能被非主人踢一次，发射后不能再推 ===');
{
  const world = openWorld();
  const s = stateFor(world);
  const owner = new Entity(world, 1, 1, 5, 10, { clock: 0 });
  s.entities.push(owner);
  const bomb = new Proj(s, owner, values.weapons[12], 0, { damage: 90 });
  bomb.kickReady = 0;
  bomb.tick(1);
  check('主人站在炸弹上不会自己踢', bomb.dir === 0, 'dir=' + bomb.dir);
  const kicker = new Entity(world, 0, 0, 5, 10, { clock: 0 });
  kicker.teleport(5, 10);
  kicker.dir = 3;
  s.entities.push(kicker); s.player = kicker;
  bomb.tick(2);
  check('非主人同格会按自己的朝向踢', bomb.dir === 3 && bomb.launched, 'dir=' + bomb.dir + ' launched=' + bomb.launched);
  kicker.dir = 1;
  bomb.tick(20);
  check('发射后不能再次改向', bomb.dir === 3, 'dir=' + bomb.dir);
}

console.log('\n=== 2. slonyaka 初始不索敌，受击后开启 ===');
{
  const world = openWorld();
  const s = stateFor(world);
  const p = new Entity(world, 0, 0, 8, 10, { player: true, clock: 0 });
  const e = new Entity(world, 2, 1, 6, 10, { clock: 0 });
  s.entities.push(p, e); s.player = p;
  const ai = new AI(e, { diff: 5 });
  for (let c = 0; c < 20; c++) ai.tick(s, c);
  check('slonyaka 初始 target=null', ai.target === null);
  e.queueDamage(1);
  ai.onHit();
  for (let c = 20; c < 40; c++) ai.tick(s, c);
  check('slonyaka 受击后锁定玩家', ai.target === p, 'target=' + (ai.target && ai.target.type));
}

console.log('\n=== 2b. 贴身不旋转：d3 继续开火 / d2 接触感染 ===');
{
  const world = openWorld();
  const s = stateFor(world);
  const p = new Entity(world, 0, 0, 8, 10, { player: true, clock: 0 });
  const e = new Entity(world, 3, 1, 7, 10, { clock: 0 });
  s.entities.push(p, e); s.player = p;
  const ai = new AI(e, { diff: 5 });
  for (let c = 0; c < 20; c++) ai.tick(s, c);
  check('d3 贴身后仍会吐痰而不是旋转', s.projs.some(pr => pr.owner === e && pr.id === -4));
}
{
  const world = openWorld();
  const s = stateFor(world);
  const p = new Entity(world, 0, 0, 12, 10, { player: true, clock: 0, hp: 999 });
  const e = new Entity(world, 3, 1, 2, 10, { clock: 0 });
  s.entities.push(p, e); s.player = p;
  const ai = new AI(e, { diff: 5 });
  for (let c = 0; c < 300; c++) { e.tick(c); ai.tick(s, c); }
  const d = Math.abs(e.j - p.j) + Math.abs(e.k - p.k);
  check('d3 会在约 5 格外停下，不无脑贴脸', d >= 5, 'dist=' + d + ' pos=' + e.j + ',' + e.k);
}
{
  const world = openWorld();
  const s = stateFor(world);
  const p = new Entity(world, 0, 0, 8, 10, { player: true, clock: 0 });
  const e = new Entity(world, 2, 1, 7, 10, { clock: 0 });
  s.entities.push(p, e); s.player = p;
  e.queueDamage(1); e.ai = new AI(e, { diff: 5 }); e.ai.onHit();
  const ai = e.ai;
  for (let c = 0; c < 12; c++) ai.tick(s, c);
  check('d2 贴身后会感染玩家', p.infectTicks > 0, 'infect=' + p.infectTicks);
}

console.log('\n=== 2c. d5 自爆索敌 / d8 瞬移落点 ===');
{
  const world = openWorld();
  const s = stateFor(world);
  const p = new Entity(world, 0, 0, 8, 10, { player: true, clock: 0, hp: 999 });
  const e = new Entity(world, 5, 1, 5, 10, { clock: 0 });
  s.entities.push(p, e); s.player = p;
  const ai = new AI(e, { diff: 5 });
  for (let c = 0; c < 120; c++) { e.tick(c); ai.tick(s, c); }
  check('d5 同行会索敌并自爆', e.dead, 'pos=' + e.j + ',' + e.k);
}
{
  const world = openWorld();
  const s = stateFor(world);
  const p = new Entity(world, 0, 0, 8, 10, { player: true, clock: 0 });
  const e = new Entity(world, 8, 1, 3, 10, { clock: 0 });
  s.entities.push(p, e); s.player = p;
  const ai = new AI(e, { diff: 5 });
  for (let c = 0; c < 25; c++) { e.tick(c); ai.tick(s, c); }
  check('d8 会瞬移到玩家格', e.j === p.j && e.k === p.k, 'pos=' + e.j + ',' + e.k);
}

console.log('\n=== 3. 联机 bot：玩家型 + 队伍 + CTF 任务 ===');
{
  const map = JSON.parse(readFileSync('./data/maps/ctf_headphones.json', 'utf8'));
  const objects = JSON.parse(readFileSync('./data/objects.json', 'utf8'));
  const walls = JSON.parse(readFileSync('./data/walls.json', 'utf8'));
  const world = buildWorld(map, objects, walls);
  globalThis.location = { search: '?bots=1&botlevel=2' };
  const s = stateFor(world);
  s.world.mode = 'CTF';
  const p = new Entity(world, 0, 0, world.playerSpawn.x, world.playerSpawn.y, { player: true, clock: 0 });
  s.entities.push(p); s.player = p;
  initMultiplayer(s);
  const bot = s.bots[0];
  // 把玩家挪远，避免 bot 先追玩家而不是执行夺旗任务。
  p.teleport(1, 1);
  check('联机 bot 是玩家型 az(d=0)', bot && bot.type === 0, 'type=' + (bot && bot.type));
  check('联机 bot 标记 isAI=true', bot && bot.isAI === true);
  check('CTF 初始化旗对象', s.ctfFlags.length === 2, 'flags=' + s.ctfFlags.length);
  check('CTF bot 有夺旗任务', !!bot?.ai?.ctfMission(s), 'mission=' + JSON.stringify(bot?.ai?.ctfMission(s)));
  const before = [bot.j, bot.k];
  const enemyFlag = s.ctfFlags.find(f => f.team !== bot.team);
  const distanceToFlag = () => Math.abs(bot.j - enemyFlag.x) + Math.abs(bot.k - enemyFlag.y);
  const startDistance = distanceToFlag();
  for (let c = 0; c < 160; c++) { bot.tick(c); bot.ai.tick(s, c); }
  check('CTF bot 会主动接近敌方旗座', distanceToFlag() < startDistance, `distance ${startDistance} -> ${distanceToFlag()} pos=${bot.j},${bot.k} action=${bot.action} blocked=${bot.ai.ctfBlockedTicks} mission=${JSON.stringify(bot.ai.ctfMission(s))}`);
  check('CTF bot 不会跑出地图内圈', bot.j > 0 && bot.k > 0 && bot.j < world.w - 1 && bot.k < world.h - 1, `pos=${bot.j},${bot.k}`);
  enemyFlag.carrier = bot;
  enemyFlag.atBase = false;
  const ownBase = world.flagBases.find(b => b.team === bot.team);
  const returnMission = bot.ai.ctfMission(s);
  check('持旗 Bot 选择回己方基地', returnMission?.kind === 'return' && returnMission.x === ownBase.x && returnMission.y === ownBase.y);
  enemyFlag.carrier = null;
  enemyFlag.atBase = true;
  const ownFlag = s.ctfFlags.find(f => f.team === bot.team);
  ownFlag.carrier = p;
  ownFlag.atBase = false;
  p.team = bot.team === 0 ? 1 : 0;
  check('己方旗被抢时 Bot 选择拦截持旗者', bot.ai.ctfMission(s)?.kind === 'chase');
}

console.log('\n=== 3c. Bot 完整夺旗回合 ===');
{
  const map = JSON.parse(readFileSync('./data/maps/ctf_headphones.json', 'utf8'));
  const objects = JSON.parse(readFileSync('./data/objects.json', 'utf8'));
  const walls = JSON.parse(readFileSync('./data/walls.json', 'utf8'));
  const world = buildWorld(map, objects, walls);
  globalThis.location = { search: '?bots=3&botlevel=2' };
  const s = stateFor(world);
  s.world.mode = 'CTF';
  const p = new Entity(world, 0, 0, world.playerSpawn.x, world.playerSpawn.y, { player: true, clock: 0 });
  s.entities.push(p); s.player = p;
  world.onDeath = e => onDeath(s, e);
  initMultiplayer(s);
  p.teleport(1, 1);
  for (let c = 0; c < 2500 && s.teamScores[0] + s.teamScores[1] === 0; c++) {
    s.clock = c; world.clock = c;
    for (const e of s.entities) { e.tick(c); if (e.ai) e.ai.tick(s, c); }
    updateRespawn(s, c);
    updateMultiplayer(s);
  }
  check('Bot 能完成夺旗并得分', s.teamScores[0] + s.teamScores[1] > 0, `scores=${s.teamScores.join(':')} flags=${JSON.stringify(s.ctfFlags.map(f => [f.team,f.atBase,f.carrier?.team ?? null,f.x,f.y]))} bots=${JSON.stringify(s.bots.map(b => [b.team,b.j,b.k,b.dead,b.ai.ctfMission(s)?.kind,b.ai.ctfPath?.slice(0,8) ?? null,b.ai.ctfExpected,b.action,b.ai.ctfBlockedTicks]))}`);
  check('Bot 对局中不会越界', s.entities.every(e => e.j > 0 && e.k > 0 && e.j < world.w - 1 && e.k < world.h - 1));
}

console.log('\n=== 3b. 移动边界 ===');
{
  const world = openWorld(10, 10);
  const e = new Entity(world, 0, 0, 1, 1, { clock: 0 });
  e.startKnock(1, 8, true, false, { slide: true });
  for (let c = 0; c < 80; c++) e.tick(c);
  check('滑击不会把实体带出地图内圈', e.j >= 1 && e.k >= 1 && e.j < world.w - 1 && e.k < world.h - 1, `pos=${e.j},${e.k}`);
  e.teleport(1, 1);
  e.startKnock(2, 8, true, false);
  for (let c = 0; c < 80; c++) e.tick(c);
  check('穿透击退不会把实体带出地图内圈', e.j >= 1 && e.k >= 1 && e.j < world.w - 1 && e.k < world.h - 1, `pos=${e.j},${e.k}`);
}

console.log(`\n===== AI: ${pass} PASS / ${fail} FAIL =====`);
process.exit(fail ? 1 : 0);
