import { Entity } from './entity.js';
import { AI } from './ai.js';
import { respawnEntity } from './campaign.js';
import { img } from './assets.js';
import { TILE } from './const.js';

const TEAM_SIZE = 2;
const TARGET_SCORE = 3;
const TIME_LIMIT_TICKS = 5 * 60 * 25;

function createRound(mode) {
  return {
    mode,
    targetScore: mode === 'CTF' ? TARGET_SCORE : 20,
    timeLimitTicks: TIME_LIMIT_TICKS,
    remainingTicks: TIME_LIMIT_TICKS,
    phase: 'playing',
    winner: null,
    restartNonce: 0,
  };
}

function resetFlag(flag) {
  flag.x = flag.baseX;
  flag.y = flag.baseY;
  flag.carrier = null;
  flag.atBase = true;
  flag.droppedAt = null;
  flag.renderX = flag.baseX * TILE + TILE / 2;
  flag.renderY = flag.baseY * TILE + TILE / 2;
  flag.height = 30;
  flag.swing = 0;
  flag.swingDir = 1;
  flag.thread = [];
}

function updateFlagVisual(state, flag) {
  const targetX = flag.carrier ? flag.carrier.px : flag.x * TILE + TILE / 2;
  const targetY = flag.carrier ? flag.carrier.py : flag.y * TILE + TILE / 2;
  const dx = targetX - flag.renderX;
  const dy = targetY - flag.renderY;
  if (Math.abs(dx) > 30) flag.renderX = targetX - Math.sign(dx) * 30;
  else if (dx) flag.renderX += dx / 10;
  if (Math.abs(dy) > 30) flag.renderY = targetY - Math.sign(dy) * 30;
  else if (dy) flag.renderY += dy / 10;
  const targetHeight = flag.carrier ? 35 + flag.carrier.e / 10 : 30;
  flag.height += (targetHeight - flag.height) / 5;
  if ((state.clock ?? 0) % 5 === 0 || Math.abs(dx) + Math.abs(dy) > 30) {
    const limit = Math.abs(dx) + Math.abs(dy) > 30 ? 4 : 5;
    flag.swing += flag.swingDir * (Math.abs(dx) + Math.abs(dy) > 30 ? 2 : 1);
    if (flag.swing >= limit) { flag.swing = limit; flag.swingDir = -1; }
    if (flag.swing <= -limit) { flag.swing = -limit; flag.swingDir = 1; }
  }
  const startX = flag.renderX;
  const startY = flag.renderY - flag.height - flag.swing + 10;
  const endX = targetX;
  const endY = targetY - (flag.carrier ? flag.carrier.e / 10 : 0);
  flag.thread = Array.from({ length: 5 }, (_, i) => ({
    x: startX + (endX - startX) * i / 7,
    y: startY + (endY - startY) * i / 7 + (flag.height + flag.swing - 15) * i / 7,
  }));
}

function spawnForTeam(state, team) {
  const pool = state.world.playerSpawns.filter(s => s.team === team);
  const list = pool.length ? pool : state.world.playerSpawns;
  // 同一队两个人抽到同一个出生点会直接叠在一起（画面上像只有一个角色）。
  // 优先挑没被占的格子，全被占了才退回随机。
  const taken = new Set(state.entities.map(e => `${e.j},${e.k}`));
  const free = list.filter(s => !taken.has(`${s.x},${s.y}`));
  const from = free.length ? free : list;
  return from[Math.floor(Math.random() * from.length)] || state.world.playerSpawn;
}

function addBot(state, team) {
  const spawn = spawnForTeam(state, team);
  const bot = new Entity(state.world, 0, team, spawn.x, spawn.y, { clock: state.clock ?? 0 });
  bot.isPlayer = false;
  bot.isAI = true;
  bot.name = `Bot ${state.bots.length + 1}`;
  state.entities.push(bot);
  state.bots.push(bot);
  new AI(bot, { diff: 2, isBot: true, rerollWeapons: true });
  return bot;
}

function removeBot(state, bot) {
  bot.clearOcc();
  const entityIndex = state.entities.indexOf(bot);
  if (entityIndex >= 0) state.entities.splice(entityIndex, 1);
  const botIndex = state.bots.indexOf(bot);
  if (botIndex >= 0) state.bots.splice(botIndex, 1);
}

export function reconcileBots(state) {
  if (state.world.mode === 'campaign' || state.net?.role === 'join') return;
  if (state.fixedBotCount === 0) {
    while (state.bots.length) removeBot(state, state.bots[state.bots.length - 1]);
    return;
  }
  for (const team of [0, 1]) {
    let humans = state.entities.filter(e => !e.isAI && (e.isPlayer || e.isRemote) && e.team === team).length;
    let bots = state.bots.filter(e => e.team === team);
    while (humans + bots.length < TEAM_SIZE) {
      addBot(state, team);
      bots = state.bots.filter(e => e.team === team);
    }
    while (humans + bots.length > TEAM_SIZE && bots.length) {
      removeBot(state, bots.pop());
    }
  }
}

// 联机现阶段用于玩法测试：全武器可用 + 无限弹药。
// infiniteAmmo 打开后 tryFire 不扣弹药；数量只用于 HUD 显示。
const LOADOUT_AMMO = 9999;

function applyMultiplayerLoadout(state) {
  if (!state.ammo || !state.values || !state.player) return;
  state.infiniteAmmo = true;
  state.ammo.fill(0);
  for (const w of state.values.weapons) if (w && w.id >= 0) state.ammo[w.id] = LOADOUT_AMMO;
  state.upgrades?.fill(0);
  state.primaryWeapon = 0;
  state.secondaryWeapon = 2;
  state.curWeapon = 0;
  state.player.maxHp = 90;
  state.player.hp = 90;
}

export function initMultiplayer(state) {
  state.teamScores = [0, 0];
  state.ctfFlags = [];
  state.bots = [];
  state.round = createRound(state.world.mode);
  state.win = false;
  state.lose = false;
  if (state.world.mode === 'campaign') return;
  applyMultiplayerLoadout(state);
  if (state.world.mode === 'CTF') {
    state.ctfFlags = state.world.flagBases.map(base => {
      const flag = {
        team: base.team, x: base.x, y: base.y, baseX: base.x, baseY: base.y,
        carrier: null, atBase: true, droppedAt: null,
      };
      resetFlag(flag);
      return flag;
    });
    state.message = '夺旗：把敌方旗带回己方旗座；先到 3 分获胜';
    state.messageTicks = 250;
  }
  const params = new URLSearchParams(location.search);
  const netRole = params.get('net');
  const botParam = params.get('bots');
  state.fixedBotCount = botParam !== null && botParam !== 'auto'
    ? Math.max(0, Math.min(10, Number(botParam) || 0))
    : null;
  if (netRole === 'join') return;
  if (state.world.mode === 'CTF' && (botParam === null || botParam === 'auto')) {
    reconcileBots(state);
    return;
  }
  const botCount = state.fixedBotCount !== null
    ? state.fixedBotCount
    : Math.max(0, Math.min(10, state.settings?.bots ?? 3));
  for (let i = 0; i < botCount; i++) {
    const blue = state.entities.filter(e => e.team === 0).length;
    const red = state.entities.filter(e => e.team === 1).length;
    addBot(state, blue <= red ? 0 : 1);
  }
}

function finishRound(state, winner) {
  if (state.round.phase === 'finished') return;
  state.round.phase = 'finished';
  state.round.winner = winner;
  state.win = winner !== null && winner === state.player?.team;
  state.lose = winner !== null && winner !== state.player?.team;
}

function captureFlag(state, flag, carrier) {
  state.teamScores[carrier.team] = (state.teamScores[carrier.team] || 0) + 1;
  resetFlag(flag);
  state.sfx?.('win');
  if (state.teamScores[carrier.team] >= state.round.targetScore) finishRound(state, carrier.team);
}

export function updateMultiplayer(state) {
  if (state.world.mode === 'campaign') return;
  if (!state.round) state.round = createRound(state.world.mode);
  if (state.round.phase === 'finished') return;
  const clock = state.clock ?? 0;
  state.round.remainingTicks = Math.max(0, state.round.remainingTicks - 1);
  if (state.round.remainingTicks === 0) {
    const [blue, red] = state.teamScores;
    finishRound(state, blue === red ? null : blue > red ? 0 : 1);
    return;
  }

  if (state.world.mode === 'CTF') {
    for (const flag of state.ctfFlags) {
      if (flag.carrier?.dead) {
        flag.x = flag.carrier.j;
        flag.y = flag.carrier.k;
        flag.carrier = null;
        flag.atBase = false;
        flag.droppedAt = clock;
      }
    }

    for (const e of state.entities) {
      if (e.dead) continue;
      for (const flag of state.ctfFlags) {
        if (flag.carrier === e) {
          flag.x = e.j;
          flag.y = e.k;
          const ownBase = state.world.flagBases.find(b => b.team === e.team);
          if (ownBase && e.j === ownBase.x && e.k === ownBase.y) captureFlag(state, flag, e);
          continue;
        }
        if (e.j !== flag.x || e.k !== flag.y || e.team === flag.team) continue;
        if (flag.atBase || !flag.carrier) {
          flag.atBase = false;
          flag.carrier = e;
          flag.droppedAt = null;
          state.sfx?.('pickup');
        }
      }
    }
    for (const flag of state.ctfFlags) updateFlagVisual(state, flag);
  }

  if (state.teamScores[0] >= state.round.targetScore) finishRound(state, 0);
  else if (state.teamScores[1] >= state.round.targetScore) finishRound(state, 1);
}

export function restartMultiplayerRound(state) {
  if (state.world.mode === 'campaign') return;
  state.teamScores = [0, 0];
  state.round = createRound(state.world.mode);
  state.round.restartNonce++;
  state.win = false;
  state.lose = false;
  for (const flag of state.ctfFlags) resetFlag(flag);
  state.projs = [];
  state.traps = [];
  state.fx = [];
  state.craters = [];
  state.dots = [];
  applyMultiplayerLoadout(state);
  state.cd?.fill(-1e9);
  for (const e of state.entities) {
    e.kills = 0;
    e.deaths = 0;
    if (e.ammoCache) e.ammoCache.fill(state.infiniteAmmo ? LOADOUT_AMMO : 0);
    if (e.cdCache) e.cdCache.fill(-1e9);
    respawnEntity(state, e, state.clock ?? 0);
  }
  reconcileBots(state);
}

export function renderCtfBases(ctx, state, cam) {
  if (state.world.mode !== 'CTF') return;
  const cx = cam.x + cam.sx, cy = cam.y + cam.sy;
  for (const base of state.world.flagBases) {
    const x = base.x * TILE + TILE / 2 - cx;
    const y = base.y * TILE + TILE / 2 - cy;
    const flash = img(base.team === 0 ? 'fx/flash_blue.png' : 'fx/flash_red.png');
    if (flash) {
      const frame = Math.floor((state.clock || 0) / 5) % 4;
      ctx.drawImage(flash, frame * 120, 0, 120, 100, Math.round(x - 60), Math.round(y - 50), 120, 100);
    }
    const baseImage = img('fx/ctf_flag_base.png');
    if (baseImage) ctx.drawImage(baseImage, base.team * 40, 0, 40, 40, Math.round(x - 20), Math.round(y - 20), 40, 40);
  }
}

export function renderCtfFlags(ctx, state, cam) {
  if (state.world.mode !== 'CTF') return;
  const cx = cam.x + cam.sx, cy = cam.y + cam.sy;
  const flagImage = img('fx/ctf_flag.png');
  const threadImage = img('fx/ctf_flag_thread.png');
  const shadow = img('fx/shadows/shadow_medium.png');
  for (const flag of state.ctfFlags) {
    const x = flag.renderX - cx;
    const y = flag.renderY - cy;
    if (shadow) ctx.drawImage(shadow, 0, 0, 34, 18, Math.round(x - 17), Math.round(y - 1), 34, 18);
    if (threadImage) {
      for (const point of flag.thread || []) {
        ctx.drawImage(threadImage, Math.round(point.x - cx), Math.round(point.y - cy));
      }
    }
    if (flagImage) {
      ctx.drawImage(flagImage, flag.team * 17, 0, 17, 20, Math.round(x), Math.round(y - flag.swing - flag.height), 17, 20);
    }
  }
}

export function renderMultiplayer(ctx, state) {
  if (state.world.mode === 'campaign') return;
  ctx.save();
  ctx.font = 'bold 16px "Microsoft YaHei",sans-serif';
  ctx.textAlign = 'left';
  ctx.textBaseline = 'top';
  ctx.fillStyle = '#6cb6ff'; ctx.fillText(`蓝队 ${state.teamScores[0]}`, 10, 10);
  ctx.fillStyle = '#ff7b72'; ctx.fillText(`红队 ${state.teamScores[1]}`, 10, 32);
  const seconds = Math.ceil((state.round?.remainingTicks ?? 0) / 25);
  ctx.textAlign = 'right';
  ctx.fillStyle = '#ffd775';
  ctx.fillText(`${Math.floor(seconds / 60)}:${String(seconds % 60).padStart(2, '0')}`, state.viewW - 12, 12);
  ctx.restore();
}
