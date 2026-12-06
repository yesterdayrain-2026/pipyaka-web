#!/usr/bin/env python3
"""Tiny local WebSocket room relay for Pipyakas browser multiplayer tests.

This is a development-only LAN relay, not a public game service. It forwards JSON
messages between one host and its clients; all authoritative game simulation
stays in the host browser.
"""
import argparse
import base64
import hashlib
import json
import socket
import socketserver
import struct
import threading
import traceback

GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"
ROOMS = {}
LOCK = threading.Lock()
NEXT_ID = 1


class Peer:
    def __init__(self, sock):
        self.sock = sock
        self.id = None
        self.room = None
        self.role = None
        self.send_lock = threading.Lock()
        self.alive = True

    def send_frame(self, opcode, payload):
        if not self.alive:
            return
        length = len(payload)
        header = bytearray([0x80 | opcode])
        if length < 126:
            header.append(length)
        elif length <= 0xFFFF:
            header.append(126)
            header.extend(struct.pack("!H", length))
        else:
            header.append(127)
            header.extend(struct.pack("!Q", length))
        try:
            with self.send_lock:
                self.sock.sendall(header + payload)
        except OSError:
            self.alive = False

    def send_json(self, obj):
        self.send_frame(1, json.dumps(obj, separators=(",", ":")).encode("utf-8"))

    def close(self):
        self.alive = False
        try:
            self.sock.close()
        except OSError:
            pass


def read_exact(stream, size):
    data = bytearray()
    while len(data) < size:
        chunk = stream.read(size - len(data))
        if not chunk:
            raise ConnectionError("peer closed")
        data.extend(chunk)
    return bytes(data)


def recv_frame(stream):
    first, second = read_exact(stream, 2)
    fin = bool(first & 0x80)
    opcode = first & 0x0F
    masked = bool(second & 0x80)
    length = second & 0x7F
    if length == 126:
        length = struct.unpack("!H", read_exact(stream, 2))[0]
    elif length == 127:
        length = struct.unpack("!Q", read_exact(stream, 8))[0]
    if length > 4 * 1024 * 1024:
        raise ConnectionError("frame too large")
    mask = read_exact(stream, 4) if masked else None
    payload = read_exact(stream, length)
    if mask:
        payload = bytes(value ^ mask[index % 4] for index, value in enumerate(payload))
    if not fin:
        raise ConnectionError("fragmented frames unsupported")
    return opcode, payload


def room_peers(room):
    return [p for p in ROOMS.get(room, {}).get("peers", []) if p.alive]


def broadcast_room(room, obj, exclude=None):
    for peer in room_peers(room):
        if peer is not exclude:
            peer.send_json(obj)


def remove_peer(peer):
    with LOCK:
        room = ROOMS.get(peer.room)
        if not room:
            return
        room["peers"] = [p for p in room["peers"] if p is not peer]
        if peer.role == "host" or not room["peers"]:
            for other in room["peers"]:
                other.send_json({"type": "host-left"})
            ROOMS.pop(peer.room, None)
        else:
            broadcast_room(peer.room, {"type": "peer-left", "id": peer.id})


class Handler(socketserver.StreamRequestHandler):
    def handle(self):
        global NEXT_ID
        peer = Peer(self.request)
        try:
            request_line = self.rfile.readline(65537).decode("latin1").strip()
            if not request_line.startswith("GET "):
                return
            headers = {}
            while True:
                line = self.rfile.readline(65537)
                if line in (b"\r\n", b"\n", b""):
                    break
                key, value = line.decode("latin1").split(":", 1)
                headers[key.strip().lower()] = value.strip()
            key = headers.get("sec-websocket-key")
            if not key:
                return
            accept = base64.b64encode(hashlib.sha1((key + GUID).encode("ascii")).digest()).decode("ascii")
            self.wfile.write((
                "HTTP/1.1 101 Switching Protocols\r\n"
                "Upgrade: websocket\r\n"
                "Connection: Upgrade\r\n"
                f"Sec-WebSocket-Accept: {accept}\r\n\r\n"
            ).encode("ascii"))
            self.wfile.flush()

            while peer.alive:
                opcode, payload = recv_frame(self.rfile)
                if opcode == 8:
                    break
                if opcode == 9:
                    peer.send_frame(10, payload)
                    continue
                if opcode != 1:
                    continue
                message = json.loads(payload.decode("utf-8"))
                kind = message.get("type")
                if kind == "hello":
                    room_code = str(message.get("room", "")).upper()[:16]
                    role = message.get("role")
                    if not room_code or role not in ("host", "join"):
                        peer.send_json({"type": "error", "message": "invalid hello"})
                        continue
                    with LOCK:
                        room = ROOMS.get(room_code)
                        if role == "host":
                            if room:
                                peer.send_json({"type": "error", "message": "room exists"})
                                continue
                            room = {"host": peer, "peers": [peer]}
                            ROOMS[room_code] = room
                        else:
                            if not room or not room["host"].alive:
                                peer.send_json({"type": "error", "message": "room not found"})
                                continue
                            room["peers"].append(peer)
                        peer.id = NEXT_ID
                        NEXT_ID += 1
                        peer.room = room_code
                        peer.role = role
                    peer.send_json({"type": "welcome", "id": peer.id, "role": role, "room": room_code})
                    if role == "join":
                        with LOCK:
                            broadcast_room(room_code, {"type": "peer-joined", "id": peer.id}, exclude=peer)
                    continue

                if peer.room is None:
                    continue
                message["from"] = peer.id
                if peer.role == "host":
                    broadcast_room(peer.room, message, exclude=peer)
                else:
                    host = ROOMS.get(peer.room, {}).get("host")
                    if host and host.alive:
                        host.send_json(message)
        except (ConnectionError, OSError, ValueError, json.JSONDecodeError):
            pass
        except Exception:
            traceback.print_exc()
        finally:
            remove_peer(peer)
            peer.close()


class Server(socketserver.ThreadingTCPServer):
    allow_reuse_address = True
    daemon_threads = True


class Server6(Server):
    address_family = socket.AF_INET6


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--port", type=int, default=8126)
    parser.add_argument("--host", help="bind address (default: 127.0.0.1, or 0.0.0.0 with --lan, or :: with --ipv6)")
    parser.add_argument("--lan", action="store_true", help="bind 0.0.0.0 for same-LAN friends")
    parser.add_argument("--ipv6", action="store_true", help="bind :: for IPv6 friends")
    args = parser.parse_args()
    server_class = Server6 if args.ipv6 else Server
    host = args.host or ("::" if args.ipv6 else "0.0.0.0" if args.lan else "127.0.0.1")
    with server_class((host, args.port), Handler) as server:
        print(f"Pipyakas relay listening on {host}:{args.port}", flush=True)
        server.serve_forever()


if __name__ == "__main__":
    main()
