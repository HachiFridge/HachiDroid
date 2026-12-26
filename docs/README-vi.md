<div align="center">
  <img src="../images/AppIcon.png" width="128" height="128" alt="Logo HachiDroid">
  <h1>HachiDroid</h1>
  <p><b>Trình vá và quản lý mod Android hiện đại cho UM:PD và PC:RD</b></p>

  <p><a href="../README.md">English</a> | <a href="README-fil.md">Filipino</a> | <a href="README-ja.md">日本語</a> | <a href="README-ko.md">한국어</a> | <a href="README-ru.md">Русский</a> | Tiếng Việt | <a href="README-zh_cn.md">简体中文</a> | <a href="README-zh_tw.md">繁體中文</a></p>

  <p>
    <a href="https://github.com/HachiFridge/HachiDroid/releases"><img src="https://img.shields.io/github/v/release/HachiFridge/HachiDroid?color=brightgreen&logo=github&style=for-the-badge" alt="Bản phát hành mới nhất"></a>
    <a href="https://developer.android.com/"><img src="https://img.shields.io/badge/Android-7.0+-3DDC84?logo=android&logoColor=white&style=for-the-badge" alt="Hỗ trợ Android"></a>
    <a href="../LICENSE"><img src="https://img.shields.io/badge/License-GPL%203.0-blue.svg?style=for-the-badge" alt="Giấy phép"></a>
  </p>
</div>

---

**HachiDroid** là trình vá và quản lý mod cho Android xây dựng bằng Jetpack Compose và **Material 3 Expressive** (hỗ trợ bố cục dọc/ngang linh hoạt). Là phiên bản kế nhiệm của [UmaPatcher-Edge](https://github.com/Tenshou170/UmaPatcher-Edge), ứng dụng hỗ trợ hai dòng game có thể chuyển ngay trên màn hình chính: **Tracen** (*UM:PD* / **Hachimi-Edge**) và **Astraea** (*PC:RD JP* / **DaringTact**).

---

## Tính năng

- **Hồ sơ đa phiên bản**: Tự động nhận diện các bản đã cài và giữ riêng APK đã chọn, thư viện đã khôi phục cùng phương thức cài cho từng hồ sơ.
- **Nguồn đầu vào linh hoạt**: Vá trực tiếp **game đã cài** hoặc chọn APK đơn lẻ, bộ APK chia nhỏ hoặc XAPK.
- **Chế độ cài đặt & xuất tệp**:
  - **Direct Install (Root)**: Gắn thư viện đã vá mà không cần cài lại (Magisk / KernelSU / APatch).
  - **Shizuku**: Cài đặt split APK và XAPK không cần root (Shizuku v13+).
  - **Package Installer / Legacy Installer**: Trình cài đặt hệ thống tiêu chuẩn hoặc chế độ dự phòng cũ.
  - **Export File**: Lưu APK / XAPK đã vá vào bộ nhớ.
- **Quản lý Mod & Plugin**:
  - Tải **Hachimi-Edge** hoặc **DaringTact** từ GitHub Releases, theo dõi tag đã lưu (có kiểm tra phiên bản nhúng và dự phòng ngoại tuyến) và hỗ trợ nạp `.so` cục bộ.
  - Quản lý các plugin native `.so` bổ sung với công tắc bật/tắt riêng.
- **Giải nén thư viện trên thiết bị**: Engine [Senbei](https://github.com/Tenshou170/Senbei) tích hợp khôi phục thư viện và metadata được bảo vệ ngay từ split của game trên thiết bị/giả lập `arm64-v8a` và `x86_64` (không cần PC).
- **Trình cập nhật & Giấy phép**: Kiểm tra cập nhật trong ứng dụng với xác minh SHA-256 và xem changelog, kèm màn hình giấy phép mã nguồn mở M3E gốc.
- **Tiện ích tùy chọn / cũ**:
  - Tùy chọn xuất DocumentsProvider để truy cập `/data/data` (hữu ích trên Android 16 QPR2+ và Android 17+).
  - Tự động di chuyển một lần keystore ký, plugin và cài đặt từ UmaPatcher-Edge cũ.

---

## Trò chơi & Chế độ hỗ trợ

| Chế độ | Phiên bản | Runtime | Quy trình vá |
| :--- | :--- | :--- | :--- |
| **Tracen** | UM:PD JP / TW-HK / KR | Hachimi-Edge | Ứng dụng đã cài (root) hoặc APK/split/XAPK |
| **Tracen** | UM:PD Global (EN) | Hachimi-Edge | **Đóng gói** — dựng lại split/XAPK + khôi phục Senbei (`libil2cpp.so`, `global-metadata.dat`) |
| **Astraea** | PC:RD (JP) | DaringTact | **Đóng gói** — dựng lại split/XAPK + khôi phục Senbei (`libil2cpp.so`, `libnative.so`) |

> [!WARNING]
> **Lưu ý cho các bản đóng gói (Astraea & UM:PD Global)**
> - **Xung đột bản cửa hàng**: Bản dựng lại được ký bằng khóa của bạn nên không thể cập nhật đè lên bản cửa hàng. Hãy gỡ bản gốc trước (dữ liệu game lưu trên máy chủ).
> - **Vá một chiều**: Để quay về bản gốc, hãy gỡ bản đã vá rồi cài lại từ Play Store.
> - **Khớp phiên bản**: Thư viện đã khôi phục gắn với phiên bản game gốc; HachiDroid sẽ cảnh báo khi game cập nhật khiến chúng lỗi thời.

---

## Yêu cầu

| Thành phần | Yêu cầu |
| :--- | :--- |
| **Android OS** | Android 7.0 (API 24)+ (mục tiêu & kiểm thử trên Android 17 / API 37.2) |
| **Giải nén trên thiết bị** | Thiết bị/giả lập `arm64-v8a` hoặc `x86_64` (tùy chọn; nhập `.so` thủ công luôn hoạt động) |
| **Root (Tùy chọn)** | Magisk / KernelSU / APatch — chỉ dùng cho Direct Install |
| **Shizuku (Tùy chọn)** | Shizuku v13+ — cài split APK / XAPK không cần root |

---

## Bắt đầu nhanh

1. Cài đặt `.apk` mới nhất từ **[Releases](https://github.com/HachiFridge/HachiDroid/releases)**.
2. Chọn chế độ game (**Tracen** hoặc **Astraea**) và phiên bản đích.
3. Chọn nguồn đầu vào (**Game đã cài** hoặc **Tệp APK**).
4. Chọn **Phương thức cài đặt** rồi nhấn **Bắt đầu vá**.

Xem hướng dẫn chi tiết tại **[Android Installation Guide | Hachimi Edge](https://hachimi.noccu.art/docs/hachimi/installing-android)**.

---

## Tự biên dịch từ mã nguồn

Xem **[BUILDING-vi.md](BUILDING-vi.md)** để biết cách thiết lập môi trường, ký và biên dịch native bridge:

```bash
git clone https://github.com/HachiFridge/HachiDroid.git
cd HachiDroid
./gradlew assembleRelease
```

---

## Hỗ trợ

- **Issues**: Báo lỗi hoặc đề xuất tính năng qua GitHub Issues.

---

## Giấy phép

Phân phối theo **GPL-3.0** — xem [LICENSE](../LICENSE) và [NOTICE](../NOTICE) để biết đầy đủ điều khoản, ghi nhận và nghĩa vụ **AGPL-3.0-only** đối với bản dựng có kèm `libsenbei_jni.so`.
