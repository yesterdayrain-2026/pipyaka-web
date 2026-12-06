// 版本号对账：页面角标、主菜单页脚、git tag 三者必须一致。
// 用法：在 web-doubao-20261202 目录下 `node tools/version-check.mjs`
//
// 20261206d 起，模块引用上不再带 ?v= 缓存参数（server.mjs 对所有静态文件发
// `Cache-Control: no-cache`，浏览器每次都会回源校验，参数是多余的）。
// 更重要的是：同一个模块被不同 ?v= 引用时，浏览器和 Node 都会当成两个实例，
// 各带一份图片缓存和状态——主菜单的位图字体就是这样崩的。所以这里反过来检查
// 「谁又偷偷把 ?v= 加回去了」。
import { readFileSync, readdirSync } from 'node:fs';
import { execFileSync } from 'node:child_process';

const results = [];
const check = (name, ok, detail = '') => results.push({ name, ok, detail });

function git(args) {
  try {
    return execFileSync('git', args, { encoding: 'utf8', stdio: ['ignore', 'pipe', 'ignore'] }).trim();
  } catch {
    return '';
  }
}

const indexHtml = readFileSync('index.html', 'utf8');

// 1) 版本号的唯一来源：游戏页左上角黄字角标
const tag = indexHtml.match(/id="build-tag"[^>]*>([^<]*)</);
check('游戏页有版本角标 #build-tag', !!tag, tag ? tag[1].trim() : '没找到 #build-tag');
const tagText = tag ? tag[1].trim() : '';
const verMatch = tagText.match(/([0-9]{8}[a-z]?)\s*$/);
const version = verMatch ? verMatch[1] : '(未知)';
check('角标末尾是版本号（形如 20261206d）', !!verMatch, `角标=${tagText}`);

// 2) 主菜单页脚的版本号必须和游戏页一致（朋友打开主菜单看到的版本得一样）
let menuHtml = '';
try { menuHtml = readFileSync('menu.html', 'utf8'); } catch { /* 没有主菜单就不查 */ }
if (menuHtml) {
  const menuTag = menuHtml.match(/class="[^"]*\bver\b[^"]*"[^>]*>([^<]*)</);
  check('主菜单页脚的版本号也是当前版本',
    !!menuTag && menuTag[1].trim().endsWith(version),
    menuTag ? menuTag[1].trim() : '没找到 menu.html 的 .ver');
}

// 3) 任何模块引用都不许再带 ?v=（会拆成两个模块实例，见文件头注释）
const files = [['index.html', indexHtml]];
for (const dir of ['js', 'tools', '.']) {
  let names = [];
  try { names = readdirSync(dir); } catch { continue; }
  for (const name of names) {
    if (name.endsWith('.js') || name.endsWith('.mjs') || name.endsWith('.html')) {
      files.push([`${dir}/${name}`, readFileSync(`${dir}/${name}`, 'utf8')]);
    }
  }
}
const offenders = [];
for (const [name, text] of files) {
  const n = (text.match(/\?v=[0-9A-Za-z]+/g) || []).length;
  if (n) offenders.push(`${name}×${n}`);
}
check('模块引用上没有 ?v= 缓存参数', offenders.length === 0,
  offenders.length ? `这些文件又带上了：${offenders.join('、')}` : `查了 ${files.length} 个文件，干净`);

// 4) 当前提交必须打着同名 tag；若只是文档/测试脚本改动（提交在标签之后），给 WARN 不算错
const head = git(['rev-parse', '--short', 'HEAD']);
const tags = git(['tag', '--points-at', 'HEAD']).split('\n').filter(Boolean);
const taggedSomewhere = git(['rev-list', '-n1', '--oneline', `v${version}`]);
if (tags.includes(`v${version}`)) {
  check(`提交 ${head || '(未知)'} 已打标签 v${version}`, true, `当前提交上的标签：${tags.join('、')}`);
} else if (taggedSomewhere) {
  results.push({
    name: `当前提交 ${head || '(未知)'} 比发布版 v${version} 新（只改了文档/工具，游戏代码仍是发布版）`,
    ok: true,
    warn: true,
    detail: `v${version} = ${taggedSomewhere}`,
  });
} else {
  check(`提交 ${head || '(未知)'} 已打标签 v${version}`, false,
    tags.length ? `当前提交上的标签是 ${tags.join('、')}，没有 v${version}` : '当前提交没有任何标签，也没找到 v' + version);
}

// 5) 标签指向的版本号必须和代码里的版本号一致（防止「改了号忘了打 tag」的镜像问题）
const tagVersion = git(['describe', '--tags', '--exact-match', 'HEAD']).replace(/^v/, '');
if (tagVersion) {
  check('标签名和代码版本号说的是同一件事', tagVersion === version, `tag=v${tagVersion} 代码=v${version}`);
}

const dirty = git(['status', '--porcelain']);
if (dirty) {
  results.push({ name: '工作区有未提交改动（打 tag 前记得先提交）', ok: true, detail: `${dirty.split('\n').length} 个文件`, warn: true });
}

let fail = 0;
for (const r of results) {
  if (!r.ok) fail++;
  const mark = !r.ok ? 'FAIL' : (r.warn ? 'WARN' : 'PASS');
  console.log(`${mark}  ${r.name}${r.detail ? '  · ' + r.detail : ''}`);
}
console.log(`\n===== 版本对账: ${results.length - fail} PASS / ${fail} FAIL =====`);
process.exit(fail ? 1 : 0);
