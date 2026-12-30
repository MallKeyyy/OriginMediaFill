# OriginMediaFill

Full-bleed album art for the OriginOS media player.

OriginMediaFill is an LSPosed module that fills the Control Center media tile with the current cover art, in place of the small thumbnail.

<!-- Add a screenshot here, for example: ![Control Center tile](screenshots/control-center.png) -->

## Features

- Cover art fills the whole 2x2 media tile
- Works with Spotify and other music apps, YouTube, and browsers
- Uses a higher-resolution cover from the media session when a matching one is available
- Trims the black bars from 4:3 video thumbnails
- Option to hide the original small thumbnail
- Smooth crossfade between tracks
- Adjustable dark overlay, background blur and corner radius
- Settings app with live preview in English, Vietnamese and Russian

## Requirements

- A vivo or iQOO phone running OriginOS
- Android 12 or newer
- Root access (for example KernelSU or Magisk)
- LSPosed

## Installation

1. Download the latest APK from **Releases** and install it.
2. Open LSPosed and enable **OriginMediaFill**.
3. In the module scope, select **SystemUI** (`com.android.systemui`). If `com.vivo.systemuiplugin` is listed, select it too.
4. Restart SystemUI (there is a button in the app) or reboot.
5. Play something and open Control Center.

## Troubleshooting

**The tile still shows the small thumbnail**

- Check that the module is enabled and the scope is correct, then restart SystemUI.
- Turn on **LSPosed Debug Logs** in the app, reproduce the problem, and attach the log to your issue.

**The cover looks soft**

The quality depends on the picture the playing app provides. Video apps and browsers often send a smaller thumbnail than music apps do.

## Reporting issues

Please include:

- Phone model and OriginOS version
- The app you were playing from
- A screenshot of Control Center
- The LSPosed log

## Disclaimer

This module changes SystemUI at runtime. An OriginOS update may break it. Use it at your own risk. This project is not affiliated with vivo or iQOO.

## Credits

Built with help from Gemini and Claude.
