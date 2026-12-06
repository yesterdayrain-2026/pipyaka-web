#!/usr/bin/env node
/**
 * 西瓜大战 Web —— 一键联机服务器（零依赖 Node 18+）
 *
 *   node server.mjs                 # 默认端口 8235，监听 ::（IPv4/IPv6 双栈）
 *   node server.mjs --port 8235 --host 0.0.0.0
 *   node server.mjs --open          # 启动后自动打开大厅
 *
 * 一个端口同时做两件事：
 *   1) 静态托管本目录（/ 打开主菜单 menu.html，/lobby.html 是联机大厅，/index.html 进游戏）
 *   2) WebSocket 房间中继（同一端口，路径任意）
 *
 * 房间规则：主机权威。中继只做三件事：
 *   - hello/welcome 建房/进房
 *   - 客端 input → 主机
 *   - 主机 snapshot / net-ready → 客端
 * 游戏模拟全部发生在主机浏览器里。
 */
import { createServer } from 'node:http';
import { createHash } from 'node:crypto';
import { readFile, stat } from 'node:fs/promises';
import { fileURLToPath } from 'node:url';
import { exec } from 'node:child_process';
import path from 'node:path';
import os from 'node:os';

const ARGS = process.argv.slice(2);
const arg = (name, def) => {
  const i = ARGS.indexOf('--' + name);
  if (i < 0) return def;
  const v = ARGS[i + 1];
  return v && !v.startsWith('--') ? v : true;
};
const PORT = Number(arg('port', 8235)) || 8235;
const HOST = String(arg('host', '::'));
const ROOT = path.dirname(fileURLToPath(import.meta.url));
const PROTOCOL = 2;
// qoder 线使用协议 1，deepseek 线使用协议 2；中继只转发，可以同时兼容。
const SUPPORTED_PROTOCOLS = new Set([1, 2]);
const MAX_CLIENTS = 8;

const MIME = {
  '.html': 'text/html; charset=utf-8', '.js': 'text/javascript; charset=utf-8',
  '.mjs': 'text/javascript; charset=utf-8', '.json': 'application/json; charset=utf-8',
  '.png': 'image/png', '.webp': 'image/webp', '.css': 'text/css; charset=utf-8',
  '.wav': 'audio/wav', '.mid': 'audio/midi', '.map': 'application/json',
  '.svg': 'image/svg+xml', '.ico': 'image/x-icon', '.txt': 'text/plain; charset=utf-8',
};

// ---------------------------------------------------------------- 房间表
/** roomCode -> { host, peers:Set, meta, createdAt } */
const rooms = new Map();
let nextPeerId = 1;

function roomByCode(code) { return rooms.get(code) || null; }
function alivePeers(room) {
  if (!room) return [];
  return [room.host, ...room.peers].filter(p => p && !p.dead && !p.socket.destroyed);
}

// ---------------------------------------------------------------- WebSocket
const GUID = '258EAFA5-E914-47DA-95CA-C5AB0DC85B11';

function encodeFrame(text) {
  const payload = Buffer.from(text, 'utf8');
  const len = payload.length;
  let head;
  if (len < 126) head = Buffer.from([0x81, len]);
  else if (len < 65536) {
    head = Buffer.alloc(4); head[0] = 0x81; head[1] = 126; head.writeUInt16BE(len, 2);
  } else {
    head = Buffer.alloc(10); head[0] = 0x81; head[1] = 127;
    head.writeUInt32BE(0, 2); head.writeUInt32BE(len, 6);
  }
  return Buffer.concat([head, payload]);
}

function send(peer, obj) {
  if (!peer || peer.dead || peer.socket.destroyed) return false;
  // 快照很频繁：内核缓冲区堵住时直接丢弃这一帧，避免延迟越积越高。
  if (peer.socket.writableLength > 512 * 1024) return false;
  try {
    peer.socket.write(encodeFrame(JSON.stringify(obj)));
    return true;
  } catch {
    peer.dead = true;
    return false;
  }
}

function sendRaw(peer, buffer) {
  if (!peer || peer.dead) return;
  try { peer.socket.write(buffer); } catch { peer.dead = true; }
}

function decodeFrames(state, chunk, onMessage) {
  state.buf = Buffer.concat([state.buf, chunk]);
  for (;;) {
    const b = state.buf;
    if (b.length < 2) return;
    const opcode = b[0] & 0x0f;
    const masked = (b[1] & 0x80) !== 0;
    let len = b[1] & 0x7f;
    let off = 2;
    if (len === 126) { if (b.length < 4) return; len = b.readUInt16BE(2); off = 4; }
    else if (len === 127) {
      if (b.length < 10) return;
      len = Number(b.readBigUInt64BE(2)); off = 10;
    }
    if (len > 2 * 1024 * 1024) { state.closed = true; return; }
    const need = off + (masked ? 4 : 0) + len;
    if (b.length < need) return;
    const mask = masked ? b.subarray(off, off + 4) : null;
    if (masked) off += 4;
    const payload = Buffer.from(b.subarray(off, off + len));
    if (mask) for (let i = 0; i < len; i++) payload[i] ^= mask[i & 3];
    state.buf = b.subarray(need);
    if (opcode === 0x8) { state.closed = true; return; }
    if (opcode === 0x9) { sendRaw(state.peer, Buffer.from([0x8a, payload.length, ...payload])); continue; }
    if (opcode === 0x1) onMessage(payload.toString('utf8'));
  }
}

function removePeer(peer, reason = 'left') {
  if (!peer) return;
  const wasHost = peer.role === 'host';
  const room = peer.room ? roomByCode(peer.room) : null;
  peer.dead = true;
  if (room) {
    if (wasHost) {
      rooms.delete(room.code);
      for (const p of room.peers) {
        send(p, { type: 'host-left', reason });
        p.room = null;
      }
      log(`[room] ${room.code} 关闭（主机离开）`);
    } else {
      room.peers.delete(peer);
      send(room.host, { type: 'peer-left', id: peer.id });
      log(`[room] ${room.code} 客端 ${peer.id} 离开，剩 ${alivePeers(room).length}`);
      if (!alivePeers(room).length) rooms.delete(room.code);
    }
    peer.room = null;
  }
  clearInterval(peer.timer);
  try { peer.socket.end(); } catch {}
}

function broadcastGuest(room, obj, except) {
  if (!room) return;
  for (const p of room.peers) if (p !== except) send(p, obj);
}

function onUpgrade(req, socket) {
  const key = req.headers['sec-websocket-key'];
  if (!key) { socket.destroy(); return; }
  socket.setNoDelay(true);
  const accept = createHash('sha1').update(key + GUID).digest('base64');
  socket.write(
    'HTTP/1.1 101 Switching Protocols\r\n' +
    'Upgrade: websocket\r\nConnection: Upgrade\r\n' +
    `Sec-WebSocket-Accept: ${accept}\r\n\r\n`
  );
  const peer = {
    id: null, role: null, room: null, name: '', dead: false,
    socket, timer: null,
  };
  const ws = { buf: Buffer.alloc(0), peer, closed: false };
  peer.timer = setInterval(() => {
    if (peer.dead) { clearInterval(peer.timer); return; }
    sendRaw(peer, Buffer.from([0x89, 0]));
  }, 20000);
  socket.on('data', chunk => {
    try {
      decodeFrames(ws, chunk, text => {
        let msg;
        try { msg = JSON.parse(text); } catch { return; }
        handle(peer, msg);
      });
    } catch {
      peer.dead = true;
    }
    if (ws.closed) socket.destroy();
  });
  socket.on('error', () => { peer.dead = true; });
  socket.on('close', () => removePeer(peer));
  socket.on('end', () => removePeer(peer));
}

function handle(peer, msg) {
  if (!msg || typeof msg !== 'object') return;
  if (msg.type === 'ping') { send(peer, { type: 'pong', ts: Date.now() }); return; }

  if (msg.type === 'hello') {
    const role = msg.role;
    const code = String(msg.room || '').toUpperCase().replace(/[^A-Z0-9_-]/g, '').slice(0, 16);
    if (!code || (role !== 'host' && role !== 'join')) {
      send(peer, { type: 'error', message: '房间号或角色无效' });
      return;
    }
    if (!SUPPORTED_PROTOCOLS.has(msg.protocol)) {
      send(peer, { type: 'error', message: `协议版本不匹配（服务器支持 1/2 / 页面 ${msg.protocol ?? '?'}），请刷新页面` });
      return;
    }
    peer.id = nextPeerId++;
    peer.name = String(msg.name || `玩家${peer.id}`).slice(0, 16);

    if (role === 'host') {
      if (roomByCode(code)) {
        send(peer, { type: 'error', message: `房间 ${code} 已存在，请换一个房间号` });
        return;
      }
      const room = { code, host: peer, peers: new Set(), meta: null, createdAt: Date.now() };
      rooms.set(code, room);
      peer.role = 'host';
      peer.room = code;
      send(peer, { type: 'welcome', id: peer.id, role, room: code, protocol: msg.protocol });
      log(`[room] ${code} 创建，主机 ${peer.id} (${peer.name})`);
      return;
    }

    const room = roomByCode(code);
    if (!room || room.host.dead) {
      send(peer, { type: 'error', message: `房间 ${code} 不存在，确认主机已进入游戏` });
      return;
    }
    if (alivePeers(room).length >= MAX_CLIENTS) {
      send(peer, { type: 'error', message: `房间已满（最多 ${MAX_CLIENTS} 人）` });
      return;
    }
    room.peers.add(peer);
    peer.role = 'join';
    peer.room = code;
    send(peer, {
      type: 'welcome', id: peer.id, role, room: code, protocol: msg.protocol,
      peers: alivePeers(room).filter(p => p !== peer).map(p => ({ id: p.id, name: p.name })),
    });
    send(room.host, { type: 'peer-joined', id: peer.id, name: peer.name });
    log(`[room] ${code} 加入 ${peer.id} (${peer.name})，共 ${alivePeers(room).length}`);
    return;
  }

  if (!peer.room) { send(peer, { type: 'error', message: '请先加入房间' }); return; }
  const room = roomByCode(peer.room);
  if (!room) { send(peer, { type: 'error', message: '房间已关闭' }); return; }

  if (msg.type === 'room-meta' && peer.role === 'host') {
    room.meta = {
      mode: String(msg.mode || 'DM').slice(0, 8),
      map: String(msg.map || '').slice(0, 40),
      bots: Math.max(0, Math.min(9, Number(msg.bots) || 0)),
      name: peer.name,
      updatedAt: Date.now(),
    };
    return;
  }

  msg.from = peer.id;
  msg.fromName = peer.name;
  if (peer.role === 'host') {
    // 主机只往客端发 net-ready / snapshot / round / chat
    broadcastGuest(room, msg);
  } else {
    // 客端只往主机发 input / ready / chat
    send(room.host, msg);
  }
}

// ---------------------------------------------------------------- HTTP
function statusPayload() {
  const list = [];
  for (const room of rooms.values()) {
    if (room.host.dead) continue;
    list.push({
      code: room.code,
      players: alivePeers(room).length,
      host: room.host.name,
      meta: room.meta,
    });
  }
  return { ok: true, protocol: PROTOCOL, port: PORT, rooms: list, urls: localUrls() };
}

function localUrls() {
  const out = { local: `http://127.0.0.1:${PORT}/`, lan: [] };
  const score = (address, name) => {
    let value = 0;
    if (/^192\.168\./.test(address)) value += 100;
    else if (/^10\./.test(address)) value += 90;
    else if (/^172\.(1[6-9]|2\d|3[01])\./.test(address)) value += 80;
    else if (/^169\.254\./.test(address)) value -= 60;       // 链路本地
    else if (/^(198\.1[89]|100\.(6[4-9]|[7-9]\d|1[01]\d|12[0-7])\.)/.test(address)) value -= 50; // VPN/运营商 NAT
    if (/vpn|tap|tun|wsl|vethernet|virtual|vmware|hyper-v|loopback/i.test(name)) value -= 40;
    if (address.includes(':')) value -= 10;
    return value;
  };
  for (const [name, list] of Object.entries(os.networkInterfaces())) {
    for (const info of list || []) {
      if (info.internal) continue;
      if (info.family === 'IPv4') {
        out.lan.push({ label: name, url: `http://${info.address}:${PORT}/`, address: info.address, score: score(info.address, name) });
      } else if (info.family === 'IPv6') {
        // 只列全局地址；fe80 链路本地地址需要 scope id，不适合直接发给好友
        if (/^fe80:/i.test(info.address)) continue;
        out.lan.push({ label: name, url: `http://[${info.address}]:${PORT}/`, address: info.address, score: score(info.address, name) });
      }
    }
  }
  out.lan.sort((a, b) => b.score - a.score);
  for (const item of out.lan) delete item.score;
  return out;
}

async function serveStatic(req, res) {
  let pathname;
  try { pathname = decodeURIComponent((req.url || '/').split('?')[0]); } catch { res.writeHead(400).end(); return; }
  if (pathname === '/') pathname = '/menu.html';
  const file = path.resolve(ROOT, '.' + pathname);
  if (!file.startsWith(ROOT)) { res.writeHead(403).end('forbidden'); return; }
  try {
    const st = await stat(file);
    const target = st.isDirectory() ? path.join(file, 'index.html') : file;
    const data = await readFile(target);
    res.writeHead(200, {
      'Content-Type': MIME[path.extname(target).toLowerCase()] || 'application/octet-stream',
      'Cache-Control': 'no-cache',
    });
    res.end(data);
  } catch {
    res.writeHead(404, { 'Content-Type': 'text/plain; charset=utf-8' }).end('not found');
  }
}

const server = createServer((req, res) => {
  const url = (req.url || '/').split('?')[0];
  if (url === '/healthz') { res.writeHead(200, { 'Content-Type': 'text/plain' }).end('ok'); return; }
  if (url === '/api/status') {
    res.writeHead(200, { 'Content-Type': 'application/json; charset=utf-8', 'Cache-Control': 'no-store' });
    res.end(JSON.stringify(statusPayload()));
    return;
  }
  serveStatic(req, res);
});

server.on('upgrade', (req, socket) => onUpgrade(req, socket));

function log(...args) { console.log(new Date().toLocaleTimeString('zh-CN', { hour12: false }), ...args); }

server.on('error', err => {
  if (err.code === 'EADDRINUSE') {
    console.error(`\n端口 ${PORT} 被占用了。换一个端口：node server.mjs --port 8236\n`);
  } else if (err.code === 'EADDRNOTAVAIL') {
    console.error(`\n无法监听 ${HOST}。试试：node server.mjs --host 0.0.0.0\n`);
  } else {
    console.error(err);
  }
  process.exit(1);
});

server.listen(PORT, HOST, () => {
  const urls = localUrls();
  console.log('');
  console.log('  🍉 西瓜大战 · 服务器已启动');
  console.log('  ────────────────────────────────────────');
  console.log(`  主菜单（本机）： ${urls.local}`);
  console.log(`  联机大厅：     ${urls.local}lobby.html`);
  for (const item of urls.lan) console.log(`  局域网地址：   ${item.url}  (${item.label})`);
  console.log(`  监听：         ${HOST}:${PORT}  · WebSocket 同端口`);
  console.log('  ────────────────────────────────────────');
  console.log('  联机：进主菜单 → 联机对战 → 创建房间 → 复制邀请链接发给好友');
  console.log('  远程联机：把本端口做 IPv6 直连或 frp TCP 映射，详见 README-MP.md');
  console.log('  按 Ctrl+C 停止');
  console.log('');
  if (arg('open', false)) {
    const target = urls.local;
    const cmd = process.platform === 'win32' ? `start "" "${target}"` : `open "${target}"`;
    exec(cmd, () => {});
  }
});

process.on('SIGINT', () => {
  console.log('\n正在关闭…');
  for (const room of rooms.values()) {
    for (const p of alivePeers(room)) send(p, { type: 'error', message: '服务器已关闭' });
  }
  process.exit(0);
});
