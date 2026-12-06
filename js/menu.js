import { isHeld, wasPressed } from './input.js';
import { img } from './assets.js';
import { persistSave } from './save.js';

const UPGRADE_NAMES = [
  '生命上限', '西瓜伤害/数量', '砖块伤害/冷却', '掷瓜伤害/冷却',
  '弹力瓜伤害/冷却', '菠萝伤害/冷却', '袜子伤害/冷却', '耙子伤害/数量',
  '香蕉皮数量/香蕉治疗', '感染伤害', '胡萝卜治疗',
];
const ITEM_ASSETS = ['items/banana.png', 'items/berserker.png', 'items/invisible.png', 'items/kaska.png', 'items/carrot.png'];
const PAUSE_ITEMS = ['继续游戏', '游戏设置', '退出本局'];   // 退出那一项的文案由 createMenu 的 quitLabel 决定

function text(ctx, value, x, y, size = 16, color = '#fff', align = 'left') {
  ctx.font = `${size}px "Microsoft YaHei", sans-serif`;
  ctx.fillStyle = color;
  ctx.textAlign = align;
  ctx.textBaseline = 'middle';
  ctx.fillText(value, x, y);
}

export function createMenu(state, save, canvas, audio, onQuit, quitLabel = '退出本局', netMenu = null) {
  let page = '';
  let selection = 0;
  let tab = 0;
  let scroll = 0;
  let notice = '';
  let hitboxes = [];
  let pendingQuit = 0;   // 联机时暂停菜单里选中的那个退出项

  // 暂停页的条目：单机/剧情三项；联机时把"退出"换成「回联机大厅 / 回主菜单」两项。
  function pauseRows() {
    return netMenu
      ? ['继续游戏', '游戏设置', ...netMenu.quits.map(q => q.label)]
      : ['继续游戏', '游戏设置', quitLabel];
  }

  function sound(name) { audio.play(name, 1); }

  function open(next) {
    page = next;
    selection = 0;
    scroll = 0;
    hitboxes = [];
    if (next === 'shop') notice = '';
    sound('open');
  }

  function close() {
    page = '';
    hitboxes = [];
  }

  function persist() { persistSave(state, save); }

  function setSetting(key, direction) {
    const s = state.settings;
    if (typeof s[key] === 'boolean') s[key] = direction === 0 ? !s[key] : direction > 0;
    else s[key] = Math.max(0, Math.min(100, s[key] + direction * 10));
    if (key === 'screenShake') state.cam?.setScreenShake(s[key]);
    audio.refreshVolume();
    persist();
  }

  function buy() {
    if (tab === 2) {
      const shop = state.values.campaign.shop;
      const id = shop.shopOrder.upgrades[selection];
      const max = shop.upgradeMaxLevels[id];
      const price = shop.upgradePricePerLevel;
      if (state.upgrades[id] >= max) { notice = '已满级'; sound('denied'); return; }
      if (state.ammo[0] < price) { notice = '金币不足'; sound('denied'); return; }
      state.ammo[0] -= price;
      state.upgrades[id]++;
      if (id === 0) state.player.maxHp = state.player.hp = state.player.baseMaxHp + state.upgrades[0] * 15;
      notice = '升级完成';
    } else if (tab === 1) {
      const id = state.values.campaign.shop.shopOrder.items[selection];
      const it = state.values.items.list[id];
      if (state.ammo[0] < it.price) { notice = '金币不足'; sound('denied'); return; }
      state.ammo[0] -= it.price;
      state.items[id] += it.qty;
      notice = `购买 ${it.name}`;
    } else {
      const id = state.values.campaign.shop.shopOrder.weapons[selection];
      const w = state.values.weapons[id];
      if (state.ammo[0] < w.shop.price) { notice = '金币不足'; sound('denied'); return; }
      state.ammo[0] -= w.shop.price;
      state.ammo[id] += w.shop.qty;
      notice = `购买 ${w.name} ×${w.shop.qty}`;
    }
    sound('buy');
    persist();
  }

  function activate() {
    if (page === 'pause') {
      if (selection === 0) close();
      else if (selection === 1) open('settings');
      else { pendingQuit = selection - 2; open('quit'); }
    } else if (page === 'quit') {
      if (selection === 0) open('pause');
      else {
        persist();
        const choice = netMenu?.quits[pendingQuit];
        if (choice) choice.run();
        else onQuit();
      }
    } else if (page === 'shop') buy();
  }

  function handle() {
    if (wasPressed('menu')) {
      if (page === 'quit') open('pause');
      else if (page) close();
      else open('pause');
      return !!page;
    }
    if (!page) {
      if (wasPressed('shop')) open('shop');
      return false;
    }
    if (page === 'settings') {
      if (wasPressed('shop')) { open('pause'); return true; }
      if (wasPressed('up')) selection = (selection + settingKeys.length - 1) % settingKeys.length;
      if (wasPressed('down')) selection = (selection + 1) % settingKeys.length;
      if (wasPressed('left')) setSetting(settingKeys[selection], -1);
      if (wasPressed('right')) setSetting(settingKeys[selection], 1);
      if (wasPressed('ok')) setSetting(settingKeys[selection], 0);
      return true;
    }
    if (page === 'shop') {
      if (wasPressed('shop')) { open('pause'); return true; }
      if (wasPressed('left')) { tab = (tab + 2) % 3; selection = 0; scroll = 0; notice = ''; }
      if (wasPressed('right')) { tab = (tab + 1) % 3; selection = 0; scroll = 0; notice = ''; }
      const count = shopCount();
      if (wasPressed('up')) selection = (selection + count - 1) % count;
      if (wasPressed('down')) selection = (selection + 1) % count;
      if (wasPressed('ok') || wasPressed('fire')) buy();
      return true;
    }
    if (page === 'pause' && wasPressed('shop')) { open('shop'); return true; }
    const count = page === 'pause' ? pauseRows().length : 2;
    if (wasPressed('up')) selection = (selection + count - 1) % count;
    if (wasPressed('down')) selection = (selection + 1) % count;
    if (wasPressed('left')) selection = 0;
    if (wasPressed('right')) selection = count - 1;
    if (wasPressed('ok') || wasPressed('fire')) activate();
    return true;
  }

  const settingKeys = ['music', 'sfx', 'musicVolume', 'sfxVolume', 'soundDetail', 'weather', 'screenShake', 'vibration', 'lowQuality'];
  const settingNames = ['音乐', '音效', '音乐音量', '音效音量', '声音细节', '天气', '屏幕震动', '设备震动', '低画质'];

  function settingValue(key) {
    const value = state.settings[key];
    if (typeof value === 'boolean') return value ? '开' : '关';
    return value + '%';
  }

  function shopCount() {
    return tab === 0 ? 13 : tab === 1 ? 5 : 11;
  }

  function panel(width, height) {
    const w = Math.min(620, width - 24);
    const h = Math.min(600, height - 24);
    return { x: (width - w) / 2, y: (height - h) / 2, w, h };
  }

  function begin(ctx, width, height) {
    hitboxes = [];
    ctx.setTransform(1, 0, 0, 1, 0, 0);
    ctx.imageSmoothingEnabled = false;
    ctx.fillStyle = 'rgba(5, 10, 20, 0.78)';
    ctx.fillRect(0, 0, width, height);
    const p = panel(width, height);
    ctx.fillStyle = '#111d2d';
    ctx.fillRect(p.x, p.y, p.w, p.h);
    ctx.strokeStyle = '#d7ad55';
    ctx.lineWidth = 2;
    ctx.strokeRect(p.x + 1, p.y + 1, p.w - 2, p.h - 2);
    return p;
  }

  function footer(ctx, p, value) {
    text(ctx, value, p.x + p.w / 2, p.y + p.h - 22, 13, '#aebdd0', 'center');
  }

  function render(ctx) {
    if (!page) { hitboxes = []; return; }
    const width = canvas.width, height = canvas.height;
    const p = begin(ctx, width, height);
    if (page === 'pause' || page === 'quit') {
      const rows = page === 'pause' ? pauseRows() : ['取消', '确认'];
      const quitChoice = netMenu?.quits[pendingQuit];
      const title = page === 'pause'
        ? '已暂停'
        : `确认${quitChoice ? quitChoice.label : quitLabel}？`;
      text(ctx, title, p.x + p.w / 2, p.y + 48, 26, '#ffd775', 'center');
      let top = p.y + 92;
      // 联机时把房间信息摆在菜单上方：房间号、模式、地图、人数、每个人的延迟。
      const info = page === 'pause' && netMenu ? netMenu.info().slice(0, 10) : [];
      info.forEach((line, i) => {
        text(ctx, line, p.x + p.w / 2, top + i * 22, 15, i === 0 ? '#ffe9a8' : '#cfd9e6', 'center');
      });
      if (info.length) top += info.length * 22 + 14;
      const rowH = Math.max(24, Math.min(52, (p.y + p.h - 52 - top) / rows.length));
      rows.forEach((label, i) => {
        const y = top + i * rowH;
        if (i === selection) {
          ctx.fillStyle = '#294667';
          ctx.fillRect(p.x + 28, y, p.w - 56, rowH - 4);
        }
        text(ctx, label, p.x + p.w / 2, y + (rowH - 4) / 2, 19, i === selection ? '#fff' : '#b7c4d5', 'center');
        hitboxes.push({ x: p.x + 28, y, w: p.w - 56, h: rowH - 4, run: () => { selection = i; activate(); } });
      });
      if (page === 'quit' && quitChoice?.hint) {
        text(ctx, quitChoice.hint, p.x + p.w / 2, p.y + p.h - 48, 13, '#ffb066', 'center');
      }
      footer(ctx, p, page === 'pause'
        ? (netMenu ? '↑↓ 选择   Enter 确认   Esc 返回' : '↑↓ 选择   Enter 确认   B 装备商店   Esc 返回')
        : 'Enter 确认   Esc 取消');
      return;
    }
    if (page === 'settings') {
      text(ctx, '游戏设置', p.x + p.w / 2, p.y + 40, 24, '#ffd775', 'center');
      const rowH = Math.min(46, (p.h - 112) / settingKeys.length);
      settingKeys.forEach((key, i) => {
        const y = p.y + 76 + i * rowH;
        if (i === selection) { ctx.fillStyle = '#294667'; ctx.fillRect(p.x + 20, y, p.w - 40, rowH - 3); }
        text(ctx, settingNames[i], p.x + 36, y + (rowH - 3) / 2, 17);
        text(ctx, settingValue(key), p.x + p.w - 36, y + (rowH - 3) / 2, 17, '#ffd775', 'right');
        hitboxes.push({ x: p.x + 20, y, w: p.w / 2, h: rowH - 3, run: () => { selection = i; setSetting(key, -1); } });
        hitboxes.push({ x: p.x + p.w / 2, y, w: p.w / 2 - 20, h: rowH - 3, run: () => { selection = i; setSetting(key, 1); } });
      });
      footer(ctx, p, '↑↓ 选择   ←→ 调整   更改自动保存   B/Esc 返回');
      return;
    }

    text(ctx, '装备商店', p.x + 28, p.y + 36, 24, '#ffd775');
    text(ctx, '金币 ' + state.ammo[0], p.x + p.w - 28, p.y + 36, 18, '#ffe9a8', 'right');
    const tabs = ['武器', '道具', '升级'];
    const tabW = Math.min(130, p.w / 4);
    tabs.forEach((label, i) => {
      const x = p.x + 28 + i * (tabW + 8);
      ctx.fillStyle = i === tab ? '#b68a37' : '#26374c';
      ctx.fillRect(x, p.y + 60, tabW, 32);
      text(ctx, label, x + tabW / 2, p.y + 76, 16, '#fff', 'center');
      hitboxes.push({ x, y: p.y + 60, w: tabW, h: 32, run: () => { tab = i; selection = 0; scroll = 0; notice = ''; } });
    });

    const count = shopCount();
    const top = p.y + 108;
    const bottom = p.y + p.h - 66;
    const rowH = Math.max(26, Math.min(44, (bottom - top) / count));
    const visible = Math.max(1, Math.floor((bottom - top) / rowH));
    if (selection < scroll) scroll = selection;
    if (selection >= scroll + visible) scroll = selection - visible + 1;
    scroll = Math.max(0, Math.min(scroll, count - visible));

    for (let row = scroll; row < Math.min(count, scroll + visible); row++) {
      const y = top + (row - scroll) * rowH;
      if (row === selection) { ctx.fillStyle = '#294667'; ctx.fillRect(p.x + 20, y, p.w - 40, rowH - 2); }
      const def = shopDef(row);
      drawShopIcon(ctx, def, p.x + 36, y + rowH / 2);
      text(ctx, def.name, p.x + 72, y + rowH / 2, 16);
      const owned = tab === 2 ? `${state.upgrades[row]}/${state.values.campaign.shop.upgradeMaxLevels[row]}` : '×' + (tab === 0 ? state.ammo[def.id] : state.items[def.id]);
      text(ctx, owned, p.x + p.w - 112, y + rowH / 2, 15, '#b9c8d9', 'right');
      text(ctx, String(def.price), p.x + p.w - 32, y + rowH / 2, 16, '#ffd775', 'right');
      hitboxes.push({ x: p.x + 20, y, w: p.w - 40, h: rowH - 2, run: () => { selection = row; buy(); } });
    }
    text(ctx, notice || 'Enter 购买一份', p.x + p.w / 2, p.y + p.h - 40, 14, notice.includes('不足') || notice === '已满级' ? '#ff8a8a' : '#aebdd0', 'center');
    footer(ctx, p, '←→ 页   ↑↓ 选择   Enter 购买   B/Esc 返回');
  }

  function shopDef(row) {
    if (tab === 0) {
      const id = state.values.campaign.shop.shopOrder.weapons[row];
      const w = state.values.weapons[id];
      return { id, name: w.name, price: w.shop.price, asset: w.asset, fw: w.frame.w, fh: w.frame.h };
    }
    if (tab === 1) {
      const id = state.values.campaign.shop.shopOrder.items[row];
      const it = state.values.items.list[id];
      return { id, name: it.name, price: it.price, asset: ITEM_ASSETS[id], fw: 32, fh: 32 };
    }
    return { id: row, name: UPGRADE_NAMES[row], price: state.values.campaign.shop.upgradePricePerLevel };
  }

  function drawShopIcon(ctx, def, x, y) {
    if (!def.asset) return;
    const image = img(def.asset);
    if (!image) return;
    const scale = Math.min(30 / def.fw, 30 / def.fh, 1);
    const w = def.fw * scale, h = def.fh * scale;
    ctx.drawImage(image, 0, 0, def.fw, def.fh, Math.round(x - w / 2), Math.round(y - h / 2), Math.round(w), Math.round(h));
  }

  const pointer = event => {
    if (!page) return;
    const rect = canvas.getBoundingClientRect();
    const x = (event.clientX - rect.left) * canvas.width / rect.width;
    const y = (event.clientY - rect.top) * canvas.height / rect.height;
    const hit = hitboxes.find(b => x >= b.x && x < b.x + b.w && y >= b.y && y < b.y + b.h);
    if (hit) { event.preventDefault(); hit.run(); }
  };
  canvas.addEventListener('pointerdown', pointer);

  function debug() {
    return {
      open: !!page, page, selection, tab, notice, pendingQuit,
      rows: page === 'pause' ? pauseRows() : null,
      info: page === 'pause' && netMenu ? netMenu.info() : null,
      held: { up: isHeld('up'), down: isHeld('down') },
    };
  }

  return { handle, render, open, close, debug };
}
