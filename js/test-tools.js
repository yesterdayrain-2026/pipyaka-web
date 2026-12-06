import { Entity } from './entity.js';
import { AI } from './ai.js';
import { DIR_DX, DIR_DY } from './const.js';

const NAMES = ['西瓜', '硬西瓜', '砖块', '掷瓜', '硬掷瓜', '弹力瓜', '硬弹力瓜', '菠萝', '硬菠萝', '袜子', '香蕉皮', '耙子', '炸弹', '地雷'];
// 原版 az.d：1..9 才是敌人；0 是玩家。按钮必须显式带 type，不能拿数组下标当 type。
const ENEMIES = [
  { type: 1, name: '炸弹人' },
  { type: 2, name: '史莱姆' },
  { type: 3, name: '吐痰怪' },
  { type: 4, name: '炮台' },
  { type: 5, name: '自爆兵' },
  { type: 6, name: '火箭兵' },
  { type: 7, name: '布雷兵' },
  { type: 8, name: '瞬移兵' },
  { type: 9, name: '蜘蛛' },
];

export function createTestTools(state, manifest = []) {
  const panel = document.createElement('div');
  panel.id = 'test-tools';
  panel.style.cssText = 'position:fixed;right:8px;top:34px;width:220px;max-height:calc(100vh - 44px);overflow-y:auto;z-index:20;padding:8px;background:rgba(5,10,20,.92);color:#fff;font:11px sans-serif;border:1px solid #61758d;user-select:none';
  panel.innerHTML = `
    <b style="color:#ffd775">测试面板（仅 ?test=1）</b>
    <div id="test-current" style="margin-top:4px;color:#9fd;font-size:10px;line-height:1.4"></div>
    <div style="margin-top:8px;color:#ffd775;font-weight:bold">快速切关 · 剧情</div>
    <div id="test-campaign" style="display:grid;grid-template-columns:repeat(4,1fr);gap:2px;margin-top:4px"></div>
    <div style="margin-top:8px;color:#ffd775;font-weight:bold">快速切关 · 死亡竞赛 DM（9 张）</div>
    <div id="test-dm" style="display:grid;grid-template-columns:repeat(2,1fr);gap:2px;margin-top:4px"></div>
    <div style="margin-top:8px;color:#ffd775;font-weight:bold">快速切关 · 团队竞赛 TM（5 张）</div>
    <div id="test-tm" style="display:grid;grid-template-columns:repeat(2,1fr);gap:2px;margin-top:4px"></div>
    <div style="margin-top:8px;color:#ffd775;font-weight:bold">快速切关 · CTF（3 张）</div>
    <div id="test-ctf" style="display:grid;grid-template-columns:repeat(2,1fr);gap:2px;margin-top:4px"></div>
    <div style="margin-top:4px;color:#8fa;font-size:9px;line-height:1.3">原版菜单为复用：DM 可选全部 9 张，TM 复用 TM+CTF 5 张，CTF 仅 3 张。</div>
    <div style="margin-top:8px">左键设主武器 · 右键设副武器</div>
    <div id="test-weapons" style="display:grid;grid-template-columns:repeat(3,1fr);gap:3px;margin-top:5px"></div>
    <div style="display:flex;gap:3px;margin-top:6px"><button data-act="ammo" style="flex:1">金币/弹药 9999</button><button data-act="hp">满血</button><button data-act="hurt">受伤 -20</button></div>
    <div style="margin-top:8px;color:#ffd775">生成敌人（朝向格优先）</div>
    <div id="test-enemies" style="display:grid;grid-template-columns:repeat(3,1fr);gap:3px;margin-top:5px"></div>
    <button data-act="clear" style="width:100%;margin-top:6px">清除测试敌人</button>`;
  document.body.appendChild(panel);

  // 当前关卡信息：把「剧情 / 多人」明确写在面板顶部，避免把 mapN 误当成联机图。
  const current = panel.querySelector('#test-current');
  const modeLabel = state.mapMode === 'campaign' ? '剧情 campaign' : `多人 ${state.mapMode}`;
  current.textContent = `当前：${state.mapName} · ${modeLabel} · ${state.world.w}×${state.world.h}`;

  const campaigns = manifest
    .filter(m => m.mode === 'campaign')
    .sort((a, b) => Number(a.name.replace(/\D/g, '')) - Number(b.name.replace(/\D/g, '')));

  // 原版 /maps/list 的分组顺序；菜单按模式取后缀：
  // DM = 全部 9 张，TM = TM+CTF 5 张，CTF = 仅 CTF 3 张。
  const MULTI_ORDER = [
    'dm_crossroad', 'dm_fall', 'dm_placidity', 'dm_target',
    'tm_bouncing', 'tm_suicide',
    'ctf_headphones', 'ctf_microscheme', 'ctf_monster',
  ];
  const byName = new Map(manifest.map(m => [m.name, m]));
  const orderedMulti = MULTI_ORDER.map(name => byName.get(name)).filter(Boolean);
  const dmMaps = orderedMulti;
  const tmMaps = orderedMulti.slice(4);
  const ctfMaps = orderedMulti.slice(6);

  fillMapButtons(panel.querySelector('#test-campaign'), campaigns, 'campaign');
  fillMapButtons(panel.querySelector('#test-dm'), dmMaps, 'DM');
  fillMapButtons(panel.querySelector('#test-tm'), tmMaps, 'TM');
  fillMapButtons(panel.querySelector('#test-ctf'), ctfMaps, 'CTF');

  function fillMapButtons(host, maps, group) {
    for (const entry of maps) {
      const button = document.createElement('button');
      button.textContent = entry.name;
      button.title = `${group} · ${entry.name} · ${entry.w}×${entry.h}`;
      button.style.cssText = 'padding:3px 1px;font-size:9px;line-height:1.2;cursor:pointer;overflow:hidden;text-overflow:ellipsis;white-space:nowrap';
      if (entry.name === state.mapName && group === state.mapMode) {
        button.style.background = '#2b4868';
        button.style.outline = '2px solid #ffd775';
      }
      button.addEventListener('click', () => switchMap(entry.name, group));
      host.appendChild(button);
    }
    if (maps.length === 0) host.textContent = '（无）';
  }

  function switchMap(name, mode) {
    const params = new URLSearchParams(location.search);
    params.set('test', '1');
    params.set('map', name);
    if (mode === 'campaign') params.delete('mode');
    else params.set('mode', mode);
    location.search = params.toString();
  }

  const weapons = panel.querySelector('#test-weapons');
  NAMES.forEach((name, id) => {
    const button = document.createElement('button');
    button.textContent = `${id} ${name}`;
    button.style.cssText = 'padding:4px 1px;font-size:10px;cursor:pointer';
    button.addEventListener('click', () => equip(id, 'primaryWeapon'));
    button.addEventListener('contextmenu', event => {
      event.preventDefault();
      equip(id, 'secondaryWeapon');
    });
    weapons.appendChild(button);
  });

  const enemies = panel.querySelector('#test-enemies');
  ENEMIES.forEach(({ type, name }) => {
    const button = document.createElement('button');
    button.textContent = `${type} ${name}`;
    button.style.cssText = 'padding:4px 1px;font-size:10px;cursor:pointer';
    button.addEventListener('click', () => spawnEnemy(type));
    enemies.appendChild(button);
  });

  panel.addEventListener('click', event => {
    const action = event.target.closest('button')?.dataset.act;
    if (!action) return;
    if (action === 'ammo') {
      state.ammo.fill(9999);
      state.cd.fill(-1e9);
    } else if (action === 'hp') {
      state.player.hp = state.player.maxHp;
    } else if (action === 'hurt') {
      state.player.queueDamage(20);
    } else if (action === 'clear') {
      for (let i = state.entities.length - 1; i >= 0; i--) {
        if (!state.entities[i].isPlayer) {
          state.entities[i].clearOcc();
          state.entities.splice(i, 1);
        }
      }
    }
  });

  function equip(id, key) {
    state.ammo[id] = Math.max(999, state.ammo[id]);
    state[key] = id;
    state.curWeapon = id;
    state.cd[id] = -1e9;
  }

  function spawnEnemy(type) {
    const p = state.player;
    // 不要贴着玩家生成：d5 会立刻自爆、d6 会贴脸开火，爆炸破坏场景，
    // 测试者还没看清墙就没了。优先 4..8 格的空位。
    // 优先同一行/列：原版 AI 的索敌只扫上下左右四条正交线；
    // 斜角召唤会让 d5 等直接看不到玩家，看起来像“不索敌”。
    const candidates = [];
    for (let radius = 4; radius <= 8; radius++) {
      candidates.push([p.j, p.k + radius], [p.j, p.k - radius], [p.j + radius, p.k], [p.j - radius, p.k]);
    }
    for (let radius = 4; radius <= 8; radius++) {
      for (let dy = -radius; dy <= radius; dy++) {
        for (let dx = -radius; dx <= radius; dx++) {
          if (Math.max(Math.abs(dx), Math.abs(dy)) !== radius) continue;
          candidates.push([p.j + dx, p.k + dy]);
        }
      }
    }
    const free = ([x, y]) => x > 0 && y > 0 && x < state.world.w - 1 && y < state.world.h - 1
      && !state.world.cells[x][y].aq
      && !state.entities.some(e => !e.dead && e.j === x && e.k === y);
    const lineClear = (x, y) => {
      if (x === p.j) {
        const a = Math.min(y, p.k), b = Math.max(y, p.k);
        for (let yy = a + 1; yy < b; yy++) if (state.world.cells[x][yy].aq) return false;
        return true;
      }
      if (y === p.k) {
        const a = Math.min(x, p.j), b = Math.max(x, p.j);
        for (let xx = a + 1; xx < b; xx++) if (state.world.cells[xx][y].aq) return false;
        return true;
      }
      return false;
    };
    // 优先同行/同列且中间无墙的空位，保证原版四向索敌能立刻看到玩家。
    const spot = candidates.find(([x, y]) => free([x, y]) && lineClear(x, y))
      || candidates.find(free);
    if (!spot) return null;
    const enemy = new Entity(state.world, type, 1, spot[0], spot[1], { clock: state.clock || 0 });
    new AI(enemy, { diff: 3 });
    state.entities.push(enemy);
    return enemy.id;
  }

  window.__testSpawnEnemy = spawnEnemy;
  window.__testEquipWeapon = id => {
    if (!Number.isInteger(id) || id < 0 || id >= 14) return false;
    equip(id, 'primaryWeapon');
    return true;
  };
}
