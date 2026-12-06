export const SAVE_KEY = 'save.json';

export const DEFAULT_SETTINGS = {
  music: true,
  sfx: true,
  musicVolume: 40,
  sfxVolume: 40,
  soundDetail: false,
  weather: false,
  screenShake: true,
  vibration: true,
  lowQuality: false,
};

function int(value, fallback, min = 0, max = 1e9) {
  return Number.isFinite(value) ? Math.max(min, Math.min(max, Math.floor(value))) : fallback;
}

function bool(value, fallback) {
  return typeof value === 'boolean' ? value : fallback;
}

export function createSave(values) {
  const ammo = Array.from({ length: 14 }, (_, id) => values.weapons[id].defaultAmmo || 0);
  ammo[0] = values.campaign.money.default;
  return {
    version: 2,
    level: 0,
    completed: 0,
    currentWeapon: 0,
    primarySlot: 0,
    secondarySlot: -1,
    ammo,
    upgrades: Array(11).fill(0),
    items: values.items.list.map(it => it.default || 0),
    settings: { ...DEFAULT_SETTINGS },
  };
}

export function loadSave(values) {
  const fallback = createSave(values);
  try {
    const raw = localStorage.getItem(SAVE_KEY);
    if (!raw) return fallback;
    const data = JSON.parse(raw);
    if (!data || typeof data !== 'object') return fallback;
    const save = {
      version: 2,
      level: int(data.level, 0, 0, 19),
      completed: int(data.completed, 0, 0, 20),
      currentWeapon: int(data.currentWeapon, 0, 0, 13),
      primarySlot: int(data.primarySlot, data.currentWeapon ?? 0, 0, 18),
      secondarySlot: int(data.secondarySlot, -1, -1, 18),
      ammo: fallback.ammo.map((v, id) => int(data.ammo?.[id], v)),
      upgrades: fallback.upgrades.map((v, id) => int(data.upgrades?.[id], v, 0, values.campaign.shop.upgradeMaxLevels[id])),
      items: fallback.items.map((v, id) => int(data.items?.[id], v)),
      settings: { ...fallback.settings },
    };
    for (const key of Object.keys(DEFAULT_SETTINGS)) {
      const value = data.settings?.[key];
      save.settings[key] = typeof DEFAULT_SETTINGS[key] === 'boolean'
        ? bool(value, DEFAULT_SETTINGS[key])
        : int(value, DEFAULT_SETTINGS[key], 0, 100);
    }
    save.settings.musicVolume = Math.round(save.settings.musicVolume / 10) * 10;
    save.settings.sfxVolume = Math.round(save.settings.sfxVolume / 10) * 10;
    return save;
  } catch (e) {
    console.warn('load save:', e.message);
    return fallback;
  }
}

export function captureSave(state, save) {
  if (state.world?.mode === 'campaign') {
    save.level = state.win ? Math.min(19, state.level + 1) : state.level;
    save.completed = Math.max(save.completed, state.win ? state.level + 1 : 0);
  }
  save.currentWeapon = state.curWeapon;
  save.primarySlot = state.primaryWeapon ?? 0;
  save.secondarySlot = state.secondaryWeapon ?? -1;
  save.ammo = Array.from(state.ammo);
  save.upgrades = Array.from(state.upgrades);
  save.items = Array.from(state.items);
  save.settings = state.settings;
  return save;
}

export function persistSave(state, save) {
  if (state.testMode) return false;
  try {
    localStorage.setItem(SAVE_KEY, JSON.stringify(captureSave(state, save)));
    return true;
  } catch (e) {
    console.warn('save:', e.message);
    return false;
  }
}
