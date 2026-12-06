# Pipyakas Web —《西瓜大战》浏览器移植

简体中文 | [English](#english) | [Русский](#русский) | [日本語](#日本語)

> **非官方项目。** 原版《Pipyakas》（中文名《西瓜大战》）是 2010 年由 DaSuppaStudios Ltd. 发行的 J2ME 手机游戏。
> 本项目把它搬进浏览器，核心目标只有一个：把当年的**蓝牙联机**换成现代网络连接，让不在同一个房间里的人也能一起玩。

---

## 一、这是什么

《Pipyakas》是一款俯视角的炸弹人对战类手机游戏，2010 年发布于 Java ME 平台，支持蓝牙最多 8 人联机。

今天想玩它其实不难——手机上装个 J2ME 模拟器就能跑。所以**这个项目的意义不在于"能不能玩"，而在于"能不能一起玩"**。原版只支持蓝牙，意味着你必须和朋友坐在同一张桌子旁，把手机对着手机；一旦隔着城市，这个功能就等于不存在。

于是有了这个移植版：把原版的蓝牙通信层整个换掉，改用 WebSocket + 主机权威（host-authoritative）的现代网络模型。

出于跨平台和轻量化的考虑，它没有做成安装包，也没有做成原生应用，而是一个网页——打开就能玩，换台电脑、换个系统、甚至换个手机，都一样。

## 二、目前能玩到什么程度

说实话：**骨架搭起来了，能从头点到尾，但离"完成品"还很远。**

主菜单、战役 20 关、三种多人模式（DM / TM / CTF）、联机大厅、WebSocket 同步、道具、天气、音效，这些都在。但下面这些问题是已知且尚未解决的：

1. **联机延迟**：公网 IPv6 环境下客机端操作明显发飘，走路一顿一顿，而主机端很流畅。缺少客户端预测与插值。
2. **客机看不到自己的武器和弹道**：偶发，主机端显示正常。
3. **对局时长不可调**：联机模式固定时长，不能像单机那样自定义。
4. **电脑 AI 很笨**：原版的 AI 行为只复刻了一部分，追击、走位、道具使用都还不够聪明。
5. **武器弹道没完全复刻**：大部分武器的飞行、反弹、爆炸判定是接近而非精确，部分道具和机关的交互与原版有出入。
6. **血条显示与原版观感不一致**：分段数量与掉血节奏还需要对拍。
7. **天气与屏幕震动**：这两个开关建议**手动关掉**，在大屏幕上非常容易晕。
8. **镜头**：原计划把视角改成非线性的缓慢跟随以减轻头晕，因为 bug 太多一直没顾上做。
9. **击杀类关卡**：部分关卡的通关条件是击杀一定数量的敌人，这类关卡可能有判定 bug。
10. **蹦床**：个别地图里的蹦床不能正确交互。
11. **佩戴型道具**：牛角、隐身等玩家自身生效的道具，效果没有正常触发。
12. **操作手感**：按键布局、输入缓冲、转身判定都需要继续打磨。

这些问题都写在 `docs/` 里的实现记录中，欢迎接手。

## 三、怎么跑起来

**前提：需要 Node.js 18 或更高版本。**

它只用来起一个本地小服务（静态文件托管 + WebSocket 中继），**不需要 `npm install`，项目没有任何第三方依赖**。

**Windows：** 双击 `start-game.bat`。脚本会检查 Node 环境、启动服务、等它真正就绪后自动打开浏览器。

**任意平台：**

```bash
node server.mjs --port 8235
```

然后浏览器访问 <http://127.0.0.1:8235/>，这就是主菜单。

> **重要：不要直接双击 `index.html`。**
> 本项目用 ES Module 和 `fetch()` 加载代码与资源，而浏览器的 `file://` 协议会拦截这两种行为——你只会得到一个白屏或黑屏。
> 必须通过上面的 HTTP 服务访问。（这也是为什么它需要一个 Node 环境，而不是双击即开。）

## 四、怎么联机

1. 主菜单 → **联机大厅** → **创建房间**
2. 大厅会生成一个带参数的邀请链接，复制发给朋友
3. 朋友用浏览器打开链接就能直接进入你的房间，**他不需要装任何东西**

不同场景下的地址格式：

| 场景 | 朋友要打开的地址 | 说明 |
| --- | --- | --- |
| 同一台电脑双开测试 | `http://127.0.0.1:8235/...` | 两个标签页即可 |
| 同一个局域网 | `http://192.168.x.x:8235/...` | 用主机内网 IP |
| 公网 IPv6 直连 | `http://[2408:xxxx:...]:8235/...` | **地址必须加方括号** |

公网直连需要在主机上放行 **TCP 8235**（Windows 防火墙入站规则），并且你的网络要有可路由的 IPv6 地址。

如果你的网络没有公网 IPv6，也可以用 frp 之类的内网穿透，配置样例见 `frpc.example.toml`。

> 目前的同步模型是"主机算，客机跟着走"。这带来一个天然的结果：**主机永远流畅，客机的体验取决于网络质量**——也就是上面第 1、2 条 bug 的由来。

## 五、目录结构

```
├── index.html            游戏主页面
├── menu.html             主菜单（访问 / 时返回的就是它）
├── lobby.html            联机大厅
├── server.mjs            本地服务：静态托管 + WebSocket 中继，单端口
├── start-game.bat        Windows 一键启动
├── serve.py              备用的 Python 静态服务（无联机）
│
├── js/                   游戏逻辑，30 个 ES Module
│   ├── main.js           入口与主循环
│   ├── world.js          地图与碰撞
│   ├── entity.js         实体基类
│   ├── projectile.js     弹体与弹道
│   ├── ai.js             敌人与 Bot
│   ├── render.js         渲染
│   ├── net.js            联机同步
│   ├── modes.js          DM / TM / CTF 规则
│   ├── campaign.js       战役流程
│   └── ...               菜单、音频、输入、触屏、存档等
│
├── data/                 游戏数据（JSON）
│   ├── maps/             地图
│   ├── music/            乐谱（Web Audio 实时合成，无音频文件）
│   └── *.json            数值表、物件表、战役流程
│
├── assets/               美术与音效素材
│
├── docs/                 35 篇逆向与实现文档，从 00-总览 开始读
├── re/
│   ├── jadx-src/         原版 jar 的 jadx 反编译结果（76 个 java）
│   └── cfr-src/          CFR 反编译结果（76 个 java，可交叉对照）
│
└── tools/                测试与打包脚本
    ├── mp-browser-test.mjs     双浏览器联机回归
    ├── mp-sim-test.mjs         纯 Node 联机模拟
    ├── version-check.mjs       版本号一致性校验
    └── build-release.mjs       生成发布用 zip
```

## 六、文档

`docs/` 下共 35 篇，是逆向原版、推导规则、记录实现与踩坑的完整过程。建议按这个顺序读：

- **`docs/00-总览.md`** — 项目全貌，从这里开始
- `docs/01` ~ `docs/12` — 架构、渲染、地图格式、物理、AI、武器、UI、联机协议、数值、战役、音频、移植规格
- **`docs/18-游戏逻辑完整规格/`** — 12 篇，逐条对标原版反编译代码的规格说明，最硬核的部分
- `docs/19` ~ `docs/21` — 浏览器版实现进度、全武器实测数值对齐、缺陷修复与回归

想改代码，`docs/18` 和 `re/` 两处对照着看最有效。

## 七、关于原版文件

仓库**不包含**原版游戏包（`.jar`）。

原因是：目前网上流传的 1.3.4 中文版是经过破解和汉化的版本（移除了原始的短信付费机制），把它放进仓库等同于分发盗版，这不合适。

如果你想对照原版行为，请自行获取 Pipyakas 1.3.4 的正版文件。`re/` 下的两份反编译源码足以支撑绝大多数改动需求，不依赖原包也能读。

## 八、致谢

感谢 DaSuppaStudios 在 2010 年做出这个游戏。它给很多人（包括我）留下了一段相当快乐的记忆，这个项目算是十几年后的一次回礼。

也要坦白：因为能力和精力所限，这个移植远谈不上完善——上面列的那些 bug 就是证据。所以我把它放到 GitHub 上，希望有兴趣的玩家、开发者能接着往下做。

欢迎提 issue，欢迎提 PR。哪怕只是修好一张地图的蹦床，也很有价值。

---

<h2 id="english">English</h2>

# Pipyakas Web — A Browser Port of *Pipyakas*

> **Unofficial project.** *Pipyakas* is a top-down bomberman-style mobile game released in 2010 by DaSuppaStudios Ltd. for Java ME.
> This project brings it to the browser with one specific goal: replace the original **Bluetooth multiplayer** with modern networking, so people who are not in the same room can play together.

### What this is

Playing the original today is not hard — a J2ME emulator on your phone will do. The point of this project is not *whether* you can play it, but *whether you can play it together*. The original only supports Bluetooth, which effectively means sitting at the same table. Once you are in different cities, that feature stops existing.

So this port replaces the Bluetooth layer entirely with WebSocket plus a host-authoritative model. For portability and lightness it is not a native app or an installer — it is a web page. Open it and play, on any machine, any OS, any modern browser.

### Current state

Honestly: **the skeleton is up and you can go from menu to match, but it is far from finished.**

Main menu, 20 campaign levels, three multiplayer modes (DM / TM / CTF), lobby, WebSocket sync, items, weather and sound are all there. These problems remain:

1. **Network latency** — over public IPv6 the client feels floaty and stutters while walking, while the host is perfectly smooth. No client-side prediction or interpolation yet.
2. **Client sometimes cannot see its own weapon or projectiles**, while the host displays them fine.
3. **Match duration is not configurable** in multiplayer.
4. **AI is weak** — enemy and bot behaviour only partially reproduces the original.
5. **Weapon ballistics are approximate, not exact** — flight paths, bounces and blast timing are close but not identical, and some scenery interactions differ from the original.
6. **Health bar rendering differs** from the original's look and pacing.
7. **Weather and screen shake** — recommended to turn both **off**; on a large display they cause motion sickness.
8. **Camera** — a non-linear, slower-following camera was planned to reduce dizziness, but never got done.
9. **Kill-count levels** — some levels end by killing a set number of enemies; those victory checks may be buggy.
10. **Trampolines** on certain maps do not react correctly.
11. **Wearable items** (horns, invisibility) do not trigger their effects properly.
12. **Controls** — key layout, input buffering and turn handling all need more work.

### Running it

**Requires Node.js 18 or newer.** It is only used to serve files and relay WebSocket — **no `npm install`, zero third-party dependencies.**

**Windows:** double-click `start-game.bat`. It checks Node, starts the server, waits until it is actually ready, then opens the browser.

**Any platform:**

```bash
node server.mjs --port 8235
```

Then open <http://127.0.0.1:8235/> — that is the main menu.

> **Do not open `index.html` directly.** The project uses ES Modules and `fetch()`, both of which browsers block under the `file://` protocol — you will just get a blank screen. It must be served over HTTP.

### Playing together

1. Main menu → **Lobby** → **Create room**
2. Copy the generated invite link and send it to your friend
3. Your friend opens it in a browser — **nothing to install on their side**

| Scenario | Address your friend opens | Note |
| --- | --- | --- |
| Two tabs on one PC | `http://127.0.0.1:8235/...` | for local testing |
| Same LAN | `http://192.168.x.x:8235/...` | host's LAN IP |
| Public IPv6 | `http://[2408:xxxx:...]:8235/...` | **IPv6 must be in brackets** |

Public direct connection requires allowing inbound **TCP 8235** and a routable IPv6 address. If you have no public IPv6, frp or similar works — see `frpc.example.toml`.

> The sync model is "host simulates, clients follow". That naturally means the **host is always smooth and the client experience depends on network quality** — which is exactly the origin of issues 1 and 2 above.

### Repository layout

```
index.html / menu.html / lobby.html   pages
server.mjs                            static host + WebSocket relay, single port
start-game.bat                        one-click start on Windows
js/                                   30 ES modules — game logic
data/                                 maps, values, campaign flow, music scores
assets/                               art and sound
docs/                                 35 reverse-engineering and implementation docs
re/jadx-src/ , re/cfr-src/            decompiled original sources (76 java files each)
tools/                                test and release scripts
```

Start reading from `docs/00-总览.md` (Chinese). The most technical part is `docs/18-游戏逻辑完整规格/`.

### About the original game files

This repository does **not** contain the original `.jar`. The circulating 1.3.4 Chinese build is a cracked and translated version with the original SMS payment removed; redistributing it would be piracy. To compare behaviour against the original, please obtain Pipyakas 1.3.4 yourself — the decompiled sources under `re/` are enough for most work.

### Credits

Thanks to DaSuppaStudios for making this game in 2010. It left a lot of people — myself included — with very happy memories, and this project is a small gift back, more than a decade later.

Full disclosure: due to limited time and ability, this port is nowhere near complete; the list above is the evidence. That is why it is on GitHub — in the hope that interested players and developers will carry it further.

Issues and pull requests are welcome. Even fixing a single trampoline counts.

---

<h2 id="русский">Русский</h2>

# Pipyakas Web — браузерный порт «Pipyakas»

> **Неофициальный проект.** «Pipyakas» (китайское название «西瓜大战») — мобильная игра для Java ME, выпущенная в 2010 году студией DaSuppaStudios Ltd.
> У этого проекта одна цель: заменить **Bluetooth-мультиплеер** оригинальной игры современным сетевым соединением, чтобы играть могли люди, находящиеся не в одной комнате.

### Что это такое

Сыграть в оригинал сегодня несложно — достаточно эмулятора J2ME на телефоне. Смысл этого проекта не в том, *можно ли* поиграть, а в том, **можно ли поиграть вместе**. Оригинал поддерживал только Bluetooth, то есть игру за одним столом. Если вы в разных городах, этой возможности просто не существовало.

Поэтому данный порт полностью заменяет Bluetooth-уровень на WebSocket с моделью «главный узел авторитетен» (host-authoritative). Ради переносимости и лёгкости это не установщик и не нативное приложение, а веб-страница: открыл — и играешь, на любом компьютере, под любой ОС, в любом современном браузере.

### Текущее состояние

Честно говоря: **каркас готов, от меню до матча дойти можно, но до завершённости ещё далеко.**

Есть главное меню, 20 уровней кампании, три сетевых режима (DM / TM / CTF), лобби, синхронизация через WebSocket, предметы, погода и звук. При этом остаются известные проблемы:

1. **Сетевая задержка** — в публичном IPv6 клиент ощущается «ватным», ходьба дёргается, тогда как у хоста всё гладко. Клиентского предсказания и интерполяции пока нет.
2. **Клиент иногда не видит своё оружие и снаряды**, у хоста всё отображается нормально.
3. **Длительность матча в сетевой игре не настраивается.**
4. **ИИ слабый** — поведение врагов и ботов воспроизведено лишь частично.
5. **Баллистика оружия приблизительная** — траектории, отскоки и взрывы близки к оригиналу, но не идентичны; часть взаимодействий с объектами отличается.
6. **Полоса здоровья** выглядит и убывает иначе, чем в оригинале.
7. **Погода и тряска экрана** — оба параметра рекомендуется **выключить**, на большом экране от них укачивает.
8. **Камера** — планировалось нелинейное плавное следование, чтобы уменьшить головокружение, но руки так и не дошли.
9. **Уровни «на убийства»** — в некоторых уровнях условие победы — уничтожить определённое число врагов; проверка может работать с ошибками.
10. **Батуты** на отдельных картах не срабатывают.
11. **Надеваемые предметы** (рога, невидимость) не дают эффекта.
12. **Управление** — раскладка клавиш, буферизация ввода и логика поворотов требуют доработки.

### Как запустить

**Требуется Node.js 18 или новее.** Он нужен только для раздачи файлов и ретрансляции WebSocket — **никакого `npm install`, сторонних зависимостей нет.**

**Windows:** дважды щёлкните `start-game.bat`. Скрипт проверит Node, запустит сервер, дождётся его готовности и откроет браузер.

**Любая платформа:**

```bash
node server.mjs --port 8235
```

Затем откройте <http://127.0.0.1:8235/> — это и есть главное меню.

> **Не открывайте `index.html` напрямую.** Проект использует ES-модули и `fetch()`, а браузеры блокируют их по протоколу `file://` — вы получите пустой экран. Нужен HTTP-сервер.

### Игра вдвоём и больше

1. Главное меню → **Лобби** → **Создать комнату**
2. Скопируйте ссылку-приглашение и отправьте другу
3. Друг открывает её в браузере — **ему ничего не нужно устанавливать**

| Сценарий | Адрес, который открывает друг | Примечание |
| --- | --- | --- |
| Две вкладки на одном ПК | `http://127.0.0.1:8235/...` | для локальной проверки |
| Одна локальная сеть | `http://192.168.x.x:8235/...` | IP хоста в локальной сети |
| Публичный IPv6 | `http://[2408:xxxx:...]:8235/...` | **IPv6 — в квадратных скобках** |

Для прямого подключения нужно разрешить входящий **TCP 8235** и иметь маршрутизируемый IPv6-адрес. Если публичного IPv6 нет, подойдёт frp — см. `frpc.example.toml`.

> Модель синхронизации — «хост считает, клиенты повторяют». Отсюда естественно следует: **у хоста всегда гладко, а комфорт клиента зависит от качества связи** — это и есть причина проблем 1 и 2.

### Структура репозитория

```
index.html / menu.html / lobby.html   страницы
server.mjs                            статика + ретрансляция WebSocket, один порт
start-game.bat                        запуск в один клик (Windows)
js/                                   30 ES-модулей — игровая логика
data/                                 карты, таблицы значений, кампания, партитуры
assets/                               графика и звук
docs/                                 35 документов по реверсу и реализации
re/jadx-src/ , re/cfr-src/            декомпилированные исходники (по 76 файлов)
tools/                                скрипты тестов и сборки релиза
```

Начинать чтение стоит с `docs/00-总览.md` (на китайском). Самая техническая часть — `docs/18-游戏逻辑完整规格/`.

### Об оригинальных файлах

В репозитории **нет** оригинального `.jar`. Ходящая по сети китайская сборка 1.3.4 — это взломанная и переведённая версия с удалённой SMS-оплатой; её распространение было бы распространением пиратской копии. Чтобы сравнить поведение с оригиналом, получите Pipyakas 1.3.4 самостоятельно — декомпилированных исходников в `re/` достаточно для большинства задач.

### Благодарности

Спасибо DaSuppaStudios за игру, выпущенную в 2010 году. Она подарила очень много тёплых воспоминаний многим людям, включая меня, и этот проект — небольшая ответная благодарность спустя более десяти лет.

Скажу честно: из-за ограниченного времени и сил порт далёк от совершенства, и список выше тому доказательство. Именно поэтому он лежит на GitHub — в надежде, что заинтересованные игроки и разработчики продолжат начатое.

Issues и pull request'ы приветствуются. Даже починенный батут — уже польза.

---

<h2 id="日本語">日本語</h2>

# Pipyakas Web — 『Pipyakas』ブラウザ移植

> **非公式プロジェクトです。** 『Pipyakas』（中国語名『西瓜大战』）は、2010 年に DaSuppaStudios Ltd. が Java ME 向けにリリースした見下ろし型ボンバーマン風ゲームです。
> 本プロジェクトの目的はただ一つ——オリジナルの**Bluetooth 対戦**を現代的なネットワーク接続に置き換え、同じ部屋にいない人とも遊べるようにすることです。

### これは何か

今オリジナルを遊ぶこと自体は難しくありません。スマートフォンに J2ME エミュレータを入れれば動きます。このプロジェクトの意味は「遊べるかどうか」ではなく、**「一緒に遊べるかどうか」** にあります。オリジナルは Bluetooth のみ対応、つまり同じテーブルに座ることが前提でした。街が違えば、その機能は存在しないも同然です。

そこで本移植版は Bluetooth 層を丸ごと差し替え、WebSocket とホスト権威型（host-authoritative）のモデルに置き換えました。移植性と軽量さを優先し、インストーラでもネイティブアプリでもなく、Web ページとして作っています。開けば遊べる——別の PC でも、別の OS でも、スマートフォンでも同じです。

### 現状

正直に言えば、**骨組みはできてメニューから対戦まで通せますが、完成にはほど遠い**です。

メインメニュー、キャンペーン 20 面、3 つの対戦モード（DM / TM / CTF）、ロビー、WebSocket 同期、アイテム、天候、効果音は揃っています。一方、以下は既知の未解決問題です。

1. **通信遅延** — 公衆 IPv6 環境ではクライアント側の操作が滑らかでなく、歩行がカクつく。ホスト側は非常に滑らか。クライアント予測・補間が未実装。
2. **クライアントで自分の武器や弾道が見えないことがある**（ホスト側は正常）。
3. **対戦時間が変更できない**。
4. **AI が弱い** — 敵・Bot の挙動はオリジナルの一部のみ再現。
5. **武器の弾道が完全再現ではない** — 飛行・跳弾・爆発判定は近似で、一部のオブジェクトとの相互作用も原作と異なる。
6. **体力バーの表示**が原作の見た目・減り方と一致しない。
7. **天候と画面揺れ** — 大きい画面では酔いやすいため、**両方オフ**を推奨。
8. **カメラ** — 酔い軽減のため非線形の緩やかな追従を予定していたが、未着手。
9. **撃破数クリアの面** — 一定数の敵撃破が条件の面で、判定にバグがある可能性。
10. **トランポリン** — 一部マップで正しく反応しない。
11. **装着型アイテム**（角、透明化など）の効果が正常に発動しない。
12. **操作感** — キー配置、入力バッファ、旋回判定の改善が必要。

### 起動方法

**Node.js 18 以上が必要です。** ファイル配信と WebSocket 中継のみに使用し、**`npm install` は不要、サードパーティ依存はゼロ**です。

**Windows：** `start-game.bat` をダブルクリック。Node の確認、サーバ起動、起動待ち、ブラウザ起動まで自動で行います。

**その他の環境：**

```bash
node server.mjs --port 8235
```

ブラウザで <http://127.0.0.1:8235/> を開くとメインメニューが表示されます。

> **`index.html` を直接開かないでください。** ES Module と `fetch()` を使用しているため、`file://` ではブラウザにブロックされ、真っ白な画面になります。必ず HTTP 経由でアクセスしてください。

### 一緒に遊ぶ

1. メインメニュー → **ロビー** → **ルーム作成**
2. 生成された招待リンクをコピーして友達に送る
3. 友達はブラウザで開くだけ。**インストール不要**

| 状況 | 友達が開くアドレス | 備考 |
| --- | --- | --- |
| 1 台で 2 タブ | `http://127.0.0.1:8235/...` | ローカルテスト用 |
| 同じ LAN | `http://192.168.x.x:8235/...` | ホストの LAN IP |
| 公衆 IPv6 | `http://[2408:xxxx:...]:8235/...` | **IPv6 は角括弧で囲む** |

公衆直結には **TCP 8235** の受信許可と、ルーティング可能な IPv6 アドレスが必要です。公衆 IPv6 がない場合は frp などを利用してください（`frpc.example.toml` 参照）。

> 同期モデルは「ホストが計算し、クライアントが追従する」方式です。そのため**ホストは常に滑らかで、クライアントの快適さは回線品質に依存**します。これが上記 1・2 の原因です。

### ディレクトリ構成

```
index.html / menu.html / lobby.html   ページ
server.mjs                            静的配信 + WebSocket 中継（単一ポート）
start-game.bat                        Windows 用ワンクリック起動
js/                                   30 個の ES Module（ゲームロジック）
data/                                 マップ、数値、キャンペーン進行、楽譜
assets/                               画像・効果音素材
docs/                                 逆解析・実装ドキュメント 35 篇
re/jadx-src/ , re/cfr-src/            原版の逆コンパイル結果（各 76 ファイル）
tools/                                テスト・リリース用スクリプト
```

まず `docs/00-总览.md`（中国語）から読んでください。最も技術的な部分は `docs/18-游戏逻辑完整规格/` です。

### 原版ファイルについて

本リポジトリに原版の `.jar` は**含まれていません**。出回っている 1.3.4 中国語版は SMS 課金を除去したクラック版であり、再配布は海賊版の配布にあたります。原作と比較したい場合は Pipyakas 1.3.4 を正規に入手してください。`re/` 以下の逆コンパイル済みソースは、ほとんどの改修に十分です。

### 謝辞

2010 年にこのゲームを作ってくれた DaSuppaStudios に感謝します。多くの人（私も含めて）に素晴らしい思い出を残してくれました。このプロジェクトは、十数年越しの小さなお返しです。

正直に申し上げると、時間と力の限界から、この移植は決して完成度の高いものではありません。上に挙げた不具合がその証拠です。だからこそ GitHub に置いています。興味を持ったプレイヤーや開発者の方に、続きを託したいと考えています。

Issue も Pull Request も歓迎します。トランポリン 1 台の修正でも、十分に価値があります。
