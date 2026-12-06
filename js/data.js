const cache = {};

async function getJSON(path) {
  if (!cache[path]) {
    cache[path] = fetch(path).then(r => {
      if (!r.ok) throw new Error(`${path}: HTTP ${r.status}`);
      return r.json();
    });
  }
  return cache[path];
}

export async function loadCore() {
  const [values, objects, walls, campaign, manifest] = await Promise.all([
    getJSON('data/values.json'),
    getJSON('data/objects.json'),
    getJSON('data/walls.json'),
    getJSON('data/campaign.json'),
    getJSON('data/manifest.json'),
  ]);
  return { values, objects, walls, campaign, manifest };
}

export function loadMap(name) {
  return getJSON(`data/maps/${name}.json`);
}

export function resolveMap(params, save, manifest) {
  const requested = params.get('map');
  if (requested !== null) {
    const entry = manifest.find(m => m.name === requested);
    if (!entry) throw new Error(`未知地图: ${requested}`);
    return entry;
  }
  const campaigns = manifest
    .filter(m => m.mode === 'campaign')
    // manifest 是文件名字典序（map0,map1,map10,...），关卡序号必须按数字排，
    // 否则 save.level=2 会载入 map10，看起来像「地图串关/混图」。
    .sort((a, b) => Number(a.name.replace(/\D/g, '')) - Number(b.name.replace(/\D/g, '')));
  const requestedLevel = params.get('level');
  const level = requestedLevel === null ? save.level : parseInt(requestedLevel, 10);
  const index = Number.isFinite(level) ? Math.max(0, Math.min(campaigns.length - 1, level)) : 0;
  return campaigns[index];
}