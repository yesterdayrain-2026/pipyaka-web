// br 拾取（docs/18/04 §4 + values.items.pickupsBr）
import { DIR_DX, DIR_DY } from './const.js';
import { tileBlocked } from './world.js';
const BR_SPRITE = {
  1: { sheet: 'trampoline.png', fw: 40, fh: 35, n: 7 },
  2: { sheet: 'items/berserker.png', fw: 35, fh: 35, n: 12 },
  3: { sheet: 'items/invisible.png', fw: 35, fh: 35, n: 12 },
  4: { sheet: 'items/banana.png', fw: 22, fh: 18, n: 4 },
  5: { sheet: 'items/sock.png', fw: 28, fh: 18, n: 3 },
  7: { sheet: 'weapons/brick.png', fw: 20, fh: 17, n: 6 },
  8: { sheet: 'weapons/rabber_melon.png', fw: 30, fh: 30, n: 10 },
  9: { sheet: 'weapons/melon_thr.png', fw: 20, fh: 20, n: 6 },
  10: { sheet: 'items/carrot.png', fw: 22, fh: 29, n: 4 },
  11: { sheet: 'weapons/melon.png', fw: 20, fh: 20, n: 6 },
  12: { sheet: 'items/kaska.png', fw: 36, fh: 36, n: 12 },
  13: { sheet: 'weapons/ananas.png', fw: 40, fh: 40, n: 1 },
  14: { sheet: 'weapons/bomb.png', fw: 30, fh: 30, n: 4 },
  15: { sheet: 'weapons/mine.png', fw: 16, fh: 14, n: 5 },
  16: { sheet: 'items/bag.png', fw: 30, fh: 30, n: 2 },
};
const BR_WEAPON = { 5: 9, 7: 2, 8: 5, 9: 3, 11: 0, 13: 7, 14: 12, 15: 13 };

export function brSprite(id) { return BR_SPRITE[id]; }

export function updatePickups(state, clock) {
  for (const b of state.world.brs) {
    if (!b.active) {
      if (b.respawn > 0 && --b.cd <= 0) { b.active = true; }
      continue;
    }
    for (const e of state.entities) {
      if (e.dead || e.j !== b.x || e.k !== b.y || e.e > 0) continue;
      if (b.br === 1) {
        if (e.isPlayer || state.mapMode !== 'campaign') {
          const dir = e.dir;
          const nx = b.x + DIR_DX[dir], ny = b.y + DIR_DY[dir];
          if (!tileBlocked(e.world, nx, ny)) e.teleport(nx, ny);
        }
        continue;
      }
      const applied = applyBr(state, e, b.br, b);
      if (applied === false) continue;
      b.active = false;
      b.cd = b.respawn;
      state.sfx?.('get');
      break;
    }
  }
  for (const w of state.world.weaponSpawns) {
    if (!w.active) {
      if (--w.cd <= 0) w.active = true;
      continue;
    }
    for (const e of state.entities) {
      if (e.dead || e.j !== w.x || e.k !== w.y || e.e > 0) continue;
      const def = state.values.weapons[w.weapon];
      if (e.isPlayer) state.ammo[w.weapon] += def.defaultAmmo || 3;
      else e.ammoCache && (e.ammoCache[w.weapon] += 3);
      w.active = false;
      w.cd = w.respawnSec * 25;
      state.sfx?.('get');
      break;
    }
  }
  // 狂暴光环（原版 az.mo30a:2922-2958）：移动中攻击朝向格上的实体。
  // 原版对每个目标调用两次 11 参击退入口：第一次方向=朝向，第二次方向=反向(b.c(dir))，
  // 但伤害只结算一次（max(50, 目标maxHP/2 + 15*c[9])）。
  for (const e of state.entities) {
    if (e.dead || e.berserkTicks <= 0) continue;
    if (e.action !== 2 && !(e.type === 2 && e.action === 1)) continue;
    const x = e.j + DIR_DX[e.dir], y = e.k + DIR_DY[e.dir];
    if (tileBlocked(state.world, x, y)) continue;
    for (const o of state.entities) {
      if (o.dead || o === e || o.j !== x || o.k !== y) continue;
      // 原版排除 type2(slonyaka)/type4(炮台) 与非 {0,1,2} 状态（击退态3不计）。
      if (o.type === 2 || o.type === 4 || ![0, 1, 2].includes(o.action)) continue;
      const dmg = Math.max(50, Math.floor(o.maxHp / 2) + 15 * (state.upgrades[9] || 0));
      // 两次击退：朝向 + 反向，第二次在原版有 f135f!=3 门控。
      o.startKnock(e.dir, 1, true, false);
      o.jump(45, 3, false);
      o.startKnock((e.dir + 2) % 4, 1, true, false);
      o.jump(45, 3, false);
      o.queueDamage(dmg, e);
    }
  }
}

export function useItem(state, e, id) {
  if (e.dead || state.items[id] <= 0) { state.sfx?.('denied'); return false; }
  const it = state.values.items.list[id];
  state.items[id]--;
  if (id === 0 || id === 4) {
    const h = it.heal;
    const amount = h.base + h.perLevel * (state.upgrades[h.upgradeIdx] || 0);
    if (e.hp > 0) {
      // 原版 az.mo30a:2692-2698：胡萝卜(id4)可过载至 2×maxHP；
      // 香蕉(id0)不可过载——若已处于过载状态(hp>maxHP)，吃香蕉保持当前 hp 不变（仍给香蕉皮弹药）。
      if (id === 0 && e.hp > e.maxHp) {
        // 保持 hp，不钳回 maxHp。
      } else {
        const cap = id === 4 ? e.maxHp * 2 : e.maxHp;
        e.hp = Math.min(cap, e.hp + amount);
      }
    }
    state.sfx?.('heal');
    if (id === 0) state.ammo[10]++;
  } else if (id === 1) e.berserkTicks = it.durationSec * 25;
  else if (id === 2) e.invisTicks = it.durationSec * 25;
  else if (id === 3) e.armorTicks = it.durationSec * 25;
  state.message = it.name;
  state.messageTicks = 50;
  state.sfx?.('get');
  return true;
}

function doubleBonusPickup(state, br, pickup) {
  if (!pickup) return false;
  const type = br === 4 ? 3 : br === 7 ? 4 : br === 10 ? 5 : -1;
  return type !== -1 && state.world.groundObjs.some(o => o.tx === pickup.x && o.ty === pickup.y && o.type === type);
}

function applyBr(state, e, br, pickup) {
  const doubleBonus = doubleBonusPickup(state, br, pickup);
  switch (br) {
    case 2:
      if (e.berserkTicks > 0 || e.invisTicks > 0 || e.armorTicks > 0) return false;
      e.berserkTicks = 30 * 25; break;
    case 3:
      if (e.berserkTicks > 0 || e.invisTicks > 0 || e.armorTicks > 0) return false;
      e.invisTicks = 30 * 25; break;
    case 4:
      // 香蕉拾取只增加背包道具，不立即回血；双倍点 +3。
      if (e.isPlayer) state.items[0] += 1 + (doubleBonus ? 2 : 0);
      break;
    case 10:
      // 胡萝卜拾取只增加背包道具，不立即回血；1..3，双倍点额外 +2。
      if (e.isPlayer) state.items[4] += 1 + Math.floor(Math.random() * 3) + (doubleBonus ? 2 : 0);
      break;
    case 12:
      if (e.berserkTicks > 0 || e.invisTicks > 0 || e.armorTicks > 0) return false;
      e.armorTicks = 30 * 25; break;
    default: {
      const wid = BR_WEAPON[br];
      if (wid !== undefined) {
        let qty = br === 5 ? 1 + Math.floor(Math.random() * 5)
          : br === 7 ? 5 + Math.floor(Math.random() * 6)
          : br === 9 ? 10 + Math.floor(Math.random() * 11)
          : br === 11 ? 8 + Math.floor(Math.random() * 7)
          : (br === 8 || br === 13 || br === 15) ? 5 + Math.floor(Math.random() * 11)
          : 10 + Math.floor(Math.random() * 11);
        if (br === 7 && doubleBonus) qty *= 2;
        if (e.isPlayer) state.ammo[wid] += qty;
        else if (e.ammoCache) e.ammoCache[wid] += qty;
      }
    }
  }
  return true;
}