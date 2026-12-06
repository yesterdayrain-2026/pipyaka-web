// 涓?docs/21 搂5.5 鐨?campaign-autoplay.browser.js 鍚屾瀯鐨?Node 渚ч€愭牸琛岃蛋閫氬叧楠岀畻銆?// 鐩殑锛氫笉渚濊禆娴忚鍣紝楠岃瘉銆岀帺瀹惰蛋寰楀埌浠诲姟鐐?鍑哄彛銆嶄笌 trigger 閾惧湪鐪熷疄 tick 涓嬭兘鍚﹁繃鍏炽€?
import { readFileSync } from 'node:fs';
globalThis.location = { search: '' };
globalThis.Image = class { set src(_) {} };
globalThis.addEventListener = () => {};
const { buildWorld, movementBlocked, interactAhead } = await import('../js/world.js');
const { Entity } = await import('../js/entity.js');
const { updateTriggers } = await import('../js/campaign.js');

const values = JSON.parse(readFileSync('./data/values.json', 'utf8'));
const objects = JSON.parse(readFileSync('./data/objects.json', 'utf8'));
const walls = JSON.parse(readFileSync('./data/walls.json', 'utf8'));
const manifest = JSON.parse(readFileSync('./data/manifest.json', 'utf8'));

function makeState(world) {
  const s = {
    world, entities: [], projs: [], traps: [], dots: [], fx: [], craters: [],
    upgrades: Array(11).fill(0), ammo: Array(14).fill(999), items: Array(5).fill(999),
    cd: new Float64Array(14).fill(-1e9), curWeapon: 0, primaryWeapon: 0, secondaryWeapon: -1,
    values, sfx: () => {}, viewW: 240, viewH: 320, mapMode: 'campaign',
    win: false, lose: false, totalKills: 0, clock: 0,
  };
  const p = new Entity(world, 0, 0, world.playerSpawn.x, world.playerSpawn.y, { player: true, clock: 0 });
  p.protUntil = -1;
  s.entities.push(p); s.player = p;
  world.entityById = id => s.entities.find(e => e.id === id && !e.dead);
  return s;
}

const results = [];
for (const entry of manifest) {
  if (entry.mode !== 'campaign') continue;
  const rec = { name: entry.name, pass: false, chain: [], walked: 0, wellsUsed: 0, error: null };
  try {
    const map = JSON.parse(readFileSync(`./data/maps/${entry.name}.json`, 'utf8'));
    const world = buildWorld(map, objects, walls);
    const st = makeState(world);
    const p = st.player;
    p.hp = 1; p.maxHp = 9999;
    for (const s of world.spawners) s.enabled = false;

    const triggers = world.triggers;
    const at = (x, y) => triggers.map((t, i) => i).filter(i => triggers[i].x === x && triggers[i].y === y);
    const edges = triggers.map(() => new Set());
    for (let i = 0; i < triggers.length; i++) {
      const t = triggers[i];
      if (t.sub === 2 || t.sub === 8) for (const j of at(t.tx, t.ty)) edges[i].add(j);
      if (t.sub === 5) {
        if (t.chain) for (const j of at(t.tx2, t.ty2)) edges[i].add(j);
        for (const j of at(t.tx, t.ty)) if (triggers[j].sub === 3) edges[i].add(j);
      }
      if (t.sub === 10) for (const j of at(t.tx, t.ty)) edges[i].add(j);
    }
    const starts = triggers.map((t, i) => i).filter(i => triggers[i].enabled);
    const goals = triggers.map((t, i) => i).filter(i => triggers[i].sub === 3);
    const prev = new Map(); const queue = [...starts]; const seen = new Set(starts);
    let goal = null;
    for (let head = 0; head < queue.length; head++) {
      const i = queue[head];
      if (goals.includes(i)) { goal = i; break; }
      for (const j of edges[i]) if (!seen.has(j)) { seen.add(j); prev.set(j, i); queue.push(j); }
    }
    if (goal === null) throw new Error('no victory chain');
    const chain = [];
    for (let i = goal; i !== undefined; i = prev.get(i)) { chain.unshift(i); if (!prev.has(i)) break; }
    rec.chain = chain.map(i => ({ sub: triggers[i].sub, x: triggers[i].x, y: triggers[i].y }));

    function targetCell(t) {
      const candidates = [];
      for (let y = t.y; y < t.y + Math.max(1, t.h); y++) for (let x = t.x; x < t.x + Math.max(1, t.w); x++) candidates.push({ j: x, k: y });
      candidates.sort((a, b) => Math.abs(a.j - p.j) + Math.abs(a.k - p.k) - (Math.abs(b.j - p.j) + Math.abs(b.k - p.k)));
      return candidates.find(c => !movementBlocked(world, c.j, c.k) || world.cells[c.j][c.k].aq?.type === 5) || candidates[0];
    }
    function pathTo(target) {
      const q = [{ j: p.j, k: p.k, path: [] }]; const visited = new Set([`${p.j},${p.k}`]);
      const dirs = [[1, 0, 3], [-1, 0, 1], [0, 1, 0], [0, -1, 2]];
      for (let head = 0; head < q.length; head++) {
        const n = q[head];
        for (const [dx, dy, dir] of dirs) {
          const j = n.j + dx, k = n.k + dy, key = `${j},${k}`;
          if (visited.has(key)) continue;
          const isTarget = j === target.j && k === target.k;
          if (j < 0 || k < 0 || j >= world.w || k >= world.h) continue;
          if (!isTarget && movementBlocked(world, j, k) && world.cells[j][k].aq?.type !== 5) continue;
          const path = [...n.path, dir];
          if (isTarget) return path;
          visited.add(key); q.push({ j, k, path });
        }
      }
      return null;
    }
    let clock = 1;
    function walkPath(path) {
      for (const dir of path) {
        const x = p.j + [0, -1, 0, 1][dir], y = p.k + [1, 0, -1, 0][dir];
        if (movementBlocked(world, x, y)) {
          const object = world.cells[x][y].aq;
          if (object?.type !== 5) throw new Error(`blocked by non-well object at ${x},${y}`);
          p.hp = 1; p.dir = dir; p.action = 0; p.turn = null; p.inputLock = false;
          if (!interactAhead(st)) throw new Error(`could not use well at ${x},${y}`);
          rec.wellsUsed++;
        }
        p.dir = dir; p.action = 0; p.turn = null; p.inputLock = false; p.stop = false;
        p.tryStart(dir, false);
        p.stop = true;
        for (let guard = 0; guard < 40 && p.action !== 0; guard++) {
          p.tick(clock); updateTriggers(st, clock++);
          rec.walked++;
          if (st.win) break;
        }
        if (st.win) break;
      }
    }
    for (const index of chain) {
      if (st.win) break;
      const t = triggers[index];
      if (t.sub === 10) {
        st.totalKills = world.spawners.reduce((a, s) => a + (s.total || 0), 0);
        for (let k = 0; k < 120; k++) {
          updateTriggers(st, clock++);
          if (st.win) break;
        }
        if (st.win) break;
      }
      const target = targetCell(t);
      const path = pathTo(target);
      if (path === null) throw new Error(`no walking path to trigger ${t.sub}@${t.x},${t.y}`);
      walkPath(path);
      if (st.win) break;
      t.wasInside = false;
      for (let i = 0; i < (t.delay || 0) + 4; i++) updateTriggers(st, clock++);
    }
    rec.pass = st.win === true;
    if (!rec.pass) rec.error = 'not win after walking chain';
  } catch (e) {
    rec.error = e.message;
  }
  results.push(rec);
  console.log(`${rec.pass ? 'PASS' : 'FAIL'} ${rec.name.padEnd(8)} chain=${rec.chain.map(c => c.sub + '@' + c.x + ',' + c.y).join(' -> ')} walked=${rec.walked} wells=${rec.wellsUsed} ${rec.error || ''}`);
}
console.log(`\n===== ${results.filter(r => r.pass).length}/${results.length} PASS =====`);
process.exit(results.every(r => r.pass) ? 0 : 1);

