// 全关卡测试：加载 29 张地图，验证加载/生成/触发器链路/通关可达/500tick 冒烟。
// Node 原生 ESM，stub 浏览器全局。
globalThis.location = { search: '' };
globalThis.Image = class { set src(_) {} };
globalThis.addEventListener = () => {};
import { readFileSync, writeFileSync } from 'node:fs';
const { buildWorld } = await import('./js/world.js');
const { Entity } = await import('./js/entity.js');
const { AI } = await import('./js/ai.js');
const { updateTriggers, updateSpawners, onDeath } = await import('./js/campaign.js');
const { updateProjectiles } = await import('./js/projectile.js');

const values = JSON.parse(readFileSync('./data/values.json', 'utf8'));
const objects = JSON.parse(readFileSync('./data/objects.json', 'utf8'));
const walls = JSON.parse(readFileSync('./data/walls.json', 'utf8'));
const manifest = JSON.parse(readFileSync('./data/manifest.json', 'utf8'));
const { resolveMap } = await import('./js/data.js');

// 关卡序号回归：manifest 是字典序，resolveMap 必须按数字序返回 map0..map19。
const levelOrder = [];
for (let i = 0; i < 20; i++) levelOrder.push(resolveMap(new URLSearchParams(''), { level: i }, manifest).name);
const levelOrderOk = levelOrder.every((name, i) => name === `map${i}`);
if (!levelOrderOk) {
  console.error('FAIL 关卡序号顺序错误：', levelOrder.join(', '));
}

// 分组回归：剧情图必须是 mapN，联机图必须是 dm_/tm_/ctf_，避免两类地图混用。
const campaignNames = manifest.filter(m => m.mode === 'campaign').map(m => m.name);
const multiNames = manifest.filter(m => m.mode !== 'campaign').map(m => m.name);
const mapGroupsOk = campaignNames.every(n => /^map\d+$/.test(n))
  && multiNames.every(n => /^(dm|tm|ctf)_/.test(n))
  && campaignNames.length === 20 && multiNames.length === 9;
if (!mapGroupsOk) console.error('FAIL 剧情/联机地图分组错误');

function loadWorld(name) {
  const map = JSON.parse(readFileSync(`./data/maps/${name}.json`, 'utf8'));
  return { map, world: buildWorld(map, objects, walls) };
}
function mkState(world, name, mode) {
  const s = {
    world, entities: [], projs: [], traps: [], dots: [], fx: [], craters: [],
    upgrades: Array(11).fill(0), ammo: Array(14).fill(999), items: Array(5).fill(999),
    cd: new Float64Array(14).fill(-1e9), curWeapon: 0, primaryWeapon: 0, secondaryWeapon: -1,
    values, sfx: () => {}, viewW: 240, viewH: 320, mapName: name, mapMode: mode,
    win: false, lose: false, totalKills: 0,
  };
  const p = new Entity(world, 0, 0, world.playerSpawn.x, world.playerSpawn.y, { player: true, clock: 0 });
  p.protUntil = -1;
  s.entities.push(p); s.player = p;
  world.entityById = id => s.entities.find(e => e.id === id && !e.dead);
  world.onDeath = e => onDeath(s, e);
  return s;
}

const results = [];
let errors = [];

for (const entry of manifest) {
  const name = entry.name;
  const rec = { name, mode: entry.mode, size: `${entry.w}x${entry.h}`, checks: {}, errors: [] };
  try {
    const { map, world } = loadWorld(name);
    rec.checks.load = true;
    rec.checks.dims = world.w === entry.w && world.h === entry.h;
    rec.checks.spawn = !!world.playerSpawn && world.playerSpawn.x > 0 && world.playerSpawn.y > 0;
    rec.checks.triggers = world.triggers.length;
    rec.checks.spawners = world.spawners.length;

    const s = mkState(world, name, entry.mode === 'campaign' ? 'campaign' : entry.mode);

    // 战役关：验证通关链路——模拟玩家依次踩每一个 trigger 格（含链式启用后重扫）。
    if (entry.mode === 'campaign') {
      const winTriggers = world.triggers.filter(t => t.sub === 3);
      rec.checks.winTriggers = winTriggers.length;
      rec.checks.winTriggerEnabled = winTriggers.some(t => t.enabled);

      // 原版后期部分关卡是“击杀数达标直接过关”，胜利藏在墙里只是表单记录，不需要走过去。
      const sub10 = world.triggers.filter(t => t.sub === 10);
      let waveWinExpected = false;
      if (sub10.length) {
        const at = (x, y) => world.triggers.filter(o => o.x === x && o.y === y);
        const expectsWin = sub10.some(t => {
          const direct = at(t.tx, t.ty);
          const list = direct.length ? direct
            : ((t.tx === 255 || t.ty === 255) ? at(t.tx2, t.ty2) : []);
          return list.some(o => o.sub === 3);
        });
        waveWinExpected = expectsWin;
        if (expectsWin) {
          const ws = mkState(world, name, 'campaign');
          ws.totalKills = world.spawners.reduce((a, s2) => a + s2.total, 0);
          for (let k = 0; k < 120; k++) updateTriggers(ws, k * 2);
          rec.checks.waveClearWin = ws.win;
          if (!ws.win) rec.errors.push('击杀数达标后未直接过关');
        } else {
          rec.checks.waveClearWin = true;   // map15/map19 的 sub10 只开启下一步，仍需走到出口
        }
      }

      // 模拟：反复遍历所有触发格，直到 win 或不再变化
      const visitState = mkState(world, name, 'campaign');
      const visited = new Set();
      let clock = 0;
      for (let pass = 0; pass < 5 && !visitState.win; pass++) {
        for (const t of world.triggers) {
          if (visitState.win) break;
          const p = visitState.player;
          // updateTriggers 每 2 tick 生效，两次调用都必须在偶数 tick；
          // 且要清除 locked 以模拟"重新进入"。
          if (clock % 2 !== 0) clock++;
          p.teleport(0, 0);
          for (const tt of visitState.world.triggers) tt.locked = null;
          updateTriggers(visitState, clock); clock += 2;
          p.teleport(t.x, t.y);
          updateTriggers(visitState, clock); clock += 2;
          // 若 wave-clear 类，需要模拟清场
          // 模拟清场：全局击杀数 = 全图初始总数，再等 50 tick 稳定期。
          const total = visitState.world.spawners.reduce((a, s) => a + s.total, 0);
          visitState.totalKills = total;
          for (const wt of visitState.world.triggers) {
            if (wt.sub === 10) wt.lastUnbalancedTick = -1000;
          }
          for (let k = 0; k < 60; k++) {
            updateTriggers(visitState, clock); clock += 2;
            if (visitState.win) break;
          }
        }
      }
      rec.checks.winReachable = visitState.win || waveWinExpected;
      if (!visitState.win && !waveWinExpected) rec.errors.push('通关链路断裂：模拟踩完所有触发格后仍无法胜利');
    }

    // 500 tick 冒烟：跑 spawner/trigger/AI/projectile
    const s2 = mkState(world, name, entry.mode === 'campaign' ? 'campaign' : entry.mode);
    for (let clock = 0; clock < 500; clock++) {
      try {
        for (const e of s2.entities) { e.tick(clock); if (e.ai) e.ai.tick(s2, clock); }
        updateSpawners(s2, clock);
        updateTriggers(s2, clock);
        updateProjectiles(s2, clock);
        s2.entities = s2.entities.filter(e => !e.dead);
      } catch (e) {
        rec.errors.push(`tick ${clock}: ${e.message}`);
        break;
      }
    }
    rec.checks.smoke = rec.errors.length === 0;
    rec.checks.entitiesAlive = s2.entities.length;
    // 回归：不做任何操作时不能自动胜利（原 sub10 无条件链式会把胜利点直接点着）
    rec.checks.noInstantWin = !s2.win;
    if (s2.win) rec.errors.push('进入地图后未操作即胜利：疑似 subtype10 链式误触发');
  } catch (e) {
    rec.errors.push(e.stack || e.message);
  }
  // winTriggerEnabled 只是信息项（很多关胜利出口初始就禁用，靠链路激活），不作为失败判据。
  const ok = Object.entries(rec.checks).every(([k, v]) => k === 'winTriggerEnabled' || typeof v !== 'boolean' || v)
    && rec.errors.length === 0;
  rec.ok = ok;
  results.push(rec);
  const tag = ok ? 'PASS' : 'FAIL';
  console.log(`  ${tag}  ${name.padEnd(16)} ${entry.mode.padEnd(9)} trig=${rec.checks.triggers ?? '-'} spawn=${rec.checks.spawners ?? '-'} winReach=${rec.checks.winReachable ?? '-'} ${rec.errors.join('; ')}`);
}

const passed = results.filter(r => r.ok).length;
console.log(`\n===== 全关卡: ${passed}/${results.length} PASS =====`);
console.log(`关卡序号 map0..map19: ${levelOrderOk ? 'PASS' : 'FAIL'}`);
console.log(`剧情/联机地图分组: ${mapGroupsOk ? 'PASS' : 'FAIL'}`);
const failed = results.filter(r => !r.ok);
if (failed.length) {
  console.log('\n失败关卡:');
  for (const r of failed) console.log(`  ${r.name}: ${r.errors.join('; ') || JSON.stringify(r.checks)}`);
}
writeFileSync('./campaign-test-report.json', JSON.stringify({
  date: '2026-12-01', total: results.length, passed, levelOrderOk, mapGroupsOk, levelOrder, results,
}, null, 2));
process.exit(failed.length || !levelOrderOk || !mapGroupsOk ? 1 : 0);
