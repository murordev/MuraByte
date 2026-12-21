<div align="center">
  <img src="artwork/icon_preview.png" width="140" alt="MuraByte-pixel logo">

# MuraByte-pixel

**One-tap temporary root for Google Pixel** — a Material You app that bundles the **CVE-2026-98260** exploit, **Shizuku**, and **KernelSU** into a single APK.

![Android 16+](https://img.shields.io/badge/Android-16%2B%20%C2%B7%20API%2036-3DDC84?logo=android&logoColor=white)
![arm64-v8a](https://img.shields.io/badge/ABI-arm64--v8a-5E5CE6)
![Material You](https://img.shields.io/badge/UI-Material%20You-6750A4)
![Release](https://img.shields.io/github/v/release/murordev/MuraByte-pixel?label=release&color=2ea44f)
![License](https://img.shields.io/badge/license-MITNC--1.0-blue)

**Developer:** [@murordev](https://t.me/murordev) · **Telegram:** [t.me/murordev](https://t.me/murordev) · **GitHub:** [murordev](https://github.com/murordev)

</div>

---

## Overview

**MuraByte-pixel** (launcher label: **MuraByte**) turns the whole temporary-root workflow into a single action. It checks for the bundled Shizuku and KernelSU Manager, runs the CVE-2026-98260 exploit, and late-loads KernelSU without a PC.

- **One button, full chain:** `Root` → wavy progress indicator → `Open KernelSU`.
- **Everything bundled in the APK:** the `timer` exploit binary, 178 kernel profiles, Shizuku v13.6.0, and KernelSU Manager v3.3.2 — nothing is downloaded at runtime.
- **Material You (Material 3):** dynamic colors, tonal cards, and the official Material 3 Expressive wavy progress indicator while the exploit runs.
- **Logo:** a cat holding a wrench — adaptive launcher icon and in-app header.
- **No bootloader unlock and no partition writes:** root is temporary and disappears after a reboot.
- **Minimum Android version:** Android 16 (API 36), arm64-v8a.

## Screenshots

| Home — root active | Log |
| :---: | :---: |
| <img src="screenshots/home.png" width="330" alt="Home screen with Jailbreak mode active"> | <img src="screenshots/log.png" width="330" alt="App and shell service log"> |

## Installation

1. Download the latest APK from [**GitHub Releases**](https://github.com/murordev/MuraByte-pixel/releases/latest) — direct link: [`MuraByte-pixel-v1.0.0.apk`](https://github.com/murordev/MuraByte-pixel/releases/download/v1.0.0/MuraByte-pixel-v1.0.0.apk). Binaries are distributed only through Releases and are not committed to the source tree.
2. Install it on a Google Pixel running Android 16 or newer.
3. Open the app and tap **Root**:
   - if Shizuku is not installed yet, the app opens the installer for the bundled Shizuku; after installing, tap **Root** again;
   - if KernelSU Manager is missing, install the bundled KernelSU the same way;
   - start Shizuku (via wireless debugging, or over ADB: `adb shell <nativeLibraryDir>/libshizuku.so`) and grant access;
   - confirm **Root** in the dialog — the rest runs automatically.
4. Wait for the wavy progress bar to finish and for the status to show **Jailbreak mode**. The button will turn into **Open KernelSU**.

Verify root:

```bash
adb shell su -c id
# uid=0(root) gid=0(root) groups=0(root) context=u:r:ksu:s0
```

> ⚠️ **Temporary root:** a reboot unloads the KernelSU module and removes root. Run the chain again after rebooting. After success, the `timer fake` process intentionally parks while holding the forged-cred page — **do not kill it manually**; reboot to clean up.

> ⚠️ The exploit can cause a kernel panic and reboot. Use it only on devices you own.

## Tested device

- **Google Pixel 6 Pro (`raven`)**, Android 17, build `CP3A.261005.002.A1`, SPL 2026-10-05
- Kernel: `6.1.162-android14-11-g9dd05ae3a1de-ab16261587`, 4K pages
- Result: `uid=0(root)`, context `u:r:ksu:s0`, KernelSU LKM loaded, SELinux Permissive

The kernel profile `conf/6.1.162-android14-11-g9dd05ae3a1de-ab16261587.conf` matches every Pixel running this kernel (Pixel 6/6 Pro/6a/7/7 Pro/7a/8/8 Pro/9, etc. — see `conf/`).

## Building

Requirements: JDK 17, Android SDK Platform 36, Build-Tools 36, Gradle 8.9+.

```bash
export JAVA_HOME=/path/to/jdk17
export ANDROID_HOME=/path/to/android-sdk
gradle assembleRelease

# align and sign:
zipalign -p -f 4 app/build/outputs/apk/release/app-release-unsigned.apk app-release-aligned.apk
apksigner sign --ks your.keystore --out MuraByte-pixel-v1.0.0.apk app-release-aligned.apk
```

The `timer` exploit is built from `p7a/timer_p7a.c` with the Android NDK (aarch64, static):

```bash
aarch64-linux-android21-clang -O2 -ffunction-sections -fdata-sections \
  -Wl,--gc-sections -g -static -pthread -o app/src/main/assets/timer p7a/timer_p7a.c
```

## Project layout

- `app/` — Android application (Java, Material 3, no Kotlin/Compose)
- `p7a/timer_p7a.c` — CVE-2026-98260 exploit source
- `conf/` — 178 HOCON kernel profiles (symbol addresses, struct layouts, slab parameters)
- `artwork/` — source logo and generated icons
- `screenshots/` — current app screenshots

## Credits

- **KernelSU** — [tiann/KernelSU](https://github.com/tiann/KernelSU) and contributors
- **Shizuku** — [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku)
- **CVE-2026-98260** — posix-cpu-timers UAF exploit research and kernel profiles used by this project
- **MuraByte-pixel** — packaging, Material You design, bundled managers, logo, and fixes by [@murordev](https://t.me/murordev)

## License

Licensed under **MITNC-1.0 (MIT + NO CLAUDE License)** — see [LICENSE](LICENSE).
Based on [the-shop/mitnc](https://github.com/the-shop/mitnc). Copyright © 2026 murordev.

This project is intended for security research and use on your own devices only.
