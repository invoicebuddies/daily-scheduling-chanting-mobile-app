# Chanting Buddy

**Your chants play on time, every day, without opening the app.**

[![Latest release](https://img.shields.io/github/v/release/invoicebuddies/daily-scheduling-chanting-mobile-app)](https://github.com/invoicebuddies/daily-scheduling-chanting-mobile-app/releases/latest)
[![Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-brightgreen)](https://github.com/invoicebuddies/daily-scheduling-chanting-mobile-app/releases/latest)
[![CI](https://github.com/invoicebuddies/daily-scheduling-chanting-mobile-app/actions/workflows/android.yml/badge.svg)](https://github.com/invoicebuddies/daily-scheduling-chanting-mobile-app/actions/workflows/android.yml)

<p align="center">
  <img src="docs/media/chanting-buddy-v1.4.2.gif" width="200" alt="Chanting Buddy v1.4.2 promo">
  <img src="docs/screenshots/home.png" width="200" alt="Home screen">
  <img src="docs/screenshots/edit.png" width="200" alt="Edit schedule">
  <img src="docs/screenshots/ringing.png" width="200" alt="Ringing screen">
  <img src="docs/screenshots/stats.png" width="200" alt="Stats">
</p>

*(Promo clip source in [promo/](promo/) — Remotion; MP4 in [docs/media/](docs/media/chanting-buddy-v1.4.2.mp4).)*

## Why Chanting Buddy

- **It plays by itself.** Pick a time — a fixed clock time, sunrise, sunset, or the full/new moon — and your chanting sounds start on their own.
- **Works offline.** Only the optional address search needs the internet.
- **No account, no ads, no tracking.** Nothing to sign up for, ever.
- **Free.** If it brings you peace, a tip for a cup of coffee is welcome (see below), but the app is free to use.

## Download & install

**Chanting Buddy is on Google Play.** Install it from the Play Store and it
stays up to date automatically:

> **[Get it on Google Play](https://play.google.com/store/apps/details?id=com.chantingscheduler.app)**
> *(link goes live when the listing is approved — see
> [docs/PLAY_RELEASE.md](docs/PLAY_RELEASE.md))*

Notes:

- **Installed from GitHub before (v1.4.3 or earlier)?** The Play version is
  signed by Google's key, so Android can't update over your sideloaded copy.
  Export a backup in the old app (Settings → About → Export), uninstall it,
  install from Play, then Import. The v1.5 release notes walk through it.
- **GitHub releases no longer ship APKs** (v1.5 onward) — the release page
  carries release notes and the full test record, not downloads. Older
  releases keep their APKs untouched.
- **Developers:** you can always build the identical `github` flavor from
  source (see "For developers" below).

The app ships with built-in bell sounds, so it can ring before you've picked any files of your own.

## Quick start (first 2 minutes)

1. Open Chanting Buddy and finish the short introduction (or skip it).
2. When asked, allow **notifications** and **exact alarms** — the app can't chant on time without them.
3. Tap **+ Add schedule**.
4. Pick **Fixed** and set a time, or choose **Sunrise** / **Sunset** (set your location first if asked). Full-moon and new-moon days are there too, if your practice follows them.
5. Check the sound — a built-in bell is already chosen. Add your own audio files if you like.
6. Tap **✓ Set Schedule**. Done.

> **Worth 30 seconds:** open **Settings → Alarms & Reliability** and use the fix buttons for exact alarms, battery optimization, and full-screen alarms. This is the single biggest factor in whether chants fire on time on real phones.

## Features

**Scheduling**
- Fixed time, sunrise, or sunset, each with a ±60-minute offset
- Full-moon and new-moon triggers (useful for Uposatha days)
- Repeat on chosen days of the week
- Optional pre-session reminder, 5 or 10 minutes before
- Alarms survive reboot, app updates, clock and timezone changes
- Snooze for 5, 10, or 15 minutes, from the ringing screen or the notification
- **If a scheduled chant didn't play** (phone off, battery saver), the app tells you the next time you open it and links straight to the reliability fixes

**Sound**
- Built-in bell and singing-bowl sounds — works out of the box
- Playlists from your own audio files (SAF picker, keeps working across reboots)
- Gap between tracks, repeat the playlist ×1 to ×108, or auto-stop after 5–60 minutes
- Routines: ordered practice sessions — each sound (or a silence) is held for a set number of minutes, step by step
- Gentle volume fade-in (off, 30 s, 1, 2, or 5 minutes)
- **Per-schedule volume** — keep one chant soft and another full, or follow the global setting
- Lock-screen and Bluetooth media controls via the playback notification
- If a file was deleted, the app falls back to a built-in chime and tells you to fix the schedule

**Practice**
- Every session is logged automatically
- Streaks (current and longest), mindful minutes, this week / all time
- Monthly calendar view coloured by practice time
- Recent history list with how each session ended
- **Practice journal**: an optional one-line note after a session (on the "Session complete" screen) or on any history row
- Undo delete (5 seconds to change your mind)

**Look & feel**
- Light, dark, or follow-the-system theme
- Calm onboarding you can replay any time
- Home-screen widget with the next session and a play/stop button; Quick Settings tile for "chant now"
- Choose your motion level (Calm / Minimal / Off) and your scene — a meditating monk, a lotus on still water, a temple at dawn, or soft abstract light
- Backup & restore of schedules, journal notes, and history as a JSON file
- English, 简体中文, Bahasa Melayu, ไทย, မြန်မာဘာသာ, සිංහල — see [TRANSLATIONS.md](TRANSLATIONS.md)
- "Reduce motion" option for calmer screens

## Permissions

| Permission | Why it's needed | Required? |
|---|---|---|
| Notifications | Show the alarm and playback notification | Yes |
| Exact alarms | Fire chants at the precise scheduled time | Yes |
| Run at startup | Re-arm alarms after your phone reboots | Yes |
| Full-screen alerts | Show the ringing page on a locked screen | Recommended |
| Foreground media playback | Keep chanting while the screen is off | Yes |
| Battery optimisation exemption | Keep alarms reliable in the background | Recommended |
| Location (coarse) | Calculate your local sunrise and sunset | No — manual entry or address search also works |
| Internet | Only for the optional address search | No |

The app doesn't collect, send, or sell any personal data. Everything stays on your phone.

## Troubleshooting: "My chant didn't play"

| Symptom | What to do |
|---|---|
| Chants stop after a while on some phones | Xiaomi, Samsung, Huawei, OPPO, vivo and OnePlus aggressively kill background apps. Open **Settings → Alarms & Reliability** and tap the battery fix button, and check [dontkillmyapp.com](https://dontkillmyapp.com) for your model. |
| Alarm fires late or not at all | Exact-alarm permission may have been revoked — the same settings screen has a fix button. |
| You changed or deleted the sound file | Re-pick it in the schedule (Sounds row). Until then the app rings a built-in chime. |
| Sunrise/sunset schedule never fires | No location is set — add one in **Settings → Location** (device, search, or manual coordinates). |
| Chant is silent | Playback follows your **media** volume, so silent mode or Do Not Disturb can mute it — raise media volume or allow the app in DND. |
| You travelled or the clock changed | Nothing to do: the app listens for time and timezone changes and re-arms your alarms automatically. |

## Privacy

Everything — schedules, sounds, history, settings — is stored on your device. There is no analytics, no account, no server. Your location is used only to calculate sun times and never leaves the phone, except when you use the optional address search, which goes through Android's built-in Geocoder. Full policy: [docs/privacy-policy.md](docs/privacy-policy.md) (also hosted at [invoicebuddies.github.io/daily-scheduling-chanting-mobile-app/privacy-policy.html](https://invoicebuddies.github.io/daily-scheduling-chanting-mobile-app/privacy-policy.html)).

**Update check:** the source-built `github` flavor checks for a newer release at most once a day, via GitHub's public API with a generic "ChantingBuddy/&lt;version&gt;" user agent — no account, no device identifier, nothing personal. It can be turned off in **Settings → About**. The Play Store build contains no update checker at all (Play handles updates).

## Support the project

**Support screen** (heart icon on the home screen, or Settings → About): send feedback or report a bug straight from the app — it opens your own email app with everything filled in (an optional app/device info block, nothing personal). There's also a zero-pressure "buy me a coffee" card if you'd like to say thanks: https://ko-fi.com/xia0da. No pressure at all — the app is free either way.

## For developers

Native Android in **Kotlin + Jetpack Compose**, with Room, Hilt, Media3/ExoPlayer, commons-suncalc, and Glance (see `gradle/libs.versions.toml` for versions). Multi-module: `app`, `core:data`, `core:scheduling`, `core:player`.

Requirements: JDK 17+ and the Android SDK (API 36).

```bash
./gradlew assembleGithubDebug    # debug APK under app/build/outputs/apk/github/debug/
./gradlew assembleGithubRelease  # github-flavor release APK (source-build sideloading)
./gradlew bundlePlayRelease      # Play AAB → app/build/outputs/bundle/playRelease/
./gradlew test                   # JVM unit tests (trigger math, moons, routines, migrations, backup codec)
./gradlew lintDebug              # lint, 0 errors expected
```

Two distribution flavors share one `applicationId` and every feature:
`play` (the Play Store build; no self-update check, no tip link) and
`github` (source builds; keeps the anonymous update check and the Ko-fi
card). Release signing uses a gitignored `keystore.properties` — see
[docs/PLAY_SIGNING.md](docs/PLAY_SIGNING.md) for the Play upload key vs
app signing key split.

See [AGENTS.md](AGENTS.md) for architecture, design system, and testing recipes.

## Contributing

Issues and pull requests are welcome. Please run `./gradlew test lintDebug` before opening a PR, and include manual test notes for anything touching alarm or playback reliability.

## License

Chanting Buddy is free software, licensed under the [GNU General Public License v3.0](LICENSE). You may use, study, share, and modify it; if you distribute a modified version, it must also be released under GPL-3.0 with its source code available.

Third-party assets (fonts, sounds) keep their own licenses — see [LICENSES.md](LICENSES.md).

---

*Android only. Made in Singapore.* 🇸🇬
