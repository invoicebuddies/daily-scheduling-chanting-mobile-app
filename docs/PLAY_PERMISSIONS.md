# Play permission declarations — ready-to-paste justifications

Every permission in the merged `playRelease` manifest
(`app/build/intermediates/merged_manifest/playRelease/.../AndroidManifest.xml`),
what Play asks about it, and the exact justification text to paste into the
Console. Verified against the merged manifest on 2026-11-15:

```
SCHEDULE_EXACT_ALARM: present (2 references)
USE_EXACT_ALARM: ABSENT (0 references)
REQUEST_INSTALL_PACKAGES: ABSENT (0 references)
USE_FULL_SCREEN_INTENT: present (1 reference)
```

## Exact alarms — `SCHEDULE_EXACT_ALARM` (NOT `USE_EXACT_ALARM`)

The app uses **SCHEDULE_EXACT_ALARM** only. That is the user-granted,
broadly-allowed permission for apps whose core function is an alarm. We do
NOT use `USE_EXACT_ALARM` (the always-granted variant restricted to
alarm-clock/calendar apps — it risks rejection for anything else).

**Declaration answer (if asked):** "Chanting Buddy's core function is to
play chanting audio at exact scheduled times chosen by the user (a fixed
clock time, sunrise, sunset, or the day of the full/new moon). Without exact
alarms the chants could be delayed by minutes or skipped entirely, which
breaks the app's only purpose. The app requests the SCHEDULE_EXACT_ALARM
permission from the user at first run and works (with a visible warning and
a degraded, inexact mode) when it is not granted."

## Full-screen intent — `USE_FULL_SCREEN_INTENT`

Android 14+ asks for a declaration in the Console (Play Console → App
content → Full-screen intent permission).

**Justification to paste:** "When a scheduled chant fires while the phone is
locked, Chanting Buddy shows a full-screen ringing page — exactly like an
alarm clock — so the user can hear the bell and tap Snooze or Stop without
unlocking the phone first. This only happens at the alarm time the user
explicitly scheduled; it is never shown for any other reason. If the user
revokes the 'full-screen notifications' permission, the app degrades
gracefully to a standard high-priority (heads-up) notification."

## Foreground service — `FOREGROUND_SERVICE_MEDIA_PLAYBACK`

Play requires a foreground-service declaration form per FGS type.

**Justification to paste:** "Chanting Buddy plays chanting audio (bells,
bowls, or the user's own audio files) for the length of a session, which can
be up to 60 minutes including configured pauses between chants. The audio
must keep playing when the user leaves the app or turns the screen off —
this is the entire purpose of a scheduled chanting app. A media-playback
foreground service with a persistent notification (showing the current
track and a Stop button) is used for exactly the duration of playback and
is stopped immediately when playback ends or the user presses Stop."

**Screen recording:** the form may ask for a short video. Record ~20–30 s on
a device/emulator showing: start a chant from the app → press Home → the
persistent "Now playing" notification with the stop button → audio
continuing → press Stop in the notification.

## Battery-optimisation exemption — `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`

**One-liner:** "Offered as an optional in-app fix (Settings → Alarms &
reliability) for phones whose battery savers would otherwise kill scheduled
chants; never required, never requested silently."

## Notifications — `POST_NOTIFICATIONS`

**One-liner:** "Standard runtime permission for the playback/now-playing,
reminder, and alarm notifications; requested once at first run."

## Boot completed — `RECEIVE_BOOT_COMPLETED`

**One-liner:** "Re-arms the user's scheduled chants after the phone
restarts, so alarms survive reboot without the user opening the app."

## Wake lock — `WAKE_LOCK`

**One-liner:** "Held only during short configured silence gaps inside a
chant session so a timer can't stall in deep sleep; released immediately
after."

## Install packages — `REQUEST_INSTALL_PACKAGES`

**ABSENT from the manifest.** The GitHub-flavor update checker downloads
nothing itself — it opens the release page or APK in the browser via
`ACTION_VIEW`. The Play flavor compiles the checker out entirely
(`GITHUB_UPDATE_CHECK = false`).
