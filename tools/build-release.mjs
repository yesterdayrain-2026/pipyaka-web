#!/usr/bin/env node
/**
 * 生成发布用的两个 zip，输出到 dist/。
 *
 *   node tools/build-release.mjs
 *
 * 产出：
 *   dist/pipyakas-web-v<ver>.zip        可玩整套（页面 + js + data + assets + 服务 + 文档）
 *   dist/pipyakas-re-source-v<ver>.zip  逆向资料（反编译源码 + 文档）
 *
 * 只依赖 Node 内置模块与 Windows 自带的 System.IO.Compression，不需要 npm install。
 */
import { cpSync, rmSync, mkdirSync, existsSync, readFileSync, statSync, writeFileSync } from 'node:fs';
import { join, dirname, basename } from 'node:path';
import { fileURLToPath } from 'node:url';
import { execFileSync } from 'node:child_process';

const ROOT = join(dirname(fileURLToPath(import.meta.url)), '..');
const STAGE = join(ROOT, '.build');
const DIST = join(ROOT, 'dist');

// ---------- 版本号：优先 git tag，退回 menu.html 里的字符串 ----------
function detectVersion() {
  try {
    const tag = execFileSync('git', ['describe', '--tags', '--abbrev=0'], {
      cwd: ROOT, encoding: 'utf8', stdio: ['ignore', 'pipe', 'ignore'],
    }).trim();
    const m = tag.match(/(\d{8}[a-z])/);
    if (m) return m[1];
  } catch { /* 没有 git 或不认识这个仓库，走下面的兜底 */ }

  for (const f of ['menu.html', 'index.html']) {
    const p = join(ROOT, f);
    if (!existsSync(p)) continue;
    const m = readFileSync(p, 'utf8').match(/v?(\d{8}[a-z])/);
    if (m) return m[1];
  }
  return 'unknown';
}

const VER = detectVersion();

// ---------- 要打进「可玩包」的东西 ----------
const WEB_FILES = [
  'index.html', 'menu.html', 'lobby.html',
  'server.mjs', 'start-game.bat', 'serve.py',
  'frpc.example.toml',
  'README.md', 'LICENSE', 'THIRD-PARTY-NOTICE.md', 'CHANGELOG.md',
  'README-MP.md', 'AI-NOTES.md', 'MERGE-NOTES.md', 'BASELINE-NOTES.md',
];
const WEB_DIRS = ['js', 'data', 'assets', 'docs', 'tests'];

// ---------- 要打进「逆向资料包」的东西 ----------
const RE_FILES = ['README.md', 'LICENSE', 'THIRD-PARTY-NOTICE.md', 'BUILD-NOTES-20261202.md'];
const RE_DIRS = ['re/jadx-src', 're/cfr-src', 'docs'];

// ---------- 工具函数 ----------
function prepare(name, files, dirs) {
  const dest = join(STAGE, name);
  rmSync(dest, { recursive: true, force: true });
  mkdirSync(dest, { recursive: true });

  for (const f of files) {
    const src = join(ROOT, f);
    if (!existsSync(src)) { console.warn(`  ! 跳过缺失文件 ${f}`); continue; }
    cpSync(src, join(dest, basename(f)));
  }
  for (const d of dirs) {
    const src = join(ROOT, d);
    if (!existsSync(src)) { console.warn(`  ! 跳过缺失目录 ${d}`); continue; }
    cpSync(src, join(dest, d.replace(/^re\//, 're/')), { recursive: true });
  }
  return dest;
}

// 注意：不能用 ZipFile::CreateFromDirectory —— 它在 Windows 上会把条目名写成反斜杠，
// macOS / Linux 解压出来会变成一堆带 \ 的平铺文件。这里逐个写入，强制用 '/' 分隔，
// 并且显式指定 UTF-8，否则中文文件名（docs 里有很多）在别的系统上会乱码。
const ZIP_PS1 = `
param([string]$Source, [string]$Destination)
Add-Type -AssemblyName System.IO.Compression
Add-Type -AssemblyName System.IO.Compression.FileSystem
if (Test-Path -LiteralPath $Destination) { Remove-Item -LiteralPath $Destination -Force }
$zip = [System.IO.Compression.ZipFile]::Open(
  $Destination,
  [System.IO.Compression.ZipArchiveMode]::Create,
  [System.Text.Encoding]::UTF8)
try {
  $root = (Resolve-Path -LiteralPath $Source).Path.TrimEnd([char]92)
  Get-ChildItem -LiteralPath $root -Recurse -File | ForEach-Object {
    $rel = $_.FullName.Substring($root.Length + 1).Replace([char]92, '/')
    [void][System.IO.Compression.ZipFileExtensions]::CreateEntryFromFile(
      $zip, $_.FullName, $rel, [System.IO.Compression.CompressionLevel]::Optimal)
  }
} finally {
  $zip.Dispose()
}
`;

function zipDir(srcDir, outFile) {
  mkdirSync(STAGE, { recursive: true });
  const ps1 = join(STAGE, '_zip.ps1');
  writeFileSync(ps1, ZIP_PS1, 'utf8');
  execFileSync('powershell', [
    '-NoProfile', '-NonInteractive', '-ExecutionPolicy', 'Bypass',
    '-File', ps1, srcDir, outFile,
  ], { stdio: 'inherit' });
}

function humanSize(p) {
  return `${(statSync(p).size / 1024 / 1024).toFixed(2)} MB`;
}

// ---------- 跑 ----------
rmSync(DIST, { recursive: true, force: true });
mkdirSync(DIST, { recursive: true });

console.log(`版本号: ${VER}\n`);

console.log('[1/2] 打包可玩版 ...');
const webStage = prepare('web', WEB_FILES, WEB_DIRS);
const webZip = join(DIST, `pipyakas-web-v${VER}.zip`);
zipDir(webStage, webZip);
console.log(`      -> ${basename(webZip)}  ${humanSize(webZip)}\n`);

console.log('[2/2] 打包逆向资料 ...');
const reStage = prepare('re', RE_FILES, RE_DIRS);
const reZip = join(DIST, `pipyakas-re-source-v${VER}.zip`);
zipDir(reStage, reZip);
console.log(`      -> ${basename(reZip)}  ${humanSize(reZip)}\n`);

rmSync(STAGE, { recursive: true, force: true });
console.log('完成。两个 zip 在 dist/ 下，可以上传到 GitHub Release。');
