<div align="center">
  <img src="../images/AppIcon.png" width="128" height="128" alt="Логотип HachiDroid">
  <h1>HachiDroid</h1>
  <p><b>Современный патчер и менеджер модов Android для UM:PD и PC:RD</b></p>

  <p><a href="../README.md">English</a> | <a href="README-fil.md">Filipino</a> | <a href="README-ja.md">日本語</a> | <a href="README-ko.md">한국어</a> | Русский | <a href="README-vi.md">Tiếng Việt</a> | <a href="README-zh_cn.md">简体中文</a> | <a href="README-zh_tw.md">繁體中文</a></p>

  <p>
    <a href="https://github.com/HachiFridge/HachiDroid/releases"><img src="https://img.shields.io/github/v/release/HachiFridge/HachiDroid?color=brightgreen&logo=github&style=for-the-badge" alt="Последний релиз"></a>
    <a href="https://developer.android.com/"><img src="https://img.shields.io/badge/Android-7.0+-3DDC84?logo=android&logoColor=white&style=for-the-badge" alt="Поддержка Android"></a>
    <a href="../LICENSE"><img src="https://img.shields.io/badge/License-GPL%203.0-blue.svg?style=for-the-badge" alt="Лицензия"></a>
  </p>
</div>

---

**HachiDroid** — патчер и менеджер модов для Android на Jetpack Compose и **Material 3 Expressive** (с адаптивным портретным и альбомным интерфейсом). Приходит на смену [UmaPatcher-Edge](https://github.com/Tenshou170/UmaPatcher-Edge) и поддерживает два семейства игр с переключением прямо на главном экране: **Tracen** (*UM:PD* / **Hachimi-Edge**) и **Astraea** (*PC:RD JP* / **DaringTact**).

---

## Возможности

- **Профили клиентов**: автоматически определяет установленные версии и хранит выбранные APK, восстановленные библиотеки и способ установки раздельно для каждого профиля.
- **Гибкие источники**: патч **установленной игры** напрямую или выбор обычного APK, набора сплитов APK или файла XAPK.
- **Режимы установки и экспорта**:
  - **Direct Install (Root)**: монтирование пропатченных библиотек без переустановки (Magisk / KernelSU / APatch).
  - **Shizuku**: установка сплитов APK и XAPK без root-прав (Shizuku v13+).
  - **Package Installer / Legacy Installer**: стандартный системный установщик или резервный вариант.
  - **Export File**: сохранение пропатченного APK / XAPK в память устройства.
- **Управление модами и плагинами**:
  - Загружает **Hachimi-Edge** или **DaringTact** из GitHub Releases, отслеживает тег кешированной версии (с проверкой встроенной версии и офлайн-фолбеком) и поддерживает локальные `.so`.
  - Управление дополнительными нативными плагинами `.so` с индивидуальными переключателями.
- **Распаковка библиотек на устройстве**: встроенный движок [Senbei](https://github.com/Tenshou170/Senbei) восстанавливает защищённые библиотеки и метаданные прямо из сплитов игры на устройствах и эмуляторах `arm64-v8a` и `x86_64` (ПК не нужен).
- **Обновление приложения и лицензии**: встроенная проверка обновлений с проверкой SHA-256 и списком изменений, а также нативный экран лицензий M3E.
- **Дополнительные / устаревшие функции**:
  - Необязательный экспорт DocumentsProvider для доступа к `/data/data` (полезно на Android 16 QPR2+ и Android 17+).
  - Однократный автоматический перенос ключей подписи, плагинов и настроек из старого UmaPatcher-Edge.

---

## Поддерживаемые игры и режимы

| Режим | Клиент | Рантайм | Схема патча |
| :--- | :--- | :--- | :--- |
| **Tracen** | UM:PD JP / TW-HK / KR | Hachimi-Edge | Установленное приложение (root) или APK/сплиты/XAPK |
| **Tracen** | UM:PD Global (EN) | Hachimi-Edge | **Запакован** — пересборка сплитов/XAPK + восстановление Senbei (`libil2cpp.so`, `global-metadata.dat`) |
| **Astraea** | PC:RD (JP) | DaringTact | **Запакован** — пересборка сплитов/XAPK + восстановление Senbei (`libil2cpp.so`, `libnative.so`) |

> [!WARNING]
> **Примечания для запакованных клиентов (Astraea и UM:PD Global)**
> - **Конфликт с версией из магазина**: пересобранный пакет подписывается вашим ключом и не может обновить стоковую версию. Сначала удалите игру из магазина (данные хранятся на сервере).
> - **Необратимый патч**: для возврата к оригиналу удалите пропатченное приложение и установите игру заново из Play Store.
> - **Совместимость версий**: восстановленные библиотеки привязаны к версии игры; при обновлении игры HachiDroid предупредит об устаревании.

---

## Требования

| Компонент | Требование |
| :--- | :--- |
| **Android OS** | Android 7.0 (API 24)+ (протестировано на Android 17 / API 37.2) |
| **Распаковка на устройстве** | `arm64-v8a` или `x86_64` (необязательно; ручной импорт `.so` доступен всегда) |
| **Root (необязательно)** | Magisk / KernelSU / APatch — только для Direct Install |
| **Shizuku (необязательно)** | Shizuku v13+ — для установки сплитов APK / XAPK без root |

---

## Быстрый старт

1. Установите свежий `.apk` со страницы **[Releases](https://github.com/HachiFridge/HachiDroid/releases)**.
2. Выберите режим игры (**Tracen** или **Astraea**) и нужный клиент.
3. Выберите источник (**установленная игра** или **файлы APK**).
4. Выберите **способ установки** и нажмите **Начать патч**.

Подробная инструкция: **[Android Installation Guide | Hachimi Edge](https://hachimi.noccu.art/docs/hachimi/installing-android)**.

---

## Сборка из исходников

Полная инструкция по настройке, подписи и нативному мосту находится в **[BUILDING-ru.md](BUILDING-ru.md)**:

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
./gradlew assembleRelease
```

---

## Поддержка

- **Issues**: сообщайте об ошибках и предлагайте идеи в GitHub Issues.

---

## Лицензия

Распространяется под **GPL-3.0** — подробные условия, атрибуции и обязательства **AGPL-3.0-only** для сборок с опциональной библиотекой `libsenbei_jni.so` см. в [LICENSE](../LICENSE) и [NOTICE](../NOTICE).
