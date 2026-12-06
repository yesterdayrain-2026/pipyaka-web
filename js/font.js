import { img } from './assets.js';

let metrics = null, fontMap = null;
const tintCache = new Map();

export async function initFont() {
  metrics = await fetch('data/font.json').then(r => r.json());
  fontMap = new Map(metrics.glyphs.map(g => [g.ch, g]));
}

function tintedFont(palette) {
  if (tintCache.has(palette)) return tintCache.get(palette);
  const src = img('font/font.png');
  const c = document.createElement('canvas');
  c.width = 851; c.height = 13;
  const x = c.getContext('2d');
  x.drawImage(src, 0, 0);
  x.globalCompositeOperation = 'source-atop';
  x.fillStyle = palette === 1 ? 'rgba(255,255,255,0.4)' : palette === 2 ? '#80f0c0' : '#fff';
  x.fillRect(0, 0, c.width, c.height);
  tintCache.set(palette, c);
  return c;
}

function tokenize(text) {
  const out = [];
  for (let i = 0; i < text.length;) {
    const ch = text[i];
    if (ch === '^' || ch === '`') {
      let j = i + 1;
      while (j < text.length && text[j] >= '0' && text[j] <= '9') j++;
      if (text[j] === '~') { out.push(ch === '^' ? { icon: true, id: Number(text.slice(i + 1, j)) } : { palette: Number(text.slice(i + 1, j)) }); i = j + 1; continue; }
    }
    out.push({ ch });
    i++;
  }
  return out;
}

export function measureBitmap(text) {
  if (!fontMap) return text.length * 7;
  let w = 0;
  for (const t of tokenize(text)) {
    if (t.icon) w += (img(`font/icons/ico${t.id}.png`)?.naturalWidth || 20) + 1;
    else if (t.palette === undefined) {
      const g = fontMap.get(t.ch);
      w += g ? g.w + 1 : 0;   // CJK 在位图字体中跳过（原版语义）
    }
  }
  return w;
}

export function drawBitmap(ctx, text, x, y, opts = {}) {
  if (!fontMap) return;
  const align = opts.align || 'left';
  let px = x;
  if (align === 'center') px -= measureBitmap(text) / 2;
  else if (align === 'right') px -= measureBitmap(text);
  let palette = opts.palette ?? 0;
  const baseY = Math.round(y);
  for (const t of tokenize(text)) {
    if (t.palette !== undefined) {
      palette = t.palette;
      continue;
    }
    if (t.icon) {
      const im = img(`font/icons/ico${t.id}.png`);
      if (im) ctx.drawImage(im, Math.round(px), Math.round(y + (13 - im.naturalHeight) / 2));
      px += (im?.naturalWidth || 20) + 1;
      continue;
    } else {
      const g = fontMap.get(t.ch);
      if (g) {
        const font = tintedFont(palette);
        ctx.drawImage(font, g.x, 0, g.w, 13, Math.round(px), baseY, g.w, 13);
        px += g.w + 1;
      }
    }
  }
  return px;
}

export function drawSystem(ctx, text, x, y, opts = {}) {
  ctx.save();
  ctx.font = opts.font || '13px sans-serif';
  ctx.textAlign = opts.align || 'left';
  ctx.textBaseline = 'top';
  ctx.fillStyle = opts.color || '#fff';
  if (opts.shadow !== false) {
    ctx.fillStyle = '#000';
    ctx.fillText(text, x + 1, y + 1);
    ctx.fillStyle = opts.color || '#fff';
  }
  ctx.fillText(text, x, y);
  ctx.restore();
}