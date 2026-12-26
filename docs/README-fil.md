<div align="center">
  <img src="../images/AppIcon.png" width="128" height="128" alt="Logo ng HachiDroid">
  <h1>HachiDroid</h1>
  <p><b>Makabagong Android mod patcher at manager para sa UM:PD at PC:RD</b></p>

  <p><a href="../README.md">English</a> | Filipino | <a href="README-ja.md">日本語</a> | <a href="README-ko.md">한국어</a> | <a href="README-ru.md">Русский</a> | <a href="README-vi.md">Tiếng Việt</a> | <a href="README-zh_cn.md">简体中文</a> | <a href="README-zh_tw.md">繁體中文</a></p>

  <p>
    <a href="https://github.com/HachiFridge/HachiDroid/releases"><img src="https://img.shields.io/github/v/release/HachiFridge/HachiDroid?color=brightgreen&logo=github&style=for-the-badge" alt="Pinakabagong Release"></a>
    <a href="https://developer.android.com/"><img src="https://img.shields.io/badge/Android-7.0+-3DDC84?logo=android&logoColor=white&style=for-the-badge" alt="Suporta sa Android"></a>
    <a href="../LICENSE"><img src="https://img.shields.io/badge/License-GPL%203.0-blue.svg?style=for-the-badge" alt="Lisensya"></a>
  </p>
</div>

---

Ang **HachiDroid** ay isang Android mod patcher at manager na gawa sa Jetpack Compose at **Material 3 Expressive** (may responsive portrait/landscape layout). Ito ang kapalit ng [UmaPatcher-Edge](https://github.com/Tenshou170/UmaPatcher-Edge) at sumusuporta sa dalawang game family na napapalitan mula sa dashboard: **Tracen** (*UM:PD* / **Hachimi-Edge**) at **Astraea** (*PC:RD JP* / **DaringTact**).

---

## Mga Tampok

- **Multi-Client Profiles**: Awtomatikong hinahanap ang mga naka-install na edisyon at pinananatiling hiwalay ang mga napiling APK, na-restore na library, at install method bawat profile.
- **Flexible na Input**: I-patch nang direkta ang **Installed Game** o pumili ng standalone APK, split APK bundle, o XAPK file.
- **Mga Mode sa Pag-install at Pag-export**:
  - **Direct Install (Root)**: I-mount ang mga na-patch na library nang hindi nag-reinstall (Magisk / KernelSU / APatch).
  - **Shizuku**: Walang-root na pag-install ng mga split APK at XAPK (Shizuku v13+).
  - **Package Installer / Legacy Installer**: Karaniwang system session install o legacy fallback.
  - **Export File**: I-save ang na-patch na APK / XAPK sa storage.
- **Pamamahala ng Mod at Plugin**:
  - Kinukuha ang **Hachimi-Edge** o **DaringTact** mula sa GitHub releases, sinusubaybayan ang naka-cache na release tag (may embedded-version check at offline fallback), at sumusuporta sa lokal na `.so`.
  - Pamahalaan ang mga dagdag na native `.so` plugin na may kanya-kanyang toggle.
- **On-Device Library Unpacking**: Ang naka-embed na [Senbei](https://github.com/Tenshou170/Senbei) engine ay nagre-restore ng protektadong library at metadata mula mismo sa splits ng laro sa `arm64-v8a` at `x86_64` na device/emulator (walang kailangang PC).
- **App Updater at Lisensya**: In-app update check na may SHA-256 verification at changelog viewer, pati na rin native M3E na Open Source Licenses screen.
- **Opsyonal / Legacy na Dagdag**:
  - Opsyonal na DocumentsProvider export para sa access sa `/data/data` (kapaki-pakinabang sa Android 16 QPR2+ at Android 17+).
  - Isang beses na awtomatikong paglipat ng signing keystore, plugin, at settings mula sa lumang UmaPatcher-Edge.

---

## Mga Sinusuportahang Laro at Mode

| Mode | Client | Runtime | Daloy ng Pag-patch |
| :--- | :--- | :--- | :--- |
| **Tracen** | UM:PD JP / TW-HK / KR | Hachimi-Edge | Installed app (root) o APK/split/XAPK |
| **Tracen** | UM:PD Global (EN) | Hachimi-Edge | **Packed** — split/XAPK rebuild + Senbei restore (`libil2cpp.so`, `global-metadata.dat`) |
| **Astraea** | PC:RD (JP) | DaringTact | **Packed** — split/XAPK rebuild + Senbei restore (`libil2cpp.so`, `libnative.so`) |

> [!WARNING]
> **Mga Paalala para sa Packed Clients (Astraea at UM:PD Global)**
> - **Conflict sa Store Copy**: Nilalagdaan ng sarili mong key ang na-rebuild na build kaya hindi nito ma-u-update ang kopya mula sa store. I-uninstall muna ang stock na laro (nasa server ang game data).
> - **One-Way Patch**: Para bumalik sa stock, i-uninstall ang na-patch na app at i-reinstall mula sa Play Store.
> - **Pagtutugma ng Bersyon**: Nakatali ang mga na-restore na library sa bersyon ng larong pinanggalingan; nagbibigay ng babala ang HachiDroid kapag luma na ang mga ito dahil sa update ng laro.

---

## Mga Kinakailangan

| Bahagi | Kinakailangan |
| :--- | :--- |
| **Android OS** | Android 7.0 (API 24)+ (tinarget at sinubukan sa Android 17 / API 37.2) |
| **On-Device Unpacking** | `arm64-v8a` o `x86_64` na device/emulator (opsyonal; palaging gumagana ang manual na `.so` import) |
| **Root (Opsyonal)** | Magisk / KernelSU / APatch — para lamang sa Direct Install |
| **Shizuku (Opsyonal)** | Shizuku v13+ — para sa walang-root na split APK / XAPK install |

---

## Mabilisang Simula

1. I-install ang pinakabagong `.apk` mula sa **[Releases](https://github.com/HachiFridge/HachiDroid/releases)**.
2. Piliin ang game mode (**Tracen** o **Astraea**) at target client.
3. Piliin ang input source (**Installed Game** o **APK Files**).
4. Pumili ng **Install Method** at pindutin ang **Start patching**.

Para sa detalyadong gabay, tingnan ang **[Android Installation Guide | Hachimi Edge](https://hachimi.noccu.art/docs/hachimi/installing-android)**.

---

## Pag-build mula sa Source

Tingnan ang **[BUILDING-fil.md](BUILDING-fil.md)** para sa buong setup, signing, at native bridge na gabay:

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
./gradlew assembleRelease
```

---

## Suporta

- **Issues**: Mag-report ng bug o magmungkahi ng feature sa GitHub Issues.

---

## Lisensya

Nasa ilalim ng **GPL-3.0** — tingnan ang [LICENSE](../LICENSE) at [NOTICE](../NOTICE) para sa buong tuntunin, attribution, at **AGPL-3.0-only** na obligasyon para sa mga build na may kasamang opsyonal na `libsenbei_jni.so`.
