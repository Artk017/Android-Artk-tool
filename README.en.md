# Android Artk Tool

An LSPosed module for ColorOS / OPlus devices (OPPO, OnePlus, and Realme). The Android app provides module settings and system/app hooks; the `hooklab` directory contains tools for APK analysis and host version compatibility work.

## Current build

- Version: `0.6.0` (versionCode `16`)
- Minimum Android version: Android 12 (API 31)
- Build stack: AGP 9.5.3, Kotlin Compose plugin 2.4.20, compileSdk 37.1
- Runtime: LSPosed with libxposed API 102

See the [Chinese project overview](README.md) for screenshots and feature details. The [project structure and maintenance guide](docs/PROJECT_GUIDE.md) describes module responsibilities, data flow, and common commands.

## Build

Install JDK 21 and Android SDK components required by the Gradle build, then run from the repository root:

```powershell
./gradlew.bat :app:assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/`. Install and enable the module in LSPosed, then select the target packages in its scope. Hook behavior must be checked on the target OS and app versions; a successful build does not confirm that a host method still matches.

## APK analysis tools

The Python tools under `hooklab` use the standard library. Start with:

```powershell
python hooklab/adapt.py help
```

Use `hooklab/tools/version_db_tool.py` to inspect or export compatibility records. Follow [`hooklab/CONTRIBUTING.md`](hooklab/CONTRIBUTING.md) when adding host version results.

## Compatibility

The project targets ColorOS / OPlus behavior and is validated against specific device and host app versions. Individual hooks can stop matching after system or app updates. Review the compatibility data under `data/compat` and validate the target hook in LSPosed before relying on it.
