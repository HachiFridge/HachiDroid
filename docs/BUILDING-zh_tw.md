<div align="center">
  <h1>從原始碼建置 HachiDroid</h1>
  <p><b>環境設定、簽章、原生橋接與編譯指南</b></p>

  <p><a href="../BUILDING.md">English</a> | <a href="BUILDING-fil.md">Filipino</a> | <a href="BUILDING-ja.md">日本語</a> | <a href="BUILDING-ko.md">한국어</a> | <a href="BUILDING-ru.md">Русский</a> | <a href="BUILDING-vi.md">Tiếng Việt</a> | <a href="BUILDING-zh_cn.md">简体中文</a> | 繁體中文</p>
</div>

---

## 先決條件

- **JDK 21**（已在 `gradle/gradle-daemon-jvm.properties` 中鎖定）— 例如 [Eclipse Temurin 21](https://adoptium.net/temurin/releases/?version=21)。
- **Android SDK**：`platforms;android-37.2`（Material 3 Expressive `1.6.0-alpha01` 所需）、`build-tools;37.0.0` 和 `platform-tools`。
- **Git**（用於複製儲存庫）。
- **原生橋接工具鏈（選用）** — 僅在建置用於 Astraea 與 UM:PD Global 裝置端解包的 `libsenbei_jni.so` 時需要：
  - **Android NDK**：r27+（16 KB 頁面配置所需；建議 r29/r30）。
  - **Rust 1.85+** 及兩個 Android 目標：
    ```bash
    rustup target add aarch64-linux-android x86_64-linux-android
    ```

相依套件與外掛程式版本在 [`gradle/libs.versions.toml`](../gradle/libs.versions.toml) 中管理；Gradle 版本在 [`gradle/wrapper/gradle-wrapper.properties`](../gradle/wrapper/gradle-wrapper.properties) 中鎖定。

---

## 環境設定

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
```

在專案根目錄建立指向 Android SDK 的 `local.properties`：

```properties
# Linux / macOS
sdk.dir=/home/username/Android/Sdk
# Windows
sdk.dir=C:\\Users\\username\\AppData\\Local\\Android\\Sdk
```

安裝所需的 SDK 元件：

```bash
sdkmanager "platforms;android-37.2" "build-tools;37.0.0" "platform-tools"
```

---

## 發行簽章（選用）

偵錯建置使用內建的 `debug.keystore`。除非設定了以下環境變數，否則發行建置也會退回使用 `debug.keystore`（在 PowerShell 中使用 `$env:VAR = "..."`）：

```bash
export SIGNING_KEY_FILE="/path/to/release.keystore"
export SIGNING_STORE_PASSWORD="your_keystore_password"
export SIGNING_KEY_ALIAS="your_key_alias"
export SIGNING_KEY_PASSWORD="your_key_password"
```

---

## 建置與測試

在 Linux/macOS 上使用 `./gradlew`，在 Windows 上使用 `gradlew.bat`：

| 工作 | 指令 | 輸出 |
| :--- | :--- | :--- |
| Debug APK | `./gradlew assembleDebug` | `app/build/outputs/apk/debug/app-debug.apk` |
| Release APK | `./gradlew assembleRelease` | `app/build/outputs/apk/release/app-release.apk` |
| 單元測試 | `./gradlew testDebugUnitTest` | `app/build/test-results/` 中的測試報告 |
| 原生橋接測試 | `cargo test --release --manifest-path app/src/main/rust/senbei-jni/Cargo.toml` | 主機單元測試（夾具測試可設定 `SENBEI_TEST_LIB=/path/to/libil2cpp.so`） |

### 原生橋接 (`libsenbei_jni.so`)

Gradle 會執行 `buildSenbeiJni`（委派給 `buildSenbeiJniArm64_v8a` 與 `buildSenbeiJniX86_64`），並將輸出暫存到 `app/build/generated/senbeiJniLibs/{arm64-v8a,x86_64}/`。

NDK 依 `local.properties` 中的 `ndk.dir`、`ANDROID_NDK_ROOT`、`ANDROID_NDK_HOME` 或 SDK 下最新版本的順序解析。如果缺少 Cargo 或 NDK（或未安裝對應目標），該目標會被跳過，應用程式將隱藏裝置端解包功能而不會導致建置失敗。詳見 [`app/src/main/rust/senbei-jni/README.md`](../app/src/main/rust/senbei-jni/README.md) 與 [`NOTICE`](../NOTICE)。

### 自動產生的建置資源

- **`extensions.dex`**：從 `src/main/extensions` 自動編譯並打包至 `app/src/main/assets/extensions.dex`。
- **`aboutlibraries.json`**：由 AboutLibraries 外掛程式為原生開源授權畫面產生（本機定義位於 `config/` 下）。

---

## 疑難排解

- **Unsupported class file major version**：將 Android Studio 的 Gradle JDK（或 `JAVA_HOME`）指向 JDK 21。
- **Missing SDK platform**：確認已設定 `local.properties` 並安裝了 `platforms;android-37.2` + `build-tools;37.0.0`。
- **`gradlew` 權限遭拒**：執行 `chmod +x gradlew`。
- **缺少解包操作 / 找不到連結器**：安裝兩個 Rust 目標（`aarch64-linux-android`、`x86_64-linux-android`）並設定 `ANDROID_NDK_ROOT`（或 `local.properties` 中的 `ndk.dir`）。
- **記憶體不足**：在 `gradle.properties` 中提高 `org.gradle.jvmargs`（例如 `-Xmx4096m`）。
