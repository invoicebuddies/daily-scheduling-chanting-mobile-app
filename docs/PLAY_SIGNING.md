# Play App Signing — the key split, in plain terms

**Read this before doing anything in the Play Console. It is not reversible.**

## Two different keys, two different jobs

| | GitHub/sideload world (v1.0–v1.4.3) | Play world (v1.5+) |
|---|---|---|
| What signs the app users install | Our release key (`keystore/chanting-buddy-release.jks`, cert `e11a9c95…23ab`) | Google's **app signing key** (created or uploaded during Play App Signing enrolment) |
| What we sign uploads with | The same release key | A separate **upload key** (`keystore/chanting-buddy-upload.jks`, cert `698ae17a…6057`) |

With **Play App Signing** we upload an AAB signed with the *upload key*.
Google then re-signs the app with the *app signing key* and distributes that
to users. The upload key only proves to Google that the upload came from us;
it never reaches users' phones.

## The consequence for existing GitHub users

A phone that has the GitHub APK installed (signed `e11a9c95…`) **cannot be
updated in place from Play** — Android refuses updates across different
signing certificates. Those users must:

1. Export a backup in the old app (Settings → About → Export),
2. uninstall the GitHub build, install the Play build,
3. import the backup (Settings → About → Import).

This is unavoidable and is exactly what the v1.5 migration notice says.
The old app keeps working in the meantime.

## The owner's choice at enrolment (option A vs option B)

When the first AAB is uploaded, the Console asks how the **app signing key**
should be managed:

### Option A — "Let Google create and manage my app signing key" (recommended)

- Simplest and safest. Google generates and guards the key; it can never be
  lost by us.
- Cost: the Play build's certificate is brand new and unrelated to
  `e11a9c95…`. GitHub users **must** do the export/uninstall/reinstall/Import
  dance above. No way around it.

### Option B — "Export and upload my existing key as the app signing key"

- We could upload `chanting-buddy-release.jks` to Google so Play keeps
  signing with the *same* certificate as the GitHub builds.
- Benefit: sideloaded v1.4.3 installs could update straight from Play
  (same signature), no uninstall, no data loss.
- **Cost and risk: the private release key leaves this machine and is stored
  by Google — that is irreversible.** If it ever leaked from anywhere, every
  install (Play and sideload) is compromised and the key can never be
  rotated away cleanly. It also keeps the old keystore just as security-
  critical as before, forever.

**The owner chooses. Unless there is a strong reason, take option A.**
The export/import migration is a one-time five-minute step for the small
number of GitHub sideload users.

## Keystores and backups

| File | Purpose | Committed? | Backed up by owner? |
|---|---|---|---|
| `keystore/chanting-buddy-release.jks` | Signs github-flavor / legacy sideload builds (cert `e11a9c95…23ab`) | No (gitignored) | **Must** — losing it means old sideload users can never get another sideload update |
| `keystore/chanting-buddy-upload.jks` | Upload key for Play Console uploads (cert `698ae17a…6057`) | No (gitignored) | Should — but recoverable: Google lets you **reset the upload key** from the Console if it is lost |
| `keystore.properties` | Passwords for both (`storeFile/…` + `uploadStoreFile/…`) | No (gitignored) | With the keystores |

Upload-key certificate for the Console enrolment screen
(*Setup → App signing → upload key certificate*):

```
SHA-256: 69:8A:E1:7A:0D:35:CA:4D:31:9E:22:BF:71:CB:75:D9:BE:69:D8:A1:99:2C:FC:46:31:DC:76:04:77:5C:60:57
```

Regenerate the display with:

```bash
keytool -list -v -keystore keystore/chanting-buddy-upload.jks \
  -storepass "$UPLOAD_STORE_PASSWORD" -alias chantingbuddy-upload
```

## What the build does

`app/build.gradle.kts` wires:

- `play` flavor release → signing config `upload` (the upload key), only when
  `keystore.properties` contains `uploadStoreFile/uploadStorePassword/
  uploadKeyAlias/uploadKeyPassword` — otherwise unsigned (CI).
- `github` flavor release → signing config `release` (the legacy sideload
  key), only when `keystore.properties` exists — otherwise unsigned (CI).
