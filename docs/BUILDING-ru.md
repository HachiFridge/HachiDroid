<div align="center">
  <h1>Сборка HachiDroid из исходного кода</h1>
  <p><b>Руководство по настройке окружения, подписи, нативному мосту и компиляции</b></p>

  <p><a href="../BUILDING.md">English</a> | <a href="BUILDING-fil.md">Filipino</a> | <a href="BUILDING-ja.md">日本語</a> | <a href="BUILDING-ko.md">한국어</a> | Русский | <a href="BUILDING-vi.md">Tiếng Việt</a> | <a href="BUILDING-zh_cn.md">简体中文</a> | <a href="BUILDING-zh_tw.md">繁體中文</a></p>
</div>

---

## Требования

- **JDK 21** (зафиксирован в `gradle/gradle-daemon-jvm.properties`) — например, [Eclipse Temurin 21](https://adoptium.net/temurin/releases/?version=21).
- **Android SDK**: `platforms;android-37.2` (требуется для Material 3 Expressive `1.6.0-alpha01`), `build-tools;37.0.0` и `platform-tools`.
- **Git** для клонирования репозитория.
- **Инструментарий нативного моста (необязательно)** — нужен только для сборки `libsenbei_jni.so` (распаковка на устройстве для Astraea и UM:PD Global):
  - **Android NDK**: r27+ (необходимо для выравнивания страниц 16 КБ; рекомендуется r29/r30).
  - **Rust 1.85+** с обеими Android-целями:
    ```bash
    rustup target add aarch64-linux-android x86_64-linux-android
    ```

Версии зависимостей и плагинов управляются в [`gradle/libs.versions.toml`](../gradle/libs.versions.toml); версия Gradle зафиксирована в [`gradle/wrapper/gradle-wrapper.properties`](../gradle/wrapper/gradle-wrapper.properties).

---

## Настройка

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
```

Создайте `local.properties` в корне проекта с путём к вашему Android SDK:

```properties
# Linux / macOS
sdk.dir=/home/username/Android/Sdk
# Windows
sdk.dir=C:\\Users\\username\\AppData\\Local\\Android\\Sdk
```

Установите необходимые компоненты SDK:

```bash
sdkmanager "platforms;android-37.2" "build-tools;37.0.0" "platform-tools"
```

---

## Подпись релизных сборок (необязательно)

Отладочные сборки используют встроенный `debug.keystore`. Релизные сборки также используют `debug.keystore`, если не заданы следующие переменные окружения (в PowerShell используйте `$env:VAR = "..."`):

```bash
export SIGNING_KEY_FILE="/path/to/release.keystore"
export SIGNING_STORE_PASSWORD="your_keystore_password"
export SIGNING_KEY_ALIAS="your_key_alias"
export SIGNING_KEY_PASSWORD="your_key_password"
```

---

## Сборка и тестирование

Используйте `./gradlew` на Linux/macOS или `gradlew.bat` на Windows:

| Задача | Команда | Результат |
| :--- | :--- | :--- |
| Debug APK | `./gradlew assembleDebug` | `app/build/outputs/apk/debug/app-debug.apk` |
| Release APK | `./gradlew assembleRelease` | `app/build/outputs/apk/release/app-release.apk` |
| Модульные тесты | `./gradlew testDebugUnitTest` | Отчёт в `app/build/test-results/` |
| Тесты нативного моста | `cargo test --release --manifest-path app/src/main/rust/senbei-jni/Cargo.toml` | Хост-тесты (укажите `SENBEI_TEST_LIB=/path/to/libil2cpp.so` для тестов с фикстурой) |

### Нативный мост (`libsenbei_jni.so`)

Gradle запускает `buildSenbeiJni` (делегирующий в `buildSenbeiJniArm64_v8a` и `buildSenbeiJniX86_64`), размещая выходные файлы в `app/build/generated/senbeiJniLibs/{arm64-v8a,x86_64}/`.

NDK определяется через `ndk.dir` в `local.properties`, `ANDROID_NDK_ROOT`, `ANDROID_NDK_HOME` или как самый новый NDK в вашем SDK. Если Cargo или NDK отсутствуют (либо не установлена цель), эта цель пропускается, и приложение скрывает распаковку на устройстве без падения сборки. См. [`app/src/main/rust/senbei-jni/README.md`](../app/src/main/rust/senbei-jni/README.md) и [`NOTICE`](../NOTICE).

### Генерируемые ресурсы сборки

- **`extensions.dex`**: автоматически компилируется из `src/main/extensions` и упаковывается в `app/src/main/assets/extensions.dex`.
- **`aboutlibraries.json`**: генерируется плагином AboutLibraries для нативного экрана лицензий открытого ПО (локальные определения находятся в `config/`).

---

## Устранение неполадок

- **Unsupported class file major version**: укажите JDK 21 в качестве Gradle JDK в Android Studio (или в `JAVA_HOME`).
- **Missing SDK platform**: убедитесь, что `local.properties` настроен, а `platforms;android-37.2` и `build-tools;37.0.0` установлены.
- **Permission denied при запуске `gradlew`**: выполните `chmod +x gradlew`.
- **Нет действия распаковки / не найден компоновщик**: установите обе цели Rust (`aarch64-linux-android`, `x86_64-linux-android`) и задайте `ANDROID_NDK_ROOT` (или `ndk.dir` в `local.properties`).
- **Нехватка памяти**: увеличьте `org.gradle.jvmargs` в `gradle.properties` (например, `-Xmx4096m`).
