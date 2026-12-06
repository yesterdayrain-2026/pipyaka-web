async () => {
  const { updateTriggers } = await import('/js/campaign.js');
  const { movementBlocked, interactAhead } = await import('/js/world.js');
  const d = window.__dbg, st = d.state, p = d.player;
  for (const e of st.entities) e.clearOcc();
  st.entities.length = 0; st.entities.push(p);
  for (const s of st.world.spawners) s.enabled = false;
  p.hp = 1; p.maxHp = 9999; p.dead = false; p.inputLock = false; p.action = 0; p.turn = null;

  const triggers = st.world.triggers;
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

  function targetCell(t) {
    const candidates = [];
    for (let y = t.y; y < t.y + Math.max(1, t.h); y++) for (let x = t.x; x < t.x + Math.max(1, t.w); x++) candidates.push({ j: x, k: y });
    candidates.sort((a, b) => Math.abs(a.j - p.j) + Math.abs(a.k - p.k) - (Math.abs(b.j - p.j) + Math.abs(b.k - p.k)));
    return candidates.find(c => !movementBlocked(st.world, c.j, c.k) || st.world.cells[c.j][c.k].aq?.type === 5) || candidates[0];
  }

  function pathTo(target, ignoreBlockedTarget = false) {
    const q = [{ j: p.j, k: p.k, path: [] }]; const visited = new Set([`${p.j},${p.k}`]);
    const dirs = [[1, 0, 3], [-1, 0, 1], [0, 1, 0], [0, -1, 2]];
    for (let head = 0; head < q.length; head++) {
      const n = q[head];
      for (const [dx, dy, dir] of dirs) {
        const j = n.j + dx, k = n.k + dy, key = `${j},${k}`;
        if (visited.has(key)) continue;
        const isTarget = j === target.j && k === target.k;
        if (j < 0 || k < 0 || j >= st.world.w || k >= st.world.h) continue;
        if (!isTarget && movementBlocked(st.world, j, k) && st.world.cells[j][k].aq?.type !== 5) continue;
        const path = [...n.path, dir];
        if (isTarget) return path;
        visited.add(key); q.push({ j, k, path });
      }
    }
    return null;
  }

  let clock = 1; let walked = 0; let wellsUsed = 0;
  function walkPath(path) {
    for (const dir of path) {
      const x = p.j + [0, -1, 0, 1][dir], y = p.k + [1, 0, -1, 0][dir];
      if (movementBlocked(st.world, x, y)) {
        const object = st.world.cells[x][y].aq;
        if (object?.type !== 5) throw new Error(`blocked by non-well object at ${x},${y}`);
        p.hp = 1; p.dir = dir; p.action = 0; p.turn = null; p.inputLock = false;
        if (!interactAhead(st)) throw new Error(`could not use well at ${x},${y}`);
        wellsUsed++;
      }
      p.dir = dir; p.action = 0; p.turn = null; p.inputLock = false; p.stop = false;
      p.tryStart(dir, false);
      p.stop = true;
      for (let guard = 0; guard < 40 && p.action !== 0; guard++) { p.tick(clock); updateTriggers(st, clock++); walked++; }
    }
  }

  for (const index of chain) {
    const t = triggers[index];
    if (t.sub === 10) {
      st.totalKills = st.world.spawners.reduce((a, s) => a + (s.total || 0), 0);
      for (let i = 0; i < 120; i++) {
        updateTriggers(st, clock++);
        if (st.win) break;
      }
      if (st.win) break;
    }
    const target = targetCell(t);
    let path = pathTo(target, true);
    if (path === null) throw new Error(`no walking path to trigger ${t.sub}@${t.x},${t.y}`);
    walkPath(path);
    t.wasInside = false;
    for (let i = 0; i < (t.delay || 0) + 4; i++) updateTriggers(st, clock++);
  }
  return { map: st.world.name, chain: chain.map(i => ({ sub: triggers[i].sub, x: triggers[i].x, y: triggers[i].y })), walked, wellsUsed, win: st.win, pass: st.win === true };
}
