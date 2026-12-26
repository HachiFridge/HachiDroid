<div align="center">
  <h1>HachiDroid をソースからビルド</h1>
  <p><b>環境構築、署名、ネイティブブリッジ、コンパイル手順ガイド</b></p>

  <p><a href="../BUILDING.md">English</a> | <a href="BUILDING-fil.md">Filipino</a> | 日本語 | <a href="BUILDING-ko.md">한국어</a> | <a href="BUILDING-ru.md">Русский</a> | <a href="BUILDING-vi.md">Tiếng Việt</a> | <a href="BUILDING-zh_cn.md">简体中文</a> | <a href="BUILDING-zh_tw.md">繁體中文</a></p>
</div>

---

## 前提条件

- **JDK 21**（`gradle/gradle-daemon-jvm.properties` で固定）— 例: [Eclipse Temurin 21](https://adoptium.net/temurin/releases/?version=21)。
- **Android SDK**: `platforms;android-37.2`（Material 3 Expressive `1.6.0-alpha01` に必要）、`build-tools;37.0.0`、`platform-tools`。
- **Git**（リポジトリのクローン用）。
- **ネイティブブリッジ用ツールチェーン（任意）** — Astraea および UM:PD Global の端末内アンパック用 `libsenbei_jni.so` をビルドする場合のみ必要:
  - **Android NDK**: r27+（16 KB ページアライメントに必要; r29/r30 推奨）。
  - **Rust 1.85+** と両 Android ターゲット:
    ```bash
    rustup target add aarch64-linux-android x86_64-linux-android
    ```

依存関係とプラグインのバージョンは [`gradle/libs.versions.toml`](../gradle/libs.versions.toml)、Gradle のバージョンは [`gradle/wrapper/gradle-wrapper.properties`](../gradle/wrapper/gradle-wrapper.properties) で管理されています。

---

## セットアップ

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
```

プロジェクトルートに Android SDK のパスを指定した `local.properties` を作成します:

```properties
# Linux / macOS
sdk.dir=/home/username/Android/Sdk
# Windows
sdk.dir=C:\\Users\\username\\AppData\\Local\\Android\\Sdk
```

必要な SDK コンポーネントをインストールします:

```bash
sdkmanager "platforms;android-37.2" "build-tools;37.0.0" "platform-tools"
```

---

## リリース署名（任意）

デバッグビルドは同梱の `debug.keystore` を使用します。リリースビルドでも、以下の環境変数が設定されていない場合は `debug.keystore` にフォールバックします（PowerShell では `$env:VAR = "..."` を使用）:

```bash
export SIGNING_KEY_FILE="/path/to/release.keystore"
export SIGNING_STORE_PASSWORD="your_keystore_password"
export SIGNING_KEY_ALIAS="your_key_alias"
export SIGNING_KEY_PASSWORD="your_key_password"
```

---

## ビルドとテスト

Linux/macOS では `./gradlew`、Windows では `gradlew.bat` を使用します:

| タスク | コマンド | 出力 |
| :--- | :--- | :--- |
| Debug APK | `./gradlew assembleDebug` | `app/build/outputs/apk/debug/app-debug.apk` |
| Release APK | `./gradlew assembleRelease` | `app/build/outputs/apk/release/app-release.apk` |
| ユニットテスト | `./gradlew testDebugUnitTest` | `app/build/test-results/` のテストレポート |
| ネイティブブリッジテスト | `cargo test --release --manifest-path app/src/main/rust/senbei-jni/Cargo.toml` | ホストユニットテスト（フィクスチャテストには `SENBEI_TEST_LIB=/path/to/libil2cpp.so` を設定） |

### ネイティブブリッジ (`libsenbei_jni.so`)

Gradle は `buildSenbeiJni`（`buildSenbeiJniArm64_v8a` と `buildSenbeiJniX86_64` に委譲）を実行し、出力を `app/build/generated/senbeiJniLibs/{arm64-v8a,x86_64}/` に配置します。

NDK は `local.properties` の `ndk.dir`、`ANDROID_NDK_ROOT`、`ANDROID_NDK_HOME`、または SDK 内の最新 NDK から解決されます。Cargo または NDK が不足している場合（あるいはターゲットが未インストールの場合）、そのターゲットはスキップされ、ビルドを失敗させることなく端末内アンパック機能が非表示になります。[`app/src/main/rust/senbei-jni/README.md`](../app/src/main/rust/senbei-jni/README.md) と [`NOTICE`](../NOTICE) を参照してください。

### 生成されるビルド資産

- **`extensions.dex`**: `src/main/extensions` からコンパイルされ、自動的に `app/src/main/assets/extensions.dex` へパッケージされます。
- **`aboutlibraries.json`**: ネイティブのオープンソースライセンス画面用に AboutLibraries プラグインが生成します（ローカル定義は `config/` 配下）。

---

## トラブルシューティング

- **Unsupported class file major version**: Android Studio の Gradle JDK（または `JAVA_HOME`）を JDK 21 に指定してください。
- **Missing SDK platform**: `local.properties` が設定されており、`platforms;android-37.2` と `build-tools;37.0.0` がインストールされていることを確認してください。
- **`gradlew` で Permission denied**: `chmod +x gradlew` を実行してください。
- **アンパック操作が表示されない / リンカーが見つからない**: 両方の Rust ターゲット（`aarch64-linux-android`、`x86_64-linux-android`）をインストールし、`ANDROID_NDK_ROOT`（または `local.properties` の `ndk.dir`）を設定してください。
- **メモリ不足**: `gradle.properties` の `org.gradle.jvmargs` を増やしてください（例: `-Xmx4096m`）。
