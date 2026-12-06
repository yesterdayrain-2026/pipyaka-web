import { TILE, DIR_DX, DIR_DY } from './const.js';
import { img } from './assets.js';
import { renderCraters, renderDebris, renderFx } from './fx.js';
import { brSprite } from './items.js';
import { renderHud, renderScore } from './hud.js';
import { isHeld } from './input.js';
import { renderMultiplayer, renderCtfBases, renderCtfFlags } from './modes.js';

// 自适应视口：整数缩放，宽屏显示更多地图（用户拍板方案）
export function setupCanvas(canvas) {
  const resize = () => {
    canvas.width = innerWidth;
    canvas.height = innerHeight;
  };
  addEventListener('resize', resize);
  resize();
}

export function viewZoom(canvas) {
  return Math.max(1, Math.min(4, Math.floor(Math.min(canvas.width / 240, canvas.height / 320))));
}

function drawFrame(ctx, image, fw, fh, frame, x, y) {
  if (!image) return;
  ctx.drawImage(image, frame * fw, 0, fw, fh, Math.round(x), Math.round(y), fw, fh);
}

export function render(ctx, canvas, world, cam, state) {
  const zoom = viewZoom(canvas);
  const vw = canvas.width / zoom, vh = canvas.height / zoom;
  ctx.imageSmoothingEnabled = false;
  ctx.setTransform(zoom, 0, 0, zoom, 0, 0);
  ctx.fillStyle = '#000';
  ctx.fillRect(0, 0, vw, vh);

  const cx = cam.x + cam.sx, cy = cam.y + cam.sy;
  const x0 = Math.max(0, Math.floor(cx / TILE) - 2);
  const y0 = Math.max(0, Math.floor(cy / TILE) - 2);
  const x1 = Math.min(world.w - 1, Math.ceil((cx + vw) / TILE) + 2);
  const y1 = Math.min(world.h - 1, Math.ceil((cy + vh) / TILE) + 2);

  // L1/L2 地面与迹线
  const grass = img('ground_grass.png'), trails = img('trails.png');
  for (let x = x0; x <= x1; x++) for (let y = y0; y <= y1; y++) {
    const g = world.ground[x][y];
    if (g > 0) drawFrame(ctx, grass, 30, 30, g - 1, x * TILE - cx, y * TILE - cy);
    const t = world.trails[x][y];
    if (t > 0) drawFrame(ctx, trails, 30, 30, t - 1, x * TILE - cx, y * TILE - cy);
  }

  // 弹坑（地面贴花）
  renderCraters(ctx, state, cx, cy);

  // 地面层装饰（cell.da，角色之下）
  drawDecor(ctx, world, cx, cy, x0, y0, x1, y1, 'da');

  // 原版 ay subtype5 的任务标记（不是传送点）
  renderObjective(ctx, world, cx, cy, state);
  drawTeamPods(ctx, state, cam, cx, cy);
  renderCtfBases(ctx, state, cam);

  // 陷阱（地面层）
  for (const t of state.traps) {
    const w = t.w;
    const x = t.x * TILE + 15 - w.frame.w / 2 - cx;
    const y = t.y * TILE + 15 - w.frame.h / 2 - cy;
    let angle = 0;
    if (w.id === 11 || w.name?.includes('耙')) {
      const near = state.entities.find(e => !e.dead && !e.air &&
        Math.abs(e.j - t.x) + Math.abs(e.k - t.y) === 1);
      if (near) angle = near.j < t.x ? -0.22 : near.j > t.x ? 0.22 : 0;
    }
    ctx.save();
    if (angle) {
      ctx.translate(Math.round(x + w.frame.w / 2), Math.round(y + w.frame.h));
      ctx.rotate(angle);
      drawFrame(ctx, img(w.asset), w.frame.w, w.frame.h, t.frame, -w.frame.w / 2, -w.frame.h);
    } else drawFrame(ctx, img(w.asset), w.frame.w, w.frame.h, t.frame, x, y);
    ctx.restore();
  }

  // 道具/武器拾取点
  const pf = Math.floor((state.clock || 0) / 4);
  for (const b of state.world.brs) {
    if (!b.active) continue;
    const sp = brSprite(b.br);
    if (!sp) continue;
    drawFrame(ctx, img(sp.sheet), sp.fw, sp.fh, pf % sp.n, b.x * TILE + 15 - sp.fw / 2 - cx, b.y * TILE + 15 - sp.fh / 2 - cy);
  }
  for (const w of state.world.weaponSpawns) {
    if (!w.active) continue;
    const def = state.values.weapons[w.weapon];
    drawFrame(ctx, img(def.asset), def.frame.w, def.frame.h, pf % def.frame.n, w.x * TILE + 15 - def.frame.w / 2 - cx, w.y * TILE + 15 - def.frame.h / 2 - cy);
  }

  // 原版碎片属于地面物理层，不覆盖所有墙体和角色。
  renderDebris(ctx, state, cx, cy);

  // 实体与门/房底层按行交错：门外角色在前，门内角色在后。
  drawLayeredEntities(ctx, world, cam, state, cx, cy);
  renderCtfFlags(ctx, state, cam);

  // 普通弹体；菠萝在原版属于最上层单独绘制。
  for (const p of state.projs) if (![5, 6, 7, 8].includes(p.id)) drawProjectile(ctx, p, cx, cy);

  // L10.4 物件盖角色：aq 墙体/树/房/井/箱
  for (const o of world.aqs) {
    if (o.invisible || o.type === 2 || o.type === 3) continue;
    const sx = o.px + o.dx - cx, sy = o.py + o.dy - cy;
    if (sx < -160 || sy < -160 || sx > vw + 60 || sy > vh + 60) continue;
    drawAq(ctx, o, sx, sy, cx, cy, state);
  }

  // 上层装饰（cell.db，角色之上）
  drawDecor(ctx, world, cx, cy, x0, y0, x1, y1, 'db');

  // 树冠/房顶上层 pass
  for (const o of world.aqs) {
    if (o.invisible) continue;
    const sx = o.px + o.dx - cx, sy = o.py + o.dy - cy;
    if (sx < -200 || sy < -200 || sx > vw + 100 || sy > vh + 100) continue;
    if (o.type === 4 && o.p2 > 0) {
      // docs/02 §5：树冠中心 = (格中心x+n2, 格中心y-60+n3)，视差仅帧<7
      const f = o.p2 - 1;
      let n2 = 0, n3 = 12;
      if (o.p1 === 0) n3 += 5;
      if (f === 7 || f === 8) { if (f === 7) n2 = -1; n3 -= 12; if (o.p1 !== 0) n3 -= 5; }
      if (f === 0) n3 += 5;
      const crX = o.px + 15 + n2, crY = o.py + 15 - 60 + n3;
      let nx = 0, ny = 0;
      if (f < 7) {
        nx = (vw / 2 - (crX - cx)) * 12 / (vw / 2);
        ny = (vh / 2 - (crY - cy)) * 12 / (vh / 2);
      }
      drawFrame(ctx, img('tree_crowns.png'), 105, 92, f, crX - nx - 52 - cx, crY - ny - 46 - cy);
    } else if (o.type === 3) {
      const top = img(o.p2 === 1 ? 'bombaka_house_top.png' : 'house_top.png');
      if (top) ctx.drawImage(top, Math.round(o.px - 30 - cx), Math.round(o.py - 30 - cy));
    }
  }

  // 菠萝/硬菠萝：墙、树、房屋之后绘制。
  for (const p of state.projs) if ([5, 6, 7, 8].includes(p.id)) drawProjectile(ctx, p, cx, cy);

  // 爆炸/闪光特效
  renderFx(ctx, state, cx, cy);

  // 地图边界暗角（L10.1）
  const ov = img('fx/map_overlay.png');
  if (ov) {
    for (let x = x0; x <= x1; x++) for (let y = y0; y <= y1; y++) {
      const sx = x * TILE - cx, sy = y * TILE - cy;
      if (y === 1) drawFrame(ctx, ov, 30, 30, 0, sx, sy - 15);
      if (x === world.w - 2) drawFrame(ctx, ov, 30, 30, 1, sx + 15, sy);
      if (y === world.h - 2) drawFrame(ctx, ov, 30, 30, 2, sx, sy + 15);
      if (x === 1) drawFrame(ctx, ov, 30, 30, 3, sx - 15, sy);
    }
  }

  state.weather?.render(ctx, cam);
  // 演示模式（主菜单背景）不画 HUD 和结算遮罩：后台那局只是"活背景"。
  if (!state.demo) renderMultiplayer(ctx, state, cam);
  if (!state.demo) {
    renderHud(ctx, state, cam);
    if (isHeld('score')) renderScore(ctx, state);
  }

  if (state.demo) {
    // 什么都不画
  } else if (state.round?.phase === 'finished') {
    const winner = state.round.winner;
    const title = winner === null ? '平局' : winner === 0 ? '蓝队胜利' : '红队胜利';
    ctx.setTransform(1, 0, 0, 1, 0, 0);
    ctx.fillStyle = 'rgba(0,0,0,0.62)';
    ctx.fillRect(0, 0, canvas.width, canvas.height);
    ctx.fillStyle = '#ffd24a';
    ctx.font = 'bold 32px "Microsoft YaHei",sans-serif';
    ctx.textAlign = 'center';
    ctx.fillText(title, canvas.width / 2, canvas.height / 2 - 34);
    ctx.fillStyle = '#fff';
    ctx.font = 'bold 22px "Microsoft YaHei",sans-serif';
    ctx.fillText(`蓝队 ${state.teamScores[0]} : ${state.teamScores[1]} 红队`, canvas.width / 2, canvas.height / 2 + 4);
    ctx.fillStyle = '#b9c8d9';
    ctx.font = '14px "Microsoft YaHei",sans-serif';
    ctx.fillText(state.net?.role === 'join' ? '等待主机开始下一局…' : 'Enter → 再来一局', canvas.width / 2, canvas.height / 2 + 42);
    ctx.textAlign = 'left';
  } else if (state.win || state.lose) {
    ctx.setTransform(1, 0, 0, 1, 0, 0);
    ctx.fillStyle = 'rgba(0,0,0,0.55)';
    ctx.fillRect(0, 0, canvas.width, canvas.height);
    ctx.fillStyle = state.win ? '#ffd24a' : '#f44';
    ctx.font = 'bold 28px monospace';
    ctx.textAlign = 'center';
    ctx.fillText(state.campaignComplete ? 'CAMPAIGN COMPLETE' : state.win ? 'VICTORY' : 'DEFEAT', canvas.width / 2, canvas.height / 2 - 10);
    ctx.fillStyle = '#fff';
    ctx.font = '14px monospace';
    ctx.fillText(state.campaignComplete ? 'Enter → 返回第一关' : state.win ? 'Enter → 下一关' : 'Enter → 重试', canvas.width / 2, canvas.height / 2 + 20);
    ctx.textAlign = 'left';
  }

  state.menu?.render(ctx);
  state.inventory?.render(ctx);

  if (state.debugText) {
    ctx.setTransform(1, 0, 0, 1, 0, 0);
    ctx.fillStyle = '#0f0';
    ctx.font = '12px monospace';
    ctx.fillText(state.debugText, 8, canvas.height - 8);
  }
}

// 精灵规格：sheet/帧宽高/阴影（渲染规格报告 + 资产实测）
const SPRITE = {
  0: { sheet: 'chars/pipyaka.png', fw: 30, fh: 30, shadow: 'fx/shadows/shadow_medium.png', sw: 34, sh: 18, sf: 4 },
  1: { sheet: 'chars/bombaka.png', fw: 30, fh: 30, shadow: 'fx/shadows/shadow_medium.png', sw: 34, sh: 18, sf: 4 },
  2: { sheet: 'chars/slonyaka.png', fw: 80, fh: 80, shadow: 'fx/shadows/shadow_big.png', sw: 68, sh: 36, sf: 4 },
  3: { sheet: 'chars/ulityaka.png', fw: 40, fh: 40, shadow: 'fx/shadows/shadow_medium2.png', sw: 47, sh: 25, sf: 4 },
  4: { sheet: 'chars/cannon.png', fw: 54, fh: 54, shadow: 'fx/shadows/shadow_big.png', sw: 68, sh: 36, sf: 4 },
  9: { sheet: 'chars/spider.png', fw: 30, fh: 24, shadow: 'fx/shadows/shadow_small.png', sw: 20, sh: 15, sf: 1 },
};
const SKIN = {
  5: { sheet: 'chars/skins/bombaka_kamikadze.png', fw: 40, fh: 40 },
  6: { sheet: 'chars/skins/bombaka_rocketman.png', fw: 40, fh: 40 },
  7: { sheet: 'chars/skins/bombaka_miner.png', fw: 40, fh: 40 },
};

function drawProjectile(ctx, p, cx, cy) {
  const w = p.w;
  const sh = img('fx/shadows/shadow_small.png');
  if (p.id !== -4 && sh) ctx.drawImage(sh, Math.round(p.px - 10 - cx), Math.round(p.py - cy));
  const visualHeight = p.id === 5 || p.id === 6 ? Math.max(0, p.e / 10 - 30) : p.e / 10;
  drawFrame(ctx, img(w.asset), w.frame.w, w.frame.h, p.frame, p.px - w.frame.w / 2 - cx, p.py + 15 - w.frame.h - visualHeight - cy);
}

function drawStatusHat(ctx, e, sx, by, lx) {
  // Slonyaka 的原版 C=-2 常驻狂暴只用于碰撞/击飞，不显示牛角帽。
  if (e.type === 2) return;
  const hat = e.berserkTicks > 0
    ? { sheet: 'items/berserker.png', fw: 35, fh: 35, offset: -13 }
    : e.invisTicks > 0
      ? { sheet: 'items/invisible.png', fw: 35, fh: 35, offset: -19 }
      : e.armorTicks > 0
        ? { sheet: 'items/kaska.png', fw: 36, fh: 36, offset: -6 }
        : null;
  if (hat) drawFrame(ctx, img(hat.sheet), hat.fw, hat.fh, e.animFrame % 12, Math.round(sx - hat.fw / 2 + lx), Math.round(by + hat.offset));
}

function drawTeamPods(ctx, state, cam, cx, cy) {
  const image = img('fx/team_pods.png');
  if (!image) return;
  for (const e of state.entities) {
    if (e.dead || e.team < 0 || e.e / 10 >= 20) continue;
    if (e.invisTicks > 0 && !e.isPlayer) continue;
    let frame;
    if (state.world.mode === 'campaign') {
      if (!e.isPlayer) continue;
      frame = 9;
    } else {
      frame = e.team === 0 ? 7 : 2;
    }
    ctx.drawImage(image, frame * 36, 0, 36, 24,
      Math.round(e.px - 18 - cx), Math.round(e.py - 6 - cy), 36, 24);
  }
}

function drawLayeredEntities(ctx, world, cam, state, cx, cy) {
  const sorted = state.entities.filter(e => !e.dead).sort((a, b) => a.py - b.py);
  const layered = world.aqs
    .filter(o => !o.invisible && (o.type === 2 || o.type === 3))
    .sort((a, b) => a.y - b.y || a.x - b.x);
  let index = 0;
  for (const object of layered) {
    while (index < sorted.length && sorted[index].k <= object.y) {
      drawEntity(ctx, sorted[index++], cx, cy, state);
    }
    const sx = object.px + object.dx - cx, sy = object.py + object.dy - cy;
    drawAq(ctx, object, sx, sy, cx, cy, state);
  }
  while (index < sorted.length) drawEntity(ctx, sorted[index++], cx, cy, state);
}

function drawEntity(ctx, e, cx, cy, state) {
  const spec = SPRITE[e.type === 5 || e.type === 6 || e.type === 7 || e.type === 8 ? 1 : e.type];
  if (!spec) return;
  const sx = e.px - cx, sy = e.py - cy;
  const height = e.e / 10;
  // 原版 az.java:3338/3352：外人隐身连阴影都不画；本地隐身阴影帧强制 3（最透明）。
  const hidden = e.invisTicks > 0 && !e.isPlayer;
  if (!hidden) {
    const sf = e.invisTicks > 0 ? 3 : Math.min(spec.sf - 1, Math.max(0, Math.floor(height / 20)));
    drawFrame(ctx, img(spec.shadow), spec.sw, spec.sh, sf, sx - spec.sw / 2, sy + 7 - spec.sh / 2);
  }
  // 后坐倾斜（docs/02）：0→y-lean 1→x+lean 2→y+lean 3→x-lean
  let lx = 0, ly = 0;
  if (e.lean > 0) {
    if (e.dir === 0) ly = -e.lean; else if (e.dir === 1) lx = e.lean;
    else if (e.dir === 2) ly = e.lean; else lx = -e.lean;
  }
  const bx = sx - spec.fw / 2 + lx, by = sy + 15 - spec.fh - height + ly;
  if (!e.isPlayer && e.invisTicks > 0) {
    drawStatusHat(ctx, e, sx, by, lx);
    return;
  }
  drawFrame(ctx, img(spec.sheet), spec.fw, spec.fh, e.animFrame, bx, by);
  const skin = SKIN[e.type];
  if (skin) {
    const im = img(skin.sheet);
    if (im) {
      const frames = Math.max(1, Math.floor(im.width / skin.fw));
      const frame = e.animFrame % frames;
      ctx.drawImage(im, frame * skin.fw, 0, skin.fw, skin.fh,
        Math.round(sx - skin.fw / 2 + lx), Math.round(sy + 15 - skin.fh - height + ly),
        skin.fw, skin.fh);
    }
  }
  if (e.type === 0 && e.hp > 0) {
    const normalMax = Math.max(1, e.maxHp);
    if (e.hp < normalMax * 2 / 3) {
      drawFrame(ctx, img('fx/pipyaka_hurt1.png'), 30, 30, e.animFrame, Math.round(bx), Math.round(by - 2));
    }
    if (e.hp < normalMax / 2) {
      drawFrame(ctx, img('fx/pipyaka_hurt2.png'), 30, 30, e.animFrame, Math.round(bx), Math.round(by - 6));
    }
  }
  drawStatusHat(ctx, e, sx, by, lx);
  const shieldLeft = e.hitShieldUntil - state.clock;
  if (e.isPlayer && shieldLeft > 0 && shieldLeft <= 125) {
    ctx.save();
    ctx.globalAlpha = Math.floor(state.clock / 4) % 2 ? 0.35 : 0.85;
    ctx.strokeStyle = e.isPlayer ? '#ffe680' : '#fff';
    ctx.lineWidth = 2;
    ctx.beginPath();
    ctx.ellipse(Math.round(sx), Math.round(sy - spec.fh / 2 - height), spec.fw * 0.65, spec.fh * 0.7, 0, 0, Math.PI * 2);
    ctx.stroke();
    ctx.restore();
  }
}

function renderObjective(ctx, world, cx, cy, state) {
  if (!world.objective) return;
  const im = img('menu/pointer_circle.png');
  if (!im) return;
  const x = world.objective.x * TILE + 15 - im.width / 2 - cx;
  const y = world.objective.y * TILE + 15 - im.height / 2 - cy - Math.round(Math.sin((state.clock || 0) / 6) * 3);
  ctx.save();
  ctx.globalAlpha = 0.72 + Math.sin((state.clock || 0) / 8) * 0.18;
  ctx.drawImage(im, Math.round(x), Math.round(y));
  ctx.restore();
}


function drawDecor(ctx, world, cx, cy, x0, y0, x1, y1, slot) {
  for (let x = x0; x <= x1; x++) for (let y = y0; y <= y1; y++) {
    for (const idx of world.cells[x][y][slot]) {
      if (idx === -1) continue;
      const o = world.groundObjs[idx];
      const im = img(o.sprite);
      drawFrame(ctx, im, o.fw, o.fh, o.param, o.x - o.fw / 2 - cx, o.y - o.fh / 2 - cy);
    }
  }
}

function drawAq(ctx, o, sx, sy, cx, cy, state) {
  switch (o.type) {
    case 0: drawFrame(ctx, img('walls.png'), 45, 55, o.p1, sx, sy); break;
    case 1: drawFrame(ctx, img('wood_walls.png'), 55, 55, o.p1, sx, sy); break;
    case 2: { const im = img('gates.png'); if (im) ctx.drawImage(im, Math.round(sx), Math.round(sy)); break; }
    case 3: { const im = img(o.p2 === 1 ? 'bombaka_house_bottom.png' : 'house_bottom.png'); if (im) ctx.drawImage(im, Math.round(sx), Math.round(sy)); break; }
    case 4: {
      if (o.p2 >= 1 && o.p2 <= 7) {
        const sh = img('tree_shadow.png');
        if (sh) ctx.drawImage(sh, Math.round(o.px + 15 - 75 - cx), Math.round(o.py + 15 - 52 - cy));
      }
      drawFrame(ctx, img('tree_stubs.png'), 50, 60, o.p1, sx, sy);
      break;
    }
    case 5: {
      const im = img('well.png');
      if (im) ctx.drawImage(im, Math.round(sx), Math.round(sy));
      // 原版始终绘制 well_bail 水动画；使用后只改变动画/冷却状态。
      const bail = img('well_bail.png');
      if (bail) {
        const fw = bail.width / 6;
        // 原版 f78i：满水时 f79a.f615b = g-1（最后一帧），使用后为空帧 0；
        // 计时结束 p2>0 再回到满水帧。不做持续滚动动画。
        const f = (o.p2 > 0 && o.interactTicks <= 0) ? 5 : 0;
        ctx.drawImage(bail, f * fw, 0, fw, bail.height, Math.round(sx + 5), Math.round(sy + 15), fw, bail.height);
      }
      break;
    }
    case 7: {
      const im = img('box.png');
      if (im) ctx.drawImage(im, Math.round(sx), Math.round(sy));
      const p = state.player;
      const targetX = p.j + DIR_DX[p.dir], targetY = p.k + DIR_DY[p.dir];
      if (!p.dead && ((targetX === o.x && targetY === o.y) || (targetX - 1 === o.x && targetY === o.y))) {
        ctx.font = 'bold 10px monospace';
        ctx.textAlign = 'center';
        ctx.fillStyle = '#000';
        ctx.fillText('0', Math.round(sx + 15 + 1), Math.round(sy - 7 + 1));
        ctx.fillStyle = '#ffe680';
        ctx.fillText('0', Math.round(sx + 15), Math.round(sy - 7));
        ctx.textAlign = 'left';
      }
      break;
    }
  }
}