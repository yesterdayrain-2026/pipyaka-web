import { readFileSync } from 'node:fs';
globalThis.location = { search: '' };
globalThis.Image = class { set src(_) {} };
globalThis.addEventListener = () => {};

const { Entity } = await import('./js/entity.js');
const { buildWorld, movementBlocked } = await import('./js/world.js');
const manifest = JSON.parse(readFileSync('./data/manifest.json', 'utf8'));
const objects = JSON.parse(readFileSync('./data/objects.json', 'utf8'));
const walls = JSON.parse(readFileSync('./data/walls.json', 'utf8'));
const dirs = [[0, 1], [-1, 0], [0, -1], [1, 0]];
let tested = 0, failed = 0;

for (const entry of manifest) {
  const map = JSON.parse(readFileSync(`./data/maps/${entry.name}.json`, 'utf8'));
  const world = buildWorld(map, objects, walls, { rng: () => 0.5 });
  for (let y = 2; y < world.h - 2; y++) {
    for (let x = 2; x < world.w - 2; x++) {
      if (!movementBlocked(world, x, y)) continue;
      const open = dirs.map(([dx, dy]) => ({ x: x + dx, y: y + dy, dir: dirs.findIndex(d => d[0] === -dx && d[1] === -dy) }))
        .find(p => !movementBlocked(world, p.x, p.y));
      if (!open) continue;
      const state = { world, entities: [], clock: 0 };
      world.entityById = id => state.entities.find(e => e.id === id && !e.dead);
      const player = new Entity(world, 0, 0, open.x, open.y, { player: true, clock: 0 });
      state.entities.push(player);
      player.playerInput(open.dir, false, 0);
      for (let tick = 0; tick < 80; tick++) player.tick(tick);
      tested++;
      if (movementBlocked(world, player.j, player.k) || (player.j === x && player.k === y)) {
        failed++;
        console.log(`FAIL ${entry.name}: wall=${x},${y} start=${open.x},${open.y} end=${player.j},${player.k}`);
      }
    }
  }
}

console.log(`\n===== COLLISION: ${tested - failed}/${tested} PASS =====`);
if (failed) process.exitCode = 1;
