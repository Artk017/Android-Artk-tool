# Android Artk Tool

An LSPosed module for **ColorOS / OPlus** devices (OPPO, OnePlus, Realme).
Requires a rooted device with LSPosed installed. Current version: **0.7.3**.

![Interface preview](docs/preview-en.png)

## What it does

Feature switches are grouped by system UI and by app — status bar, control center, charging display,
volume, installer and launcher, plus App Market, Browser, Weather, Telegram, Fanqie Novel, Gallery,
QQ and WeChat. Typical capabilities:

- Remove in-app ads, recommendation cards and splash promotions
- Skip install confirmation dialogs and show detailed APK information
- Show the current percentage on control center and volume sliders
- Block WeChat message recall while keeping the recall notice
- Save QQ favorite emoticons to the gallery, from long-press or the manage page
- Remove the countdown before permanent deletion in Gallery

Turning a switch off stops its hook immediately. Some features take effect after restarting the
corresponding app; the built-in Feature Test and Restart Scope tools handle the check and restart.

## Interface and settings

The settings UI follows COUI style and supports light / dark mode, six accent styles,
Simplified Chinese, Traditional Chinese and English, plus adjustable page transition duration.
Swipe left or right between tabs, with no wrap-around at either end.
Config Management exports and imports all switches and appearance settings.

## Before you start

- Root access and LSPosed are required. Root authorization is only requested when you explicitly
  tap the check button in the app.
- Enable the module in LSPosed and **select the corresponding scopes**. Features for Gallery,
  QQ and WeChat need their scopes selected and the app restarted, otherwise they will not work.
- Individual hooks may need re-adapting after a system or app update.

## Download and updates

| Platform | URL |
|---|---|
| GitHub | https://github.com/Artk017/Android-Artk-tool |
| Gitee (China) | https://gitee.com/artk01337/android-artk-tool |

Settings → Check for updates queries both platforms and notifies you when either has a newer release.

## Disclaimer

For personal device customization only. Changing system process behavior carries risk;
evaluate it yourself and keep a way to roll back.
