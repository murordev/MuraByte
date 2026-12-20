# MuraByte-pixel

**Temporary root для Google Pixel в одну кнопку** — Material You приложение, которое объединяет эксплойт **TimerRoot (CVE-2026-98260)**, **Shizuku** и **KernelSU** в один APK.

<p align="center">
  <img src="screenshots/icon_preview.png" width="140" alt="MuraByte-pixel logo">
</p>

**Разработчик:** [@murordev](https://t.me/muror_dev) · **Telegram-канал:** [t.me/muror_dev](https://t.me/muror_dev)

---

## Возможности

- **Одна кнопка `Root`** — запускает всю цепочку по шагам:
  1. проверяет и при необходимости предлагает установить вшитые **Shizuku** и **KernelSU Manager**;
  2. подключается к Shizuku и запускает эксплойт **CVE-2026-98260** (posix-cpu-timers UAF);
  3. автоматически загружает KernelSU (`ksud late-load --kmi android14-6.1`);
  4. после успеха кнопка превращается в **`Open KernelSU`**.
- **Всё вшито в APK:** эксплойт `timer`, 178 профилей ядер, Shizuku v13.6.0, KernelSU Manager v3.3.2 — ничего не нужно скачивать.
- **Material You (Material 3)** интерфейс: динамические цвета, тональные карточки, волнистая шкала загрузки **Material 3 Expressive** (как в Android 16/17) на месте кнопки во время работы.
- **Логотип** — кот с гаечным ключом (adaptive icon + шапка приложения).
- **Минимальная версия:** Android 16 (API 36), arm64-v8a.
- **Без разблокировки загрузчика** и без записи в разделы — рут временный, до перезагрузки.

## Скриншоты

| Главный экран | Загрузка KernelSU |
|---|---|
| ![app](screenshots/app.png) | ![progress](screenshots/progress2.png) |

## Установка

1. Скачай готовый APK: [`MuraByte-pixel-v1.0.apk`](MuraByte-pixel-v1.0.apk) (или собери сам, см. ниже).
2. Установи на Pixel (Android 16+).
3. Открой приложение и нажми **Root**:
   - если Shizuku ещё не установлен — приложение откроет установщик вшитого Shizuku; после установки нажми **Root** ещё раз;
   - если KernelSU Manager не установлен — аналогично установи вшитый KernelSU;
   - запусти Shizuku (через беспроводную отладку или ADB: `adb shell <nativeLibraryDir>/libshizuku.so`) и разреши доступ;
   - подтверди **Root** в диалоге — дальше всё автоматически.
4. Дождись окончания шкалы загрузки и статуса **Jailbreak mode**. Кнопка станет **Open KernelSU**.

Проверить рут: `adb shell su -c id` → `uid=0(root) ... context=u:r:ksu:s0`.

> ⚠️ Рут **временный**: перезагрузка выгружает модуль KernelSU и удаляет root. После перезагрузки просто повтори цепочку. Процесс `timer fake` после успеха штатно «паркуется» и держит страницу с подменённым cred — **не убивай его вручную**, для очистки используй перезагрузку.
>
> ⚠️ Эксплойт может привести к kernel panic и перезагрузке. Используй только на своих устройствах.

## Проверенное устройство

- **Google Pixel 6 Pro (`raven`)**, Android 17, сборка `CP3A.261005.002.A1`, SPL 2026-10-05
- Ядро: `6.1.162-android14-11-g9dd05ae3a1de-ab16261587`, 4K страницы
- Результат: `uid=0(root) Context: u:r:ksu:s0`, KernelSU LKM загружен, SELinux Permissive

Профиль ядра `conf/6.1.162-android14-11-g9dd05ae3a1de-ab16261587.conf` подходит для всех Pixel на этом ядре (Pixel 6/6 Pro/6a/7/7 Pro/7a/8/8 Pro/9 и т.д. — см. `conf/`).

## Сборка

Требования: JDK 17, Android SDK Platform 36, Build-Tools 36, Gradle 8.9+.

```bash
export JAVA_HOME=/path/to/jdk17
export ANDROID_HOME=/path/to/android-sdk
gradle assembleRelease
# подписать:
zipalign -p -f 4 app/build/outputs/apk/release/app-release-unsigned.apk app-release-aligned.apk
apksigner sign --ks your.keystore --out MuraByte-pixel-v1.0.apk app-release-aligned.apk
```

Эксплойт `timer` собирается из `p7a/timer_p7a.c` (Android NDK, aarch64, static):

```bash
aarch64-linux-android21-clang -O2 -ffunction-sections -fdata-sections \
  -Wl,--gc-sections -g -static -pthread -o app/src/main/assets/timer p7a/timer_p7a.c
```

## Структура

- `app/` — Android-приложение (Java, Material 3, без Kotlin/Compose)
- `p7a/timer_p7a.c` — исходник эксплойта TimerRoot (CVE-2026-98260)
- `conf/` — 178 HOCON-профилей ядер (адреса символов, layout структур, slab-параметры)
- `artwork/` — исходный логотип и сгенерированные иконки
- `screenshots/` — скриншоты приложения

## Благодарности и лицензия

- Эксплойт **TimerRoot / CVE-2026-98260** — [chillets-laboratory](https://github.com/MVN123123123123123/chillets-laboratory) (автор MVN123123123123123 и контрибьюторы)
- **KernelSU** — [tiann/KernelSU](https://github.com/tiann/KernelSU) и контрибьюторы
- **Shizuku** — [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku)
- **MuraByte-pixel** — упаковка, дизайн Material You, вшитые менеджеры, логотип и доработки: **@murordev**

Лицензия: **MIT** (см. [LICENSE](LICENSE), оригинальный copyright © 2026 kpgc10kai).

Проект создан для исследования и использования на собственных устройствах.
