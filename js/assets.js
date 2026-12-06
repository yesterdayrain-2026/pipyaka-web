const images = new Map();

export function img(path) {
  let e = images.get(path);
  if (!e) {
    const im = new Image();
    e = { im, ok: false };
    im.onload = () => { e.ok = true; };
    im.onerror = () => { console.warn('asset missing:', path); };
    im.src = 'assets/' + path;
    images.set(path, e);
  }
  return e.ok ? e.im : null;
}

export function preload(paths) {
  return Promise.all(paths.map(p => new Promise(res => {
    const e = img(p);
    if (e) return res();
    const rec = images.get(p);
    rec.im.addEventListener('load', () => res(), { once: true });
    rec.im.addEventListener('error', () => res(), { once: true });
    if (rec.im.complete) res();
  })));
}