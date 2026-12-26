<div align="center">
  <h1>从源码构建 HachiDroid</h1>
  <p><b>环境配置、签名、原生桥接与编译指南</b></p>

  <p><a href="../BUILDING.md">English</a> | <a href="BUILDING-fil.md">Filipino</a> | <a href="BUILDING-ja.md">日本語</a> | <a href="BUILDING-ko.md">한국어</a> | <a href="BUILDING-ru.md">Русский</a> | <a href="BUILDING-vi.md">Tiếng Việt</a> | 简体中文 | <a href="BUILDING-zh_tw.md">繁體中文</a></p>
</div>

---

## 前置要求

- **JDK 21**（已在 `gradle/gradle-daemon-jvm.properties` 中锁定）— 例如 [Eclipse Temurin 21](https://adoptium.net/temurin/releases/?version=21)。
- **Android SDK**：`platforms;android-37.2`（Material 3 Expressive `1.6.0-alpha01` 所需）、`build-tools;37.0.0` 和 `platform-tools`。
- **Git**（用于克隆仓库）。
- **原生桥接工具链（可选）** — 仅在构建用于 Astraea 和 UM:PD Global 设备端解包的 `libsenbei_jni.so` 时需要：
  - **Android NDK**：r27+（16 KB 页面对齐所需；推荐 r29/r30）。
  - **Rust 1.85+** 及两个 Android 目标：
    ```bash
    rustup target add aarch64-linux-android x86_64-linux-android
    ```

依赖与插件版本在 [`gradle/libs.versions.toml`](../gradle/libs.versions.toml) 中管理；Gradle 版本在 [`gradle/wrapper/gradle-wrapper.properties`](../gradle/wrapper/gradle-wrapper.properties) 中锁定。

---

## 环境配置

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
```

在项目根目录创建指向 Android SDK 的 `local.properties`：

```properties
# Linux / macOS
sdk.dir=/home/username/Android/Sdk
# Windows
sdk.dir=C:\\Users\\username\\AppData\\Local\\Android\\Sdk
```

安装所需的 SDK 组件：

```bash
sdkmanager "platforms;android-37.2" "build-tools;37.0.0" "platform-tools"
```

---

## 发布签名（可选）

调试构建使用自带的 `debug.keystore`。除非设置了以下环境变量，否则发布构建也会回退到 `debug.keystore`（在 PowerShell 中使用 `$env:VAR = "..."`）：

```bash
export SIGNING_KEY_FILE="/path/to/release.keystore"
export SIGNING_STORE_PASSWORD="your_keystore_password"
export SIGNING_KEY_ALIAS="your_key_alias"
export SIGNING_KEY_PASSWORD="your_key_password"
```

---

## 构建与测试

在 Linux/macOS 上使用 `./gradlew`，在 Windows 上使用 `gradlew.bat`：

| 任务 | 命令 | 输出 |
| :--- | :--- | :--- |
| Debug APK | `./gradlew assembleDebug` | `app/build/outputs/apk/debug/app-debug.apk` |
| Release APK | `./gradlew assembleRelease` | `app/build/outputs/apk/release/app-release.apk` |
| 单元测试 | `./gradlew testDebugUnitTest` | `app/build/test-results/` 中的测试报告 |
| 原生桥接测试 | `cargo test --release --manifest-path app/src/main/rust/senbei-jni/Cargo.toml` | 主机单元测试（夹具测试可设置 `SENBEI_TEST_LIB=/path/to/libil2cpp.so`） |

### 原生桥接 (`libsenbei_jni.so`)

Gradle 会运行 `buildSenbeiJni`（委托给 `buildSenbeiJniArm64_v8a` 和 `buildSenbeiJniX86_64`），并将输出暂存到 `app/build/generated/senbeiJniLibs/{arm64-v8a,x86_64}/`。

NDK 按 `local.properties` 中的 `ndk.dir`、`ANDROID_NDK_ROOT`、`ANDROID_NDK_HOME` 或 SDK 下最新版本的顺序解析。如果缺少 Cargo 或 NDK（或未安装对应目标），该目标会被跳过，应用将隐藏设备端解包功能而不会导致构建失败。详见 [`app/src/main/rust/senbei-jni/README.md`](../app/src/main/rust/senbei-jni/README.md) 和 [`NOTICE`](../NOTICE)。

### 自动生成的构建资源

- **`extensions.dex`**：从 `src/main/extensions` 自动编译并打包至 `app/src/main/assets/extensions.dex`。
- **`aboutlibraries.json`**：由 AboutLibraries 插件为原生开源许可页面生成（本地定义位于 `config/` 下）。

---

## 故障排查

- **Unsupported class file major version**：将 Android Studio 的 Gradle JDK（或 `JAVA_HOME`）指向 JDK 21。
- **Missing SDK platform**：确认已配置 `local.properties` 并安装了 `platforms;android-37.2` + `build-tools;37.0.0`。
- **`gradlew` 权限被拒绝**：运行 `chmod +x gradlew`。
- **缺少解包操作 / 找不到链接器**：安装两个 Rust 目标（`aarch64-linux-android`、`x86_64-linux-android`）并设置 `ANDROID_NDK_ROOT`（或 `local.properties` 中的 `ndk.dir`）。
- **内存不足**：在 `gradle.properties` 中增大 `org.gradle.jvmargs`（例如 `-Xmx4096m`）。
