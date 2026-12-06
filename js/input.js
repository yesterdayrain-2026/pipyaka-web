// 浏览器输入：物理键码跟踪 + 最后按下的方向优先。
// 25Hz 逻辑只读取当前仲裁结果；渲染帧率不参与输入优先级。
const held = new Set();
const pressed = new Set();
const heldCodes = new Set();
const dirOrder = [];
let dirReleased = false;
let virtualDirection = null;
const DIR_ACTIONS = new Set(['left', 'right', 'up', 'down']);
const DIR_VALUES = { down: 0, left: 1, up: 2, right: 3 };

const KEYMAP = {
  ArrowLeft: 'left', KeyA: 'left',
  ArrowRight: 'right', KeyD: 'right',
  ArrowUp: 'up', KeyW: 'up',
  ArrowDown: 'down', KeyS: 'down',
  Space: 'fire', KeyJ: 'fire',
  KeyQ: 'cycle', Tab: 'score', KeyB: 'shop',
  KeyI: 'inventory', KeyK: 'secondary', KeyF: 'interact', Digit0: 'interact', Numpad0: 'interact',
  PageUp: 'pageUp', PageDown: 'pageDown',
  Digit1: 'item0', Digit2: 'item1', Digit3: 'item2', Digit4: 'item3', Digit5: 'item4',
  Numpad1: 'slot1', Numpad2: 'slot2', Numpad3: 'slot3',
  Numpad4: 'slot4', Numpad5: 'slot5', Numpad6: 'slot6',
  Numpad7: 'slot7', Numpad8: 'slot8', Numpad9: 'slot9',
  KeyR: 'weather', KeyT: 'touch', KeyP: 'pixel', KeyM: 'mute', Escape: 'menu',
  Enter: 'ok',
};

function actionStillHeld(action) {
  for (const code of heldCodes) if (KEYMAP[code] === action) return true;
  return false;
}

function promoteDirection(action) {
  const at = dirOrder.indexOf(action);
  if (at >= 0) dirOrder.splice(at, 1);
  dirOrder.push(action);
}

function releaseDirection(action) {
  const at = dirOrder.indexOf(action);
  if (at >= 0) dirOrder.splice(at, 1);
  dirReleased = true;
}

export function resetInput() {
  held.clear();
  pressed.clear();
  heldCodes.clear();
  dirOrder.length = 0;
  dirReleased = false;
  virtualDirection = null;
}

export function initInput() {
  addEventListener('keydown', e => {
    const action = KEYMAP[e.code];
    if (!action) return;
    e.preventDefault();
    if (e.repeat) return;
    heldCodes.add(e.code);
    if (!held.has(action)) pressed.add(action);
    held.add(action);
    if (DIR_ACTIONS.has(action)) promoteDirection(action);
  });
  addEventListener('keyup', e => {
    const action = KEYMAP[e.code];
    if (!action) return;
    e.preventDefault();
    heldCodes.delete(e.code);
    if (actionStillHeld(action)) return;
    held.delete(action);
    if (DIR_ACTIONS.has(action)) releaseDirection(action);
  });
  addEventListener('blur', resetInput);
  addEventListener('pagehide', resetInput);
  document.addEventListener('visibilitychange', () => { if (document.hidden) resetInput(); });
  addEventListener('pointerdown', e => {
    if (e.button !== 2) return;
    e.preventDefault();
    if (!held.has('interact')) pressed.add('interact');
    held.add('interact');
  });
  addEventListener('pointerup', e => { if (e.button === 2) held.delete('interact'); });
  addEventListener('pointercancel', e => { if (e.button === 2) held.delete('interact'); });
  addEventListener('contextmenu', e => { if (e.target.id === 'game') e.preventDefault(); });
}

export function setVirtualDirection(action) {
  virtualDirection = DIR_ACTIONS.has(action) ? action : null;
}

export function virtualPress(action) {
  if (!held.has(action)) pressed.add(action);
  held.add(action);
}

export function virtualRelease(action) {
  held.delete(action);
}

export function queueVirtualPress(action) {
  pressed.add(action);
}

export function isHeld(action) { return held.has(action); }
export function wasPressed(action) { return pressed.has(action); }
export function consumeDirRelease() { const value = dirReleased; dirReleased = false; return value; }
export function endTick() { pressed.clear(); }

// 最后按下的方向优先；释放后回退到仍按住的最新方向。
export function moveDir() {
  if (virtualDirection) return DIR_VALUES[virtualDirection];
  const action = dirOrder[dirOrder.length - 1];
  return action ? DIR_VALUES[action] : -1;
}

export function inputDebug() {
  return { held: [...held], pressed: [...pressed], heldCodes: [...heldCodes], dirOrder: [...dirOrder], moveDir: moveDir() };
}
