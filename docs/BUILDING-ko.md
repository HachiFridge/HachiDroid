<div align="center">
  <h1>소스에서 HachiDroid 빌드하기</h1>
  <p><b>환경 설정, 서명, 네이티브 브리지 및 컴파일 가이드</b></p>

  <p><a href="../BUILDING.md">English</a> | <a href="BUILDING-fil.md">Filipino</a> | <a href="BUILDING-ja.md">日本語</a> | 한국어 | <a href="BUILDING-ru.md">Русский</a> | <a href="BUILDING-vi.md">Tiếng Việt</a> | <a href="BUILDING-zh_cn.md">简体中文</a> | <a href="BUILDING-zh_tw.md">繁體中文</a></p>
</div>

---

## 사전 요구 사항

- **JDK 21** (`gradle/gradle-daemon-jvm.properties`에 고정됨) — 예: [Eclipse Temurin 21](https://adoptium.net/temurin/releases/?version=21).
- **Android SDK**: `platforms;android-37.2` (Material 3 Expressive `1.6.0-alpha01`에 필요), `build-tools;37.0.0`, `platform-tools`.
- **Git** (저장소 복제용).
- **네이티브 브리지 툴체인 (선택 사항)** — Astraea 및 UM:PD Global 기기 내 언패킹용 `libsenbei_jni.so`를 빌드할 때만 필요:
  - **Android NDK**: r27+ (16 KB 페이지 정렬에 필요; r29/r30 권장).
  - **Rust 1.85+** 및 두 Android 타깃:
    ```bash
    rustup target add aarch64-linux-android x86_64-linux-android
    ```

종속성 및 플러그인 버전은 [`gradle/libs.versions.toml`](../gradle/libs.versions.toml)에서 관리되며, Gradle 버전은 [`gradle/wrapper/gradle-wrapper.properties`](../gradle/wrapper/gradle-wrapper.properties)에 고정되어 있습니다.

---

## 설정

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
```

프로젝트 루트에 Android SDK 경로를 가리키는 `local.properties`를 생성합니다:

```properties
# Linux / macOS
sdk.dir=/home/username/Android/Sdk
# Windows
sdk.dir=C:\\Users\\username\\AppData\\Local\\Android\\Sdk
```

필요한 SDK 구성 요소를 설치합니다:

```bash
sdkmanager "platforms;android-37.2" "build-tools;37.0.0" "platform-tools"
```

---

## 릴리스 서명 (선택 사항)

디버그 빌드는 번들된 `debug.keystore`를 사용합니다. 다음 환경 변수가 설정되지 않으면 릴리스 빌드도 `debug.keystore`로 대체됩니다 (PowerShell에서는 `$env:VAR = "..."` 사용):

```bash
export SIGNING_KEY_FILE="/path/to/release.keystore"
export SIGNING_STORE_PASSWORD="your_keystore_password"
export SIGNING_KEY_ALIAS="your_key_alias"
export SIGNING_KEY_PASSWORD="your_key_password"
```

---

## 빌드 및 테스트

Linux/macOS에서는 `./gradlew`, Windows에서는 `gradlew.bat`을 사용하세요:

| 작업 | 명령어 | 출력 |
| :--- | :--- | :--- |
| Debug APK | `./gradlew assembleDebug` | `app/build/outputs/apk/debug/app-debug.apk` |
| Release APK | `./gradlew assembleRelease` | `app/build/outputs/apk/release/app-release.apk` |
| 단위 테스트 | `./gradlew testDebugUnitTest` | `app/build/test-results/` 테스트 보고서 |
| 네이티브 브리지 테스트 | `cargo test --release --manifest-path app/src/main/rust/senbei-jni/Cargo.toml` | 호스트 단위 테스트 (픽스처 테스트 시 `SENBEI_TEST_LIB=/path/to/libil2cpp.so` 설정) |

### 네이티브 브리지 (`libsenbei_jni.so`)

Gradle은 `buildSenbeiJni`(`buildSenbeiJniArm64_v8a` 및 `buildSenbeiJniX86_64`에 위임)를 실행하여 출력 파일을 `app/build/generated/senbeiJniLibs/{arm64-v8a,x86_64}/` 아래에 스테이징합니다.

NDK는 `local.properties`의 `ndk.dir`, `ANDROID_NDK_ROOT`, `ANDROID_NDK_HOME`, 또는 SDK 내 최신 NDK에서 찾습니다. Cargo나 NDK가 없거나 타깃이 설치되지 않은 경우 해당 타깃은 건너뛰며, 빌드 실패 없이 앱에서 기기 내 언패킹 기능을 숨깁니다. [`app/src/main/rust/senbei-jni/README.md`](../app/src/main/rust/senbei-jni/README.md) 및 [`NOTICE`](../NOTICE)를 참고하세요.

### 생성되는 빌드 에셋

- **`extensions.dex`**: `src/main/extensions`에서 컴파일되어 자동으로 `app/src/main/assets/extensions.dex`에 패키징됩니다.
- **`aboutlibraries.json`**: 네이티브 오픈 소스 라이선스 화면을 위해 AboutLibraries 플러그인이 생성합니다 (`config/` 아래 로컬 정의 포함).

---

## 문제 해결

- **Unsupported class file major version**: Android Studio의 Gradle JDK(또는 `JAVA_HOME`)를 JDK 21로 지정하세요.
- **Missing SDK platform**: `local.properties`가 설정되어 있고 `platforms;android-37.2` + `build-tools;37.0.0`이 설치되어 있는지 확인하세요.
- **`gradlew` 권한 거부**: `chmod +x gradlew`를 실행하세요.
- **언패킹 동작 없음 / 링커를 찾을 수 없음**: 두 Rust 타깃(`aarch64-linux-android`, `x86_64-linux-android`)을 설치하고 `ANDROID_NDK_ROOT`(또는 `local.properties`의 `ndk.dir`)를 설정하세요.
- **메모리 부족**: `gradle.properties`의 `org.gradle.jvmargs` 값을 늘리세요 (예: `-Xmx4096m`).
