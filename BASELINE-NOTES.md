# BASELINE-NOTES — web-doubao-20261202

生成时间：2026-12-02
基线来源：`web-qoder`（代码底）+ `web-deepseek`（单端口联机资产）

## 1. 合并口径

- 以 `web-qoder` 为准：保留 CTF 2v2、Bot 补位、死亡特效、qoder 的玩法与最新改动。
- 从 `web-deepseek` 补入：
  - `server.mjs`：单端口静态托管 + WebSocket 中继
  - `lobby.html`、`js/lobby.js`：完整大厅（房间号、模式/地图、邀请链接、`/api/status`）
  - `README-MP.md`：联机新手说明
  - `tools/mp-sim-test.mjs`、`tools/mp-browser-test.mjs`：双客户端联机测试
  - `start-game.bat`：单端口启动方式

## 2. 为兼容做的改动

1. **协议兼容**
   - qoder `js/net.js` 是协议 1；deepseek `server.mjs` 原本只收协议 2。
   - 服务器改为同时接受 1/2，`welcome` 回显页面实际协议；快照仍由主机浏览器生成、服务器只透传。

2. **默认 WebSocket 地址**
   - qoder `net.js` 默认地址从 `ws://host:8126` 改为同源 `/ws`，配合 8235 单端口。
   - 仍支持 `?ws=` 手动覆盖，旧的双进程调试方式不强制删除。

3. **大厅对接**
   - 使用 deepseek 的 `lobby.html` + `js/lobby.js`，依赖 `/api/status` 和 `data/manifest.json`。
   - qoder 主机握手后补发 `room-meta`，让大厅按房间号加入时能拿到模式/地图/Bot 信息。

4. **玩家名**
   - qoder 主机收到 `peer-joined` 后把服务端带来的 `name` 写进远端角色，客端不再显示“玩家 N”。

5. **回合对象**
   - `modes.js` 的 `round` 补 `mode` 字段，供大厅/测试读取。

6. **测试适配（不改变游戏逻辑）**
   - qoder 快照每 5 tick 发一次（约 5 次/秒），不是 deepseek 的 10 次/秒；相关断言阈值下调为 >=4。
   - qoder DM 按队伍比分结算，不按单个角色 kills；`mp-sim-test` 改为设置 `teamScores`。
   - `mp-sim-test` 的输入模块改为带 `?v=20261202d` 导入，与 `net.js` 使用同一个模块实例；否则 Node 下会出现两个 input 单例，表现为“客端怎么按都不动”。
   - 联机模拟里先让客端满血并临时撤掉 Bot，避免 Bot 在出生点打死客端后被误判为移动/开火失败。

## 3. 验收结果

在本目录内执行：

- `verify.mjs`：50/50
- `smoke.mjs`：500 tick 0 异常
- `campaign-test.mjs`：29/29
- `ai-test.mjs`：26/26
- `ctf-test.mjs`：15/15
- `net-test.mjs`：9/9
- `death-test.mjs`：12/12
- `collision-test.mjs`：2881/2881
- `tools/mp-sim-test.mjs`：17/17
- `tools/mp-browser-test.mjs`：真实 Edge 双浏览器 68/68
- 单端口 HTTP：`/healthz`、`/api/status`、`/`、`/index.html` 均 200
- WebSocket 握手：协议 1 / 协议 2 均返回 `welcome`

## 4. 已知差异 / 后续

- 联机客端背包/配装 UI 仍未联网，远端开火用主机分配武器槽（沿用 web-next 的 MVP 限制）。
- 客端预测/插值仍是 qoder 的简化版，未做延迟优化。
- 旧目录 `web-qoder`、`web-deepseek`、`web-doubao` 未改动；其他 agent 仍可在自己目录继续工作，但改完要提交 Git 才会被记录。
- 当前全量 Git 仓库基线是 `771c97a`；本目录是新增，提交后成为新基线。
