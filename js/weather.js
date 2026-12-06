import { img } from './assets.js';

const CLOUDS = [
  { sheet: 'fx/cloud0.png', fw: 161, fh: 93 },
  { sheet: 'fx/cloud1.png', fw: 141, fh: 106 },
  { sheet: 'fx/cloud2.png', fw: 111, fh: 105 },
];

export const weatherPaths = [
  'fx/rain0.png', 'fx/rain1.png', 'fx/rain2.png', 'fx/rain_drop.png',
  'fx/cloud0.png', 'fx/cloud1.png', 'fx/cloud2.png',
];

export function createWeather(state, settings) {
  let vw = 240, vh = 320, clock = -1;
  let angle = 45, wind = 0, amplitude = 50, vertical = 1;
  let v = 1, t = 20, lightningAt = -1, flash = false, rainFrame = 0;
  let clouds = [];
  const splashes = [];

  function duration() {
    if (v === 5) return 300 + Math.floor(Math.random() * 600);
    if (v === 2) return 150 + Math.floor(Math.random() * 350);
    if (v === 1 || v === 3) return 30;
    return 20;
  }

  function resize(width, height) {
    vw = width;
    vh = height;
    // 原版 bi.java:1392 按地图格数算云：(w-2)*(h-2)/100；map0 42×17 → 6 朵。
    const target = Math.max(1, Math.floor((state.world.w - 2) * (state.world.h - 2) / 100));
    if (clouds.length > target) clouds.length = target;
    for (let attempt = 0; attempt < 3000 && clouds.length < target; attempt++) {
      const spec = CLOUDS[Math.floor(Math.random() * CLOUDS.length)];
      const x = Math.random() * (state.world.w * 30 + vw / 2 - 150) - spec.fw / 2;
      const y = Math.random() * (state.world.h * 30 + vh / 2 - 100) - spec.fh / 2;
      if (clouds.some(c => Math.abs(c.x - x) < (c.spec.fw + spec.fw) / 2 && Math.abs(c.y - y) < (c.spec.fh + spec.fh) / 2)) continue;
      clouds.push({ spec, x, y });
    }
  }

  function enabled() {
    return settings.weather && !settings.lowQuality;
  }

  function update(ticks) {
    clock = ticks;
    if (!enabled()) { flash = false; return; }
    if (ticks % 3 === 0) {
      angle = (angle + wind + 360) % 360;
      if (wind === 0 && Math.random() < 1 / 140) wind = Math.floor(Math.random() * 3) - 1;
      else if (wind !== 0 && Math.random() < 0.01) wind = 0;
      amplitude = Math.max(30, Math.min(80, amplitude + vertical));
      if (vertical === 0 && Math.random() < 1 / 80) vertical = Math.floor(Math.random() * 4) - 2;
      else if (vertical !== 0 && Math.random() < 0.05) vertical = 0;
    }
    // 原版 s.java:86-92：位置以 1/100 px 存，每 tick 只走 c/100 像素（0.3~0.8px）。
    const radians = angle / 360 * Math.PI * 6;
    const stepX = amplitude / 100 * Math.sin(radians);
    const stepY = amplitude / 100 * Math.cos(radians);
    for (const cloud of clouds) {
      cloud.x += stepX;
      cloud.y += stepY;
      const maxX = state.world.w * 30, maxY = state.world.h * 30;
      if (ticks % 5 === 0) {
        if (cloud.x > maxX) cloud.x = -cloud.spec.fw;
        if (cloud.y > maxY) cloud.y = -cloud.spec.fh;
        if (cloud.x < -cloud.spec.fw) cloud.x = maxX;
        if (cloud.y < -cloud.spec.fh) cloud.y = maxY;
      }
    }

    rainFrame = ((ticks >> 1) + 1) & 3;
    flash = false;
    // 原版 bi.java:3831：每 tick 1/50，且要求剩余时间 > 10
    if (v === 3 && lightningAt < 0 && t > 10 && Math.random() < 1 / 50) lightningAt = 5 + Math.floor(Math.random() * (t - 5));
    if (v === 3 && lightningAt >= 0 && (t === lightningAt || t === lightningAt - 2)) flash = true;
    if (v === 3 && lightningAt >= 0 && t === lightningAt) {
      lightningAt = -1;
      state.sfx?.('thunder');
    }

    if (v !== 0) {
      const group = v === 1 || v === 5 ? 0 : v === 3 ? 2 : 1;
      if (Math.random() < 1 / (3 - group)) splashes.push({ x: Math.random() * vw, y: Math.random() * vh, frame: 0 });
    }
    for (const splash of splashes) splash.frame++;
    for (let i = splashes.length - 1; i >= 0; i--) if (splashes[i].frame >= 5) splashes.splice(i, 1);

    if (--t <= 0) {
      v = (v + 1) % 6;
      t = duration();
      lightningAt = -1;
    }
  }

  function drawCloud(ctx, spec, frame, x, y, cx, cy) {
    const sheet = img(spec.sheet);
    if (!sheet) return;
    ctx.drawImage(sheet, frame * spec.fw, 0, spec.fw, spec.fh, Math.round(x - cx), Math.round(y - cy), spec.fw, spec.fh);
  }

  function render(ctx, cam) {
    if (!enabled()) return;
    const cx = cam.x + cam.sx, cy = cam.y + cam.sy;
    for (const cloud of clouds) {
      const x = cloud.x, y = cloud.y, spec = cloud.spec;
      if (x + spec.fw < cx - 80 || y + spec.fh < cy - 80 || x > cx + vw + 80 || y > cy + vh + 80) continue;
      // 原版 n.java:57-77：远层相对屏幕中心缩放 100/(半屏宽)，再减 45/70。
      const farX = x + (x - cx - vw / 2 + spec.fw / 2) * 100 / (vw / 2) - 45;
      const farY = y + (y - cy - vh / 2 + spec.fh / 2) * 100 / (vh / 2) - 70;
      drawCloud(ctx, spec, 1, x, y, cx, cy);
      drawCloud(ctx, spec, 0, farX, farY, cx, cy);
    }

    if (v !== 0) {
      const group = v === 1 || v === 5 ? 0 : v === 3 ? 2 : 1;
      const sheet = img('fx/rain' + group + '.png');
      if (sheet) {
        const startX = ((-cx % 50) + 50) % 50, startY = ((-cy % 80) + 80) % 80;
        let frame = rainFrame;
        for (let x = startX; x < vw; x += 50) for (let y = startY; y < vh; y += 80) {
          ctx.drawImage(sheet, frame * 50, 0, 50, 80, Math.round(x), Math.round(y), 50, 80);
          frame = (frame + 1) & 3;
        }
      }
    }

    const drop = img('fx/rain_drop.png');
    if (drop) for (const splash of splashes) {
      ctx.drawImage(drop, splash.frame * 16, 0, 16, 16, Math.round(splash.x), Math.round(splash.y), 16, 16);
    }
    if (flash) {
      ctx.fillStyle = '#fff';
      ctx.fillRect(0, 0, vw, vh);
    }
  }

  function debug() {
    return { enabled: enabled(), v, t, lightningAt, flash, clouds: clouds.length, splashes: splashes.length, rainFrame, vw, vh, sample: clouds[0] ? { x: clouds[0].x, y: clouds[0].y } : null };
  }

  function setState(nextV, ticks = 30) {
    v = Math.max(0, Math.min(5, nextV));
    t = ticks;
    lightningAt = -1;
    flash = false;
  }

  return { resize, update, render, debug, setState };
}
