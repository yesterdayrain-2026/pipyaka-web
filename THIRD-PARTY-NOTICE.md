# 第三方资源声明 / Third-Party Notice

本仓库不是一个纯粹的原创项目。它由三部分构成，版权归属不同，请分别看待。

This repository is a composite work. The three parts below have different ownership and must be treated separately.

---

## 一、本项目原创代码与文档

**Original code and documentation**

范围 / Scope:

- `server.mjs`、`start-game.bat`、`serve.py`
- `js/` 下全部 30 个模块
- `index.html`、`menu.html`、`lobby.html`
- `tools/` 下的测试与打包脚本
- `docs/` 下全部 35 篇文档
- `README.md`、`CHANGELOG.md`、`LICENSE`、本文件

版权归本项目贡献者，采用 **MIT 许可证**，详见 [LICENSE](./LICENSE)。

Copyright of the contributors, licensed under the **MIT License**. See [LICENSE](./LICENSE).

---

## 二、原版游戏素材与数据

**Original game assets and data**

范围 / Scope:

- `assets/` 下的全部图像、音效、字体、图标
- `data/` 下的地图、数值表、物件表、战役流程、乐谱

来源：《Pipyakas》1.3.4（Java ME），2010 年发行。

- 开发商 / Developer: DaSuppaStudios Ltd.
- 平台 / Platform: Java ME (J2ME)
- 发行年份 / Year: 2010

这些素材的著作权归 DaSuppaStudios Ltd. 或其权利继受方所有。本项目仅出于**技术研究、学习与怀旧目的**在移植过程中原样引用，**不对其主张任何权利，也不将其纳入 MIT 许可范围**。

These assets remain the property of DaSuppaStudios Ltd. or its successors. They are included solely for **technical study, learning and preservation purposes** as part of a non-commercial port. No ownership is claimed, and they are explicitly **excluded from the MIT license**.

如果你是权利人并认为本仓库的收录不妥，请提交 issue，我们会立即移除相关内容。

If you are a rights holder and object to this inclusion, please open an issue and the material will be removed promptly.

---

## 三、反编译源码

**Decompiled sources**

范围 / Scope:

- `re/jadx-src/` — 由 [jadx](https://github.com/skylot/jadx) 反编译得到
- `re/cfr-src/` — 由 [CFR](https://www.benf.org/other/cfr/) 反编译得到

这两份内容是对原版 `.jar` 字节码的机器反编译结果，其**逻辑与结构**的著作权同样属于 DaSuppaStudios Ltd.。收录的目的是让后来者能够对照原版的实际实现来修正这个移植版，而不必自己重新反编译一遍。

These are machine-decompiled outputs of the original `.jar`. The logic and structure they represent are likewise owned by DaSuppaStudios Ltd. They are included so that others can compare against the real implementation when improving this port, without having to decompile the jar themselves.

反编译工具本身（jadx、CFR）各自的许可证与本仓库无关，此处仅致谢。

The decompilers themselves (jadx, CFR) are licensed separately and are not distributed here. Thanks to their authors.

---

## 四、关于原版游戏包

**About the original `.jar`**

本仓库**不包含**原版 `pipyakas-1.3.4.jar`。

流传较广的 1.3.4 中文版是经过破解（移除短信付费）并汉化的修改版本。分发该文件等同于分发盗版软件，因此明确排除在仓库之外。

This repository does **not** include the original `pipyakas-1.3.4.jar`. The widely circulated Chinese 1.3.4 build is a cracked version with the original SMS payment removed. Redistributing it would constitute piracy, so it is deliberately excluded.

如需对照原版行为，请自行获取正版文件。

To compare against the original, please obtain a legitimate copy yourself.

---

## 五、其他

**Misc**

- 本项目与原开发商 DaSuppaStudios Ltd. **无任何关联**，未获其授权或背书。
- 本项目**不用于商业用途**，不提供任何形式的付费分发。
- 若本仓库的存在本身侵犯了你的合法权益，请通过 issue 联系，我们会配合处理。

- This project is **not affiliated with, authorized by, or endorsed by** DaSuppaStudios Ltd.
- It is **non-commercial** and is not distributed for payment in any form.
- If the existence of this repository infringes your rights, please open an issue and we will cooperate.
