<div align="center">
  <img src="../images/AppIcon.png" width="128" height="128" alt="HachiDroid 圖示">
  <h1>HachiDroid</h1>
  <p><b>面向 UM:PD 與 PC:RD 的現代 Android 模組修補與管理工具</b></p>

  <p><a href="../README.md">English</a> | <a href="README-fil.md">Filipino</a> | <a href="README-ja.md">日本語</a> | <a href="README-ko.md">한국어</a> | <a href="README-ru.md">Русский</a> | <a href="README-vi.md">Tiếng Việt</a> | <a href="README-zh_cn.md">简体中文</a> | 繁體中文</p>

  <p>
    <a href="https://github.com/HachiFridge/HachiDroid/releases"><img src="https://img.shields.io/github/v/release/HachiFridge/HachiDroid?color=brightgreen&logo=github&style=for-the-badge" alt="最新版本"></a>
    <a href="https://developer.android.com/"><img src="https://img.shields.io/badge/Android-7.0+-3DDC84?logo=android&logoColor=white&style=for-the-badge" alt="Android 支援"></a>
    <a href="../LICENSE"><img src="https://img.shields.io/badge/License-GPL%203.0-blue.svg?style=for-the-badge" alt="授權條款"></a>
  </p>
</div>

---

**HachiDroid** 是以 Jetpack Compose 與 **Material 3 Expressive**（支援直向／橫向響應式版面）建構的 Android 模組修補與管理工具。它是 [UmaPatcher-Edge](https://github.com/Tenshou170/UmaPatcher-Edge) 的現代後繼者，可在主畫面一鍵切換兩個遊戲系列：**Tracen**（*UM:PD* / **Hachimi-Edge**）與 **Astraea**（*PC:RD 日版* / **DaringTact**）。

---

## 功能特色

- **多客戶端設定檔**：自動偵測已安裝版本，並為每個設定檔獨立保存所選 APK、還原程式庫與安裝方式。
- **彈性輸入來源**：直接修補**已安裝遊戲**，或選擇獨立 APK、分割 APK 組合或 XAPK 檔案。
- **多種安裝與匯出模式**：
  - **Direct Install（Root）**：免重新安裝即可掛載修補程式庫（Magisk / KernelSU / APatch）。
  - **Shizuku**：免 Root 安裝分割 APK 與 XAPK（Shizuku v13+）。
  - **Package Installer / Legacy Installer**：標準系統安裝程序或舊版備援。
  - **Export File**：將修補後的 APK / XAPK 儲存至裝置空間。
- **模組與外掛管理**：
  - 從 GitHub Releases 取得 **Hachimi-Edge** 或 **DaringTact**，追蹤快取的發行標籤（支援內嵌版本偵測與離線備援），並支援載入本機 `.so`。
  - 透過獨立開關管理額外的原生 `.so` 外掛。
- **裝置內程式庫還原**：內建 [Senbei](https://github.com/Tenshou170/Senbei) 引擎，直接在 `arm64-v8a` 與 `x86_64` 裝置／模擬器上從遊戲分割檔還原受保護程式庫與中繼資料（無需電腦）。
- **應用更新與開源授權**：內建 SHA-256 驗證與更新日誌檢視器，以及原生 M3E 開源授權頁面。
- **選用／舊版功能**：
  - 選用的 DocumentsProvider 匯出以存取 `/data/data`（適用於 Android 16 QPR2+ 與 Android 17+）。
  - 從舊版 UmaPatcher-Edge 一次性自動遷移簽署金鑰庫、外掛與設定。

---

## 支援的遊戲與模式

| 模式 | 客戶端 | 執行期 | 修補流程 |
| :--- | :--- | :--- | :--- |
| **Tracen** | UM:PD 日版 / 台版 / 韓版 | Hachimi-Edge | 已安裝應用（Root）或 APK/分割檔/XAPK |
| **Tracen** | UM:PD 國際版（EN） | Hachimi-Edge | **加固包** — 分割檔/XAPK 重建 + Senbei 還原（`libil2cpp.so`、`global-metadata.dat`） |
| **Astraea** | PC:RD（日版） | DaringTact | **加固包** — 分割檔/XAPK 重建 + Senbei 還原（`libil2cpp.so`、`libnative.so`） |

> [!WARNING]
> **加固客戶端（Astraea 與 UM:PD 國際版）注意事項**
> - **商店版衝突**：重建包以你的金鑰簽署，無法覆蓋更新商店原版。請先移除原版（遊戲資料保存在伺服器）。
> - **單向修補**：如需恢復原版，請移除修補版並從 Play 商店重新安裝。
> - **版本相符**：還原程式庫僅對應擷取時的遊戲版本；遊戲更新導致過期時會顯示警告。

---

## 系統需求

| 項目 | 需求 |
| :--- | :--- |
| **Android OS** | Android 7.0 (API 24)+（目標與測試環境：Android 17 / API 37.2） |
| **裝置內還原** | `arm64-v8a` 或 `x86_64` 裝置／模擬器（選用；手動匯入 `.so` 始終可用） |
| **Root（選用）** | Magisk / KernelSU / APatch — 僅 Direct Install 需要 |
| **Shizuku（選用）** | Shizuku v13+ — 免 Root 安裝分割 APK / XAPK |

---

## 快速開始

1. 從 **[Releases](https://github.com/HachiFridge/HachiDroid/releases)** 下載並安裝最新 `.apk`。
2. 選擇遊戲模式（**Tracen** 或 **Astraea**）與目標客戶端。
3. 選擇輸入來源（**已安裝遊戲** 或 **APK 檔案**）。
4. 選擇**安裝方式**並點擊**開始修補**。

詳細步驟請參閱 **[Android Installation Guide | Hachimi Edge](https://hachimi.noccu.art/docs/hachimi/installing-android)**。

---

## 從原始碼建置

完整環境設定、簽署與原生橋接說明請見 **[BUILDING-zh_tw.md](BUILDING-zh_tw.md)**：

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
./gradlew assembleRelease
```

---

## 支援

- **Issues**：透過 GitHub Issues 回報問題或提出功能建議。

---

## 授權條款

採用 **GPL-3.0** 授權散布 — 完整條款、上游致謝以及內含選用 `libsenbei_jni.so` 建置時的 **AGPL-3.0-only** 義務詳見 [LICENSE](../LICENSE) 與 [NOTICE](../NOTICE)。
