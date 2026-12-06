const SFX = [
  ['explosion', 200, 1], ['jump', 190, 1], ['heal', 180, 1], ['open', 170, 1],
  ['denied', 175, 1], ['egg', 160, 0], ['thunder', 155, 1], ['put', 150, 0],
  ['rake', 140, 1], ['infect', 130, 1], ['buy', 120, 0], ['get', 110, 0],
  ['boink', 100, 0], ['death1', 70, 0], ['death2', 70, 0], ['pain1', 50, 0],
  ['pain2', 50, 0], ['throw', 30, 0], ['move', 20, 0], ['step', 10, 0],
];
const SFX_ID = new Map(SFX.map((s, id) => [s[0], id]));
const LEVEL_TRACK = [null, 1, 2, 3, 4, 0, 1, 2, 3, 4];

export function createAudio(settings) {
  let ctx = null, sfxGain = null, musicGain = null;
  let readyPromise = null, preloadPromise = null, unlocked = false;
  const buffers = new Map();
  const tracks = new Map();
  let currentSfx = null;
  let trackId = null, requestedTrackId = null, track = null, trackPromise = null;
  let trackStart = 0, noteIndex = 0, loopCount = 0;
  let musicNodes = new Set();

  function effective(volume, enabled) {
    return enabled ? Math.pow(Math.max(0, Math.min(100, volume)) / 100, 2) : 0;
  }

  function refreshVolume() {
    if (!ctx) return;
    sfxGain.gain.setTargetAtTime(effective(settings.sfxVolume, settings.sfx), ctx.currentTime, 0.01);
    musicGain.gain.setTargetAtTime(effective(settings.musicVolume, settings.music), ctx.currentTime, 0.01);
  }

  async function unlock() {
    if (!ctx) {
      const AudioCtx = window.AudioContext || window.webkitAudioContext;
      if (!AudioCtx) return;
      ctx = new AudioCtx();
      sfxGain = ctx.createGain();
      musicGain = ctx.createGain();
      sfxGain.connect(ctx.destination);
      musicGain.connect(ctx.destination);
      refreshVolume();
    }
    if (ctx.state === 'suspended') await ctx.resume();
    unlocked = true;
    if (!readyPromise) readyPromise = decodeSfx();
    await readyPromise;
    if (requestedTrackId !== null) await startTrack(requestedTrackId);
  }

  function preload() {
    if (preloadPromise) return preloadPromise;
    preloadPromise = Promise.all(SFX.map(async ([name]) => {
      try {
        const response = await fetch('assets/' + name + '.wav');
        if (!response.ok) throw new Error('HTTP ' + response.status);
        const bytes = await response.arrayBuffer();
        buffers.set(name, bytes);
      } catch (e) {
        console.warn('audio preload:', name, e.message);
      }
    }));
    return preloadPromise;
  }

  function decodeWav(bytes) {
    const view = new DataView(bytes);
    const readString = (offset, length) => String.fromCharCode(...new Uint8Array(bytes, offset, length));
    if (readString(0, 4) !== 'RIFF' || readString(8, 4) !== 'WAVE') throw new Error('not RIFF/WAVE');
    let format = null, data = null;
    for (let offset = 12; offset + 8 <= view.byteLength;) {
      const size = view.getUint32(offset + 4, true);
      const id = readString(offset, 4);
      if (id === 'fmt ' && size >= 16) format = {
        type: view.getUint16(offset + 8, true), channels: view.getUint16(offset + 10, true),
        rate: view.getUint32(offset + 12, true), bits: view.getUint16(offset + 22, true),
      };
      if (id === 'data') data = { offset: offset + 8, size };
      offset += 8 + size + (size & 1);
    }
    if (!format || !data || format.type !== 1 || format.channels !== 1 || format.bits !== 8) throw new Error('expected 8-bit mono PCM');
    const buffer = ctx.createBuffer(1, data.size, format.rate);
    const samples = buffer.getChannelData(0);
    for (let i = 0; i < data.size; i++) samples[i] = (view.getUint8(data.offset + i) - 128) / 128;
    return buffer;
  }

  async function decodeSfx() {
    await preload();
    for (const [name, bytes] of [...buffers]) {
      try {
        buffers.set(name, decodeWav(bytes));
      } catch (e) {
        buffers.delete(name);
        console.warn('audio decode:', name, e.message);
      }
    }
  }

  function play(name, gate = 0) {
    const id = SFX_ID.get(name);
    if (id === undefined || !unlocked || ctx.state !== 'running') return;
    if ((gate !== 0 && gate !== 1) || !settings.sfx || settings.sfxVolume <= 0) return;
    const [, priority, detail] = SFX[id];
    if (!detail && !settings.soundDetail) return;
    if (currentSfx && ctx.currentTime < currentSfx.until) {
      if (!settings.soundDetail || currentSfx.priority >= priority) return;
      currentSfx.source.stop();
    }
    const buffer = buffers.get(name);
    if (!(typeof AudioBuffer !== 'undefined' && buffer instanceof AudioBuffer)) return;
    const source = ctx.createBufferSource();
    source.buffer = buffer;
    source.connect(sfxGain);
    source.start();
    currentSfx = { name, priority, source, until: ctx.currentTime + buffer.duration };
    source.onended = () => {
      if (currentSfx?.source === source) currentSfx = null;
    };
  }

  function stopMusic() {
    for (const node of musicNodes) {
      try { node.stop(); } catch { /* 已结束节点无需再次停止 */ }
    }
    musicNodes.clear();
    track = null;
    trackId = null;
    requestedTrackId = null;
    trackPromise = null;
    noteIndex = 0;
    loopCount = 0;
  }

  async function loadTrack(id) {
    if (tracks.has(id)) return tracks.get(id);
    const file = id === 'menu' ? 'music_menu' : 'music_game' + id;
    const promise = fetch('data/music/' + file + '.json')
      .then(r => {
        if (!r.ok) throw new Error('HTTP ' + r.status);
        return r.json();
      })
      .then(data => {
        const duration = data.notes.reduce((max, n) => Math.max(max, n[0] + n[1]), 0);
        tracks.set(id, { ...data, duration });
        return tracks.get(id);
      });
    tracks.set(id, promise);
    return promise;
  }

  async function startTrack(id) {
    if (!ctx || !unlocked || (id === trackId && (track || trackPromise || id === null))) return;
    stopMusic();
    if (id === null) return;
    requestedTrackId = id;
    trackId = id;
    trackPromise = loadTrack(id);
    try {
      track = await trackPromise;
      if (trackId !== id || !unlocked || ctx.state !== 'running') return;
      trackStart = ctx.currentTime + 0.05;
      noteIndex = 0;
      loopCount = 0;
      schedule();
    } catch (e) {
      console.warn('music load:', e.message);
      trackId = null;
    }
  }

  function setLevel(level) {
    const selected = LEVEL_TRACK[level] ?? (level >= 10 ? Math.floor(Math.random() * 5) : null);
    if (selected === requestedTrackId) return;
    requestedTrackId = selected;
    startTrack(selected).catch(e => console.warn('music:', e.message));
  }

  function playMenu() {
    if ('menu' === requestedTrackId) return;
    requestedTrackId = 'menu';
    startTrack('menu').catch(e => console.warn('music:', e.message));
  }

  function voice(note, when) {
    const [, duration, midi, velocity, instrument] = note;
    const oscillator = ctx.createOscillator();
    const gain = ctx.createGain();
    const type = instrument === 0 ? 'square' : instrument === 14 ? 'sawtooth' : instrument === 4 ? 'triangle' : 'sine';
    oscillator.type = type;
    oscillator.frequency.value = 440 * Math.pow(2, (midi - 69) / 12);
    const level = 0.035 * Math.pow(velocity / 127, 1.5) * (instrument === 14 ? 0.55 : 1);
    const end = when + Math.max(0.04, duration);
    gain.gain.setValueAtTime(0.0001, when);
    gain.gain.exponentialRampToValueAtTime(Math.max(0.0002, level), when + 0.015);
    gain.gain.setValueAtTime(Math.max(0.0002, level * 0.7), Math.max(when + 0.02, end - 0.06));
    gain.gain.exponentialRampToValueAtTime(0.0001, end + 0.03);
    oscillator.connect(gain);
    gain.connect(musicGain);
    oscillator.start(when);
    oscillator.stop(end + 0.04);
    musicNodes.add(oscillator);
    oscillator.onended = () => musicNodes.delete(oscillator);
  }

  function schedule() {
    if (!ctx || !track || !unlocked || ctx.state !== 'running') return;
    if (trackId === null || !settings.music || settings.musicVolume <= 0) return;
    const now = ctx.currentTime;
    if (now >= trackStart + track.duration) {
      for (const node of musicNodes) {
        try { node.stop(); } catch { /* 已结束节点无需再次停止 */ }
      }
      musicNodes.clear();
      trackStart += track.duration;
      noteIndex = 0;
      loopCount++;
    }
    const position = Math.max(0, now - trackStart);
    while (noteIndex < track.notes.length && track.notes[noteIndex][0] < position + 0.4) {
      const note = track.notes[noteIndex++];
      const when = trackStart + note[0];
      if (when >= now - 0.02) voice(note, Math.max(now, when));
    }
  }

  function suspend() {
    if (ctx?.state === 'running') ctx.suspend().catch(() => {});
  }

  function resume() {
    if (unlocked && ctx?.state === 'suspended') {
      ctx.resume().then(() => {
        const selected = requestedTrackId;
        stopMusic();
        if (selected !== null) {
          requestedTrackId = selected;
          startTrack(selected);
        }
      }).catch(() => {});
    }
  }

  function debug() {
    return {
      contextState: ctx?.state || 'none', unlocked, decoded: [...buffers.values()].filter(b => b && typeof b === 'object' && typeof b.duration === 'number').length,
      trackId, requestedTrackId, trackLoaded: !!track, scheduledNotes: musicNodes.size, loopCount,
      sfx: currentSfx && { name: currentSfx.name, priority: currentSfx.priority },
    };
  }

  return {
    unlock, preload, play, schedule, stopMusic, setLevel, playMenu, refreshVolume, suspend, resume, debug,
  };
}
