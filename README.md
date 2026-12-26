<div align="center">
  <img src="images/AppIcon.png" width="128" height="128" alt="HachiDroid Logo">
  <h1>HachiDroid</h1>
  <p><b>Modern Android mod patcher and manager for UM:PD and PC:RD</b></p>

  <p>English | <a href="docs/README-fil.md">Filipino</a> | <a href="docs/README-ja.md">日本語</a> | <a href="docs/README-ko.md">한국어</a> | <a href="docs/README-ru.md">Русский</a> | <a href="docs/README-vi.md">Tiếng Việt</a> | <a href="docs/README-zh_cn.md">简体中文</a> | <a href="docs/README-zh_tw.md">繁體中文</a></p>

  <p>
    <a href="https://github.com/HachiFridge/HachiDroid/releases"><img src="https://img.shields.io/github/v/release/HachiFridge/HachiDroid?color=brightgreen&logo=github&style=for-the-badge" alt="Latest Release"></a>
    <a href="https://developer.android.com/"><img src="https://img.shields.io/badge/Android-7.0+-3DDC84?logo=android&logoColor=white&style=for-the-badge" alt="Android Support"></a>
    <a href="LICENSE"><img src="https://img.shields.io/badge/License-GPL%203.0-blue.svg?style=for-the-badge" alt="License"></a>
  </p>
</div>

---

**HachiDroid** is an Android mod patcher and manager built with Jetpack Compose and **Material 3 Expressive** (with responsive portrait/landscape layouts). It is the successor to [UmaPatcher-Edge](https://github.com/Tenshou170/UmaPatcher-Edge) and supports two game families switchable from the dashboard: **Tracen** (*UM:PD* / **Hachimi-Edge**) and **Astraea** (*PC:RD JP* / **DaringTact**).

---

## Features

- **Multi-Client Profiles**: Automatically detects installed editions and keeps picked APKs, restored libraries, and install methods separate per profile.
- **Flexible Inputs**: Patch an **Installed Game** directly or select standalone APKs, split APK bundles, or XAPK files.
- **Install & Export Modes**:
  - **Direct Install (Root)**: Mount patched libraries without reinstalling (Magisk / KernelSU / APatch).
  - **Shizuku**: Rootless installation of split APKs and XAPKs (Shizuku v13+).
  - **Package Installer / Legacy Installer**: Standard system session install or legacy fallback.
  - **Export File**: Save patched APKs / XAPKs to storage.
- **Mod & Plugin Management**:
  - Fetches **Hachimi-Edge** or **DaringTact** from GitHub releases, tracks the cached release tag (with embedded-version probe and offline fallback), and supports sideloading custom `.so` binaries.
  - Manage extra native `.so` plugins with individual toggle controls.
- **On-Device Library Unpacking**: Embedded [Senbei](https://github.com/Tenshou170/Senbei) engine restores protected libraries and metadata straight from the game's splits on `arm64-v8a` and `x86_64` devices/emulators (no PC required).
- **App Updater & Licenses**: In-app update checks with SHA-256 verification and changelog viewer, plus a native M3E Open Source Licenses screen.
- **Optional / Legacy Extras**:
  - Optional DocumentsProvider export for `/data/data` access (useful on Android 16 QPR2+ and Android 17+).
  - One-time automatic migration of signing keystores, plugins, and preferences from legacy UmaPatcher-Edge installs.

---

## Supported Games & Modes

| Mode | Client | Runtime | Patching Flow |
| :--- | :--- | :--- | :--- |
| **Tracen** | UM:PD JP / TW-HK / KR | Hachimi-Edge | Installed app (root) or APK/split/XAPK |
| **Tracen** | UM:PD Global (EN) | Hachimi-Edge | **Packed** — split/XAPK rebuild + Senbei restore (`libil2cpp.so`, `global-metadata.dat`) |
| **Astraea** | PC:RD (JP) | DaringTact | **Packed** — split/XAPK rebuild + Senbei restore (`libil2cpp.so`, `libnative.so`) |

> [!WARNING]
> **Notices for Packed Clients (Astraea & UM:PD Global)**
> - **Store Copy Conflict**: Rebuilt builds are signed with your key and cannot update the store copy. Uninstall the stock game first (game data is stored server-side).
> - **One-Way Patch**: To revert to stock, uninstall the patched app and reinstall from the Play Store.
> - **Version Matching**: Restored libraries belong to the game version they came from; HachiDroid warns when a game update makes them stale.

---

## Requirements

| Component | Requirement |
| :--- | :--- |
| **Android OS** | Android 7.0 (API 24)+ (targeted & tested on Android 17 / API 37.2) |
| **On-Device Unpacking** | `arm64-v8a` or `x86_64` device/emulator (optional; manual `.so` import always works) |
| **Root (Optional)** | Magisk / KernelSU / APatch — only for Direct Install |
| **Shizuku (Optional)** | Shizuku v13+ — for rootless split APK / XAPK installs |

---

## Quick Start

1. Install the latest `.apk` from **[Releases](https://github.com/HachiFridge/HachiDroid/releases)**.
2. Choose your game mode (**Tracen** or **Astraea**) and target client.
3. Pick your input source (**Installed Game** or **APK Files**).
4. Select an **Install Method** and tap **Start patching**.

For a full walkthrough, see the **[Android Installation Guide | Hachimi Edge](https://hachimi.noccu.art/docs/hachimi/installing-android)**.

---

## Building from Source

See **[BUILDING.md](BUILDING.md)** for full setup, signing, and native bridge instructions:

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
./gradlew assembleRelease
```

---

## Support

- **Issues**: Report bugs or request features via GitHub Issues.

---

## License

Licensed under **GPL-3.0** — see [LICENSE](LICENSE) and [NOTICE](NOTICE) for full terms, upstream attributions, and **AGPL-3.0-only** obligations for builds bundling the optional `libsenbei_jni.so` bridge.
