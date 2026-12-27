# Auto Clicker Pro 2027

Native Android auto clicker: Kotlin, Jetpack Compose, Material 3, MVVM.
minSdk 24, compileSdk 36, targetSdk 36. No backend and no analytics.

## Get the APK

Every push to `main` runs the **Build APK** workflow. Open the latest run in the
[Actions tab](../../actions/workflows/android.yml) while signed in to GitHub, then
download `auto-clicker-debug-<number>.apk` from **Artifacts**.

## Signing

`app/debug.keystore` is a public test key used only for debug builds
(`com.autoclickerpro2027.app.debug`), so a new test build installs over the old one.
Release keys must never be committed.
