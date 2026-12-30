<div align="center">
  <img src="artwork/icon_preview.png" width="140" alt="MuraByte logo">

# MuraByte

**One-tap temporary root for Google Pixel and other supported Android devices** — a Material You app that bundles the **CVE-2026-98260** exploit, **Shizuku**, and **KernelSU** into a single APK.

![Android 16+](https://img.shields.io/badge/Android-16%2B%20%C2%B7%20API%2036-3DDC84?logo=android&logoColor=white)
![arm64-v8a](https://img.shields.io/badge/ABI-arm64--v8a-5E5CE6)
![Material You](https://img.shields.io/badge/UI-Material%20You-6750A4)
![Release](https://img.shields.io/github/v/release/murordev/MuraByte?label=release&color=2ea44f)
![License](https://img.shields.io/badge/license-MITNC--1.0-blue)

**Developer:** [@murordev](https://t.me/murordev) · **Telegram:** [t.me/murordev](https://t.me/murordev) · **GitHub:** [murordev](https://github.com/murordev)

</div>

---

## Overview

**MuraByte** turns the whole temporary-root workflow into a single action. It checks for the bundled Shizuku and KernelSU Manager, runs the CVE-2026-98260 exploit, and late-loads KernelSU without a PC.

- **One button, full chain:** `Root` → `Open KernelSU`.
- **Everything bundled in the APK:** the `timer` exploit binary, 220 kernel profiles, Shizuku v13.6.0, and KernelSU Manager v3.3.2 — nothing is downloaded at runtime.
- **Material You (Material 3):** dynamic colors, tonal cards, and the official Material 3 Expressive wavy progress indicator while the exploit runs.
- **No bootloader unlock and no partition writes:** root is temporary and disappears after a reboot.

## Supported devices

Profiles are matched automatically by exact kernel release (`uname -r`) and page size; dirty builds and Samsung profiles also check the device identity. The bundled 220 profiles cover kernels for:

- **Google Pixel** — Pixel 6 / 6 Pro / 6a, 7 / 7 Pro / 7a, 8 / 8 Pro / 8a, 9 / 9 Pro / 9 Pro XL / 9a / 10a, 10 / 10 Pro / 10 Pro XL / 10 Pro Fold, 11 / 11 Pro / 11 Pro XL / 11 Pro Fold.
- **Samsung Galaxy** — S24 / S24+ / S24 Ultra / S24 FE, S25 / S25+ / S25 Ultra / S25 Edge / S25 FE, S26 / S26 Edge / S26 Ultra / S26 FE, Galaxy Tab A9+ 5G, and Galaxy A06 / A07 / A15 / A16 / A17 / A24 / A25 / A26 / A27 / A34 / A36 / A37 / A55 / A56 / A57 (Samsung mode).
- **OnePlus** — 12, 13, 13R, 16, Ace 3 Pro, Ace 5, Nord 4 / Nord 5, Nord CE 4 Lite, Nord CE 6 / CE 6 Lite, Turbo 6V / 6X / 6X Pro.
- **OPPO** — Find X7 / X7 Ultra, Find X8 / X8s / X8 Ultra, Find X9 / X9 Pro / X9 Ultra, Find X10 E, Reno14 / Reno15 / Reno16 / Reno17 series, K14 / K15, A6 / A6 Pro / A7, Pad mini.
- **realme** — GT5 Pro, GT6, Neo7 / GT Neo7, 16 Pro, P4s / P4x, Narzo 90x.
- **Xiaomi / Redmi / POCO** — Xiaomi 14T, 14 Ultra, 15 / 15 Pro / 15T Pro, 15S Pro, 17 Pro / 17 Pro Max, 18 Pro / 18 Pro Max / 18 Fold, MIX Fold 4, Pad 9 Pro Max; Redmi K70E / K80 / K90 Max / K100 Pro, Note 15 / Note 17 series, 13C / 15 / 15C / A4, A5 / A7; POCO C65 / C71 / C75 / C81x / F7 Pro / F9 Pro / M7 Plus / X6 Pro.
- **Nothing** — Phone (2a) (`Pacman`), Phone (3a) / Phone (3a) Pro (`Asteroids`).
- **vivo / iQOO** — vivo T4x 5G, iQOO Z10x 5G, X200 / X200 Pro / X200 Pro mini / X200s / X200 Ultra, X300 FE, X Fold5, S50 / S60, Y500 / Y600 series; iQOO 12, 13, 15R.
- **HONOR** — Magic V5, MagicPad 4, GT Pro.
- **Meizu** — 21 Pro, 22.

Exact per-build coverage is in `conf/`. A few kernels whose factory config cannot run the exploit (5.10/5.15 and one 6.18 build, including the vivo Y300 5G) are kept in `conf/unsupported/` and are not shipped in the APK. If your kernel is missing, you can import a matching profile in the app.

## Screenshots

| Home — root active | Log |
| :---: | :---: |
| <img src="screenshots/home.png" width="330" alt="Home screen with Jailbreak mode active"> | <img src="screenshots/log.png" width="330" alt="App and shell service log"> |

## Installation

1. Download the latest APK from [**GitHub Releases**](https://github.com/murordev/MuraByte/releases/latest) — direct link: [`MuraByte-v1.0.11.apk`](https://github.com/murordev/MuraByte/releases/download/v1.0.11/MuraByte-v1.0.11.apk). Binaries are distributed only through Releases and are not committed to the source tree.
2. Install it on a supported Android device running Android 16 or newer (see [Supported devices](#supported-devices)).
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

## Tested devices

- **Google Pixel 6 (`oriole`)** and **Pixel 6 Pro (`raven`)**, Android 17, build `CP3A.261005.002.A1`, SPL 2026-10-05
  - Kernel: `6.1.162-android14-11-g9dd05ae3a1de-ab16261587`, 4K pages
  - Result: `uid=0(root)`, context `u:r:ksu:s0`, KernelSU LKM loaded, SELinux Permissive
- **Redmi A5 (`serenity`)**, Android 17
  - Kernel: `6.18.21-android17-5-gf8ee977e062b-ab16100350-4k`, 4K pages
  - Result: root chain completed on hardware after the v1.0.3 KASLR-slide fix

The Pixel kernel profile `conf/6.1.162-android14-11-g9dd05ae3a1de-ab16261587.conf` matches every Pixel running this kernel (Pixel 6/6 Pro/6a/7/7 Pro/7a/8/8 Pro/9, etc. — see `conf/`). The Redmi A5 uses `conf/6.18.21-android17-5-gf8ee977e062b-ab16100350-4k.conf`.

## Building

Requirements: JDK 17, Android SDK Platform 36, Build-Tools 36, Gradle 8.9+.

```bash
export JAVA_HOME=/path/to/jdk17
export ANDROID_HOME=/path/to/android-sdk
gradle assembleRelease

# align and sign:
zipalign -p -f 4 app/build/outputs/apk/release/app-release-unsigned.apk app-release-aligned.apk
apksigner sign --ks your.keystore --out MuraByte-v1.0.11.apk app-release-aligned.apk
```

The `timer` exploit is built from `p7a/timer_p7a.c` with the Android NDK (aarch64, static):

```bash
aarch64-linux-android21-clang -O2 -ffunction-sections -fdata-sections \
  -Wl,--gc-sections -g -static -pthread -o app/src/main/assets/timer p7a/timer_p7a.c
```

## Project layout

- `app/` — Android application (Java, Material 3, no Kotlin/Compose)
- `p7a/timer_p7a.c` — CVE-2026-98260 exploit source
- `conf/` — 220 HOCON kernel profiles (symbol addresses, struct layouts, slab parameters)
- `artwork/` — source logo and generated icons
- `screenshots/` — current app screenshots

## Credits

- **KernelSU** — [tiann/KernelSU](https://github.com/tiann/KernelSU) and contributors
- **Shizuku** — [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku)
- **CVE-2026-98260** — posix-cpu-timers UAF exploit research and kernel profiles used by this project
- **MuraByte** — packaging, Material You design, bundled managers, logo, and fixes by [@murordev](https://t.me/murordev)

## License

Licensed under **MITNC-1.0 (MIT + NO CLAUDE License)** — see [LICENSE](LICENSE).
Based on [the-shop/mitnc](https://github.com/the-shop/mitnc). Copyright © 2026 murordev.

This project is intended for security research and use on your own devices only.
