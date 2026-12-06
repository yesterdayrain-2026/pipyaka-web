// 联机大厅：不连接游戏服务器也能用；创建/加入都只是拼一个带参数的 index.html 链接。
const $ = id => document.getElementById(id);
const MODE_LABEL = { DM: '个人竞赛', TM: '团队竞技', CTF: '夺旗战' };
const CODE_ALPHABET = 'ABCDEFGHJKLMNPQRSTUVWXYZ23456789';
const NAME_KEY = 'pipyakas.name';
const BASE_KEY = 'pipyakas.publicBase';

let manifest = [];
let roomStatus = null;
let pendingHostUrl = '';
let activeTab = 'host';

function randomCode(len = 4) {
  let out = '';
  for (let i = 0; i < len; i++) out += CODE_ALPHABET[Math.floor(Math.random() * CODE_ALPHABET.length)];
  return out;
}

function setStatus(el, text, ok = false) {
  el.textContent = text || '';
  el.classList.toggle('ok', !!ok);
}

function mapsFor(mode) {
  const order = name => name.startsWith('dm_') ? 0 : name.startsWith('tm_') ? 1 : 2;
  if (mode === 'CTF') return manifest.filter(m => m.mode !== 'campaign' && m.name.startsWith('ctf_'));
  if (mode === 'TM') return manifest.filter(m => m.mode !== 'campaign' && (m.name.startsWith('tm_') || m.name.startsWith('ctf_')))
    .sort((a, b) => order(a.name) - order(b.name));
  return manifest.filter(m => m.mode !== 'campaign').sort((a, b) => order(a.name) - order(b.name));
}

function fillMaps(keep) {
  const mode = $('mode').value;
  const list = mapsFor(mode);
  const select = $('map');
  const previous = keep && list.some(m => m.name === select.value) ? select.value : null;
  select.innerHTML = '';
  for (const entry of list) {
    const option = document.createElement('option');
    option.value = entry.name;
    option.textContent = entry.name;
    select.appendChild(option);
  }
  if (previous) select.value = previous;
  else if (list.length) select.value = list[0].name;
}

function isLoopbackHost() {
  return ['127.0.0.1', 'localhost', '::1', '[::1]'].includes(location.hostname);
}

function inviteBase() {
  const manual = $('publicBase').value.trim();
  if (manual) {
    try { return new URL(manual).origin + '/'; } catch { /* 忽略非法输入，走自动 */ }
  }
  if (!isLoopbackHost()) return location.origin + '/';
  const lan = roomStatus?.urls?.lan?.[0]?.url;
  return lan || location.origin + '/';
}

function buildGameUrl(params, base = location.origin + '/') {
  const url = new URL('index.html', base);
  for (const [key, value] of Object.entries(params)) {
    if (value !== undefined && value !== null && value !== '') url.searchParams.set(key, value);
  }
  return url.toString();
}

// 本机测试用的"人为延迟"：勾上以后生成的游戏链接带 ?lag=60-100，
// 收发双向各加 60~100ms 随机延迟（保序），用来在本机模拟跨省联机的手感。
const LAG_KEY = 'pipyakas.lagSim';
function lagParam() {
  const box = $('lagSim');
  return box && box.checked ? '60-100' : '';
}

function sanitizeName() {
  const name = ($('name').value || '').trim().slice(0, 12) || '玩家';
  $('name').value = name;
  localStorage.setItem(NAME_KEY, name);
  return name;
}

async function refreshStatus() {
  try {
    const res = await fetch('/api/status', { cache: 'no-store' });
    if (!res.ok) throw new Error('bad status');
    roomStatus = await res.json();
    $('serverDot').classList.add('on');
    const count = roomStatus.rooms?.length || 0;
    const lan = roomStatus.urls?.lan?.length || 0;
    $('serverInfo').textContent = `服务器在线 · 端口 ${roomStatus.port} · 房间 ${count} · 可用网络地址 ${lan}`;
    return true;
  } catch {
    $('serverDot').classList.remove('on');
    $('serverInfo').textContent = '没连上服务器：请用 server.mjs 启动，而不是直接双击 html';
    return false;
  }
}

function showInvite(url, { copyOnly = false } = {}) {
  pendingHostUrl = url;
  $('inviteUrl').textContent = url;
  $('inviteHint').textContent = copyOnly
    ? '把这个链接发给好友；好友打开后会自动进入你的房间。'
    : '把这个链接发给好友。你也可以先复制，再进入游戏。';
  $('invite').classList.add('show');
  $('invite').scrollIntoView({ behavior: 'smooth', block: 'nearest' });
}

async function copyInvite() {
  const text = $('inviteUrl').textContent;
  try {
    await navigator.clipboard.writeText(text);
    setStatus($('status'), '已复制邀请链接，去发给好友吧。', true);
  } catch {
    // 剪贴板被浏览器拒绝时，退化为选中文本
    const range = document.createRange();
    range.selectNodeContents($('inviteUrl'));
    const sel = getSelection();
    sel.removeAllRanges();
    sel.addRange(range);
    setStatus($('status'), '已选中链接，按 Ctrl+C 复制。', true);
  }
}

function createRoom() {
  const name = sanitizeName();
  const room = ($('room').value || '').trim().toUpperCase() || randomCode();
  $('room').value = room;
  const mode = $('mode').value;
  const map = $('map').value;
  const bots = $('bots').value;
  const base = inviteBase();
  const url = buildGameUrl({ net: 'host', room, map, mode, bots, name, lag: lagParam() }, base);
  showInvite(url);
  setStatus($('status'), `房间 ${room} · ${MODE_LABEL[mode]} · ${map}。确认没问题就点“进入游戏”。`, true);
}

function looksLikeUrl(text) {
  return /^https?:\/\//i.test(text) || text.startsWith('/');
}

async function joinRoom() {
  const raw = $('joinInput').value.trim();
  if (!raw) { setStatus($('joinStatus'), '先粘贴邀请链接，或输入房间号。'); return; }

  if (looksLikeUrl(raw)) {
    let url;
    try { url = new URL(raw, location.origin); } catch { setStatus($('joinStatus'), '链接格式不对。'); return; }
    url.searchParams.set('net', 'join');
    if (!$('name').value) url.searchParams.set('name', '玩家');
    else url.searchParams.set('name', sanitizeName());
    // 粘贴的邀请链接里主机可能已经带了 lag；本机勾了开关就以本机为准。
    const lag = lagParam();
    if (lag) url.searchParams.set('lag', lag);
    else url.searchParams.delete('lag');
    location.href = url.toString();
    return;
  }

  const code = raw.toUpperCase().replace(/[^A-Z0-9_-]/g, '').slice(0, 16);
  if (!code) { setStatus($('joinStatus'), '房间号只允许字母和数字。'); return; }
  setStatus($('joinStatus'), `正在查找房间 ${code}…`, true);
  const ok = await refreshStatus();
  if (!ok) { setStatus($('joinStatus'), '没连上服务器，确认主机地址和端口。'); return; }
  const room = roomStatus.rooms?.find(r => r.code === code);
  if (!room) {
    setStatus($('joinStatus'), `房间 ${code} 还没建好：让主机先点“进入游戏”。`);
    return;
  }
  const meta = room.meta || {};
  const mode = meta.mode || $('mode').value;
  const map = meta.map || mapsFor(mode)[0]?.name || 'dm_crossroad';
  // 好友已经用当前地址打开了大厅，说明这个地址是通的；直接沿用它，不要换成“推荐局域网地址”。
  const base = location.origin + '/';
  const url = buildGameUrl({
    net: 'join', room: code, map, mode, name: sanitizeName(), bots: meta.bots ?? 0, lag: lagParam(),
  }, base);
  location.href = url;
}

function solo() {
  const name = sanitizeName();
  const mode = $('mode').value;
  const map = $('map').value;
  const bots = $('bots').value;
  location.href = buildGameUrl({ map, mode, bots, name }, location.origin + '/');
}

async function boot() {
  // 从游戏里"回联机大厅"过来时带着 ?room=房间号，直接填好，省得再输一遍。
  const urlParams = new URLSearchParams(location.search);
  $('name').value = localStorage.getItem(NAME_KEY) || '玩家';
  $('publicBase').value = localStorage.getItem(BASE_KEY) || '';
  $('room').value = (urlParams.get('room') || randomCode()).toUpperCase().replace(/[^A-Z0-9_-]/g, '').slice(0, 16) || randomCode();
  if ($('lagSim')) $('lagSim').checked = localStorage.getItem(LAG_KEY) === '1';
  await refreshStatus();
  try {
    manifest = await (await fetch('data/manifest.json', { cache: 'no-cache' })).json();
  } catch {
    manifest = [];
    setStatus($('status'), '读取地图清单失败，请确认通过 server.mjs 打开。');
  }
  fillMaps(false);

  $('mode').addEventListener('change', () => fillMaps(false));
  $('bots').addEventListener('change', () => {});
  $('create').addEventListener('click', createRoom);
  $('copy').addEventListener('click', copyInvite);
  $('enter').addEventListener('click', () => { if (pendingHostUrl) location.href = pendingHostUrl; });
  $('join').addEventListener('click', joinRoom);
  $('joinInput').addEventListener('keydown', e => { if (e.key === 'Enter') joinRoom(); });
  $('solo').addEventListener('click', solo);
  $('publicBase').addEventListener('change', () => {
    localStorage.setItem(BASE_KEY, $('publicBase').value.trim());
  });
  if ($('lagSim')) {
    $('lagSim').addEventListener('change', () => {
      localStorage.setItem(LAG_KEY, $('lagSim').checked ? '1' : '0');
      // 邀请链接已经生成过的话，重新生成一份，免得带着旧的参数进游戏。
      if (pendingHostUrl) createRoom();
    });
  }
  setInterval(refreshStatus, 5000);
}

boot();
