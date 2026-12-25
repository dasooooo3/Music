# RustGlass Music

Offline Android music player with a Kotlin/Jetpack Compose interface and a Rust audio core using Symphonia for decoding and Oboe/AAudio for output.

The GitHub Actions workflow builds an arm64 debug APK targeting Android 11 (API 30) and publishes `RustGlass-Music-arm64-offline`. Locally, install JDK 17, Android SDK 35 (Build Tools 35.0.0), NDK 27.0.12077973, Rust's `aarch64-linux-android` target, Gradle and `cargo-ndk`, then run:

```sh
cd rust-core && cargo ndk -t arm64-v8a -o ../android-app/app/src/main/jniLibs build --release
cd ../android-app && gradle wrapper --gradle-version 8.9 && ./gradlew assembleDebug
```

The app opens with a Dara Studio welcome/demo screen, then reads the Android audio library or files explicitly selected through the system picker. It does not request Internet access. Music is decoded and played locally; the app does not copy or upload tracks. Format support depends on the enabled Symphonia codecs.

A prebuilt arm64 debug APK is included at `artifacts/RustGlass-Music-arm64-offline.apk`. Install it on a connected arm64 Android device with `adb install artifacts/RustGlass-Music-arm64-offline.apk`. Each CI build uses a temporary debug signing key, so uninstall the previous debug build before installing a newer one; uninstalling clears app preferences.
