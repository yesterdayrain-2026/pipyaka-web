import { wasPressed } from './input.js';
import { img } from './assets.js';
import { tryFire, cycleWeapon } from './weapons.js';
import { useItem } from './items.js';

export const INVENTORY_SLOTS = 19;
export const INVENTORY_PAGES = 3;

const ITEM_VISUAL = [
  { asset: 'items/banana.png', fw: 22, fh: 18 },
  { asset: 'items/berserker.png', fw: 35, fh: 35 },
  { asset: 'items/invisible.png', fw: 35, fh: 35 },
  { asset: 'items/kaska.png', fw: 36, fh: 36 },
  { asset: 'items/carrot.png', fw: 22, fh: 29 },
];

// 槽位 1..14 = 武器 0..13；槽位 15..19 = 道具 0..4。
export function slotInfo(state, slot) {
  if (!Number.isInteger(slot) || slot < 1 || slot > INVENTORY_SLOTS) return null;
  if (slot <= 14) {
    const id = slot - 1;
    const w = state.values.weapons[id];
    return {
      slot, kind: 'weapon', id, qty: state.ammo[id], name: w.name,
      asset: w.asset, fw: w.frame.w, fh: w.frame.h,
    };
  }
  const id = slot - 15;
  const it = state.values.items.list[id];
  return {
    slot, kind: 'item', id, qty: state.items[id], name: it.name,
    asset: ITEM_VISUAL[id].asset, fw: ITEM_VISUAL[id].fw, fh: ITEM_VISUAL[id].fh,
  };
}

function text(ctx, value, x, y, size = 16, color = '#fff', align = 'left') {
  ctx.font = `${size}px "Microsoft YaHei", sans-serif`;
  ctx.fillStyle = color;
  ctx.textAlign = align;
  ctx.textBaseline = 'middle';
  ctx.fillText(value, x, y);
}

function drawIcon(ctx, info, cx, cy, maxW = 46, maxH = 42) {
  if (!info) return;
  const image = img(info.asset);
  if (!image) return;
  const scale = Math.min(maxW / info.fw, maxH / info.fh, 1);
  const w = Math.max(1, Math.round(info.fw * scale));
  const h = Math.max(1, Math.round(info.fh * scale));
  ctx.drawImage(image, 0, 0, info.fw, info.fh, Math.round(cx - w / 2), Math.round(cy - h / 2), w, h);
}

export function createInventory(state) {
  let open = false;
  let selected = Math.max(1, Math.min(INVENTORY_SLOTS, (state.primaryWeapon ?? 0) + 1));
  let page = Math.floor((selected - 1) / 9);
  let notice = '';
  let hitboxes = [];

  function close() {
    open = false;
    notice = '';
    hitboxes = [];
  }

  function selectPage(nextPage) {
    page = (nextPage + INVENTORY_PAGES) % INVENTORY_PAGES;
    selected = page === 2 ? 15 : page * 9 + 1;
    notice = '';
  }

  function move(colDelta, rowDelta) {
    if (page === 2) {
      const index = Math.max(0, Math.min(4, selected - 15 + colDelta + rowDelta * 3));
      selected = 15 + index;
      notice = '';
      return;
    }
    const local = (selected - 1) % 9;
    const col = local % 3;
    const row = Math.floor(local / 3);
    const maxRow = page === 2 ? 0 : 2;
    const nextCol = Math.max(0, Math.min(2, col + colDelta));
    const nextRow = Math.max(0, Math.min(maxRow, row + rowDelta));
    selected = page * 9 + nextRow * 3 + nextCol + 1;
    if (selected > INVENTORY_SLOTS) selected = INVENTORY_SLOTS;
    notice = '';
  }

  function equipPrimary() {
    const info = slotInfo(state, selected);
    if (!info || info.qty <= 0) {
      notice = info ? '这个槽位是空的' : '无效槽位';
      state.sfx?.('denied');
      return;
    }
    if (info.kind === 'weapon') {
      state.primaryWeapon = info.id;
      state.curWeapon = info.id;
      state.message = `主武器：${info.name}`;
    } else {
      if (!useItem(state, state.player, info.id)) return;
    }
    state.messageTicks = 50;
    close();
  }

  function equipSecondary() {
    const info = slotInfo(state, selected);
    if (!info || info.qty <= 0) {
      notice = info ? '这个槽位是空的' : '无效槽位';
      state.sfx?.('denied');
      return;
    }
    if (info.kind === 'weapon') {
      state.secondaryWeapon = info.id;
      state.curWeapon = info.id;
      state.message = `副武器：${info.name}`;
    } else {
      if (!useItem(state, state.player, info.id)) return;
      state.secondaryWeapon = 14 + info.id;
    }
    state.messageTicks = 50;
    close();
  }

  function useEquipped(slot, clock) {
    if (!Number.isInteger(slot) || slot < 0 || slot >= INVENTORY_SLOTS) {
      state.message = slot < 0 ? '尚未设置' : '无效装备';
      state.messageTicks = 35;
      state.sfx?.('denied');
      return false;
    }
    if (slot < 14) {
      state.curWeapon = slot;
      const ok = tryFire(state, state.player, slot, clock);
      if (ok && state.ammo[slot] <= 0) {
        cycleWeapon(state, slot === state.primaryWeapon ? 'primary' : 'secondary');
      }
      return ok;
    }
    const ok = useItem(state, state.player, slot - 14);
    if (ok && state.items[slot - 14] <= 0 && state.secondaryWeapon === slot) state.secondaryWeapon = -1;
    return ok;
  }

  function handle() {
    if (!open) {
      if (wasPressed('inventory') && !state.menu?.debug().open) {
        open = true;
        selected = Math.max(1, Math.min(INVENTORY_SLOTS, (state.primaryWeapon ?? 0) + 1));
        page = Math.floor((selected - 1) / 9);
        notice = '';
        state.sfx?.('open');
        return true;
      }
      return false;
    }

    if (wasPressed('menu')) { close(); return true; }
    if (wasPressed('inventory')) { selectPage(page + 1); return true; }
    if (wasPressed('pageUp')) { selectPage(page - 1); return true; }
    if (wasPressed('pageDown')) { selectPage(page + 1); return true; }
    if (wasPressed('left')) { move(-1, 0); return true; }
    if (wasPressed('right')) { move(1, 0); return true; }
    if (wasPressed('up')) { move(0, -1); return true; }
    if (wasPressed('down')) { move(0, 1); return true; }
    for (let n = 1; n <= 9; n++) {
      if (wasPressed('slot' + n)) {
        const target = page === 2 ? 14 + n : page * 9 + n;
        if (target <= INVENTORY_SLOTS) { selected = target; notice = ''; }
        return true;
      }
    }
    if (wasPressed('ok') || wasPressed('fire')) { equipPrimary(); return true; }
    if (wasPressed('secondary')) { equipSecondary(); return true; }
    return true;
  }

  function render(ctx) {
    if (!open) { hitboxes = []; return; }
    const width = ctx.canvas.width, height = ctx.canvas.height;
    ctx.setTransform(1, 0, 0, 1, 0, 0);
    ctx.imageSmoothingEnabled = false;
    ctx.fillStyle = 'rgba(3, 8, 16, 0.86)';
    ctx.fillRect(0, 0, width, height);

    const w = Math.min(760, width - 32);
    const h = Math.min(560, height - 32);
    const x = (width - w) / 2;
    const y = (height - h) / 2;
    ctx.fillStyle = '#111d2d';
    ctx.fillRect(x, y, w, h);
    ctx.strokeStyle = '#d7ad55';
    ctx.lineWidth = 2;
    ctx.strokeRect(x + 1, y + 1, w - 2, h - 2);

    text(ctx, '背包', x + 28, y + 36, 25, '#ffd775');
    text(ctx, `第 ${page + 1} / ${INVENTORY_PAGES} 页`, x + w - 28, y + 36, 16, '#b9c8d9', 'right');

    const gridX = x + 34;
    const gridY = y + 76;
    const gap = 10;
    const cellW = (w - 68 - gap * 2) / 3;
    const cellH = Math.min(112, (h - 156 - gap * 2) / 3);
    hitboxes = [];

    for (let i = 0; i < 9; i++) {
      const slot = page === 2 ? 15 + i : page * 9 + i + 1;
      const cx = gridX + (i % 3) * (cellW + gap);
      const cy = gridY + Math.floor(i / 3) * (cellH + gap);
      const info = slot <= INVENTORY_SLOTS ? slotInfo(state, slot) : null;
      const isSelected = slot === selected;
      ctx.fillStyle = !info ? '#0b1320' : isSelected ? '#294667' : '#18283b';
      ctx.fillRect(cx, cy, cellW, cellH);
      ctx.strokeStyle = isSelected ? '#ffd775' : '#3b506a';
      ctx.lineWidth = isSelected ? 3 : 1;
      ctx.strokeRect(cx + 1, cy + 1, cellW - 2, cellH - 2);
      if (!info) continue;

      text(ctx, String(slot), cx + 8, cy + 12, 12, '#8fa4bb');
      drawIcon(ctx, info, cx + cellW / 2, cy + cellH / 2 - 7);
      text(ctx, info.name, cx + cellW / 2, cy + cellH - 17, 12, info.qty > 0 ? '#e6eef8' : '#77879a', 'center');
      text(ctx, '×' + info.qty, cx + cellW - 8, cy + cellH - 17, 13, info.qty > 0 ? '#ffd775' : '#77879a', 'right');

      if (state.primaryWeapon === slot - 1) text(ctx, '主', cx + cellW - 8, cy + 12, 12, '#7ce38b', 'right');
      if (state.secondaryWeapon === slot - 1) text(ctx, '副', cx + cellW - 22, cy + 12, 12, '#ffb066', 'right');
      hitboxes.push({ x: cx, y: cy, w: cellW, h: cellH, slot });
    }

    const footer = notice || '方向键选择   Enter 设主武器   K 设副武器   I / # 翻页   Esc 关闭';
    text(ctx, footer, x + w / 2, y + h - 24, 13, notice ? '#ff9b9b' : '#aebdd0', 'center');
  }

  function pointer(event) {
    if (!open) return;
    const rect = ctxRect(event.currentTarget);
    const px = (event.clientX - rect.left) * event.currentTarget.width / rect.width;
    const py = (event.clientY - rect.top) * event.currentTarget.height / rect.height;
    const hit = hitboxes.find(b => px >= b.x && px < b.x + b.w && py >= b.y && py < b.y + b.h);
    if (hit) { selected = hit.slot; notice = ''; }
  }

  function ctxRect(canvas) { return canvas.getBoundingClientRect(); }

  function debug() {
    return { open, page: page + 1, selected, notice, primaryWeapon: state.primaryWeapon, secondaryWeapon: state.secondaryWeapon };
  }

  return { handle, render, useEquipped, close, debug, pointer };
}
