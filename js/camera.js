import { DIR_DX, DIR_DY } from './const.js';

// 原版相机（values.camera / IMPL_SPEC_V2 P4）：
// 目标 = 玩家中心 + 朝向×视口/4；插值 1/5/tick；正向步长上限 12px；
// 整数死区 |gap|<5 停轴；两层钳制 [0,图-屏]→[15,图-屏-15]。
// 用户拍板：保留非线性平滑（原版 lerp 即指数趋近），不做硬切。
export class Camera {
  constructor() { this.x = 0; this.y = 0; this.shakeAmp = 0; this.shakeFrames = 0; this.sx = 0; this.sy = 0; this.screenShakeEnabled = true; }

  snapTo(cx, cy, vw, vh, world) {
    this.x = cx - vw / 2; this.y = cy - vh / 2;
    this.clamp(vw, vh, world);
  }

  update(target, vw, vh, world) {
    const dir = target.dir ?? 0;
    const offX = DIR_DX[dir] * vw / 4;
    const offY = DIR_DY[dir] * vh / 4;
    const tx = target.px + offX - vw / 2;
    const ty = target.py + offY - vh / 2;
    this.x += this.step(tx - this.x);
    this.y += this.step(ty - this.y);
    this.clamp(vw, vh, world);
    // 震屏（values.camera.shake：剩余<3 帧时幅度减半）；浏览器可在设置中独立关闭。
    if (!this.screenShakeEnabled) {
      this.shakeAmp = 0; this.shakeFrames = 0; this.sx = 0; this.sy = 0;
    } else if (this.shakeFrames > 0) {
      if (this.shakeFrames < 3) this.shakeAmp = Math.floor(this.shakeAmp / 2);
      this.sx = (Math.random() * 2 - 1) * this.shakeAmp;
      this.sy = (Math.random() * 2 - 1) * this.shakeAmp;
      this.shakeFrames--;
      if (this.shakeFrames <= 0) { this.shakeAmp = 0; this.sx = 0; this.sy = 0; }
    }
  }

  step(gap) {
    if (Math.abs(gap) < 5) return 0;        // 死区
    let s = gap / 5;
    if (s > 12) s = 12;                     // 只截正向
    return s;
  }

  clamp(vw, vh, world) {
    const mx = world.pxW - vw, my = world.pxH - vh;
    if (mx >= 0) {
      this.x = Math.max(0, Math.min(mx, this.x));
      if (mx >= 30) this.x = Math.max(15, Math.min(mx - 15, this.x));
    } else this.x = mx / 2;
    if (my >= 0) {
      this.y = Math.max(0, Math.min(my, this.y));
      if (my >= 30) this.y = Math.max(15, Math.min(my - 15, this.y));
    } else this.y = my / 2;
  }

  setScreenShake(enabled) {
    this.screenShakeEnabled = !!enabled;
    if (!this.screenShakeEnabled) {
      this.shakeAmp = 0; this.shakeFrames = 0; this.sx = 0; this.sy = 0;
    }
  }

  shake(amp, frames) {
    if (!this.screenShakeEnabled) return;
    this.shakeAmp = Math.max(this.shakeAmp, amp);
    this.shakeFrames = Math.max(this.shakeFrames, frames);
  }
}