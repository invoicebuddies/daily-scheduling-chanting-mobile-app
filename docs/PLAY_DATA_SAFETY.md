# Play Data Safety form — exact answers for Chanting Buddy

Console path: **Play Console → App content → Data safety → Start**.

Chanting Buddy collects **no data at all**: no accounts, no analytics, no
ads, no identifiers, no crash SDKs, no third-party tracking libraries. The
form below answers every section exactly.

## Overview

- **Does your app collect or share any of the required user data types?**
  **No** (the whole form collapses after this).

If the wizard insists on walking the sections, the per-type answers are all
"not collected":

| Data type | Collected? | Shared? | Notes |
|---|---|---|---|
| Location (approximate/precise) | No | No | Sunrise/sunset schedules use coordinates that stay **on the device**; they never leave it |
| Personal info (name, email, IDs…) | No | No | No accounts exist |
| Financial info | No | No | No purchases of any kind |
| Health & fitness | No | No | — |
| Messages | No | No | — |
| Photos & videos | No | No | — |
| **Audio files** | No | No | User-picked audio is read **in place** via a content URI to play it locally; it is never uploaded or copied off the device |
| Files & docs | No | No | Backup export/import is **user-initiated** to/from a location the user picks (Storage Access Framework) |
| Calendar | No | No | — |
| Contacts | No | No | — |
| App activity (interactions, history) | No | No | Session history lives in an on-device database only |
| Web browsing | No | No | — |
| App info & performance (crash logs, diagnostics) | No | No | No crash/analytics SDK is bundled |
| Device or other IDs | No | No | — |

## Network usage (transparency, not collection)

- **Geocoder address search** (optional, user-initiated): when a user
  chooses to find their location by address, the typed address is sent to
  the **on-device Android Geocoder service** (Google Play services) to
  resolve coordinates. This is a system API call, not app analytics, and
  nothing is stored or shared by Chanting Buddy.
- The Play flavor makes **no other network requests**. (The legacy
  github flavor can optionally check the GitHub releases API once per day
  for app updates — that flavor is source-build only and is not
  distributed on Play.)

## Data storage & deletion

- All app data (schedules, session history, optional practice notes,
  settings) is stored **only on the device** (Room database +
  SharedPreferences) and is deleted when the app is uninstalled.
- Backup is user-driven: manual JSON export/import (SAF) and whatever
  Android's own device backup covers. No server-side copy exists anywhere,
  so there is nothing to delete server-side.

## Copy-paste summary for the form's free-text fields

"Chanting Buddy is an offline-first chanting scheduler. It collects,
shares, and sells no data of any kind. It has no accounts, no analytics,
no advertising, and no third-party tracking SDKs. All schedules, history,
and settings remain on the user's device. The only optional network use is
Android's on-device Geocoder when a user searches for their location by
address, and a user-initiated email hand-off for feedback (nothing is sent
unless the user presses send in their own email app)."
