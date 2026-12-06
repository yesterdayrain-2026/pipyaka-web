import { drawBitmap, measureBitmap } from './font.js';
import { img } from './assets.js';
import { slotInfo } from './inventory.js';
import { hpCellStates } from './hpbar.js';

const HP_LEFT = 'fx/hp_pod_l.png';
const HP_MID = 'fx/hp_pod_m.png';
const HP_RIGHT = 'fx/hp_pod_r.png';
const SCORES = 'fx/hp_scores.png';
const SCORES_EXTRA = 'fx/hp_scores_extra.png';
const HP_FLOW = 'fx/hp_flow.png';
const HP_FLOW_EXTRA = 'fx/hp_flow_extra.png';
const HURT1 = 'fx/pipyaka_hurt1.png';
const HURT2 = 'fx/pipyaka_hurt2.png';
const CORNER = 'fx/overlay_corn.png';
const VERTICAL = 'fx/overlay_vert.png';
const HORIZONTAL = 'fx/overlay_horiz.png';

export function hudPaths() {
  return ['font/font.png', 'font/icons/ico0.png', 'font/icons/ico9.png', HP_LEFT, HP_MID, HP_RIGHT, SCORES, SCORES_EXTRA,
    HP_FLOW, HP_FLOW_EXTRA, HURT1, HURT2, CORNER, VERTICAL, HORIZONTAL];
}

export function shortMessage(state, text, ticks = 80) {
  state.message = text;
  state.messageTicks = ticks;
}

export { hpCellStates };

export function hpPodVisible(e) {
  return !!(e && e.hpBar && e.hpBar.on && !e.dead);
}

// 几何全部照 az.java:3119-3143：
//   两端白轨道和三段中段是"以给定坐标为中心"画的（i.a(Graphics,int,int) 里减了半个宽高）；
//   血格是"以给定坐标为左上角"画的（k.a(int,int) + drawRegion 锚点 0）。
//   baseX = N - 相机 + 1，n4 = (格数-2)*6
//     左帽左上 = baseX - n4/2 - 7      中段 i 左上 = baseX - n4/2 + 6i      右帽左上 = baseX + n4/2
//     轨道顶   = O - 相机 - 4          血格左上 = (baseX - 格数*3 + 6i, O - 相机 - 3)
// 上一版把血格画在轨道顶 -3、轨道整体右移 3px，所以格子是"挂"在轨道上面而不是嵌在里面。
function drawHpPod(ctx, e, cam) {
  if (!hpPodVisible(e)) return;
  const g = e.hpG, f = e.hpF, b = e.hpBar;
  let count = 0;
  for (let i = 0; i < 6 && g[i] !== -1; i++) count++;
  if (count <= 0) return;
  const baseX = Math.round(b.ax - cam.x - cam.sx) + 1;
  const topY = Math.round(b.ay - cam.y - cam.sy);
  const half = Math.trunc(((count - 2) * 6) / 2);
  const podFrame = Math.max(0, Math.min(7, b.podFrame));
  const left = img(HP_LEFT), mid = img(HP_MID), right = img(HP_RIGHT);
  if (left) ctx.drawImage(left, podFrame * 7, 0, 7, 9, baseX - half - 7, topY - 4, 7, 9);
  for (let i = 0; i < count - 2; i++) {
    if (mid) ctx.drawImage(mid, podFrame * 6, 0, 6, 9, baseX - half + i * 6, topY - 4, 6, 9);
  }
  if (right) ctx.drawImage(right, podFrame * 7, 0, 7, 9, baseX + half, topY - 4, 7, 9);
  // 血格：只有"半格/满格"才画，帧号取 f[]（满格停在 0 最黑、半格停在 8）
  for (let i = 0; i < count; i++) {
    const fx = f[i];
    if (fx === -1 || (g[i] !== 1 && g[i] !== 2)) continue;
    const sheet = img(i >= 3 ? SCORES_EXTRA : SCORES);
    if (!sheet) continue;
    ctx.drawImage(sheet, Math.max(0, Math.min(15, fx)) * 5, 0, 5, 6, baseX - count * 3 + i * 6, topY - 3, 5, 6);
  }
}

// 掉血流光：世界坐标的独立特效，8×9，以自身坐标为中心画（ba.java:488-520）
function drawHpFlows(ctx, currentState, cam) {
  const flows = currentState.hpFlows;
  if (!flows || !flows.length) return;
  for (const fl of flows) {
    const sheet = img(fl.extra ? HP_FLOW_EXTRA : HP_FLOW);
    if (!sheet) continue;
    ctx.drawImage(sheet, Math.max(0, Math.min(15, fl.frame)) * 8, 0, 8, 9,
      Math.round(fl.x - cam.x - cam.sx) - 4, Math.round(fl.y - cam.y - cam.sy) - 4, 8, 9);
  }
}

let state = null;

function drawEnemyCount(ctx) {
  const remaining = state.world.spawners
    .filter(s => s.enemy !== 0)
    .reduce((sum, s) => sum + Math.max(0, s.total - (s.kills || 0)), 0);
  drawBitmap(ctx, `^9~${remaining}`, state.viewW - 10, 8, { align: 'right' });
}

function drawLoadout(ctx) {
  const slots = [
    { slot: state.primaryWeapon, label: '主', x: 8 },
    { slot: state.secondaryWeapon, label: '副', x: 72 },
  ];
  for (const entry of slots) {
    const y = state.viewH - 48;
    ctx.fillStyle = 'rgba(5, 10, 20, 0.72)';
    ctx.fillRect(entry.x, y, 58, 38);
    ctx.strokeStyle = entry.slot >= 0 ? '#61758d' : '#334155';
    ctx.strokeRect(entry.x + 0.5, y + 0.5, 57, 37);
    ctx.font = '10px "Microsoft YaHei", sans-serif';
    ctx.textBaseline = 'top';
    ctx.textAlign = 'left';
    ctx.fillStyle = '#ffd775';
    ctx.fillText(entry.label, entry.x + 4, y + 3);
    const info = slotInfo(state, entry.slot + 1);
    if (!info) continue;
    const image = img(info.asset);
    if (image) {
      const scale = Math.min(27 / info.fw, 25 / info.fh, 1);
      const w = Math.max(1, Math.round(info.fw * scale));
      const h = Math.max(1, Math.round(info.fh * scale));
      ctx.drawImage(image, 0, 0, info.fw, info.fh, Math.round(entry.x + 29 - w / 2), Math.round(y + 18 - h / 2), w, h);
    }
    ctx.textAlign = 'right';
    ctx.fillStyle = info.qty > 0 ? '#fff' : '#7c8a9b';
    ctx.fillText(state.infiniteAmmo ? '×∞' : '×' + info.qty, entry.x + 54, y + 3);
  }
}

function drawStatus(ctx) {
  const p = state.player;
  const labels = [];
  if (p.infectTicks > 0) labels.push(`感染 ${Math.ceil(p.infectTicks / 5)}秒`);
  if (p.berserkTicks > 0) labels.push('狂暴');
  if (p.armorTicks > 0) labels.push('护甲');
  if (p.invisTicks > 0) labels.push('隐身');
  if (p.stunTicks > 0) labels.push('眩晕');
  if (!labels.length) return;
  ctx.save();
  ctx.font = '11px "Microsoft YaHei", sans-serif';
  ctx.textAlign = 'right';
  ctx.textBaseline = 'top';
  const w = ctx.measureText(labels.join(' · ')).width;
  ctx.fillStyle = 'rgba(5,10,20,0.7)';
  ctx.fillRect(state.viewW - w - 14, state.viewH - 63, w + 10, 17);
  ctx.fillStyle = p.infectTicks > 0 ? '#8be58b' : '#ffd775';
  ctx.fillText(labels.join(' · '), state.viewW - 9, state.viewH - 60);
  ctx.restore();
}

function drawRespawn(ctx) {
  const p = state.player;
  if (!p?.dead || !Number.isFinite(p.respawnAt)) return;
  const seconds = Math.max(0, Math.ceil((p.respawnAt - state.clock) / 25));
  ctx.save();
  ctx.textAlign = 'center';
  ctx.textBaseline = 'middle';
  ctx.fillStyle = 'rgba(0,0,0,0.68)';
  ctx.fillRect(state.viewW / 2 - 110, state.viewH / 2 - 34, 220, 68);
  ctx.strokeStyle = '#ff7b72';
  ctx.strokeRect(state.viewW / 2 - 110, state.viewH / 2 - 34, 220, 68);
  ctx.fillStyle = '#fff';
  ctx.font = 'bold 20px "Microsoft YaHei",sans-serif';
  ctx.fillText('你已阵亡', state.viewW / 2, state.viewH / 2 - 10);
  ctx.fillStyle = '#ffd775';
  ctx.font = '16px "Microsoft YaHei",sans-serif';
  ctx.fillText(`${seconds} 秒后复活`, state.viewW / 2, state.viewH / 2 + 18);
  ctx.restore();
}

function drawMessage(ctx) {
  if (state.messageTicks <= 0 || !state.message) return;
  // 原版位图字体没有汉字；中文消息回退系统字体，避免整条消息消失。
  if (/[^\x00-\xff]/.test(state.message)) {
    ctx.save();
    ctx.font = '13px sans-serif';
    ctx.textBaseline = 'top';
    const w = ctx.measureText(state.message).width;
    const x = Math.max(4, state.viewW - w - 8), y = state.viewH - 20;
    ctx.fillStyle = '#000'; ctx.fillText(state.message, x + 1, y + 1);
    ctx.fillStyle = '#fff'; ctx.fillText(state.message, x, y);
    ctx.restore();
    return;
  }
  const w = measureBitmap(state.message);
  drawBitmap(ctx, state.message, Math.max(4, state.viewW - w - 8), state.viewH - 20, 0);
}

function drawVignette(ctx) {
  const w = state.viewW, height = state.viewH;
  if (w <= 0 || height <= 0) return;
  const c = img(CORNER), v = img(VERTICAL), hz = img(HORIZONTAL);
  if (!c) return;
  ctx.save();
  // 四角：overlay_corn 是 352×88 的 4 帧图集，帧序 0=左下 1=左上 2=右上 3=右下（bi.java:2515 / 4218-4230）。
  ctx.drawImage(c, 88 * 1, 0, 88, 88, 0, 0, 88, 88);
  ctx.drawImage(c, 88 * 2, 0, 88, 88, w - 88, 0, 88, 88);
  ctx.drawImage(c, 88 * 3, 0, 88, 88, w - 88, height - 88, 88, 88);
  ctx.drawImage(c, 88 * 0, 0, 88, 88, 0, height - 88, 88, 88);
  // 左右竖边：overlay_horiz 是 176×4 的两帧（帧1靠左、帧0靠右），按 4px 逐段平铺（bi.java:4232-4240）。
  if (hz && height - 176 >= 4) {
    for (let y = 88; y + 4 <= height - 88; y += 4) {
      ctx.drawImage(hz, 88 * 1, 0, 88, 4, 0, y, 88, 4);
      ctx.drawImage(hz, 88 * 0, 0, 88, 4, w - 88, y, 88, 4);
    }
  }
  // 上下横边：overlay_vert 是 8×88 的两帧（帧1靠上、帧0靠下），按 4px 逐段平铺（bi.java:4242-4250）。
  if (v && w - 176 >= 4) {
    for (let x = 88; x + 4 <= w - 88; x += 4) {
      ctx.drawImage(v, 4 * 1, 0, 4, 88, x, 0, 4, 88);
      ctx.drawImage(v, 4 * 0, 0, 4, 88, x, height - 88, 4, 88);
    }
  }
  ctx.restore();
}

export function renderHud(ctx, currentState, cam) {
  state = currentState;
  drawVignette(ctx);
  for (const e of state.entities) {
    if (!e.dead) drawHpPod(ctx, e, cam);
  }
  drawHpFlows(ctx, state, cam);
  // 这里原本还画"飘伤害数字"，已按原版删掉：原版没有任何把伤害值画成文字的代码
  // （ba 的 String 字段全代码没有赋值点），而上一版是拿 hp_scores.png 的灰块当数字画的，
  // 头顶因此多出一条灰斑、正好压在血条上。
  drawEnemyCount(ctx);
  drawLoadout(ctx);
  drawStatus(ctx);
  drawRespawn(ctx);
  drawMessage(ctx);
  ctx.imageSmoothingEnabled = false;
}

export function renderScore(ctx, currentState) {
  const w = ctx.canvas.width, h = ctx.canvas.height;
  const p = currentState.player;
  const kills = currentState.world.spawners.reduce((sum, s) => sum + (s.kills || 0), 0);
  const total = currentState.world.spawners.reduce((sum, s) => sum + (s.enemy ? s.total : 0), 0);
  const rows = currentState.world.mode === 'campaign'
    ? [
      ['地图', currentState.mapName],
      ['生命', `${p.hp} / ${p.maxHp}`],
      ['状态', [p.infectTicks > 0 ? `感染 ${Math.ceil(p.infectTicks / 5)}秒` : '', p.berserkTicks > 0 ? '狂暴' : '', p.armorTicks > 0 ? '护甲' : '', p.invisTicks > 0 ? '隐身' : ''].filter(Boolean).join(' · ') || '正常'],
      ['敌人', `${kills} / ${total}`],
      ['用时', `${Math.floor(currentState.clock / 25)} 秒`],
    ]
    : [
      ['模式', currentState.world.mode],
      ['蓝队', currentState.teamScores?.[0] || 0],
      ['红队', currentState.teamScores?.[1] || 0],
      ...currentState.entities.filter(e => !e.dead).map(e => [e.isPlayer ? '你' : `玩家${e.id}`, `${e.kills || 0} 杀 / ${e.deaths || 0} 死`]),
    ];
  const pw = Math.min(360, w - 32), ph = 80 + rows.length * 32;
  const x = (w - pw) / 2, y = (h - ph) / 2;
  ctx.save();
  ctx.setTransform(1, 0, 0, 1, 0, 0);
  ctx.fillStyle = 'rgba(5,10,20,0.88)';
  ctx.fillRect(x, y, pw, ph);
  ctx.strokeStyle = '#d7ad55';
  ctx.lineWidth = 2;
  ctx.strokeRect(x + 1, y + 1, pw - 2, ph - 2);
  ctx.font = 'bold 22px "Microsoft YaHei", sans-serif';
  ctx.fillStyle = '#ffd775';
  ctx.textAlign = 'center';
  ctx.fillText('战况', w / 2, y + 36);
  ctx.font = '15px "Microsoft YaHei", sans-serif';
  rows.forEach(([label, value], i) => {
    const ry = y + 70 + i * 32;
    ctx.textAlign = 'left';
    ctx.fillStyle = '#9fb1c5';
    ctx.fillText(label, x + 28, ry);
    ctx.textAlign = 'right';
    ctx.fillStyle = label === '状态' && value !== '正常' ? '#8be58b' : '#fff';
    ctx.fillText(value, x + pw - 28, ry);
  });
  ctx.textAlign = 'center';
  ctx.font = '12px "Microsoft YaHei", sans-serif';
  ctx.fillStyle = '#9fb1c5';
  ctx.fillText('按住 Tab 显示 · 松开返回', w / 2, y + ph - 18);
  ctx.restore();
}
