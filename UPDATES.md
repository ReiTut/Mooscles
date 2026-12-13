# GitHub updates

Mooscles discovers public releases from `ReiTut/Mooscles` using the official GitHub Releases API. Updates use Android `versionCode`; names and tags are display information. Drafts are always excluded. Stable releases are the default channel, including the official v1.1.1 release. Version 1.1.0 already checks this channel automatically by default; **Include prereleases** is only needed for releases explicitly marked as prereleases.

Automatic updates and Wi-Fi-only downloads are enabled initially. The app checks on foreground entry with throttling and uses unique network-constrained background work about every six hours. Android battery, network, and scheduling conditions may delay a background check. GitHub API limits and temporary failures also delay checks. The API allows 60 anonymous requests an hour per public IP address, often shared by a whole network or carrier. When it answers that the limit is reached, the app reads the latest stable release's `update.json` from `releases/latest/download/update.json` instead, a plain download outside that limit, and takes the release tag from GitHub's redirect so the APK link and its checks are the same as an API result. Release notes are unavailable during such a check. With prereleases included, a fallback that finds nothing newer keeps the pause until the API answers again. The Settings section provides manual checks, progress, cancellation, retries, and installation approval.

Version **1.5.3 / Build 25** combines the previous startup prerelease and workout-wide PR statistics as a full release marked Latest. Both stable Build 23 and beta Build 24 discover its higher `update.json.versionCode` with prereleases disabled. Updater source is unchanged from both distributed builds. The application ID, original debug signer, schema 6 and saved formats are preserved. Public discovery verification is separate from installation; Android approval may still be required.

Version **1.5.0 / Build 21** is a full stable-channel release marked Latest, using the existing debug APK/signing identity. It is above the 1.4.7 prereleases (Build 20), so Build 20 users also discover it. Updater-enabled versions, including Build 16, Build 17 and Builds 18-20, discover its higher metadata build number without enabling prereleases. This release redesigns the app; it moves Room from schema 5 to 6 through an additive migration, and the updater, saved formats and DataStore keys are unchanged. Existing routines, folders and workouts are preserved. Previous releases and tags remain intact. The publication helper defaults to full releases independently of build type and explicitly publishes with `draft=false`, `prerelease=false` and Latest status.

Downloads contain only APK release assets. No workout data is uploaded. Offline routines, workouts, history, PRs, and the rest timer continue to work. Installation waits while a workout or rest timer is active. Android may require **Allow from this source** and system installation approval; the app cannot promise silent installation on every Android version or device.

A phone running a version without this updater must install the first updater-enabled APK once. Future discovery only works for releases that contain both the APK and the generated `update.json`. An older release without metadata is skipped.

## The `preview` build does not update

`./gradlew :app:assemblePreview` builds **Mooscles Preview** (`com.mooscles.preview`, version name with a `-preview` suffix), a side-by-side build for checking TalkBack, haptics, notifications and performance on a real phone without touching the installed app or its data. Its updater is switched off at build time (`BuildConfig.UPDATER_ENABLED = false`): it schedules no background work, never checks GitHub and never downloads or installs anything, and it can never update or replace `com.mooscles`. The Settings update section is still shown in it but does nothing. To move a preview to a newer build, install the new preview APK by hand over it (`adb install -r`). It is signed with the local debug key of the machine that built it, so it is never a release asset and never goes into `update.json`. Since 2026-12-12 it is built like the distributed `release` APK (not debuggable, R8), so a phone test matches what ships; `adb run-as com.mooscles.preview` no longer works on it. The `release` (distributed), `debug` and `performance` builds keep the updater on.

## The distributed APK is the optimized release build

Until Build 37 the distributed APK was the `debug` build. Android never compiles a debuggable app ahead of time, so the app ran interpreted on users' phones. From 1.5.15 / Build 38 the distributed APK is `:app:assembleRelease` (`app/build/outputs/apk/release/app-release.apk`): not debuggable, shrunk and optimized by R8 without obfuscation (`app/proguard-rules.pro`), and signed by the **same local debug key**, so every installed build updates over it. Its versioned name has no `-debug` suffix (`Mooscles-v1.5.15.apk`); installed updaters read the name from `update.json`. The `debug` build stays for tests and development. See the [spec](docs/superpowers/specs/2026-12-12-optimized-release-build-design.md) and the [phone measurements](docs/superpowers/reports/2026-12-12-phone-performance.md).

## Build and prepare the required assets

Keep `applicationId = "com.mooscles"`. Increase `versionCode` for each distributed update, even if its version name or tag does not change. Preserve the existing signing key. Do not uninstall the app, clear app storage, use destructive Room migrations, or generate another key to work around an update failure. A different signing key cannot update existing installations unless Android accepts a deliberately configured compatible signing lineage.

The existing project uses Android's debug signing configuration. Retain the existing local debug keystore securely; a fresh debug keystore from another machine will not match installed copies. The release preparation script checks the existing public certificate fingerprint:

```text
0cd093b2696ea51b9a948e85311478cd6fad200de8aef775fbedfc301e22bb35
```

This fingerprint is public verification information. Keystores, passwords, tokens, and local SDK paths must remain outside version control. Moving future distributions to production signing requires a signing compatibility decision first.

Run the project's build and checks:

```powershell
.\build.ps1
```

The build prepares release assets after a successful release APK build. To prepare another already-built APK explicitly:

```powershell
.\tools\prepare-release.ps1 `
    -ApkPath .\app\build\outputs\apk\release\app-release.apk `
    -OutputDirectory .\app\build\outputs\release `
    -PreviousVersionCode 16
```

Use the last distributed version code for `PreviousVersionCode`. The script reads the application ID, version code, version name, minimum SDK, and debug status from the actual APK with Android SDK Build Tools. It verifies the APK signature and trusted certificate, copies the APK under a versioned filename, calculates its size and SHA-256, and writes UTF-8 JSON without a BOM. Generated assets stay in ignored build directories.

For the first updater build, the required pair is:

- `app/build/outputs/release/Mooscles-v1.1.0-debug.apk`
- `app/build/outputs/release/update.json`

The adjacent `.sha256` file is optional for manual verification. Upload the generated pair together, without renaming the APK after generation. Always upload the generated `update.json`, whose values come from the verified APK:

| Key | APK value |
| --- | --- |
| `applicationId` | Package identity (`com.mooscles`) |
| `versionCode` | Integer Android version code |
| `versionName` | Displayed Android version name |
| `minSdk` | Minimum supported Android API level |
| `apkFileName` | Exact uploaded APK asset filename |
| `apkSize` | File size in bytes |
| `sha256` | SHA-256 of the complete APK, as lowercase hexadecimal |

The updater checks package identity, supported SDK, version code, file size, SHA-256, and APK signing compatibility before installation.

## Publish a future release

Source commits do not include APKs or credentials. Preserve remote history and never force-push a published tag. The guarded publication helper uses your existing GitHub CLI authentication, requires clean committed source and an existing local/remote tag pointing to the exact current commit, reruns the project's tests/lint/build, and generates metadata from that APK. It reads successful test and lint reports before uploading anything. It never creates commits, changes remotes, or pushes source or tags.

Commit and push the intended source, then create and push a new version tag pointing to that commit. Put reviewed release notes in an ignored file such as `.tooling/release-notes-v1.3.0.md`. For version 1.3.0, following distributed build 7:

```powershell
git tag v1.3.0 HEAD
git push origin v1.3.0
.\tools\publish-release.ps1 -Tag v1.3.0 `
    -PreviousVersionCode 7 -NotesFile .\.tooling\release-notes-v1.3.0.md
```

By default this creates a **draft official release** with the versioned release APK, `update.json`, and `.sha256` attached. It checks asset names, sizes, the selected channel and available GitHub digests, then downloads all three assets to an ignored verification directory and compares their SHA-256 hashes. A failure leaves the draft unpublished. Normally the tag must be `v` plus the APK's version name; the build-number option below supports recovery releases. The APK's version code must exceed `PreviousVersionCode`.

After reviewing the draft, explicitly publish it by running the same helper with `-Publish`:

```powershell
.\tools\publish-release.ps1 -Tag v1.3.0 `
    -PreviousVersionCode 7 -NotesFile .\.tooling\release-notes-v1.3.0.md -Publish
```

It can resume an existing draft only when its notes, channel and verified assets match the tested local build. It does not replace an existing draft's assets or notes, and refuses to overwrite a published release. The explicit `-Publish` option verifies assets first, publishes the official release, marks it Latest, checks the published asset list, and returns repository/release/download links. The optional `-Prerelease` switch is reserved for an explicitly requested channel override and must be supplied consistently when resuming that draft. Build type remains checked independently: this workflow distributes only the optimized, non-debuggable release APK with the trusted signing identity, and refuses a debuggable APK. Android may still require source permission or installation approval.

Replace the tag, last distributed version code, and notes filename for each later version. The local preparation script never tags, pushes, publishes, changes signing configuration, or creates keys. Adding the updater and these helper scripts does not modify existing GitHub releases or publish a new release by itself.

## Recovery releases with a historical version name

The **1.5.7 / Build 31** recovery restores Build 29 app behavior. Stable-channel updaters compare `update.json.versionCode`, so Build 30 can discover Build 31 even with the restored version name. The unique tag is `v1.5.7-build31`, and the versioned APK is `Mooscles-v1.5.7-build31-debug.apk`.

The updater shipped in v1.4.1 and v1.4.2 compares `update.json.versionCode` with the installed Android build number. It does not require increasing semantic version names or tags. A recovery of v1.4.1 functionality can therefore use **versionName 1.4.1 / versionCode 13** after distributed Build 12. Its unique tag is **v1.4.1-build13**; the original v1.4.1 tag is never overwritten. Settings displays the actual installed build number.

Pass `-IncludeVersionCode` to `prepare-release.ps1` to include the actual code in the APK filename. This recovery's `build.ps1` already does so. The guarded publisher's `-UseBuildTag` uses the exact `v<versionName>-build<versionCode>` tag and the same filename convention:

```powershell
.\tools\publish-release.ps1 -Tag v1.4.1-build13 -UseBuildTag `
    -PreviousVersionCode 12 -NotesFile .\.tooling\release-v141-build13-notes.md -Publish
```

The assets are `Mooscles-v1.4.1-build13-debug.apk`, `update.json`, and the APK's `.sha256` file. The JSON schema is unchanged; filename, package, actual version/build, SDK, size and checksum are still read from the final signed APK. Publication remains a full release explicitly marked Latest. Future releases must use a still higher actual version code. Preserve saved data formats and signing compatibility; a recovery is an Android upgrade, never an installation downgrade.

Keep release assets public. The app includes no shared GitHub token. If source code becomes private, keep public update assets in a public release-only repository and explicitly configure the updater to use that repository before distributing it. Private assets need a separate authentication/distribution design; embedding an owner's token in the APK is not supported.

The upstream API documentation is [GitHub REST releases](https://docs.github.com/en/rest/releases/releases).
