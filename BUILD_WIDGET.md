# Camsung Widget

This modified version is based on [ericswpark/camsung](https://github.com/ericswpark/camsung) at commit `77381bf4ac02557ebd55b3e6e152f8bcb8e03fd2`. The changes dated 2026-11-27 add a home-screen camera mute widget and a static camera mute action suitable for Android launchers and Samsung Modes and Routines. Both actions always enable camera mute. The app has a separate package ID so an official installation can coexist during testing. The original source and these modifications are under the license in `LICENSE`.

## Build

Use JDK 21 and Android SDK Platform 36 with Build Tools 35.0.0. Set `ANDROID_HOME` or configure the Android SDK in Android Studio.

- Windows: `gradlew.bat :app:assembleRelease`
- Linux or macOS: `./gradlew :app:assembleRelease`

The output is `app/build/outputs/apk/release/app-release-unsigned.apk`. Align it with `zipalign -f 4`, then sign it with `apksigner sign` using your own Android signing key.

## Install and use

1. On Android 14 and later, install with `adb install --bypass-low-target-sdk-block camsung-widget.apk`. This app retains the upstream target SDK to support the Samsung camera setting.
2. Open Camsung Widget and grant **Modify system settings**. Use the phone's vibrate or mute sound mode, as required by the upstream mute mechanism.
3. Add **Mute camera** under **Camsung Widget** in the home-screen widget picker. In Samsung Modes and Routines, select **Open an app or do an app action**, then choose **Mute camera** under **Camsung Widget**.
4. When replacing an official installation, recreate any existing shortcuts or routines using the new app. Turn off the original app's switch and boot application setting before uninstalling it, then apply camera mute using Camsung Widget.
