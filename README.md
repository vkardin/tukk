<!-- header:start -->
<p align="center"><img src=".github/assets/banner-en.png" alt="Tukk: Shake the phone, the flashlight is on" width="100%"></p>

<p align="center">
<a href="https://github.com/vkardin/tukk/releases/latest"><img src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/button-tukk-download-en.svg" height="46" alt="Download"></a>
<a href="https://vkardin.github.io/tukk/"><img src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/button-tukk-site-en.svg" height="46" alt="Website"></a>
</p>

<p align="center">Android 8 and newer · free · MIT<br>
<b>English</b> · <a href="README.ru.md">Русский</a> · <a href="README.uk.md">Українська</a></p>
<!-- header:end -->

**Tukk** turns phone gestures into everyday actions: shake the phone for the flashlight, flip it face down to silence it, tap the back to pause music. No accounts, no data collection.

## Install

Download the APK from the [latest release](https://github.com/vkardin/tukk/releases/latest) and open it
on your phone. Android asks to allow installs from your browser or file manager the first time.
A Google Play listing is planned.
After that the app updates itself while it is closed; Android asks once to allow it.

If Play Protect blocks the install, tap **OK** and allow it for this app, or pause the scan while
you install. If the accessibility switch is greyed out ("Access denied"), open **Settings → Apps →
Tukk → ⋮ → Allow restricted settings** and turn it on again. Android applies this to every app
installed from a file.

After the first launch, open **Settings → Background work** and follow the steps for your phone,
otherwise some systems stop gestures in the background.

## Why Tukk

- **Instant.** Gestures are recognized on the phone itself, and the action runs right away.
- **Light on battery.** Only the sensors your gestures need are on, and with the screen off they are read in batches.
- **No accidental triggers.** Pocket detection, cooldowns, call and charging pauses, and a live test for every gesture.
- **Private.** No accounts, no analytics, settings stay on the phone. The network is used only to look for a new version on GitHub, and nothing is sent.

## Gestures

| Gesture | How |
| --- | --- |
| Shake | Shake the phone sharply twice |
| Chop | Two quick chopping motions, like Motorola's chop-chop |
| Back tap | Two or three taps on the back, calibrated for your phone and case |
| Face down | Turn the phone over onto its screen |
| Volume buttons | Press a volume button twice, or up and down (optional accessibility access) |

## Actions

Flashlight with adjustable strength, SOS signal, silent and vibrate modes (repeat the gesture to switch
back), sound on, play/pause, next and previous track, open any app, camera, voice recorder and screenshot.

Each gesture has its own action, sensitivity, cooldown and conditions: screen on or off, ignore in a
pocket, pause during calls or while charging, and vibration feedback with three strengths.

## More

- A Quick Settings tile and a notification with Pause and Settings buttons.
- Restarts after a reboot or an app update.
- Background work guidance for Xiaomi, Samsung, Huawei, OnePlus and other phones.
- Dark, light and system themes, and wallpaper colors on Android 12 and later.
- Ukrainian, English and Russian.

## Permissions

| Permission | Why |
| --- | --- |
| Notifications | Shows that gestures are active, with Pause and Settings buttons |
| Do Not Disturb access | Only for the silent, vibrate and sound actions |
| Accessibility (optional) | Volume button gestures, screenshots and opening apps directly; Tukk never reads screen content |

## Building from source

You need JDK 21 and the Android SDK (API 37).

```sh
git clone https://github.com/vkardin/tukk
cd tukk
./gradlew test :app:assembleDebug
```

The APK is written to `app/build/outputs/apk/debug` with the version in its name.

### Project layout

| Module | Contents |
| --- | --- |
| `app` | Activity, navigation and launcher icons |
| `core:model` | Plain Kotlin models for triggers, actions and settings |
| `core:data` | DataStore repository, with migration from earlier versions |
| `core:ui` | Theme, shared components and strings in three languages |
| `detection` | Gesture detectors in plain Kotlin, tested on recorded sensor data |
| `actions` | Flashlight, SOS, sound, media, launch and screenshot actions |
| `service` | Foreground service, accessibility service, Quick Settings tile |
| `feature:*` | Home, gesture editor and settings screens |

New gestures implement `GestureDetector`; new actions implement `Action` and are bound with
`@ActionKey`, without changes to the service.

### Sensor recordings

Debug builds can record raw sensor data for detector tests: hold the ember on the home screen,
then use the recording button in Settings. Samples are saved as `motion.csv` (accelerometer) and
`rotation.csv` (gyroscope) with `timestampNs,x,y,z` columns. Add them to
`detection/src/test/resources/recordings` to turn a real gesture into a test.

## Contributing

Bug reports and ideas are welcome in [Issues](https://github.com/vkardin/tukk/issues).
See [CONTRIBUTING.md](CONTRIBUTING.md) for how to build, test and send a pull request.

## Feedback and support

- Bugs and ideas: [GitHub Issues](https://github.com/vkardin/tukk/issues)
- The program is free. If it helps you, you can support it on [Ko-fi](https://ko-fi.com/vkardin) or [Donatello](https://donatello.to/vkardin). A star here helps too.

## License

[MIT](LICENSE) © vkardin

Tukk bundles the [Geologica](https://github.com/googlefonts/geologica) and [Onest](https://github.com/simpals/onest)
typefaces, licensed under the SIL Open Font License.

<!-- project-family:start -->
## More programs

<p><a href="https://vkardin.github.io/video-glow/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-video-glow-en.svg" alt="Video Glow: Soft light around the video, in the colours of the picture"></a><a href="https://vkardin.github.io/leveler/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-leveler-en.svg" alt="Leveler: You hear the dialogue, explosions don’t blast"></a><a href="https://vkardin.github.io/snapt/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-snapt-en.svg" alt="Snapt: A screenshot in one key, arrows right on top"></a><a href="https://vkardin.github.io/video-drift/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-video-drift-en.svg" alt="Video Drift: Video in a small window above everything else"></a><a href="https://vkardin.github.io/koly/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-koly-en.svg" alt="Коли Є: When the power goes off, and when it is back"></a><a href="https://vkardin.github.io/porih/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-porih-en.svg" alt="Поріг: A courier’s route right to the door, with the intercom code"></a><a href="https://vkardin.github.io/blackoutmode/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-blackoutmode-en.svg" alt="BlackoutMode: Your laptop lasts until the power is back"></a><a href="https://vkardin.github.io/klokko/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-klokko-en.svg" alt="Klokko: A calm clock while your phone charges"></a><a href="https://vkardin.github.io/uni-homebot/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-uni-homebot-en.svg" alt="UNI: Your home server answers in Telegram"></a></p>

<p align="center"><a href="https://vkardin.github.io/">All programs</a> · <a href="https://github.com/vkardin">github.com/vkardin</a></p>
<!-- project-family:end -->
