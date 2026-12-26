<div align="center">
  <img src="../images/AppIcon.png" width="128" height="128" alt="HachiDroid 로고">
  <h1>HachiDroid</h1>
  <p><b>UM:PD 및 PC:RD를 위한 최신 Android 모드 패처 & 매니저</b></p>

  <p><a href="../README.md">English</a> | <a href="README-fil.md">Filipino</a> | <a href="README-ja.md">日本語</a> | 한국어 | <a href="README-ru.md">Русский</a> | <a href="README-vi.md">Tiếng Việt</a> | <a href="README-zh_cn.md">简体中文</a> | <a href="README-zh_tw.md">繁體中文</a></p>

  <p>
    <a href="https://github.com/HachiFridge/HachiDroid/releases"><img src="https://img.shields.io/github/v/release/HachiFridge/HachiDroid?color=brightgreen&logo=github&style=for-the-badge" alt="최신 릴리스"></a>
    <a href="https://developer.android.com/"><img src="https://img.shields.io/badge/Android-7.0+-3DDC84?logo=android&logoColor=white&style=for-the-badge" alt="Android 지원"></a>
    <a href="../LICENSE"><img src="https://img.shields.io/badge/License-GPL%203.0-blue.svg?style=for-the-badge" alt="라이선스"></a>
  </p>
</div>

---

**HachiDroid**는 Jetpack Compose와 **Material 3 Expressive**(반응형 세로/가로 레이아웃 포함)로 구축된 Android 모드 패처 및 매니저입니다. [UmaPatcher-Edge](https://github.com/Tenshou170/UmaPatcher-Edge)의 후속작으로, 대시보드에서 전환 가능한 두 게임 패밀리를 지원합니다: **Tracen**(*UM:PD* / **Hachimi-Edge**) 및 **Astraea**(*PC:RD JP* / **DaringTact**).

---

## 주요 기능

- **멀티 클라이언트 프로필**: 설치된 에디션을 자동 감지하고 선택한 APK, 복원된 라이브러리, 설치 방식을 프로필별로 독립 유지합니다.
- **유연한 입력**: **설치된 게임** 직접 패치 또는 단일 APK, 분할 APK 번들, XAPK 파일 선택 지원.
- **설치 및 내보내기 모드**:
  - **Direct Install(Root)**: 재설치 없이 패치된 라이브러리 마운트(Magisk / KernelSU / APatch).
  - **Shizuku**: 루팅 없이 분할 APK 및 XAPK 설치(Shizuku v13+).
  - **Package Installer / Legacy Installer**: 기본 시스템 세션 설치 또는 구형 환경 폴백.
  - **Export File**: 패치된 APK / XAPK를 저장소에 저장.
- **모드 및 플러그인 관리**:
  - GitHub 릴리스에서 **Hachimi-Edge** 또는 **DaringTact**를 가져오고 캐시된 릴리스 태그를 추적(내장 버전 확인 및 오프라인 폴백 지원). 로컬 `.so` 사이드로드 지원.
  - 추가 네이티브 `.so` 플러그인을 개별 토글로 관리.
- **기기 내 라이브러리 언패킹**: 내장 [Senbei](https://github.com/Tenshou170/Senbei) 엔진으로 `arm64-v8a` 및 `x86_64` 기기/에뮬레이터에서 게임 스플릿의 보호된 라이브러리와 메타데이터를 직접 복원(PC 불필요).
- **앱 업데이터 및 라이선스**: SHA-256 검증 및 변경 로그 뷰어가 포함된 인앱 업데이트 확인, 네이티브 M3E 오픈 소스 라이선스 화면.
- **선택 / 레거시 기능**:
  - `/data/data` 접근용 선택형 DocumentsProvider 내보내기(Android 16 QPR2+ 및 Android 17+에서 유용).
  - 기존 UmaPatcher-Edge의 서명 키스토어, 플러그인, 설정 1회 자동 마이그레이션.

---

## 지원 게임 및 모드

| 모드 | 클라이언트 | 런타임 | 패치 흐름 |
| :--- | :--- | :--- | :--- |
| **Tracen** | UM:PD JP / TW-HK / KR | Hachimi-Edge | 설치된 앱(루트) 또는 APK/스플릿/XAPK |
| **Tracen** | UM:PD Global (EN) | Hachimi-Edge | **패킹됨** — 스플릿/XAPK 재빌드 + Senbei 복원(`libil2cpp.so`, `global-metadata.dat`) |
| **Astraea** | PC:RD (JP) | DaringTact | **패킹됨** — 스플릿/XAPK 재빌드 + Senbei 복원(`libil2cpp.so`, `libnative.so`) |

> [!WARNING]
> **패킹된 클라이언트(Astraea 및 UM:PD Global) 주의사항**
> - **스토어판 충돌**: 재빌드된 앱은 사용자 키로 서명되므로 스토어판을 덮어쓸 수 없습니다. 먼저 순정 게임을 제거하세요(게임 데이터는 서버에 안전하게 저장됨).
> - **단방향 패치**: 순정으로 돌아가려면 패치된 앱을 제거한 뒤 Play 스토어에서 다시 설치하세요.
> - **버전 일치**: 복원된 라이브러리는 추출된 게임 버전에 종속되며, 게임 업데이트로 구버전이 되면 경고합니다.

---

## 요구 사항

| 항목 | 요구 사항 |
| :--- | :--- |
| **Android OS** | Android 7.0 (API 24)+(Android 17 / API 37.2 타겟 및 테스트 완료) |
| **기기 내 언패킹** | `arm64-v8a` 또는 `x86_64` 기기/에뮬레이터(선택 사항; 수동 `.so` 가져오기 항상 가능) |
| **루트(선택)** | Magisk / KernelSU / APatch — Direct Install 전용 |
| **Shizuku(선택)** | Shizuku v13+ — 무루트 분할 APK / XAPK 설치용 |

---

## 빠른 시작

1. **[Releases](https://github.com/HachiFridge/HachiDroid/releases)**에서 최신 `.apk`를 설치합니다.
2. 게임 모드(**Tracen** 또는 **Astraea**)와 대상 클라이언트를 선택합니다.
3. 입력 소스(**설치된 게임** 또는 **APK 파일**)를 선택합니다.
4. **설치 방식**을 고르고 **패치 시작**을 누릅니다.

자세한 안내는 **[Android Installation Guide | Hachimi Edge](https://hachimi.noccu.art/docs/hachimi/installing-android)**를 참고하세요.

---

## 소스에서 빌드

환경 설정, 서명, 네이티브 브리지 안내는 **[BUILDING-ko.md](BUILDING-ko.md)**를 참고하세요:

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
./gradlew assembleRelease
```

---

## 지원

- **Issues**: 버그 신고나 기능 제안은 GitHub Issues를 이용해 주세요.

---

## 라이선스

**GPL-3.0** 라이선스로 배포됩니다 — 전체 약관, 출처 표기 및 선택적 `libsenbei_jni.so` 포함 빌드의 **AGPL-3.0-only** 의무는 [LICENSE](../LICENSE)와 [NOTICE](../NOTICE)를 참고하세요.
