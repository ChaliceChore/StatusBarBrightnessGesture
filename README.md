# Status Bar Brightness Gesture

An LSPosed module that lets you swipe horizontally on the status bar to control screen brightness — works with the notification shade open or closed, and on the lockscreen.

> **This is a maintained fork** of [mbatthew/StatusBarBrightnessGesture](https://github.com/mbatthew/StatusBarBrightnessGesture), which has had no activity since March 2026. Every change here was first offered upstream as a pull request ([#5–#15](https://github.com/mbatthew/StatusBarBrightnessGesture/pulls)); this fork exists so they can reach users in the meantime. All credit for the original module goes to its author.

## What's different from the original

- **Works on Android 17**, where SystemUI's status bar moved to Jetpack Compose and the original gesture stopped responding entirely
- **The notification shade no longer drops open** after a brightness swipe
- **Relative adjustment** (optional) — nudge brightness from its current level instead of jumping to where you touch
- **Lockscreen use can be turned off**
- Launcher icon visible in light mode, dark status bar icons in the app's light theme
- Indicator no longer vanishes mid-gesture or jitters sideways around 10%
- Follows rotation and the system's changing brightness ceiling
- The settings broadcast is protected by a signature permission
- **APK is 45 KB instead of 11 MB**

## Requirements

- **Android 13 or higher** (the original README said 12, but the app has always required API 33)
- A rooted device — [Magisk](https://github.com/topjohnwu/Magisk), [KernelSU](https://github.com/tiann/KernelSU) or similar
- [LSPosed](https://github.com/LSPosed/LSPosed) or a compatible Xposed framework

## Installation

1. Install the APK from this fork's [Releases](../../releases) page
2. Open LSPosed → Modules → enable **Status Bar Brightness Gesture**
3. Set the scope to **System UI**
4. Reboot (or restart System UI)
5. Open the app and configure your preferences

### Coming from the original author's release?

This fork's releases are signed with a different key, so Android will refuse to install them over the original. **Uninstall the original first.** That resets the app's toggles and the ADB grant below, and you will need to enable the module in LSPosed again — a one-time cost. Updates within this fork install normally.

Release signing certificate, SHA-256:
`B0:F4:78:D8:37:FF:40:91:51:6F:FA:0D:CA:DC:49:C3:80:95:96:B7:02:81:70:28:3B:B8:94:D4:7E:3B:8C:E6`

### One-time ADB setup (required for toggle persistence across reboots)

Connect your device via ADB and run:
```
adb shell pm grant dev.module.statusbarbrightnessgesture android.permission.WRITE_SECURE_SETTINGS
```
This only needs to be run once after a fresh install. It survives reboots and app updates.

## Usage

- **Swipe right** on the status bar to increase brightness
- **Swipe left** on the status bar to decrease brightness
- Works with the notification shade open or closed
- Works on the lockscreen, unless turned off in settings
- The brightness indicator follows your wallpaper accent colour

## Settings

Open the app to configure:
- **Enable gesture** — turn the swipe gesture on or off
- **Show brightness indicator** — show or hide the brightness % overlay while swiping
- **Use relative adjustment** — off: brightness follows the absolute position of your finger. On: a swipe nudges brightness up or down from where it already is
- **Allow on the lockscreen** — whether the gesture works while the device is locked

## Compatibility

Works on most AOSP-based Android 13+ ROMs including:
- Pixel stock (GrapheneOS, CalyxOS)
- LineageOS and derivatives (crDroid, EvolutionX, DerpFest, etc.)

May not work on heavily customised ROMs such as Samsung OneUI or Xiaomi HyperOS, as these replace the standard status bar classes.

## Tested on

- Pixel 8a (akita), stock Android 17, KernelSU Next, LSPosed — this fork
- Pixel 6 (Oriole), DerpFest 16.2, Android 16, LSPosed v1.11.0 — original author

The fixes in this fork were developed partly on Android 16 and partly on Android 17. On Android 16 and earlier the module uses the original touch hooks, so it should behave there as it always has — but the release build itself has so far been tested on Android 17 only. Reports from other devices are welcome.

## License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details. The original copyright notice is retained.
