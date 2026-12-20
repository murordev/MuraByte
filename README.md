# MuraByte-pixel

**One-tap temporary root for Google Pixel** — a Material You app that bundles the **TimerRoot exploit (CVE-2026-98260)**, **Shizuku**, and **KernelSU** into a single APK.

<p align="center">
  <img src="screenshots/icon_preview.png" width="140" alt="MuraByte-pixel logo">
</p>

**Developer:** [@murordev](https://t.me/muror_dev) · **Telegram channel:** [t.me/muror_dev](https://t.me/muror_dev)

---

## Features

- **Single `Root` button** that walks the whole chain step by step:
  1. checks for the bundled **Shizuku** and **KernelSU Manager** and offers to install them if missing;
  2. connects to Shizuku and runs the **CVE-2026-98260** exploit (posix-cpu-timers UAF);
  3. automatically late-loads KernelSU (`ksud late-load --kmi android14-6.1`);
  4. once root and KernelSU are active, the button becomes **`Open KernelSU`**.
- **Everything is bundled in the APK:** the `timer` exploit binary, 178 kernel profiles, Shizuku v13.6.0, and KernelSU Manager v3.3.2 — no downloads needed.
- **Material You (Material 3) UI:** dynamic colors, tonal cards, and the **Material 3 Expressive wavy progress indicator** (Android 16/17 style) replacing the button while the exploit runs.
- **Logo:** a cat holding a wrench (adaptive launcher icon + in-app header).
- **Minimum Android version:** Android 16 (API 36), arm64-v8a.
- **No bootloader unlock and no partition writes** — root is temporary and disappears after a reboot.

## Screenshots

| Main screen | Loading KernelSU |
|---|---|
| ![app](screenshots/app.png) | ![progress](screenshots/progress2.png) |

## Installation

1. Download the ready APK: [`MuraByte-pixel-v1.0.apk`](MuraByte-pixel-v1.0.apk) (or build it yourself, see below).
2. Install it on a Pixel running Android 16+.
3. Open the app and tap **Root**:
   - if Shizuku is not installed yet, the app opens the installer for the bundled Shizuku; after installing, tap **Root** again;
   - if KernelSU Manager is missing, install the bundled KernelSU the same way;
   - start Shizuku (via wireless debugging or ADB: `adb shell <nativeLibraryDir>/libshizuku.so`) and grant access;
   - confirm **Root** in the dialog — the rest runs automatically.
4. Wait for the wavy progress bar to finish and for the status to show **Jailbreak mode**. The button will become **Open KernelSU**.

Verify root: `adb shell su -c id` → `uid=0(root) ... context=u:r:ksu:s0`.

> ⚠️ Root is **temporary**: a reboot unloads the KernelSU module and removes root. Just run the chain again after rebooting. After success, the `timer fake` process intentionally parks while holding the forged-cred page — **do not kill it manually**; reboot to clean up.
>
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
# sign:
zipalign -p -f 4 app/build/outputs/apk/release/app-release-unsigned.apk app-release-aligned.apk
apksigner sign --ks your.keystore --out MuraByte-pixel-v1.0.apk app-release-aligned.apk
```

The `timer` exploit is built from `p7a/timer_p7a.c` with the Android NDK (aarch64, static):

```bash
aarch64-linux-android21-clang -O2 -ffunction-sections -fdata-sections \
  -Wl,--gc-sections -g -static -pthread -o app/src/main/assets/timer p7a/timer_p7a.c
```

## Project layout

- `app/` — Android application (Java, Material 3, no Kotlin/Compose)
- `p7a/timer_p7a.c` — TimerRoot exploit source (CVE-2026-98260)
- `conf/` — 178 HOCON kernel profiles (symbol addresses, struct layouts, slab parameters)
- `artwork/` — source logo and generated icons
- `screenshots/` — app screenshots

## Credits

- **TimerRoot / CVE-2026-98260 exploit** — [chillets-laboratory](https://github.com/MVN123123123123123/chillets-laboratory) (by MVN123123123123123 and contributors)
- **KernelSU** — [tiann/KernelSU](https://github.com/tiann/KernelSU) and contributors
- **Shizuku** — [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku)
- **MuraByte-pixel** — packaging, Material You design, bundled managers, logo, and fixes by **@murordev**

## License

Licensed under **MITNC-1.0 (MIT + NO CLAUDE License)** — see [LICENSE](LICENSE).
Based on [the-shop/mitnc](https://github.com/the-shop/mitnc). Copyright © 2026 murordev.

This project is intended for research and use on your own devices.
