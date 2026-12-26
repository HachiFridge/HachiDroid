<div align="center">
  <img src="../images/AppIcon.png" width="128" height="128" alt="HachiDroid 图标">
  <h1>HachiDroid</h1>
  <p><b>面向 UM:PD 与 PC:RD 的现代 Android 模组补丁与管理工具</b></p>

  <p><a href="../README.md">English</a> | <a href="README-fil.md">Filipino</a> | <a href="README-ja.md">日本語</a> | <a href="README-ko.md">한국어</a> | <a href="README-ru.md">Русский</a> | <a href="README-vi.md">Tiếng Việt</a> | 简体中文 | <a href="README-zh_tw.md">繁體中文</a></p>

  <p>
    <a href="https://github.com/HachiFridge/HachiDroid/releases"><img src="https://img.shields.io/github/v/release/HachiFridge/HachiDroid?color=brightgreen&logo=github&style=for-the-badge" alt="最新版本"></a>
    <a href="https://developer.android.com/"><img src="https://img.shields.io/badge/Android-7.0+-3DDC84?logo=android&logoColor=white&style=for-the-badge" alt="Android 支持"></a>
    <a href="../LICENSE"><img src="https://img.shields.io/badge/License-GPL%203.0-blue.svg?style=for-the-badge" alt="许可证"></a>
  </p>
</div>

---

**HachiDroid** 是基于 Jetpack Compose 和 **Material 3 Expressive**（支持竖屏/横屏响应式布局）构建的 Android 模组补丁与管理工具。它是 [UmaPatcher-Edge](https://github.com/Tenshou170/UmaPatcher-Edge) 的现代继任者，可在仪表盘中一键切换两个游戏系列：**Tracen**（*UM:PD* / **Hachimi-Edge**）与 **Astraea**（*PC:RD 日服* / **DaringTact**）。

---

## 功能特点

- **多客户端配置档**：自动检测已安装版本，并为每个配置档独立保留所选 APK、还原库与安装方式。
- **灵活输入**：直接修补**已安装游戏**，或选择独立 APK、拆分 APK 包或 XAPK 文件。
- **多种安装与导出模式**：
  - **Direct Install（Root）**：无需重装即可挂载补丁库（Magisk / KernelSU / APatch）。
  - **Shizuku**：免 Root 安装拆分 APK 与 XAPK（Shizuku v13+）。
  - **Package Installer / Legacy Installer**：标准系统会话安装或旧版回退安装。
  - **Export File**：将修补后的 APK / XAPK 保存至存储。
- **模组与插件管理**：
  - 从 GitHub Releases 获取 **Hachimi-Edge** 或 **DaringTact**，记录缓存的发布标签（支持内嵌版本探测与离线回退），并支持加载本地 `.so`。
  - 通过独立开关管理额外原生 `.so` 插件。
- **设备内库还原**：内置 [Senbei](https://github.com/Tenshou170/Senbei) 引擎，直接在 `arm64-v8a` 和 `x86_64` 设备/模拟器上从游戏拆分包还原受保护库与元数据（无需电脑）。
- **应用更新与开源许可**：内置 SHA-256 校验与更新日志查看器，并提供原生 M3E 开源许可页面。
- **可选 / 旧版功能**：
  - 可选 DocumentsProvider 导出，便于访问 `/data/data`（适用于 Android 16 QPR2+ 与 Android 17+）。
  - 从旧版 UmaPatcher-Edge 一次性自动迁移签名密钥库、插件与设置。

---

## 支持的游戏与模式

| 模式 | 客户端 | 运行时 | 补丁流程 |
| :--- | :--- | :--- | :--- |
| **Tracen** | UM:PD 日服 / 台服 / 韩服 | Hachimi-Edge | 已安装应用（Root）或 APK/拆分包/XAPK |
| **Tracen** | UM:PD 国际服（EN） | Hachimi-Edge | **加固包** — 拆分包/XAPK 重建 + Senbei 还原（`libil2cpp.so`、`global-metadata.dat`） |
| **Astraea** | PC:RD（日服） | DaringTact | **加固包** — 拆分包/XAPK 重建 + Senbei 还原（`libil2cpp.so`、`libnative.so`） |

> [!WARNING]
> **加固客户端（Astraea 与 UM:PD 国际服）注意事项**
> - **商店版冲突**：重建包使用你的密钥签名，无法覆盖更新商店原版。请先卸载原版（游戏数据保存在服务器）。
> - **单向补丁**：如需恢复原版，请卸载补丁版后从 Play 商店重新安装。
> - **版本匹配**：还原库仅对应提取时的游戏版本；游戏更新导致过期时会有提示。

---

## 环境要求

| 项目 | 要求 |
| :--- | :--- |
| **Android OS** | Android 7.0 (API 24)+（目标与测试环境：Android 17 / API 37.2） |
| **设备内还原** | `arm64-v8a` 或 `x86_64` 设备/模拟器（可选；手动导入 `.so` 始终可用） |
| **Root（可选）** | Magisk / KernelSU / APatch — 仅 Direct Install 需要 |
| **Shizuku（可选）** | Shizuku v13+ — 用于免 Root 安装拆分 APK / XAPK |

---

## 快速开始

1. 从 **[Releases](https://github.com/HachiFridge/HachiDroid/releases)** 下载并安装最新 `.apk`。
2. 选择游戏模式（**Tracen** 或 **Astraea**）及目标客户端。
3. 选择输入来源（**已安装游戏** 或 **APK 文件**）。
4. 选择**安装方式**并点击**开始修补**。

详细步骤请参阅 **[Android Installation Guide | Hachimi Edge](https://hachimi.noccu.art/docs/hachimi/installing-android)**。

---

## 从源码构建

完整环境配置、签名与原生桥接说明见 **[BUILDING-zh_cn.md](BUILDING-zh_cn.md)**：

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
./gradlew assembleRelease
```

---

## 支持

- **Issues**：通过 GitHub Issues 报告问题或提出功能建议。

---

## 许可证

采用 **GPL-3.0** 许可证分发 — 完整条款、上游致谢以及打包可选 `libsenbei_jni.so` 时的 **AGPL-3.0-only** 义务详见 [LICENSE](../LICENSE) 与 [NOTICE](../NOTICE)。
