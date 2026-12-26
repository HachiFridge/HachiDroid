# senbei-jni

Thin JNI bridge allowing HachiDroid to restore protected game libraries and metadata on device (used by Astraea and UM:PD Global).

It wraps `senbei_engine::android` with three exported functions:
- `nativeIsProtectedLibrary`
- `nativeUnpackLibrary`
- `nativeRestoreMetadata`

It handles Android-specific plumbing only (caller-owned `TMPDIR`, JSON result envelopes, panic containment at the FFI boundary); all restoration logic lives upstream in [Senbei](https://github.com/Tenshou170/Senbei).

## Build

Gradle drives Cargo via `buildSenbeiJni` (delegating to `buildSenbeiJniArm64_v8a` and `buildSenbeiJniX86_64` in `app/build.gradle.kts`):

- `cargo` on `PATH` (or `CARGO=/path/to/cargo`)
- Android NDK (resolved from `ndk.dir` in `local.properties`, `ANDROID_NDK_ROOT`, `ANDROID_NDK_HOME`, or newest under the SDK)
- Rust targets:
  ```bash
  rustup target add aarch64-linux-android x86_64-linux-android
  ```

Both `arm64-v8a` and `x86_64` are built so on-device unpacking works on ARM64 phones as well as `x86_64` devices/emulators. If Cargo, an NDK, or a target is missing, that ABI is skipped and the app falls back to user-supplied libraries.

## Licensing

This crate links [Senbei](https://github.com/Tenshou170/Senbei) (**AGPL-3.0-only**). Any APK packaging `libsenbei_jni.so` carries AGPL-3.0 obligations for this component alongside HachiDroid's GPL-3.0 license; see [`NOTICE`](../../../../../NOTICE). Restored binaries must never be redistributed.
