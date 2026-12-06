// 头顶血条：照原版 az.java 的状态机重写。
//
// 原版每个角色有 6 个"半格"单位 g[]：0 空 / 1 半格 / 2 满格 / -1 这一段根本不存在。
// 另外两个数组管动画：
//   f[] = 这一格现在画第几帧（-1 = 不画）
//   e[] = 这一格要往第几帧走（-1 = 没有动画在跑）
//
// hp_scores.png 不是一条 16 帧的渐变，而是**两段各 8 帧**（实测每帧平均 alpha）：
//   帧 0..7  → 175,156,136,117,98,80,60,39   给"满格"用，帧 0 最黑
//   帧 8..15 →  99, 89, 79,68,55,45,35,26   给"半格"用，帧 8 最黑
// 所以原版：满格稳定停在帧 0（最黑），出现时从帧 7 走到 0；
//           半格稳定停在帧 8，出现时从帧 15 走到 8；
//           消失时反过来往 7 / 15 走（变淡）。
// 上一版把满格画成帧 7、半格画成帧 15 —— 那正好是两段里**最淡**的一帧，
// 所以整条血条发灰、几乎看不见，和原版"黑格子"完全不是一个观感。
//
// 会动的只有三样：
//   1) 格子灰阶：每 2 帧走 1 帧（az.java:2975-2989）
//   2) 两端白轨道 hp_pod：受伤时淡入到帧 0，超时后淡出到帧 7（az.java:927-929 / 3013-3015）
//   3) 掉血那一格冒出来的 hp_flow（az.java:1031-1042 + ba.java:222-234）
//
// 血条不是常显的：受伤才出现（az.java:2423 的 b(125)，原版 41ms/帧 ≈ 5.1 秒），
// 到点后轨道淡出、格子变淡，然后整条消失（az.java:3006-3024）。

const CELLS = 6;
const SHOW_FRAMES = 125; // 受伤后血条保留 125 帧
const FLOW_HOLD = 50;    // 流光先定格 50 帧（期间每帧上移 1px），再播 8 帧后消失

function blank() { return [-1, -1, -1, -1, -1, -1]; }

// g[] 的重算（az.java:942-983）。maxHp/6 是"半格"的量，overheal 时格子数按需变多。
function fillCells(g, p, o) {
  const unit = Math.max(1, Math.floor(o / 6));
  let halves = 6;
  if (p > o) {
    halves = Math.ceil(p / unit);
    if (halves % 2) halves++;
  }
  for (let i = 0; i < CELLS; i++) g[i] = i < halves / 2 ? 0 : -1;
  let rest = p;
  if (rest <= unit) { g[0] = 1; return; }
  let idx = 0;
  while (rest >= unit && rest !== 0) {
    rest -= unit;
    if (idx >= CELLS) break;
    if (g[idx] === 0) g[idx] = 1;
    else if (g[idx] === 1) { g[idx] = 2; idx++; }
  }
}

// 给外部（探针、测试）用的纯函数：不碰实体状态。
export function hpCellStates(e) {
  const g = blank();
  if (!e || e.hp === -1 || e.maxHp === -1) return g;
  fillCells(g, e.hp, e.maxHp);
  return g;
}

function ensureBar(e) {
  if (e.hpBar) return e.hpBar;
  e.hpG = blank();
  e.hpF = blank();
  e.hpE = blank();
  e.hpBar = {
    on: false,        // A：血条当前是否显示
    until: 0,         // 到哪一帧超时
    dirty: false,     // B：血量变了，格子重算推迟到下一帧
    podFrame: 0, podTo: 0, podDelay: 1, podLast: 0, podRun: false,
    ax: null, ay: null, // N / O：血条锚点（滞后跟随角色）
    lastHp: e.hp,
    fresh: true,
    wasDead: false,
  };
  return e.hpBar;
}

function startPod(b, to, delay, clock) {
  if (to === b.podFrame) return;      // i.a(byte,byte)：已经在目标帧就不起动画
  b.podRun = true; b.podTo = to; b.podDelay = delay; b.podLast = clock;
}

function stepPod(b, clock) {
  if (!b.podRun || clock - b.podLast < b.podDelay) return;
  b.podLast = clock;
  b.podFrame += b.podFrame < b.podTo ? 1 : -1;
  if (b.podFrame === b.podTo) b.podRun = false;
}

// b(int)：血条出现。轨道淡入到帧 0，格子按当前 g[] 铺一遍并开始往深处走。
function showBar(e, b, clock, frames) {
  b.on = true;
  b.until = clock + frames;
  startPod(b, 0, 1, clock);
  for (let i = 0; i < CELLS; i++) {
    if (e.hpG[i] === 2) { e.hpF[i] = 7; e.hpE[i] = 0; }
    else if (e.hpG[i] === 1) { e.hpF[i] = 15; e.hpE[i] = 8; }
  }
}

// 掉血时在那一格冒一条流光（az.java:1031-1042）。世界坐标，播完自己消失。
function spawnFlow(state, e, i, half) {
  let count = 0;
  for (let k = 0; k < CELLS && e.hpG[k] !== -1; k++) count++;
  const b = e.hpBar;
  (state.hpFlows ||= []).push({
    x: b.ax + (i - Math.floor(count / 2)) * 7,
    y: b.ay,
    frame: half ? 8 : 0,   // 半格掉血从帧 8 起、整格掉血从帧 0 起
    extra: i >= 3,
    age: 0, run: false, to: 0, delay: 1, last: 0,
  });
}

// a(boolean) 的差值部分：新旧 g[] 逐格比，决定这一格是直接消失、跳到半格、还是往深处走。
function applyTransitions(state, e, old) {
  const g = e.hpG, f = e.hpF, t = e.hpE;
  for (let i = 0; i < CELLS; i++) {
    let d = old[i] - g[i];
    if (old[i] === -1 && old[i] !== g[i]) { if (d === -2) d = -1; if (d === -3) d = -2; }
    if (g[i] === -1 && old[i] !== g[i]) { if (d === 2) d = 1; if (d === 3) d = 2; }
    if (d === 2) { spawnFlow(state, e, i, false); f[i] = -1; t[i] = -1; }
    if (d === 1) { spawnFlow(state, e, i, true); f[i] = g[i] === 0 ? -1 : 8; t[i] = -1; }
    if (d === -1) { if (g[i] === 2) d = -2; else { f[i] = 15; t[i] = 8; } }
    if (d === -2) { f[i] = 7; t[i] = 0; }
    if (i >= 3 && f[i] === -1) g[i] = -1;
  }
}

function tickFlows(state, clock) {
  const flows = state.hpFlows;
  if (!flows || !flows.length) return;
  for (const fl of flows) {
    fl.y -= 1;
    fl.age++;
    if (fl.age === FLOW_HOLD) {
      if (fl.frame === 0) { fl.run = true; fl.to = 7; fl.delay = 1; fl.last = clock; }
      if (fl.frame === 8) { fl.run = true; fl.to = 15; fl.delay = 1; fl.last = clock; }
    }
    if (fl.run && clock - fl.last >= fl.delay) {
      fl.last = clock;
      fl.frame += fl.frame < fl.to ? 1 : -1;
      if (fl.frame === fl.to) fl.run = false;
    }
  }
  state.hpFlows = flows.filter(fl => !(fl.age > FLOW_HOLD && !fl.run));
  if (!state.hpFlows.length) state.hpFlows = null;
}

// 每逻辑 tick 调一次（主机 tick 与客端预测 tick 都要调，否则客端血条不流动）。
export function tickHpPods(state) {
  const clock = (state.hpClock = (state.hpClock || 0) + 1);
  for (const e of state.entities) {
    if (!e || e.maxHp === -1 || e.hp === -1) continue;
    const b = ensureBar(e);

    if (e.dead) {
      b.on = false; b.dirty = false; b.podRun = false; b.podFrame = 0;
      e.hpF.fill(-1); e.hpE.fill(-1);
      b.lastHp = e.hp; b.wasDead = true;
      continue;
    }
    if (b.wasDead || b.fresh) {
      // 第一次出现 / 复活：锚点直接对准、血条隐藏、g[] 重算但不做过渡（az.java:285-292）
      b.wasDead = false; b.fresh = false;
      b.on = false; b.dirty = false; b.podRun = false; b.podFrame = 0;
      b.ax = Math.round(e.px);
      b.ay = Math.round(e.py - 30 - (e.e || 0) / 10);
      fillCells(e.hpG, e.hp, e.maxHp);
      e.hpF.fill(-1); e.hpE.fill(-1);
      b.lastHp = e.hp;
    }

    // 1) 格子灰阶每 2 帧走 1 帧（az.java:2975-2989）
    if (clock % 2 === 0) {
      for (let i = 0; i < CELLS; i++) {
        const to = e.hpE[i];
        if (to === -1) continue;
        if (e.hpF[i] > to) e.hpF[i]--;
        if (e.hpF[i] < to) e.hpF[i]++;
        if (e.hpF[i] === to) e.hpE[i] = -1;
      }
    }

    // 2) 锚点滞后跟随（az.java:2990-3005）：差 <3px 直接贴上，否则每帧只追 1/3
    const tx = Math.round(e.px);
    const ty = Math.round(e.py - 30 - (e.e || 0) / 10);
    const dx = tx - b.ax, dy = ty - b.ay;
    b.ax = Math.abs(dx) < 3 ? tx : b.ax + Math.trunc(dx / 3);
    b.ay = Math.abs(dy) < 3 ? ty : b.ay + Math.trunc(dy / 3);

    // 3) 血量变了：还活着就出现血条，格子重算推迟到下一帧（az.java:2418-2428）
    if (e.hp !== b.lastHp) {
      b.lastHp = e.hp;
      if (e.hp > 0) {
        showBar(e, b, clock, SHOW_FRAMES);
        b.dirty = true;
      } else {
        b.dirty = false;
        const old = e.hpG.slice();
        fillCells(e.hpG, e.hp, e.maxHp);
        applyTransitions(state, e, old);
      }
    }

    // 4) 轨道动画步进
    stepPod(b, clock);

    // 5) 超时淡出 / 补做格子重算（az.java:3006-3024）
    if (!b.on) continue;
    if (clock >= b.until) {
      if (b.podRun) continue;              // 轨道动画还在跑，等它
      if (b.podFrame !== 0) { b.on = false; continue; } // 淡出跑完 → 整条隐藏
      startPod(b, 7, 3, clock);            // 轨道 0→7 淡出，每 3 帧一帧
      for (let i = 0; i < CELLS; i++) e.hpE[i] = e.hpG[i] === 2 ? 7 : 15; // 格子往淡处走
    } else if (b.dirty && b.podFrame === 0) {
      b.dirty = false;
      const old = e.hpG.slice();
      fillCells(e.hpG, e.hp, e.maxHp);
      applyTransitions(state, e, old);
    }
  }
  tickFlows(state, clock);
}
