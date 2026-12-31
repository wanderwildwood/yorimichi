<img src="screenshots/icon-512.png" width="96" alt="">

# Detour

Press once and get somewhere to walk to, picked from random points around where you stand. For the [Mudita Kompakt](https://mudita.com/products/kompakt/) and other E Ink devices with Android 12 or later.

| | | | |
|---|---|---|---|
| ![Before setting off](screenshots/1-start.png) | ![Somewhere to go](screenshots/2-go.png) | ![Settings](screenshots/3-settings.png) | ![Dark mode](screenshots/4-dark.png) |

## Features

- **A place to walk to:** where random points fell thickest, or thinnest if you prefer.
- **Simple directions:** an arrow, a distance and the way in words; the coordinate is one press away.
- **Your map app:** one press hands the coordinate to it.
- **Honest results:** it says how unusual the patch really was, often not very.
- **Location check:** it shows how good and how old your position is.
- **Your distance:** ¼ mile to 5 miles, or 500 m to 10 km.

Everything it does, in detail: [the guide](docs/GUIDE.md).

## Good to know

- There is no map inside the app; use your own map app for that.
- It needs precise location.

## Install

Download [yorimichi.apk](https://github.com/wanderwildwood/yorimichi/releases/latest/download/yorimichi.apk) and open it on the phone. For updates, use [InkWell](https://github.com/kongeskog/inkwell) or [Obtainium](https://github.com/ImranR98/Obtainium).

## Privacy

It has no internet permission, so your location cannot be sent by the app. There are no ads and no tracking. Only your last position is kept, and a map app gets the destination only when you press the button. The full list is in the [privacy policy](PRIVACY.md).

## Building

```
./gradlew assembleRelease
```

Without a signing key of your own in `signing/`, the APK comes out unsigned.

## Credits and license

Not a fork. The method comes from [OpenRando](https://github.com/realjck/OpenRando) (MIT), [pyrandonaut](https://github.com/openrandonaut/pyrandonaut) (GPL-3.0-or-later) and [LibreRandonaut](https://github.com/librerandonaut/librerandonaut) (GPL-3.0-only); none of their code is here. Randonautica is its direct ancestor. Interface with Mudita's [MMD](https://github.com/mudita/MMD), icons from [Material Symbols](https://fonts.google.com/icons) (Apache 2.0). The story behind the idea, from the 1921 Paris Dadaists on, is in [the guide](docs/GUIDE.md#a-hundred-years-of-this).

[GPL-3.0-only](LICENSE). Questions and ideas: [Discord](https://discord.gg/UMW8yJg7dQ).
