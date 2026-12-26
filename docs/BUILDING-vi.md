<div align="center">
  <h1>Build HachiDroid từ mã nguồn</h1>
  <p><b>Hướng dẫn thiết lập môi trường, ký ứng dụng, native bridge và biên dịch</b></p>

  <p><a href="../BUILDING.md">English</a> | <a href="BUILDING-fil.md">Filipino</a> | <a href="BUILDING-ja.md">日本語</a> | <a href="BUILDING-ko.md">한국어</a> | <a href="BUILDING-ru.md">Русский</a> | Tiếng Việt | <a href="BUILDING-zh_cn.md">简体中文</a> | <a href="BUILDING-zh_tw.md">繁體中文</a></p>
</div>

---

## Yêu cầu

- **JDK 21** (cố định trong `gradle/gradle-daemon-jvm.properties`) — ví dụ: [Eclipse Temurin 21](https://adoptium.net/temurin/releases/?version=21).
- **Android SDK**: `platforms;android-37.2` (cần cho Material 3 Expressive `1.6.0-alpha01`), `build-tools;37.0.0` và `platform-tools`.
- **Git** để clone repository.
- **Native Bridge Toolchain (Tùy chọn)** — chỉ cần khi build `libsenbei_jni.so` để giải nén trên thiết bị cho Astraea và UM:PD Global:
  - **Android NDK**: r27+ (bắt buộc cho căn chỉnh trang 16 KB; khuyến nghị r29/r30).
  - **Rust 1.85+** với cả hai target Android:
    ```bash
    rustup target add aarch64-linux-android x86_64-linux-android
    ```

Phiên bản dependency và plugin được quản lý trong [`gradle/libs.versions.toml`](../gradle/libs.versions.toml); phiên bản Gradle được cố định trong [`gradle/wrapper/gradle-wrapper.properties`](../gradle/wrapper/gradle-wrapper.properties).

---

## Thiết lập

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
```

Tạo `local.properties` ở thư mục gốc dự án trỏ đến Android SDK của bạn:

```properties
# Linux / macOS
sdk.dir=/home/username/Android/Sdk
# Windows
sdk.dir=C:\\Users\\username\\AppData\\Local\\Android\\Sdk
```

Cài đặt các thành phần SDK cần thiết:

```bash
sdkmanager "platforms;android-37.2" "build-tools;37.0.0" "platform-tools"
```

---

## Ký bản phát hành (Tùy chọn)

Bản debug sử dụng `debug.keystore` đi kèm. Bản release cũng dùng lại `debug.keystore` trừ khi các biến môi trường sau được đặt (dùng `$env:VAR = "..."` trên PowerShell):

```bash
export SIGNING_KEY_FILE="/path/to/release.keystore"
export SIGNING_STORE_PASSWORD="your_keystore_password"
export SIGNING_KEY_ALIAS="your_key_alias"
export SIGNING_KEY_PASSWORD="your_key_password"
```

---

## Build và Kiểm thử

Dùng `./gradlew` trên Linux/macOS hoặc `gradlew.bat` trên Windows:

| Tác vụ | Lệnh | Đầu ra |
| :--- | :--- | :--- |
| Debug APK | `./gradlew assembleDebug` | `app/build/outputs/apk/debug/app-debug.apk` |
| Release APK | `./gradlew assembleRelease` | `app/build/outputs/apk/release/app-release.apk` |
| Unit test | `./gradlew testDebugUnitTest` | Báo cáo tại `app/build/test-results/` |
| Native bridge test | `cargo test --release --manifest-path app/src/main/rust/senbei-jni/Cargo.toml` | Host unit test (đặt `SENBEI_TEST_LIB=/path/to/libil2cpp.so` cho fixture test) |

### Native Bridge (`libsenbei_jni.so`)

Gradle chạy `buildSenbeiJni` (ủy quyền cho `buildSenbeiJniArm64_v8a` và `buildSenbeiJniX86_64`), đặt đầu ra tại `app/build/generated/senbeiJniLibs/{arm64-v8a,x86_64}/`.

NDK được tìm theo `ndk.dir` trong `local.properties`, `ANDROID_NDK_ROOT`, `ANDROID_NDK_HOME`, hoặc NDK mới nhất trong SDK. Nếu thiếu Cargo hoặc NDK (hoặc chưa cài target), target đó sẽ được bỏ qua và ứng dụng sẽ ẩn tính năng giải nén trên thiết bị mà không làm hỏng quá trình build. Xem [`app/src/main/rust/senbei-jni/README.md`](../app/src/main/rust/senbei-jni/README.md) và [`NOTICE`](../NOTICE).

### Tài nguyên build được tạo tự động

- **`extensions.dex`**: được biên dịch từ `src/main/extensions` và đóng gói tự động vào `app/src/main/assets/extensions.dex`.
- **`aboutlibraries.json`**: được plugin AboutLibraries tạo cho màn hình Giấy phép Mã nguồn mở native (định nghĩa cục bộ nằm trong `config/`).

---

## Khắc phục sự cố

- **Unsupported class file major version**: Trỏ Gradle JDK của Android Studio (hoặc `JAVA_HOME`) sang JDK 21.
- **Missing SDK platform**: Đảm bảo `local.properties` đã được đặt và đã cài `platforms;android-37.2` + `build-tools;37.0.0`.
- **Permission denied trên `gradlew`**: Chạy `chmod +x gradlew`.
- **Thiếu thao tác giải nén / không tìm thấy linker**: Cài cả hai target Rust (`aarch64-linux-android`, `x86_64-linux-android`) và đặt `ANDROID_NDK_ROOT` (hoặc `ndk.dir` trong `local.properties`).
- **Hết bộ nhớ**: Tăng `org.gradle.jvmargs` trong `gradle.properties` (ví dụ `-Xmx4096m`).
