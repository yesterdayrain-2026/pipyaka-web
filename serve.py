from argparse import ArgumentParser
from functools import partial
from http.server import SimpleHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path


class NoCacheHandler(SimpleHTTPRequestHandler):
    def end_headers(self):
        self.send_header('Cache-Control', 'no-store, max-age=0')
        self.send_header('Pragma', 'no-cache')
        self.send_header('Expires', '0')
        super().end_headers()


def main():
    parser = ArgumentParser()
    parser.add_argument('--port', type=int, default=8236)
    parser.add_argument('--bind', default='0.0.0.0')
    args = parser.parse_args()
    root = Path(__file__).resolve().parent
    handler = partial(NoCacheHandler, directory=str(root))
    server = ThreadingHTTPServer((args.bind, args.port), handler)
    print(f'web-qoder listening on {args.bind}:{args.port} (no-cache)', flush=True)
    server.serve_forever()


if __name__ == '__main__':
    main()
