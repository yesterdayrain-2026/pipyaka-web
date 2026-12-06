export const TILE = 30;
export const POS = 10;            // 世界坐标 1/10 px 定点
export const TICK_MS = 40;        // 25Hz 逻辑
export const DIR = { DOWN: 0, LEFT: 1, UP: 2, RIGHT: 3 };
export const DIR_DX = [0, -1, 0, 1];
export const DIR_DY = [1, 0, -1, 0];

export const params = new URLSearchParams(location.search);
export const DEBUG = params.has('debug');