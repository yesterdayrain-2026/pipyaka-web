import { readFileSync } from 'node:fs';
globalThis.location = { search: '?bots=0' };
globalThis.Image = class { set src(_) {} };
globalThis.addEventListener = () => {};

const { Entity } = await import('./js/entity.js');
const { buildWorld } = await import('./js/world.js');
const { initMultiplayer, updateMultiplayer, restartMultiplayerRound } = await import('./js/modes.js');
const { updateRespawn, onDeath } = await import('./js/campaign.js');

const values = JSON.parse(readFileSync('./data/values.json', 'utf8'));
const objects = JSON.parse(readFileSync('./data/objects.json', 'utf8'));
const walls = JSON.parse(readFileSync('./data/walls.json', 'utf8'));
const map = JSON.parse(readFileSync('./data/maps/ctf_headphones.json', 'utf8'));
let pass = 0, fail = 0;

function check(name, condition, detail = '') {
  if (condition) { pass++; console.log('  PASS  ' + name); }
  else { fail++; console.log('  FAIL  ' + name + ' ' + detail); }
}

function makeState() {
  const world = buildWorld(map, objects, walls, { rng: () => 0.5 });
  world.mode = 'CTF';
  const player = new Entity(world, 0, 0, world.playerSpawn.x, world.playerSpawn.y, { player: true, clock: 0 });
  const enemy = new Entity(world, 0, 1, 29, 8, { clock: 0 });
  const state = {
    world, player, entities: [player, enemy], projs: [], traps: [], dots: [], fx: [], craters: [],
    values, settings: { friendlyFire: false }, sfx: () => {}, clock: 0,
    ctfFlags: [], teamScores: [0, 0], bots: [], totalKills: 0,
    ammo: new Int32Array(14), cd: new Float64Array(14).fill(-1e9), upgrades: new Int32Array(11),
    items: new Int32Array(5), message: '', messageTicks: 0, respawnTimer: 0,
  };
  world.clock = 0;
  world.entityById = id => state.entities.find(e => e.id === id && !e.dead);
  world.onDeath = e => onDeath(state, e);
  initMultiplayer(state);
  return state;
}

function step(state, count = 1) {
  for (let i = 0; i < count; i++) {
    state.clock++;
    state.world.clock = state.clock;
    for (const e of state.entities) e.tick(state.clock);
    updateRespawn(state, state.clock);
    updateMultiplayer(state);
  }
}

{
  const s = makeState();
  check('CTF 初始化两面旗', s.ctfFlags.length === 2);
  check('CTF 回合目标为 3 分', s.round.targetScore === 3 && s.round.remainingTicks === 7500);
  const enemyFlag = s.ctfFlags.find(f => f.team === 1);
  s.player.teleport(enemyFlag.x, enemyFlag.y);
  step(s);
  check('敌方角色可以拾取敌方旗', enemyFlag.carrier === s.player && !enemyFlag.atBase);
  const ownBase = s.world.flagBases.find(b => b.team === 0);
  s.player.teleport(ownBase.x, ownBase.y);
  step(s);
  check('持旗回基地得 1 分', s.teamScores[0] === 1);
  check('得分后旗子归位', enemyFlag.atBase && enemyFlag.carrier === null);
}

{
  const s = makeState();
  const flag = s.ctfFlags.find(f => f.team === 1);
  s.player.teleport(flag.x, flag.y);
  step(s);
  s.player.protUntil = -1;
  s.player.hp = 1;
  s.player.queueDamage(10, s.entities[1]);
  step(s);
  check('持旗者死亡会掉旗', s.player.dead && !flag.atBase && flag.carrier === null);
  check('掉旗不使用非原版冷却与自动归还', flag.pickupReadyAt === undefined && flag.returnAt === undefined);
  const opponent = new Entity(s.world, 0, 0, flag.x, flag.y, { clock: s.clock });
  s.entities.push(opponent);
  step(s);
  check('敌方可以立即拾取掉旗', flag.carrier === opponent);
}

{
  const s = makeState();
  const flag = s.ctfFlags.find(f => f.team === 1);
  s.player.teleport(flag.x, flag.y);
  step(s);
  s.player.protUntil = -1;
  s.player.hp = 1;
  s.player.queueDamage(10, s.entities[1]);
  step(s);
  s.entities[1].teleport(flag.x, flag.y);
  step(s);
  check('原版同队触碰掉旗不会直接归还', !flag.atBase && flag.carrier === null);
}

{
  const s = makeState();
  const flag = s.ctfFlags.find(f => f.team === 1);
  s.player.teleport(flag.x, flag.y);
  step(s);
  s.player.protUntil = -1;
  s.player.hp = 1;
  s.player.queueDamage(10, s.entities[1]);
  step(s);
  s.entities[1].teleport(1, 1);
  step(s, 400);
  check('原版掉旗不会超时自动归位', !flag.atBase && flag.carrier === null, JSON.stringify({ atBase: flag.atBase, x: flag.x, y: flag.y, baseX: flag.baseX, baseY: flag.baseY, carrier: flag.carrier?.id ?? null, clock: s.clock }));
}

{
  const s = makeState();
  s.teamScores = [2, 0];
  const flag = s.ctfFlags.find(f => f.team === 1);
  s.player.teleport(flag.x, flag.y);
  step(s);
  const ownBase = s.world.flagBases.find(b => b.team === 0);
  s.player.teleport(ownBase.x, ownBase.y);
  step(s);
  check('达到目标分数后结算', s.round.phase === 'finished' && s.round.winner === 0 && s.win);
  restartMultiplayerRound(s);
  check('重开重置比分与回合', s.teamScores[0] === 0 && s.teamScores[1] === 0 && s.round.phase === 'playing' && s.round.restartNonce === 1);
  check('重开重置旗帜', s.ctfFlags.every(f => f.atBase));
}

{
  const s = makeState();
  const remote = new Entity(s.world, 0, 1, 29, 8, { clock: 0 });
  remote.isRemote = true;
  remote.isAI = false;
  s.entities.push(remote);
  remote.protUntil = -1;
  remote.hp = 1;
  remote.queueDamage(10, s.player);
  step(s);
  check('远端玩家死亡记录复活时间', remote.dead && remote.respawnAt === s.clock + 200, JSON.stringify({ dead: remote.dead, respawnAt: remote.respawnAt, clock: s.clock }));
  step(s, 200);
  check('远端玩家统一自动复活', !remote.dead && remote.hp === remote.maxHp && remote.respawnAt === null, JSON.stringify({ dead: remote.dead, hp: remote.hp, maxHp: remote.maxHp, respawnAt: remote.respawnAt, clock: s.clock }));
}

console.log(`\n===== CTF: ${pass} PASS / ${fail} FAIL =====`);
if (fail) process.exitCode = 1;
