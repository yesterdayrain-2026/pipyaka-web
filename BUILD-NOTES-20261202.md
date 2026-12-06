# web-doubao-20261202 — qoder 玩法 + deepseek 单端口联机

> 2026-12-02 新基线：以最新 `web-qoder` 为代码底（CTF 2v2、Bot 补位、死亡特效），
> 补回 `web-deepseek` 的单端口 `server.mjs`、联机大厅和双端测试资产。
> 旧目录 `web-qoder`、`web-deepseek`、`web-doubao` 仍保留原位，不动。

## 运行

双击 `start-game.bat`，会自动启动**一个** Node 服务（8235）：页面托管 + WebSocket 中继同端口，
然后打开联机大厅。

```bash
cd web-doubao-20261202
node server.mjs --port 8235
```

大厅入口：`http://127.0.0.1:8235/`

页面左上角黄字标识：`web-doubao-20261202 · qoder 玩法 + 单端口联机 · 20261204a`。

## 当前版本与变更记录

- 版本号 = 网页里的 `?v=20261204a` = git 标签 `v20261204a`，一个版本号对应一个提交。
- 每一版改了什么、为什么改、实测结果如何，统一看 [`CHANGELOG.md`](./CHANGELOG.md)。
- 怀疑手上这版和标签对不上，跑一句 `node tools/version-check.mjs`（四者不一致会直接 FAIL）。

## 本版修复：战役通关

### 1. 后期关卡的真实过关条件是击杀数

map10 / map12 / map14 / map16 / map18 等后期图的 `subtype 3` 胜利点故意放在
墙内/隐藏位置，它只是地图数据里的记录，不是让玩家走过去踩的检查点。

真正条件是地图里的 `subtype 10`：**全图初始刷怪总数 == 全局击杀数，并稳定 50 tick**。
达标后直接过关，不受那个隐藏检查点影响。

实现（`js/campaign.js`，`case 10`）：

- `sub10` 的目标是 `subtype 3`：达到击杀数后直接判定胜利
- `sub10` 的目标是 `subtype 5`（map15/map19）：只启用下一步，仍需走到可达出口
- 目标坐标为 255 时使用次目标 `(tx2,ty2)` 作为 fallback（map14）

### 2. 进入即过关（sub10 误触发）修复

之前 `campaign.js` 在 `subtype 10` 条件未满足时也会执行结尾的通用链式块，
而它的次目标正好是胜利点，于是 map10/12/14/16/18 一进图就 VICTORY。

现在收尾链式块排除 `sub === 10`；只有“击杀数达标 + 稳定 50 tick”后，
`case 10` 才会直接判胜或启用下一步。

### 3. 关卡序号串图

- 从菜单继续战役时，`resolveMap` 之前直接按 manifest 的字典序取关卡，
  `level=2` 会载入 `map10`，看起来像地图串了。
- **修复**：`resolveMap` 按 `mapN` 的数字顺序排序，`level=2` 现在稳定载入 `map2`。

### 4. 测试模式快捷切关（按原版菜单分组）

测试面板顶部新增「当前：地图 · 剧情/多人 · 尺寸」信息，并按原版菜单拆成：

- **剧情**：`map0` … `map19`，共 20 张
- **DM 死亡竞赛**：9 张（dm_* 4 + tm_* 2 + ctf_* 3）
- **TM 团队竞赛**：5 张（tm_* 2 + ctf_* 3）
- **CTF**：3 张（ctf_*）

这不是地图漏了，而是原版菜单的**多人地图复用**：`/maps/list` 里只有
`[DM]` 4 张、`[TM]` 2 张、`[CTF]` 3 张；选模式时从对应分组标题开始一直收集到文件末尾，
所以 DM=全部 9 张、TM=TM+CTF 5 张、CTF=仅 3 张。剧情图 `maps/campaign/map0..19`
是独立的另一组，20 张齐全，不与多人图混用。

点击按钮时：

- 剧情：`?map=mapN`
- 多人：`?map=<map>&mode=DM|TM|CTF`，用 `mode` 覆盖该地图文件自带的默认模式
  （例如 `ctf_headphones` 也能在 DM 模式下运行）

`campaign-test.mjs` 会校验剧情 20 张 / 联机 9 张以及 `mapN`、`dm_/tm_/ctf_` 前缀分组。

### 5. 撤销“拆墙/强制开出口”

为了让玩家走到隐藏检查点，之前曾尝试**清掉出口格墙体**并强制开启出口；
经原版模拟器人工验证，这是错误方向，现已全部撤销：

- 不修改地图 tileObjects
- 不再强制开启 `subtype 3`
- 不再绘制绿色 `EXIT` 标记
- 隐藏检查点保持原样，过关由击杀数直接结算

### 6. 敌人与联机 Bot AI 重写

`js/ai.js` 已按原版 `b` 状态机重写，详见 [AI-NOTES.md](AI-NOTES.md)：

- 9 种敌人各自的索敌/移动/攻击（吐痰、炮台、火箭、瞬移、蜘蛛扑击、slonyaka 感染等）
- 四方向 1..7 格索敌、同排/同列视线、隐身排除、每 2 tick 重扫
- 难度阈值：低难度不跑/不避自伤，高难度追逐/避险
- 联机 Bot 改为 **d=0 玩家型**（原来错用 d=1 Bombaka），带队伍/难度
- CTF Bot 使用旗座距离场执行取旗/回防；旗掉落不再自动回基地
- 新增 `ai-test.mjs` 回归（10 项）

### 验证

- `node campaign-test.mjs`：29/29，含 `waveClearWin` / `noInstantWin` / 关卡序号 / 地图分组
- `node tools/autoplay_sim.mjs`：20/20（wave 关按击杀数达标结算）
- `node tools/verify_campaign_browser.mjs`：真实 Edge 20/20
- 不做任何输入时 20 张战役图均不会自动胜利

```bash
node tools/verify_campaign_browser.mjs   # 需要本地 8235 服务 + Edge
node tools/autoplay_sim.mjs              # 纯 Node，无需浏览器
```

虚拟按键只在纯触屏设备（`pointer: coarse` 且 `hover: none`）上自动出现；PC 用鼠标键盘不会显示。
需要手动控制时加 `?touch=1` 强制开、`?touch=0` 强制关。

## 这一版同时具备两条线的东西

来自 **web-next**（docs/21 的 21 项修复与后续）：

- 输入仲裁：物理键码 + 最后按下优先 + 行走中格末转身（322ms / 483ms 样本）
- 角色与弹道碰撞分离：`movementBlocked()` / `tileBlocked()`——树、房子、石墙不挡人但挡子弹
- 6 格血条模型 + 额外红血 + 淤青贴图 + 满血隐藏
- 延迟西瓜、弹力瓜墙碰撞（原版 trace 前 3 tick 对齐）、菠萝层级、触屏、移动端布局
- 联机三模式：`modes.js`（DM/TM/CTF 计分与 bot）+ `net.js`（WebSocket 房间制双客户端）
- 战役 20 关胜利链、map19 `CAMPAIGN COMPLETE`、测试模式 9999 金币

来自 **web-workbuudy**（Java 反编译逐条核对）：

- 袜子 id9：飞行无引信、落地即爆、3×3 九宫格、每 25 tick 扣 5 的灼烧 DoT、云永不绘制
- AI：正交视线（斜向恒 false）、两轮扫描 1..7 格、特殊冷却固定值、slonyaka 500 tick 狂暴窗口、f7 初始空闲四态
- 爆炸：砖块 45×45×12、残片帧范围与寿命、弹坑 200 tick、砖块 rake.wav、炸弹火焰、屏幕中心震动衰减
- 碎片物理：质量 700/400、覆盖式冲量、10% 摩擦、80% 反弹、拥挤寿命缩短、16 上限淘汰
- 触发器：0/1/2/8 语义分家、锁定实体、filter 掩码、bit1/2/3、wave-clear 全图击杀 + 50 tick 稳定
- 角色 buff：maxHP 成长、香蕉不过载、胡萝卜可过载、重生清状态、牛角双向击退

## 验证（全部在本目录内跑，报告也只写在本目录）

```
node verify.mjs          50 PASS / 0 FAIL
node smoke.mjs           500 tick 全武器全敌人 0 异常
node campaign-test.mjs   29/29 PASS（含 waveClearWin / noInstantWin / 关卡序号断言）
node ai-test.mjs         26/26 PASS（索敌/贴身不旋转/各类型攻击/slonyaka/CTF bot）
node ctf-test.mjs        15/15 PASS
node net-test.mjs         9/9 PASS
node death-test.mjs      12/12 PASS
node collision-test.mjs  2881/2881 PASS
node tools/mp-sim-test.mjs      17/17 PASS（DM/TM/CTF 双客户端联机）
node tools/mp-browser-test.mjs  真实 Edge 双浏览器 68/68 PASS
```

浏览器实测（8235 单端口）：

- `?map=map10`：隐藏检查点保持原样；清完指定击杀数后直接 VICTORY
- `?map=map0`：正常跑图/触发链，不再强制开出口
- `?map=dm_crossroad`：DM 比分 HUD「蓝队 0 : 红队 0」+ bot 正常开火
- `?map=ctf_headphones`：CTF 队伍比分 + 旗座 + bot
- 大厅：创建房间 → 邀请链接 → 好友按房间号加入 → 联机开局

浏览器实测（8235）：

- `?map=map10`：隐藏检查点保持原样；清完指定击杀数后直接 VICTORY
- `?map=map0`：正常跑图/触发链，不再强制开出口
- `?map=dm_crossroad`：DM 比分 HUD「蓝队 0 : 红队 0」+ bot 正常开火
- `?map=ctf_headphones`：CTF 队伍比分 + 旗座 + bot

## 已知差异与风险

1. `web-workbuudy` 的 `world.js` 把 `canWalk` 退回成 `tileBlocked`（布景变空气墙）。本版**没有采用**，保留 web-next 的碰撞分离；这条已在 `MERGE-NOTES.md` 记为"合并踩坑"。
2. 联机客端的背包/配装 UI 仍未联网，远端开火用主机分配武器槽（继承 web-next 的 MVP 限制）。
3. `q` 状态机已按原版重写为 0 游荡 / 1 攻击 / 4 探索 / 5 CTF 驻守 / 6 CTF 取旗；攻击姿态 `k/p` 的子状态机仍是“面向→开火/移动”的等价简化。
4. 联机 Bot 已改为 d=0 玩家型并接入 CTF 距离场；仍缺客端预测/插值（继承 web-next 的 MVP 限制）。
5. 碎片“离屏”判定在 Node 无相机环境退化为只判出界；浏览器端边界需真机确认。
6. 牛角光环击退的 b9 精确参数仍待 JDI 动态轨迹确认。
