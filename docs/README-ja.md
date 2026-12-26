<div align="center">
  <img src="../images/AppIcon.png" width="128" height="128" alt="HachiDroid ロゴ">
  <h1>HachiDroid</h1>
  <p><b>UM:PD と PC:RD 向けのモダンな Android MOD パッチャー・マネージャー</b></p>

  <p><a href="../README.md">English</a> | <a href="README-fil.md">Filipino</a> | 日本語 | <a href="README-ko.md">한국어</a> | <a href="README-ru.md">Русский</a> | <a href="README-vi.md">Tiếng Việt</a> | <a href="README-zh_cn.md">简体中文</a> | <a href="README-zh_tw.md">繁體中文</a></p>

  <p>
    <a href="https://github.com/HachiFridge/HachiDroid/releases"><img src="https://img.shields.io/github/v/release/HachiFridge/HachiDroid?color=brightgreen&logo=github&style=for-the-badge" alt="最新リリース"></a>
    <a href="https://developer.android.com/"><img src="https://img.shields.io/badge/Android-7.0+-3DDC84?logo=android&logoColor=white&style=for-the-badge" alt="対応 Android"></a>
    <a href="../LICENSE"><img src="https://img.shields.io/badge/License-GPL%203.0-blue.svg?style=for-the-badge" alt="ライセンス"></a>
  </p>
</div>

---

**HachiDroid** は Jetpack Compose と **Material 3 Expressive**（縦・横画面のレスポンシブレイアウト対応）で構築された Android MOD パッチャー・マネージャーです。[UmaPatcher-Edge](https://github.com/Tenshou170/UmaPatcher-Edge) の後継として、ダッシュボードから切り替え可能な 2 つのゲームファミリーに対応します：**Tracen**（*UM:PD* / **Hachimi-Edge**）と **Astraea**（*PC:RD JP* / **DaringTact**）。

---

## 主な機能

- **マルチクライアントプロファイル**: インストール済みの各版を自動検出し、選択した APK・復元済みライブラリ・インストール方式をプロファイルごとに個別保持します。
- **柔軟な入力**: **インストール済みゲーム**の直接パッチ、または単体 APK・分割 APK・XAPK ファイルの選択に対応。
- **インストール・書き出し方式**:
  - **Direct Install（Root）**: 再インストールせずにパッチ済みライブラリをマウント（Magisk / KernelSU / APatch）。
  - **Shizuku**: Root 不要で分割 APK / XAPK をインストール（Shizuku v13+）。
  - **Package Installer / Legacy Installer**: 標準システムインストール、または旧環境向けフォールバック。
  - **Export File**: パッチ済み APK / XAPK をストレージに保存。
- **MOD・プラグイン管理**:
  - GitHub Releases から **Hachimi-Edge** / **DaringTact** を取得し、キャッシュ済みリリースタグを追跡（埋め込みバージョン確認とオフラインフォールバック対応）。ローカル `.so` の読み込みも可能。
  - 追加ネイティブ `.so` プラグインを個別のトグルで管理。
- **端末上ライブラリ復元**: 内蔵の [Senbei](https://github.com/Tenshou170/Senbei) エンジンにより、`arm64-v8a`・`x86_64` 端末／エミュレーター上でゲームの分割ファイルから保護されたライブラリとメタデータを直接復元（PC 不要）。
- **アプリ更新・ライセンス**: SHA-256 検証・更新履歴ビューアー付きアプリ内アップデートと、ネイティブ M3E のオープンソースライセンス画面。
- **オプション／レガシー機能**:
  - `/data/data` へのアクセス用 DocumentsProvider エクスポート（Android 16 QPR2+ / Android 17+ で有用）。
  - 旧 UmaPatcher-Edge からの署名キーストア・プラグイン・設定の初回自動移行。

---

## 対応ゲーム・モード

| モード | クライアント | ランタイム | パッチフロー |
| :--- | :--- | :--- | :--- |
| **Tracen** | UM:PD JP / TW-HK / KR | Hachimi-Edge | インストール済み（Root）または APK/分割/XAPK |
| **Tracen** | UM:PD Global (EN) | Hachimi-Edge | **パック版** — 分割/XAPK 再構築 + Senbei 復元（`libil2cpp.so`、`global-metadata.dat`） |
| **Astraea** | PC:RD (JP) | DaringTact | **パック版** — 分割/XAPK 再構築 + Senbei 復元（`libil2cpp.so`、`libnative.so`） |

> [!WARNING]
> **パック版クライアント（Astraea / UM:PD Global）の注意事項**
> - **ストア版との競合**: 再構築ビルドは自分の鍵で署名されるため、ストア版を上書き更新できません。先に純正版をアンインストールしてください（ゲームデータはサーバーに保存されています）。
> - **不可逆パッチ**: 純正版に戻すには、パッチ済みアプリをアンインストールして Play ストアから再インストールしてください。
> - **バージョンの整合性**: 復元されたライブラリは元のゲームバージョン専用です。ゲーム更新で古くなると警告を表示します。

---

## 動作要件

| 項目 | 要件 |
| :--- | :--- |
| **Android OS** | Android 7.0 (API 24)+（Android 17 / API 37.2 ターゲット・検証済み） |
| **端末上復元** | `arm64-v8a` または `x86_64` 端末／エミュレーター（任意。手動 `.so` インポートは常に可能） |
| **Root（任意）** | Magisk / KernelSU / APatch — Direct Install のみ必要 |
| **Shizuku（任意）** | Shizuku v13+ — Root 不要の分割 APK / XAPK インストール用 |

---

## クイックスタート

1. **[Releases](https://github.com/HachiFridge/HachiDroid/releases)** から最新の `.apk` をインストール。
2. ゲームモード（**Tracen** または **Astraea**）と対象クライアントを選択。
3. 入力ソース（**インストール済みゲーム** または **APK ファイル**）を選択。
4. **インストール方式**を選んで **パッチを開始** をタップ。

詳しい手順は **[Android Installation Guide | Hachimi Edge](https://hachimi.noccu.art/docs/hachimi/installing-android)** をご覧ください。

---

## ソースからのビルド

セットアップ・署名・ネイティブブリッジの詳細は **[BUILDING-ja.md](BUILDING-ja.md)** を参照してください：

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
./gradlew assembleRelease
```

---

## サポート

- **Issues**: バグ報告や機能要望は GitHub Issues へ。

---

## ライセンス

**GPL-3.0** の下で配布 — 条項・帰属表示・任意の `libsenbei_jni.so` を同梱するビルドにおける **AGPL-3.0-only** 義務については [LICENSE](../LICENSE) および [NOTICE](../NOTICE) を参照してください。
