# Releasing Chanting Buddy on Google Play — owner walkthrough

Everything here is done **by hand in the Play Console** by the account
owner. All referenced documents are in this repo.

## 0. Prerequisites (one-time)

- A Google Play developer account ($25 one-time, identity verified).
- The signed Play AAB, built locally:
  ```bash
  ./gradlew bundlePlayRelease
  # → app/build/outputs/bundle/playRelease/app-play-release.aab
  ```
  Signed with the **upload key** (see `docs/PLAY_SIGNING.md`).
- `bundletool` sanity check (optional but recommended):
  ```bash
  bundletool validate --bundle app/build/outputs/bundle/playRelease/app-play-release.aab
  bundletool build-apks --bundle app/build/outputs/bundle/playRelease/app-play-release.aab \
      --output /tmp/chanting.apks --mode=universal \
      --ks keystore/chanting-buddy-upload.jks --ks-key-alias chantingbuddy-upload \
      --ks-pass pass:<uploadStorePassword>
  # install /tmp/chanting.apks' universal APK on a test device/emulator
  ```

## 1. Create the app

1. Play Console → **Create app**.
2. Name: `Chanting Buddy`. Default language: English (US). App or game:
   **App**. Free or paid: **Free**.
3. Accept the declarations (Program policies, US export laws).

## 2. Enrol in Play App Signing (first upload only)

At the first AAB upload the Console asks about app signing. **Read
`docs/PLAY_SIGNING.md` first — this choice is irreversible.**

- Recommended: **Let Google create and manage your app signing key**
  (option A in that doc). Sideloaded GitHub users then migrate via
  export → uninstall → install from Play → import.
- Alternative: upload the existing release key as the app signing key
  (option B — irreversible, only if seamless sideload→Play updates are a
  hard requirement).
- Either way, the Console will show the **upload key certificate** to
  register — ours is in `docs/PLAY_SIGNING.md`.

## 3. Set up the store presence

1. **Main store listing** (`Grow → Store presence → Main store listing`):
   - App name, short description, full description →
     `docs/play-listing/listing-en.md`.
   - Add translations for zh-Hans-CN, ms, th, my, si from the other
     `listing-*.md` files (optional but recommended).
   - Graphics → `docs/play-listing/graphics/` (icon, feature graphic) and
     the screenshot set listed in `graphics-spec.md`.
2. **Privacy policy URL** (required):
   `https://invoicebuddies.github.io/daily-scheduling-chanting-mobile-app/privacy-policy.html`
   — hosting steps below.
3. **App category**: Health & Fitness (or Lifestyle). Tags: meditation,
   mindfulness, alarm.

## 4. Policy declarations (`Policy → App content`)

- **Data safety** → follow `docs/PLAY_DATA_SAFETY.md` exactly
  ("collects nothing, shares nothing").
- **Content rating** → follow `docs/play-listing/content-rating.md`
  (expect Everyone / PEGI 3).
- **Permissions declarations**:
  - Full-screen intent → paste from `docs/PLAY_PERMISSIONS.md`.
  - Foreground service (mediaPlayback) → paste from the same file; record
    the ~25 s video described there if asked.
- **Ads**: No. **Target audience**: 18+ general audience is fine (no child
  content). **News app**: No. **COVID**: No.

## 5. Internal testing first (do not skip)

1. `Release → Testing → Internal testing → Create new release`.
2. Upload `app-play-release.aab`.
3. Release name: `1.5 (11) — first Play release`. Release notes: the
   "what's new" text from `docs/play-listing/listing-en.md`.
4. Add the owner's Google account as an internal tester; accept the
   opt-in link on the test phone.
5. **On the owner's own Advanced-Protection device:** install from the
   internal-track link — this is the device that previously could not
   sideload; confirm it now installs and runs (this resolves the original
   distribution problem).
6. Smoke test: alarm fires at a set time, ringing page, snooze, a routine,
   backup export/import, no tip card and no update card anywhere (both are
   compiled out of the Play build).

## 6. Roll out to production

1. `Release → Production → Create new release` → promote the tested AAB
   from internal (or upload the same file again).
2. Countries: all. Review the pre-launch report warnings.
3. **Publish.** Review typically takes hours to a few days.

## 7. After it is live

- Put the Play link into:
  - `README.md` ("Install from Google Play"),
  - the GitHub repo About description,
  - the v1.5 GitHub release notes (`<PLAY_LINK>` placeholder).
- Keep `RELEASING.md` flow for future releases; the Play Console release
  replaces the old "attach APKs to GitHub" step entirely.

## Hosting the privacy policy (GitHub Pages)

The policy files live in this repo at `docs/privacy-policy.html` and
`docs/privacy-policy.md`.

1. Repo → **Settings → Pages**.
2. Source: **Deploy from a branch** → branch `main`, folder **`/docs`**.
3. Save. In ~1 minute the policy is live at:
   `https://invoicebuddies.github.io/daily-scheduling-chanting-mobile-app/privacy-policy.html`
4. Verify with `curl -sIL <url>` → HTTP 200, then paste that exact URL into
   the Console (step 3.2 above).

## Target API level

- The app builds with `targetSdk = 36` (compileSdk 36, minSdk 26).
- As of this writing (build date 2026-11), Google Play requires new apps
  and updates to target at least Android 15 (API 35) — API 36 satisfies
  the requirement with headroom. When Play bumps the floor (expected
  annually around August), raise `targetSdk`/`compileSdk` accordingly and
  re-run the mandatory verification (`docs/verification/`).
