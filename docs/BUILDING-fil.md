<div align="center">
  <h1>Pag-build ng HachiDroid mula sa Source</h1>
  <p><b>Gabay sa setup ng environment, signing, native bridge, at compilation</b></p>

  <p><a href="../BUILDING.md">English</a> | Filipino | <a href="BUILDING-ja.md">日本語</a> | <a href="BUILDING-ko.md">한국어</a> | <a href="BUILDING-ru.md">Русский</a> | <a href="BUILDING-vi.md">Tiếng Việt</a> | <a href="BUILDING-zh_cn.md">简体中文</a> | <a href="BUILDING-zh_tw.md">繁體中文</a></p>
</div>

---

## Mga Kinakailangan

- **JDK 21** (naka-pin sa `gradle/gradle-daemon-jvm.properties`) — hal. [Eclipse Temurin 21](https://adoptium.net/temurin/releases/?version=21).
- **Android SDK**: `platforms;android-37.2` (kinakailangan ng Material 3 Expressive `1.6.0-alpha01`), `build-tools;37.0.0`, at `platform-tools`.
- **Git** para i-clone ang repository.
- **Native Bridge Toolchain (Opsyonal)** — kailangan lang para i-build ang `libsenbei_jni.so` para sa on-device unpacking sa Astraea at UM:PD Global:
  - **Android NDK**: r27+ (kinakailangan para sa 16 KB page alignment; inirerekomenda ang r29/r30).
  - **Rust 1.85+** na may parehong Android targets:
    ```bash
    rustup target add aarch64-linux-android x86_64-linux-android
    ```

Pinapamahalaan ang mga bersyon ng dependency at plugin sa [`gradle/libs.versions.toml`](../gradle/libs.versions.toml); naka-pin ang bersyon ng Gradle sa [`gradle/wrapper/gradle-wrapper.properties`](../gradle/wrapper/gradle-wrapper.properties).

---

## Setup

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
```

Gumawa ng `local.properties` sa project root na nakaturo sa iyong Android SDK:

```properties
# Linux / macOS
sdk.dir=/home/username/Android/Sdk
# Windows
sdk.dir=C:\\Users\\username\\AppData\\Local\\Android\\Sdk
```

I-install ang mga kinakailangang SDK components:

```bash
sdkmanager "platforms;android-37.2" "build-tools;37.0.0" "platform-tools"
```

---

## Release Signing (Opsyonal)

Gumagamit ang mga debug build ng naka-bundle na `debug.keystore`. Babalik din sa `debug.keystore` ang mga release build maliban kung itinakda ang mga environment variable na ito (gamitin ang `$env:VAR = "..."` sa PowerShell):

```bash
export SIGNING_KEY_FILE="/path/to/release.keystore"
export SIGNING_STORE_PASSWORD="your_keystore_password"
export SIGNING_KEY_ALIAS="your_key_alias"
export SIGNING_KEY_PASSWORD="your_key_password"
```

---

## Build at Test

Gamitin ang `./gradlew` sa Linux/macOS o `gradlew.bat` sa Windows:

| Task | Command | Output |
| :--- | :--- | :--- |
| Debug APK | `./gradlew assembleDebug` | `app/build/outputs/apk/debug/app-debug.apk` |
| Release APK | `./gradlew assembleRelease` | `app/build/outputs/apk/release/app-release.apk` |
| Unit tests | `./gradlew testDebugUnitTest` | Test report sa `app/build/test-results/` |
| Native bridge tests | `cargo test --release --manifest-path app/src/main/rust/senbei-jni/Cargo.toml` | Host unit tests (itakda ang `SENBEI_TEST_LIB=/path/to/libil2cpp.so` para sa fixture tests) |

### Native Bridge (`libsenbei_jni.so`)

Pinapatakbo ng Gradle ang `buildSenbeiJni` (na nagde-delegate sa `buildSenbeiJniArm64_v8a` at `buildSenbeiJniX86_64`), at inilalagay ang mga output sa ilalim ng `app/build/generated/senbeiJniLibs/{arm64-v8a,x86_64}/`.

Hinahanap ang NDK mula sa `ndk.dir` sa `local.properties`, `ANDROID_NDK_ROOT`, `ANDROID_NDK_HOME`, o ang pinakabagong NDK sa ilalim ng iyong SDK. Kung wala ang Cargo o NDK (o hindi naka-install ang isang target), lalaktawan ang target na iyon at itatago ng app ang on-device unpacking nang hindi bumabagsak ang build. Tingnan ang [`app/src/main/rust/senbei-jni/README.md`](../app/src/main/rust/senbei-jni/README.md) at [`NOTICE`](../NOTICE).

### Mga Nabubuong Build Assets

- **`extensions.dex`**: Awtomatikong kino-compile mula sa `src/main/extensions` at ipinapaloob sa `app/src/main/assets/extensions.dex`.
- **`aboutlibraries.json`**: Ginagawa ng AboutLibraries plugin para sa native na Open Source Licenses screen (may mga lokal na definition sa ilalim ng `config/`).

---

## Troubleshooting

- **Unsupported class file major version**: Ituro ang Gradle JDK ng Android Studio (o `JAVA_HOME`) sa JDK 21.
- **Missing SDK platform**: Tiyaking nakatakda ang `local.properties` at naka-install ang `platforms;android-37.2` + `build-tools;37.0.0`.
- **Permission denied sa `gradlew`**: Patakbuhin ang `chmod +x gradlew`.
- **Nawawala ang unpack action / hindi mahanap ang linker**: I-install ang parehong Rust targets (`aarch64-linux-android`, `x86_64-linux-android`) at itakda ang `ANDROID_NDK_ROOT` (o `ndk.dir` sa `local.properties`).
- **Out of memory**: Taasan ang `org.gradle.jvmargs` sa `gradle.properties` (hal. `-Xmx4096m`).
