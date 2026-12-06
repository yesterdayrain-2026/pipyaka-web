import { setVirtualDirection, virtualPress, virtualRelease, queueVirtualPress } from './input.js';

export function initTouchControls(state) {
  // 触屏判据：主指针粗糙 + 不可悬停 = 纯触屏（手机/平板）。
  // 触屏笔记本用鼠标时 pointer 仍是 fine / hover，不会误弹虚拟按键。
  // ?touch=1 强制显示、?touch=0 强制关闭（混合设备兜底）。
  const touchPrimary = matchMedia('(pointer: coarse)').matches && matchMedia('(hover: none)').matches;
  const forced = new URLSearchParams(location.search).get('touch');
  const enabled = forced === null ? touchPrimary : /^(1|true|on|)$/i.test(forced);
  if (!enabled) return null;

  const root = document.createElement('div');
  root.id = 'touch-controls';
  root.style.cssText = 'position:fixed;inset:0;z-index:18;pointer-events:none;touch-action:none;user-select:none';
  root.innerHTML = `
    <div id="touch-stick" style="position:absolute;left:18px;bottom:22px;width:124px;height:124px;border-radius:50%;background:rgba(10,20,30,.42);border:2px solid rgba(255,255,255,.28);pointer-events:auto;touch-action:none">
      <div id="touch-knob" style="position:absolute;left:42px;top:42px;width:36px;height:36px;border-radius:50%;background:rgba(255,255,255,.55);box-shadow:0 0 12px rgba(255,255,255,.25)"></div>
    </div>
    <div style="position:absolute;right:18px;bottom:22px;display:grid;grid-template-columns:repeat(3,58px);grid-template-rows:repeat(2,58px);gap:8px;pointer-events:auto">
      <button data-action="inventory" style="grid-column:1;grid-row:1">背包</button>
      <button data-action="menu" style="grid-column:2;grid-row:1">菜单</button>
      <button data-action="interact" style="grid-column:3;grid-row:1">交互</button>
      <button data-action="secondary" style="grid-column:1;grid-row:2">副武器</button>
      <button data-action="fire" style="grid-column:2 / 4;grid-row:2;background:rgba(180,45,35,.72)">攻击</button>
    </div>`;
  for (const button of root.querySelectorAll('button')) {
    button.style.cssText += 'border:2px solid rgba(255,255,255,.35);border-radius:14px;background:rgba(15,30,45,.62);color:#fff;font:600 14px "Microsoft YaHei",sans-serif;touch-action:none;padding:0';
    if (button.dataset.action === 'fire') button.style.background = 'rgba(180,45,35,.72)';
  }
  document.body.appendChild(root);

  const stick = root.querySelector('#touch-stick');
  const knob = root.querySelector('#touch-knob');
  let stickPointer = null;
  const updateStick = event => {
    const rect = stick.getBoundingClientRect();
    const dx = event.clientX - (rect.left + rect.width / 2);
    const dy = event.clientY - (rect.top + rect.height / 2);
    const limit = 38;
    const length = Math.hypot(dx, dy);
    const scale = length > limit ? limit / length : 1;
    knob.style.transform = `translate(${dx * scale}px,${dy * scale}px)`;
    if (length < 12) setVirtualDirection(null);
    else if (Math.abs(dx) > Math.abs(dy)) setVirtualDirection(dx > 0 ? 'right' : 'left');
    else setVirtualDirection(dy > 0 ? 'down' : 'up');
  };
  stick.addEventListener('pointerdown', event => {
    event.preventDefault();
    stickPointer = event.pointerId;
    stick.setPointerCapture(event.pointerId);
    updateStick(event);
  });
  stick.addEventListener('pointermove', event => {
    if (event.pointerId !== stickPointer) return;
    event.preventDefault();
    updateStick(event);
  });
  const releaseStick = event => {
    if (event.pointerId !== stickPointer) return;
    stickPointer = null;
    knob.style.transform = '';
    setVirtualDirection(null);
  };
  stick.addEventListener('pointerup', releaseStick);
  stick.addEventListener('pointercancel', releaseStick);

  for (const button of root.querySelectorAll('button')) {
    let repeat = 0;
    const action = button.dataset.action;
    button.addEventListener('pointerdown', event => {
      event.preventDefault();
      button.setPointerCapture(event.pointerId);
      virtualPress(action);
      button.style.background = 'rgba(215,173,85,.78)';
      if (action === 'fire' || action === 'secondary') repeat = setInterval(() => queueVirtualPress(action), 160);
    });
    const release = event => {
      event.preventDefault();
      if (repeat) clearInterval(repeat);
      repeat = 0;
      virtualRelease(action);
      button.style.background = action === 'fire' ? 'rgba(180,45,35,.72)' : 'rgba(15,30,45,.62)';
    };
    button.addEventListener('pointerup', release);
    button.addEventListener('pointercancel', release);
  }

  const debug = () => ({ visible: true, stickPointer, actions: [...root.querySelectorAll('button')].map(b => b.dataset.action) });
  state.touch = { visible: true, debug };
  return { root, debug };
}
