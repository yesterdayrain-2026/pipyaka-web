# MERGE-NOTES — web-doubao 合并记录（2026-12-01）

## 1. 底座与血统

```
web（单体，11-24 停更，废弃基线）
  └─ web-next（模块化，11-29 起；docs/21 的 21 项修复 + 联机 modes/net）
       └─ web-workbuudy（11-30 22:23 复制自 web-next，继续做玩法保真，删掉联机层）
            └─ web-doubao（本目录：web-next 全量 + workbuudy 玩法，二者缝回去）
```

`web-doubao` 的起点是 `web-next` 的完整拷贝（387 个文件，assets 313 / data 42 与 workbuudy 逐字节一致），
然后逐个文件判断"取谁/怎么缝"。

## 2. 逐文件取舍（14 个冲突文件）

| 文件 | 结论 | 理由 / 缝合内容 |
|---|---|---|
| `js/ai.js` | 取 wb | wb 是重写版：正交视线、两轮扫描、f7 四态、固定冷却、副武器盲扔。**补回** next 的 CTF 扛旗/夺旗分支（wb 删了） |
| `js/campaign.js` | 取 wb | wb 的触发器语义（0/1/2/8、锁定、filter、bit1/2/3、wave 全图击杀 + 50 tick）远超 next。**补回** DM/TM 击杀计分与联机 200 tick 复活 |
| `js/entity.js` | 取 wb + 改 2 处 | 保留 wb 的灼烧状态机、maxHP 成长；**碰撞改回 `movementBlocked`**；**恢复 `lastAttacker`**（计分依赖） |
| `js/projectile.js` | 取 wb | 袜子无引信/落地即爆/云目标选择；撞墙反射结果与 next 等价（先到撞墙点再回退，净效果相同） |
| `js/explosion.js` | 取 wb | rake 音效、屏幕中心震动衰减、knockDebris。**恢复** `queueDamage(d, owner)` 击杀归属 |
| `js/items.js` | 取 wb | 狂暴光环两次击退、香蕉不过载。**恢复** `queueDamage(dmg, e)` 击杀归属 |
| `js/fx.js` | 取 wb | 残片帧/寿命/拥挤缩短/16 上限、贴地滑行物理、砖块 45×45、地雷贴图修正 |
| `js/world.js` | 取 next + 补 | next 的 `movementBlocked` 与 `flagBases` 不能丢；补 wb 的触发器字段（mask 位、infinite、locked、lastUnbalancedTick） |
| `js/hud.js` | 取 next | wb 完全没动过这个文件（仍是 22:23 旧版）；next 有联机记分板 |
| `js/touch.js` | 取 next | next 是 docs/21 §7 验过的动态 DOM 版（124px 摇杆、长按 160ms 重复、`?touch=1`）；wb 是自建 `#touch` 覆盖层的另一套实现 |
| `js/input.js` | 取 next | 与 next 的 touch.js 配套，且是 docs/21 输入回归验过的组合；wb 版只是虚拟按键注入方式不同 |
| `js/main.js` | 取 next + 补 | next 的 modes/net/campaignComplete/`initTouchControls` 都要保留；补 `state.totalKills`（wb 的 wave 判据要用） |
| `js/render.js` | 取 next + 补 | 保留 `renderMultiplayer` 与 CAMPAIGN COMPLETE；补 wb 的隐身阴影规则（外人隐身不画阴影、本地帧 3） |
| `index.html` | 取 next + 补 | next 的骨架；补 `viewport-fit=cover`、版本黄字标识、`touch-action:none` |

未冲突、直接沿用 next 的：`modes.js`、`net.js`、`menu.js`、`inventory.js`、`save.js`、`audio.js`、`weapons.js`、
`camera.js`、`weather.js`、`render.js` 其余部分、`test-tools.js`、`data.js`、`const.js`、`assets.js`、`font.js`。

## 3. 合并前读过的"日记"，以及它帮忙避开的返工

最近 3 天其它 agent 的日记只有一份：`.workbuddy/memory/2026-12-01.md`（含 automation memory）。
它记的不是"做了什么"，而是**边界与纠错**，正好用来定范围：

| 日记条目 | 对合并的影响 |
|---|---|
| "本轮只实现 f7 的「无目标初始空闲行为」，完整 q 状态机未重构" | 不把 `ai.js` 当"已完成状态机"，README 风险里如实保留 |
| "离屏判定在 Node 退化为出界判定，浏览器真机待验" | 不拿 Node 绿当浏览器绿，触屏/DM 另外做了真机截图 |
| "wave 剩余击杀 HUD 早已实现，从待办移除" | 不在新目录重复实现，避免 HUD 二次改动 |
| "sub5 按自身格判定、不按朝向格（map0/map1 兼容）" | `world.js` 补 `bitFacing` 时保留 `sub !== 5` 例外 |

日记没记、但 diff 里发现的坑（这些是最容易返工的地方）：

1. **workbuudy 把角色碰撞退回了 `tileBlocked`**（`entity.js:102`）。整目录复制过去 = 布景重新变成空气墙，正是用户说的"差到不能用"的根因。本版改回 `movementBlocked`，并补了 6 条断言（`check_collision.mjs`）。
2. **workbuudy 删了 `modes.js`/`net.js` 与 DM/TM 计分、CTF 的 AI 分支**。若用 wb 覆盖 `main.js`/`campaign.js`/`ai.js`，联机会静默消失。本版逐个补回。
3. **`entity.lastAttacker` 被 wb 删了**，而 DM/TM 记分依赖它 → 两边缝合时恢复。
4. **`touch.js` 是两套互不兼容的实现**。混用会出现"按钮点了没反应"（wb 版依赖 `index.html` 里的 `#touch` 节点，next 版自己建 DOM）。本版统一用 next 一套。
5. **`hud.js` 是 wb 唯一没跟上的文件**（22:23 之后 next 改过两轮），直接用 wb 会丢联机记分板。

## 4. 验证结果

| 项 | 结果 |
|---|---|
| `node verify.mjs` | 37 PASS / 0 FAIL（含 wb 新增的 f7 五项、碎片五项） |
| `node smoke.mjs` | 500 tick 全武器+全敌人 0 异常（alive 5、dots 1、fx 73） |
| `node campaign-test.mjs` | 29/29 PASS（20 战役 + 9 联机） |
| 碰撞分离断言（临时脚本） | 6 PASS / 0 FAIL（布景不挡人、仍挡弹道、水井可用/冷却两态、边界） |
| 浏览器 8232 DM | 比分 HUD + bot 开火（截图 `_shot_db_dm.png`） |
| 浏览器 8232 CTF | 蓝队/红队比分 + 旗座 + bot（截图 `_shot_db_ctf.png`） |
| 浏览器 8232 map0 | 雨/水井/南瓜棚/道具栏/残片火焰（截图 `_shot_db_map0.png`） |

## 5. 仍存的差异（明确不掩盖）

1. 联机客端背包/配装 UI 未联网；远端开火用主机分配武器槽；无插值/预测（继承 next MVP 限制）。
2. `q` 状态机只对齐初始空闲；AI 300ms 转向防抖、CTF 距离场未实现（wb 待办原文）。
3. 碎片离屏判定浏览器端边界未真机比对。
4. 牛角光环击退 b9 参数待 JDI 验证。
5. 袜子团队模式组合、隐身 AI 索敌范围未逐 tick 对拍。
6. 触屏只做了 390×844 iframe 布局验证，未真机手感验收。

## 6. 复现命令

```bash
cd web-doubao
node verify.mjs
node smoke.mjs
node campaign-test.mjs        # 会写 campaign-test-report.json（只在本目录）
python -m http.server 8232 --bind 0.0.0.0
```

## 7. 合并后追加修复（2026-12-01）

### 8.1 屏幕四角/边框阴影错误（`js/hud.js: drawVignette`）

现象：四角出现不规则方块状半透明黑块，边缘有硬台阶。

根因：`overlay_corn.png` 不是单张 88×88，而是 **352×88 的四帧图集**（`bi.java:2515` 按 88×88 切帧）。
旧代码用 `ctx.drawImage(c, 0, 0, 88, 88)`（5 参数版）把**整张 352×88 压进 88×88**，等于四个角挤在一个角里；
侧边条同样被整张拉伸（`overlay_vert` 8×88 拉成 4×h、`overlay_horiz` 176×4 拉成 w×4），而不是按 4px 逐段平铺；
还叠了 `globalAlpha = 0.65`，比原版（贴图自带 alpha≤124/55，原版不叠透明度）更淡。

修复：按 `bi.java:4218-4250` 还原——
四角取帧 1=左上、2=右上、3=右下、0=左下；左右竖边用 `overlay_horiz` 的帧 1/0 按 `y += 4` 平铺；上下横边用 `overlay_vert` 的帧 1/0 按 `x += 4` 平铺；去掉全局 alpha。

### 8.2 虚拟触控误在 PC 显示（`js/touch.js`）

旧判据 `pointer: coarse || maxTouchPoints > 0`，触屏笔记本/驱动会被误判。
改为 `(pointer: coarse) and (hover: none)`（纯触屏设备），并提供 `?touch=1` 强制开、`?touch=0` 强制关。
PC 直接键盘鼠标时不再出现虚拟按键；手机/平板仍自动出现。

验证：`verify.mjs` 37/37、`smoke.mjs` 500 tick 0 异常；PC 截图无触控、`?touch=1` 有触控；四角截图对比见 `server/_shot_corners_before.png` → `_shot_corners_after.png`。

### 7.3 天气参数对齐原版（2026-12-01，`js/weather.js` / `js/save.js`）

现象：移植版天气“存在感”明显强于原版，云在满屏飞、切换显得急促。

先排除：状态时长不是移植改的。`weather.js` 的 30 / 20 / 150~500 / 300~900 tick 与 `bi.java:3829` 逐字一致；原版主循环约 41ms，我们 40ms，折算后几乎相同。

真正偏离原版的是云：

| 项 | 原版证据 | 修复前 | 修复后 |
|---|---|---|---|
| 云数量 | `bi.java:1392` 按地图格数 `(w-2)*(h-2)/100`，map0=6 | 按视口像素，公式 2111，实际约 40 | 6（map0） |
| 云速度 | `s.java:86-92` 每 tick `c/100` = 0.3~0.8px | 每 3 tick 30~80px（约 250~660px/s） | 每 tick 0.3~0.8px（约 8~20px/s） |
| 远层云 | `n.java:57-77` 偏移 ×`100/(半屏宽)` | 1:1 平移，远层甩得过开 | 乘缩放系数后再 -45/-70 |
| 默认开关 | `be.java:161` 默认 `g=0`（关） | `save.js` `weather: true` | `weather: false` |
| 溅落 | 雷雨档每 tick 1 个 | 雷雨档 2 个 | 1 个 |
| 闪电 | 每 tick 1/50，且 `t > 10` | `1/(t-5)`，`t > 5` | 1/50，`t > 10` |

同时修掉 `resize()` 每次视口变化就清空重掷云的问题：现在按地图算目标数，只在不足时补，不整体重掷。

验证：`verify.mjs` 37/37、`smoke.mjs` 500 tick 0 异常、`campaign-test.mjs` 29/29；Node 单测 map0 云数=6，连续 30 tick 位移约 11.6px（≈0.39px/tick）；浏览器 8232 实机截图见 `server/_shot_weather_fixed.png`。
备份：`server/_backup-weather-20261201/{weather.js,save.js}`，回退直接覆盖即可。已有存档的 `weather` 仍是旧值（开），要关按 `R` 或在设置里切。

## 9. web-deepseek 追加修复：战役无法过关（2026-12-01）

### 9.1 现象与根因

玩家反馈「游戏无法正常过关，似乎没放通关触发点」。检查 20 张战役图后确认：
每张图都有 `ay subtype 3` 胜利触发器（`data/maps/*.json` category 7 / subtype 3），
但 map0/map1/map12/map15/map19 的 `f11` bit0=0，出口初始关闭；
原版靠 `sub5/sub10` 链式触发开启，其中 map0 的链式点 `(30,10)` 还在水井格上。
正常对局里玩家到出口时容易什么都没发生；出口又完全不可见，于是看起来像没有触发点。

### 9.2 修复

| 位置 | 改动 |
|---|---|
| `js/world.js` | 保留 `world.exits` 供逻辑/测试引用；不再强制开启 sub3，也不再清出口格墙体 |
| `js/campaign.js` | 修复 `subtype 10` 在条件未满足时误触发胜利；达标后目标为 sub3 直接判胜、目标为 sub5 只启用下一步 |
| `js/data.js` | `resolveMap` 按 `mapN` 数字序排序，修复 `level=2 → map10` 的串关 |
| `js/test-tools.js` | 测试面板按剧情 20 / DM 9 / TM 5 / CTF 3 分组快捷切关与当前地图模式提示 |
| `js/main.js` | 支持 `?mode=DM|TM|CTF` 覆盖多人地图的运行模式（原版多人地图复用）；移除强制开出口提示 |
| `js/render.js` | 移除临时加的绿色 `EXIT` 标记，隐藏检查点不再显式绘制 |
| `campaign-test.mjs` | 新增 `waveClearWin`、`noInstantWin`、关卡序号与地图分组断言 |
| `tools/autoplay_sim.mjs` | Node 侧 20 关通关验算（wave 关按击杀数结算） |
| `tools/verify_campaign_browser.mjs` | 真实 Edge 20/20 关卡自动通关 + JSON 报告 |

### 9.3 「进入即过关」：sub10 误触发

- 现象：map10 / map12 / map14 / map16 / map18 一进图就 VICTORY。
- 不是联机图与主线图混用；这 5 张都是 campaign 图，且都有 `subtype 10`。
- 根因：`campaign.js` 的 `fireTrigger()` 在 `switch` 之后无条件执行
  「次目标 (tx2,ty2)」链式块。`sub10` 的次目标正好是胜利点，`bitChain=1` 会
  **递归执行**胜利触发器，于是 `state.win=true`。
- 原版证据：`ay.java:86-89` 对 subtype 10 置 `j=false`；`ay.java:343` 的收尾
  链式块整体受 `if (this.j)` 保护，subtype 10 永远不会走这段。
- 修复：`t.sub !== 10` 才执行收尾链式块；`case10` 在满足
  “Σ初始刷怪总数 == 全局击杀数 且稳定 50 tick”后，目标若是 `subtype 3` 直接判胜，
  目标若是 `subtype 5` 只启用下一步。这样 map10/12/14/16/18 在击杀数达标前不会秒过关，
  达标后按原版规则直接过关。

### 9.4 关卡序号串图

- 现象：从菜单继续战役时，第 3 关载入的是 map10 而不是 map2。
- 根因：`resolveMap` 直接按 manifest 的字典序取 `campaigns[level]`；
  manifest 顺序是 map0,map1,map10,map11,...,map2...。
- 修复：`resolveMap` 内按 `Number(name.replace(/\D/g,''))` 排序。

### 9.5 测试模式快捷切关与多人地图复用

- 测试面板顶部显示「当前：map10 · 剧情 campaign · 33×27」。
- 按原版菜单分组：
  - 剧情：map0..map19（20 张，独立目录 `maps/campaign/`）
  - DM：9 张（dm_* 4 + tm_* 2 + ctf_* 3）
  - TM：5 张（tm_* 2 + ctf_* 3）
  - CTF：3 张（ctf_*）
- 原版 `/maps/list` 只有 3 个分组标题；菜单代码 `l.java:2167-2187` 从所选模式的
  分组标题开始，一直收集到文件末尾，`end` 后遇到下一个分组标题会再次开始收集。
  所以不是主线图漏了，而是多人地图按模式**复用**。
- `js/main.js` 新增 `?mode=DM|TM|CTF`：只覆盖非战役图的运行模式，例如
  `?map=ctf_headphones&mode=DM` 会以 DM 规则运行 CTF 地图；剧情图忽略 `mode`。
- 对应文件：`js/test-tools.js` 与 `js/main.js`。

### 9.6 原版模拟器人工验证后的最终结论：隐藏检查点不是用来踩的

- 用人手在 KEmulator 原版里验证 map10 这批图：它们有**击杀数要求**，
  其他关没有。清完指定人数后直接过关，胜利点只是地图数据里的隐藏记录，
  不需要走过去。
- 此前两个错误方向已撤销：
  1. 把 `subtype 3` 强制开启；
  2. 把出口格墙体拆掉做成绿色门洞。
- 现在：不改地图、不画 EXIT、不强制开出口；`subtype 10` 达标后按目标类型
  直接判胜（sub3）或启用下一步（sub5）。
- 验证：`campaign-test` 新增 `waveClearWin`（设置总击杀数后必须胜利）和
  `noInstantWin`（未达标时不许胜利）；真实 Edge 20/20。

### 9.7 验证

```
node verify.mjs                          37/37
node smoke.mjs                           500 tick 0 异常
node campaign-test.mjs                   29/29（含 waveClearWin / noInstantWin / 关卡序号/地图分组断言）
node tools/autoplay_sim.mjs              20/20（wave 关按击杀数结算）
node tools/verify_campaign_browser.mjs   20/20（真实 Edge）
多人模式组合                               19/19：DM 9、TM 5、CTF 3 均按 ?mode= 生效
```

不做任何输入时 20 张战役图均不会自动胜利（`campaign-test` 的 `noInstantWin`）。
隐藏检查点保持原样，不再拆墙/强制开出口。

## 10. AI 重写（敌人 / 联机 Bot / CTF）

### 10.1 问题

- 原 `ai.js` 只是近似版：目标扫描依赖 `world.occ`，没有完整 q 状态；联机 bot 错误使用
  `type=1`（Bombaka 敌人）且 `isAI=false`；CTF 里 bot 只追旗、不战斗，旗掉落还会自动回基地。

### 10.2 实现

| 位置 | 改动 |
|---|---|
| `js/ai.js` | 按原版 `b` 重写：四方向 1..7 索敌、每 2 tick 重扫、同排/同列视线、隐身过滤；d1/d7/d0 扔武器；d2 初始不索敌+接触感染；d3 吐痰；d4 炮台；d5 五连爆；d6 火箭；d8 瞬移；d9 扑击/接触自爆；难度阈值 |
| `js/modes.js` | 联机 bot 改为 `type=0` 玩家型、`isAI=true`；按模式/队伍分配；难度按 0..3 档公式；CTF 旗掉落不自动回基地 |
| `js/world.js` | 玩家出生点保留队伍 `team`，供 bot 选同队出生点 |
| `js/ai.js` 的 CTF | 从两个旗座构建 BFS 距离场，q=6 沿梯度走；携带者回己方基地 |
| `ai-test.mjs` | 新增 19 项测试：索敌、d3/d4/d6 攻击、slonyaka 受击索敌、联机 bot 类型/旗任务/移动 |

### 10.3 已知近似

- 原版攻击姿态 `k/p` 的子状态机未逐 tick 复刻，目前是“面向→开火/移动”的等价简化。
- CTF 距离场用 BFS；原版是 4 遍松弛扫描，最短路结果等价。
- d6/d8 的部分音效/特效仍沿用简版；核心移动/射程/冷却/视线已按 docs/05。

### 10.4 验证

```
node ai-test.mjs      19/19
node verify.mjs       37/37
node smoke.mjs        500 tick 0 异常
```

## 11. 一句话给下一个 agent

玩法数值以 `web-workbuudy` 的 Java 证据为准；联机/输入/碰撞/血条以 `web-next` 的 docs/21 回归为准。
两者冲突时**默认保留 next 的"可玩性修复"**，因为那是用户实际抱怨过的地方；wb 的改动只有在带 Java 行号证据时才覆盖 next。

