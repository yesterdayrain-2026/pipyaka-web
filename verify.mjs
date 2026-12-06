// web-workbuudy 核心玩法逻辑验证（Node 原生 ESM，无需浏览器）。
// stub 浏览器全局，让 const.js 可加载；仅测纯逻辑，不触发渲染/音频。
globalThis.location = { search: '' };
globalThis.Image = class { set src(_) {} };
globalThis.addEventListener = () => {};

const { Entity } = await import('./js/entity.js');
const { Proj, updateProjectiles } = await import('./js/projectile.js');
const { AI } = await import('./js/ai.js');
const { addExplosionFx } = await import('./js/fx.js');
const { explode } = await import('./js/explosion.js');
import { readFileSync } from 'node:fs';
const values = JSON.parse(readFileSync('./data/values.json', 'utf8'));

let pass = 0, fail = 0;
function check(name, cond, detail = '') {
  if (cond) { pass++; console.log(`  PASS  ${name}`); }
  else { fail++; console.log(`  FAIL  ${name} ${detail}`); }
}

const mkWorld = () => {
  const w = 24, h = 24;
  return {
    w, h, mode: 'campaign', clock: 0,
    cells: Array.from({ length: w }, () => Array.from({ length: h }, () => ({ aq: null, da: [-1, -1, -1], db: [-1, -1, -1] }))),
    trails: Array.from({ length: w }, () => Array(h).fill(0)),
    occ: new Int16Array(w * h), entityById: null, groundObjs: [], brs: [], weaponSpawns: [], aqs: [],
    pxW: w * 30, pxH: h * 30,
    onDeath: () => {}, onHit: () => {},
  };
};
const mkState = () => {
  const s = {
    world: mkWorld(), entities: [], projs: [], traps: [], dots: [], fx: [], craters: [],
    upgrades: Array(11).fill(0), ammo: Array(14).fill(999), items: Array(5).fill(9), values,
    sfx: () => {}, viewW: 240, viewH: 320, projs: [],
  };
  s.world.entityById = id => s.entities.find(e => e.id === id && !e.dead);
  return s;
};

console.log('\n=== 1. 袜子弹体：飞行无引信 + 落地即爆 ===');
{
  const s = mkState();
  const owner = new Entity(s.world, 0, 0, 5, 5, { player: true, clock: 0 });
  s.entities.push(owner);
  const proj = new Proj(s, owner, values.weapons[9], 3, { damage: 108 });
  check('id9 弹体 fuse = -1（飞行无时限）', proj.fuse === -1, `fuse=${proj.fuse}`);
  // 武装后推进直到落地
  proj.armed = true; proj.launched = true; proj.pendingLaunch = false;
  proj.fx = owner.fx + 300; proj.fy = owner.fy;  // 离手 >= 20px
  let ticks = 0;
  while (!proj.dead && ticks < 400) { proj.tick(ticks); ticks++; }
  check('id9 落地/撞墙后爆炸生成毒云', s.dots.length === 1, `dots=${s.dots.length}`);
  check('id9 弹体已销毁', proj.dead === true);
}

console.log('\n=== 2. 袜子毒云：3×3 九宫格 + 灼烧 DoT（非全额即时）===');
{
  const s = mkState();
  const owner = new Entity(s.world, 0, 0, 10, 10, { player: true, clock: 0 });
  const victim = new Entity(s.world, 1, 1, 11, 10, { clock: 0 });
  victim.protUntil = -1;  // 跳过出生保护
  s.entities.push(owner, victim);
  s.dots.push({ x: 10 * 30 + 15, y: 10 * 30 + 15, ticks: 250, dmg: 90,
    team: 0, owner, target: null, radius: 2, sockShadow: false, puffTimer: 0 });
  // tick 1：仅建立灼烧，不立即扣血
  updateProjectiles(s, 1);
  check('目标被建立灼烧状态', victim.burning === true);
  check('灼烧预算 = 武器全额 90', victim.burnBudget === 90, `budget=${victim.burnBudget}`);
  const hpAfterCloud = victim.hp;
  check('建云当 tick 不直接扣血（DoT 非全额）', hpAfterCloud === victim.maxHp, `hp=${hpAfterCloud}`);
  // 九宫格：目标在 (11,10) 相对云心 (10,10) dx=1,dy=0，在 |dx|+|dy|<=2 内
  // 推进到 clock%25==0：灼烧段建立排队伤害（4 参入口，下一 tick 落地）。
  victim.tick(25);
  check('灼烧每 25 tick 排队 5 点伤害', victim.pendingHp === 85, `pending=${victim.pendingHp}`);
  victim.tick(26);
  check('灼烧伤害落地扣 5 点', victim.hp === 85, `hp=${victim.hp}`);
  // 云消散后灼烧仍持续（独立于云）。
  s.dots.length = 0;
  victim.tick(50);
  victim.tick(51);
  check('云消散后灼烧仍继续扣血', victim.hp === 80, `hp=${victim.hp}`);
}

console.log('\n=== 3. AI 视线：同行同列才成立，斜向恒 false ===');
{
  const s = mkState();
  const e = new Entity(s.world, 1, 1, 5, 5, { clock: 0 });
  s.entities.push(e);
  const ai = new AI(e, { diff: 1 });
  // 通过 acquireTarget 间接验证扫描：斜向实体不应被优先锁定
  const diag = new Entity(s.world, 0, 0, 7, 7, { clock: 0 }); // 斜向 2 格
  const orth = new Entity(s.world, 0, 0, 8, 5, { clock: 0 }); // 同行 3 格
  s.entities.push(diag, orth);
  s.world.occ[7 * s.world.w + 7] = diag.id;
  s.world.occ[5 * s.world.w + 8] = orth.id;
  const target = ai.acquireTarget(s);
  // 两轮扫描距离优先：正交 3 格(dist=3) 与斜向 2 格不在同方向扫描线，
  // 第一轮只在正交方向标记 zArr，右方向 dist=2 处 (7,5) 空、dist=3 处 (8,5) 有 → 锁定 orth
  check('AI 只沿正交方向索敌（不锁斜向）', target === orth,
    `target=${target ? `(${target.j},${target.k})` : 'null'}`);
}

console.log('\n=== 3b. AI 初始状态 f7（o.java:108 → b.m59a，b.java:1331-1344）===');
{
  const s = mkState();
  const mk = (mode, x = 5, y = 5) => {
    const e = new Entity(s.world, 1, 1, x, y, { clock: 0 });
    s.entities.push(e);
    return { e, ai: new AI(e, { diff: 1, aiParam: mode }) };
  };
  const origRandom = Math.random;
  // f7=1 → q=r(-1)：原地待命，无目标时 200 tick 不动。
  {
    const { e, ai } = mk(1);
    Math.random = () => 0;   // 即使随机闸门全开也不应移动
    for (let i = 0; i < 200; i++) ai.wander(s, i);
    check('f7=1 原地待命（无空闲移动分支）', e.action === 0 && e.j === 5 && e.k === 5,
      `action=${e.action} pos=(${e.j},${e.k})`);
  }
  // f7=2 → q=v(4)：每 (1+rand(5))*25 tick 换方向。
  {
    const { e, ai } = mk(2);
    Math.random = () => 0;
    ai.wander(s, 0);
    check('f7=2 随机方向周期 25..125', ai.wanderCd === 25 && (e.action === 2 || e.action === 0),
      `cd=${ai.wanderCd} action=${e.action}`);
  }
  // f7=0 → b(20)：1/20 闸门；f7=3 → b(15)：1/15 闸门 + 守卫半径 3。
  {
    const { e, ai } = mk(0);
    Math.random = () => 0.5;   // floor(0.5*20)=10 ≠ 0 → 不动
    ai.wander(s, 0);
    check('f7=0 未过 1/20 闸门时不动', e.action === 0);
  }
  {
    const { e, ai } = mk(3, 8, 8);   // 守卫点(8,8)；把中心改到(5,5)模拟守卫区外
    ai.guardX = 5; ai.guardY = 5;
    Math.random = () => 0;           // 强制过闸门，但所有邻格距离守卫点 >3
    ai.wander(s, 0);
    check('f7=3 守卫半径 h=3 之外不可走', e.action === 0, `pos=(${e.j},${e.k}) action=${e.action}`);
  }
  Math.random = origRandom;
  // world.js 已解析 f7 为 aiParam，需真正传给 AI。
  {
    const s2 = mkState();
    s2.world.spawners = [{ enemy: 1, x: 5, y: 5, enabled: true, spawned: 0, total: 1,
      cd: 0, alive: 0, cap: 1, interval: 0, diff: 1, aiParam: 1 }];
    const { updateSpawners } = await import('./js/campaign.js');
    updateSpawners(s2, 0);
    check('刷怪巢 aiParam(f7) 传入 AI', s2.entities.length === 1 && s2.entities[0].ai?.initialMode === 1,
      `mode=${s2.entities[0]?.ai?.initialMode}`);
  }
}

console.log('\n=== 4. 爆炸残片：帧范围/寿命/弹坑寿命 ===');
{
  const s = mkState();
  addExplosionFx(s, 100, 100, 1, 0);
  const debris = s.fx.filter(f => f.kind === 'debris');
  check('西瓜爆炸生成 4 块残片', debris.length === 4, `n=${debris.length}`);
  check('残片帧在原版范围 [0,9]', debris.every(f => f.frame >= 0 && f.frame <= 9),
    `frames=${debris.map(f => f.frame)}`);
  // 第一批（crowd=0）保留原版原始寿命；同批后续碎片按 bi.java:1049 拥挤缩短。
  check('首批残片寿命 200 或 250~349、后续按拥挤缩短',
    (debris[0].life === 200 || (debris[0].life >= 250 && debris[0].life <= 349)) &&
    debris.every(f => f.life > 0 && f.life <= 349),
    `life=${debris.map(f => f.life)}`);
  check('弹坑有 200 tick 寿命', s.craters.length === 1 && s.craters[0].life === 200,
    `craters=${JSON.stringify(s.craters.map(c => c.life))}`);
  const s2 = mkState();
  addExplosionFx(s2, 100, 100, 4, 12);
  check('炸弹爆炸生成 2 块残片', s2.fx.filter(f => f.kind === 'debris').length === 2);
  const s3 = mkState();
  addExplosionFx(s3, 100, 100, 2, 2);
  check('砖块爆炸无残片', s3.fx.filter(f => f.kind === 'debris').length === 0);
  check('砖块爆炸帧尺寸 45×45×12', s3.fx.some(f => f.sheet.includes('brick_explosion') && f.fw === 45 && f.fh === 45 && f.n === 12));
}

console.log('\n=== 4b. 残片被后续爆炸击飞 ===');
{
  const s = mkState();
  addExplosionFx(s, 100, 100, 1, 0);   // 生成 4 块静止残片
  const debris = s.fx.filter(f => f.kind === 'debris');
  check('残片初始静止', debris.every(f => f.vx === 0 && f.vy === 0));
  const before = debris.map(f => ({ x: f.x, y: f.y }));
  explode(s, 100, 100, 4, 5, 90, {});   // 同处再爆一次，应击飞残片
  const knocked = debris.filter((f, i) => f.vx !== 0 || f.vy !== 0).length;
  check('后续爆炸给范围内残片施加冲量', knocked > 0, `knocked=${knocked}/${debris.length}`);
  // updateFx 需要 world 存在，推进一 tick 看位置变化
  const { updateFx } = await import('./js/fx.js');
  updateFx(s);
  const moved = debris.filter((f, i) => f.x !== before[i].x || f.y !== before[i].y).length;
  check('被击飞残片发生位移', moved > 0, `moved=${moved}`);
}

console.log('\n=== 4c. 碎片滑行物理（不弹跳、覆盖速度、10%摩擦）===');
{
  const s = mkState();
  addExplosionFx(s, 100, 100, 1, 0);
  const debris = s.fx.filter(f => f.kind === 'debris');
  const { updateFx } = await import('./js/fx.js');
  const { knockDebris } = await import('./js/fx.js');
  // 击飞后不应有 vz 弹跳（贴地滑行）
  knockDebris(s, 100, 100, 5);
  check('击飞后 vz=0、不进入空中态', debris.every(f => f.vz === 0 && f.e === 0 && f.airborne === false));
  // 速度是覆盖而非累加：记录第一次速度，再击飞一次，应等于新冲量而不是翻倍
  const firstV = debris.filter(f => f.active).map(f => ({ vx: f.vx, vy: f.vy }));
  knockDebris(s, 100, 100, 5);
  const secondV = debris.filter(f => f.active).map(f => ({ vx: f.vx, vy: f.vy }));
  check('重复爆炸覆盖速度而非累加', secondV.every((v, i) => v.vx === firstV[i].vx && v.vy === firstV[i].vy),
    `first=${JSON.stringify(firstV)} second=${JSON.stringify(secondV)}`);
  // 滑行摩擦 10%/tick，|v|<=10 归零
  const moving = debris.find(f => f.active && Math.abs(f.vx) > 10);
  if (moving) {
    const before = Math.abs(moving.vx);
    updateFx(s);
    const after = Math.abs(moving.vx);
    check('滑行摩擦 10%/tick', after === before - Math.trunc(before * 10 / 100) || after === 0,
      `before=${before} after=${after}`);
  } else check('存在滑行中的残片', false, 'no moving debris');
}

console.log('\n=== 4e. 碎片寿命归零后的清理与拥挤缩短（bi.java:1049-1071/3576/3600）===');
{
  const { updateFx, crowdAdjustLife } = await import('./js/fx.js');
  check('拥挤寿命：be.Z=16、≤120% 下限 15、>120% 下限 3',
    crowdAdjustLife(16, 200) === 15 && crowdAdjustLife(20, 200) === 3,
    `16→${crowdAdjustLife(16, 200)} 20→${crowdAdjustLife(20, 200)}`);
  check('拥挤>120% 下限 3；非 100/200/300 不缩短',
    crowdAdjustLife(30, 200) === 3 && crowdAdjustLife(20, 250) === 250,
    `30→${crowdAdjustLife(30, 200)} 250→${crowdAdjustLife(20, 250)}`);
  // 寿命归零但仍在屏内 → 保留（原版需离屏/出界才清理）。
  const s = mkState();
  addExplosionFx(s, 300, 300, 1, 0);
  const debris = s.fx.filter(f => f.kind === 'debris');
  for (const f of debris) f.life = 0;
  updateFx(s);
  check('寿命归零但屏内不立即删除', s.fx.filter(f => f.kind === 'debris').length === 4,
    `n=${s.fx.filter(f => f.kind === 'debris').length}`);
  // 离屏 → 清理。
  s.cam = { x: 0, y: 0, sx: 0, sy: 0 };
  for (const f of debris) { f.x = 2000; f.y = 2000; }
  updateFx(s);
  check('寿命归零且离屏才清理', s.fx.filter(f => f.kind === 'debris').length === 0);
  // 超过 16 个带精灵碎片 → 淘汰已归零者直到上限。
  const s2 = mkState();
  for (let i = 0; i < 5; i++) addExplosionFx(s2, 300 + i * 5, 300, 1, 0);
  for (const f of s2.fx) if (f.kind === 'debris') f.life = 0;
  updateFx(s2);
  check('20 个碎片超上限 16 → 淘汰归零者', s2.fx.filter(f => f.kind === 'debris').length === 16,
    `n=${s2.fx.filter(f => f.kind === 'debris').length}`);
}

console.log('\n=== 4d. 角色 buff：maxHP/过载香蕉/重生清状态 ===');
{
  const { useItem } = await import('./js/items.js');
  const s = mkState();
  s.world.playerSpawn = { x: 5, y: 5 };
  const p = new Entity(s.world, 0, 0, 5, 5, { player: true, clock: 0, upgrades: [3] });
  s.entities.push(p); s.player = p;
  check('maxHP = 90 + 15*upgrades[0]', p.maxHp === 135, `maxHp=${p.maxHp}`);
  // 过载中吃香蕉不掉血
  p.hp = 150;  // > maxHp(135)，过载
  s.items[0] = 1;
  useItem(s, p, 0);
  check('过载中吃香蕉保持 hp 不钳回上限', p.hp === 150, `hp=${p.hp}`);
  // 重生清 buff
  p.berserkTicks = 500; p.invisTicks = 500; p.armorTicks = 500;
  p.stunTicks = 20; p.burning = true; p.burnBudget = 50;
  const { updateRespawn } = await import('./js/campaign.js');
  s.respawnTimer = 1;
  updateRespawn(s, 100);
  check('重生清空狂暴/隐身/护甲/眩晕/灼烧',
    p.berserkTicks === 0 && p.invisTicks === 0 && p.armorTicks === 0 && p.stunTicks === 0 && p.burning === false,
    `berserk=${p.berserkTicks} invis=${p.invisTicks} armor=${p.armorTicks} stun=${p.stunTicks} burn=${p.burning}`);
}

console.log('\n=== 5. 砖块爆炸音效映射 ===');
{
  const s = mkState();
  let sfxName = null;
  s.sfx = n => { if (n === 'rake' || n === 'explosion') sfxName = n; };
  explode(s, 100, 100, 2, 1, 20, { weaponId: 2 });
  check('砖块爆炸播放 rake 音效', sfxName === 'rake', `sfx=${sfxName}`);
}

console.log('\n=== 6. 角色墙体碰撞 ===');
{
  const { movementBlocked } = await import('./js/world.js');
  const s = mkState();
  for (const type of [-1, 0, 1, 2, 3, 4, 6, 7]) {
    s.world.cells[6][5].aq = { type };
    check(`类型 ${type} 占据格阻挡角色`, movementBlocked(s.world, 6, 5));
  }
  s.world.cells[6][5].aq = { type: 5 };
  check('类型 5（水井）不阻挡角色', !movementBlocked(s.world, 6, 5));
  s.world.cells[6][5].aq = { type: 0 };   // 恢复实心墙，后面几条用例要靠它挡人
  const p = new Entity(s.world, 0, 0, 5, 5, { player: true, clock: 0 });
  s.entities.push(p);
  p.playerInput(3, false, 0);
  for (let c = 0; c < 40; c++) p.tick(c);
  check('普通移动不能穿过石墙', p.j === 5 && p.k === 5, `pos=${p.j},${p.k}`);
  p.teleport(1, 1);
  p.playerInput(1, false, 50);
  for (let c = 50; c < 90; c++) p.tick(c);
  check('玩家不能走出地图内圈', p.j >= 1 && p.k >= 1, `pos=${p.j},${p.k}`);
  p.teleport(5, 5);
  p.startKnock(3, 3, false, false);
  for (let c = 100; c < 150; c++) p.tick(c);
  check('普通击退不能穿过墙体', p.j === 5 && p.k === 5, `pos=${p.j},${p.k}`);
  const { updatePickups } = await import('./js/items.js');
  s.world.brs = [{ br: 1, x: 5, y: 5, active: true, respawn: 0, cd: 0 }];
  s.mapMode = 'campaign';
  p.teleport(5, 5); p.dir = 3; p.e = 0;
  updatePickups(s, 0);
  check('蹦床不会把角色传送进墙', p.j === 5 && p.k === 5, `pos=${p.j},${p.k}`);
}

console.log(`\n===== 结果: ${pass} PASS / ${fail} FAIL =====`);
process.exit(fail ? 1 : 0);
