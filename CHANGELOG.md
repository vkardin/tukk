# Changelog

## 1.3.0

- Updates work the same way in all the apps now. A new version installs itself while the app is closed, on any network. Android asks once to allow it.
- Where the phone wants a confirmation (Xiaomi, Redmi and POCO with MIUI or HyperOS, Android 11 and older), a notification tells about the new version and leads to it.
- After an update started by hand a notification leads back to the app.

## 1.2.1

- A gesture you add works at once if it needs no extra access. Before, it stayed off until you switched it on.

## 1.2.0

- Tukk updates itself. A new version is offered when the app opens, and Settings has a check button and automatic updates: over Wi-Fi, while the app is closed. On Xiaomi, Redmi and POCO the system asks to confirm.
- For this the app now has network access. It is used only to look for a new version on GitHub and download it; nothing is sent.

## 1.1.0

- New look. The main block shows what Tukk feels: the live movement of the phone and the line a shake has to cross. When a gesture fires, it flashes.
- Each gesture has a drawing of what to do with the phone.
- Larger type, no boxes inside boxes, calmer settings.

## 1.0.0

- First public release. Gestures, actions and settings are the same as in 0.4.0.
- Releases are signed with a permanent key, so later versions install over this one without removing the app.

## 0.4.0

- Flashlight and SOS now use the default torch strength instead of the lowest level on Android 13 and later.
- SOS keeps blinking with the screen off.
- The chop gesture works with the phone held upright, and a single swing no longer triggers it.
- Sensors are turned off when no gesture can fire in the current screen state, and screen-off events are batched.
- Changing a gesture's action no longer turns the gesture off.
- Silent and vibrate modes switch back to normal sound on a repeated gesture.
- Apps, recorder and camera open directly when accessibility access is enabled.
- Added a pause during calls and three vibration strengths for each gesture.
- Background work settings show the battery optimization state and steps for Xiaomi, Samsung, Huawei and OnePlus.
- The notification has Pause and Settings buttons; Stop SOS appears only while SOS is on.
- System bar icons follow the app theme, and the ember shows its paused, active and flash states.
- Quick Settings tile shows whether gestures are active.
- Split into modules with Hilt and DataStore; existing settings are migrated.
- Release builds are minified.

## 0.3.0

- Added dedicated Home and Settings pages with gesture cards and individual editors.
- Added chop, face-down, calibrated double/triple back taps and volume-button sequences.
- Added per-gesture action assignment and conditions.
- Added SOS cancellation, torch strength, sound modes, media controls, app and recorder shortcuts, camera notifications and screenshot.
- Added optional accessibility disclosure, gesture testing and five-tap calibration.
- Added adaptive and monochrome launcher icons.
- Added gyroscope recording alongside accelerometer data.
- Preserved existing shake settings during migration.
- Added detector regression tests. Physical accuracy and battery measurements remain pending.

## 0.2.0

- Added adjustable shake sensitivity and cooldown.
- Added screen, proximity and charging conditions with optional haptic feedback.
- Added dark, light, system and wallpaper themes, with Sora and Inter fonts.
- Added a Quick Settings tile and background settings guidance.
- Fixed access to the debug motion recorder.

## 0.1.0

- Added shake-to-toggle flashlight with a foreground gesture service.
- Added a localized home screen, pause control, and debug motion recording.

