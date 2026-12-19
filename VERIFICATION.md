# Verification — 2026-10-25

## Release 1.6.1 / Build 45

This release fixes two exercise figures (#49). The stability ball now sits under the heels with its outline just touching them, instead of crossing them, and the ab wheel is centred on the hands that hold its axle. Both poses were re-solved so each pad rests on the floor line, and the kneeling rollout now starts with straight, vertical arms over the wheel. `ExerciseFiguresTest.rollingPadsTouchTheFloorAndTheBody` checks the contact in both frames. Room schema 7, the backup format, the DataStore keys, the update store, `applicationId` and the signing key are unchanged from 1.6.0. `compat-reviewer` found the version bump safe.

The Windows workstation ran `build.ps1` end to end:
- **Host tests:** 1,406 Android host tests across the four modules, 0 failures, with the 22 known Windows skips. `:app` (603) ran fresh. `:screens` (348), `:shared` (329) and `:designsystem` (126) reused passing results from runs on the same final content.
- **Lint and builds:** lint, and the debug, release and androidTest builds.
- **`prepare-release`:** it accepted `Mooscles-v1.6.1.apk`: versionCode 45, the trusted signer, 3,665,742 bytes, the same size as 1.6.0.
- **APK budget:** `tools/check-apk-budget.ps1` passed: 53,424 bytes over the base (limit 524,288), fonts 612,863 bytes compressed (limit 921,600), fonts and icons 891,912 bytes (limit 1,048,576).

PR CI passed on the head of #49, including the release-script jobs on Linux and Windows. On an Android 15 emulator (`Medium_Phone`, API 35), `PilotSheetCaptureTest` captured the two fixed figures with their pt-BR names in both themes, and the owner approved the sheet.

Not verified:
- the 1.6.1 APK updating from Build 44 with the in-app updater, which needs the published release;
- the instrumented suites other than the figure sheet capture;
- a real phone: release checks ran on the emulator and the host only, at the owner's request.

## Release 1.6.0 / Build 44

This release adds 52 equipment exercises to the catalog (#46): 15 dumbbell, 4 kettlebell, 8 cable, 6 Smith machine, 5 selectorized machine, 2 plate-loaded machine and 12 other. Each has anatomy, a pt-BR name and four execution tips in each language. 49 have a two-frame figure: two new figure tables, `DumbbellExpansionFigures.kt` and `OtherFigures.kt`, and additions to the kettlebell, cable, Smith, machine and barbell tables. The horizontal internal rotation, the hand gripper and the wrist roller have none, because the movement points at the viewer or happens in the fingers or wrists, which the figure does not draw. The figure DSL gains medicine ball, stability ball, ab wheel and weight plate props. Search gains eight English gym terms and pt-BR aliases. The Smith machine landmine press is logged as total load, because it is a two-hand press. The new exercises are added with new ids only. Room schema 7, the backup format, the DataStore keys, the update store, `applicationId` and the signing key are unchanged from 1.5.20. `compat-reviewer` found the catalog change safe. A custom exercise with the same name as a new one appears twice in the library, each with its own history.

The Windows workstation ran `build.ps1` end to end:
- **Host tests:** 1,405 Android host tests across the four modules, 0 failures, with the 22 known Windows skips. `:app` (603) ran fresh. `:shared` (329), `:screens` (347) and `:designsystem` (126) reused passing results from runs on the same final content.
- **Lint and builds:** lint, and the debug, release and androidTest builds.
- **`prepare-release`:** it accepted `Mooscles-v1.6.0.apk`: versionCode 44, the trusted signer, 3,665,742 bytes, 23,388 more than 1.5.20.
- **APK budget:** `tools/check-apk-budget.ps1` passed: 53,424 bytes over the base (limit 524,288), fonts 612,863 bytes compressed (limit 921,600), fonts and icons 891,912 bytes (limit 1,048,576).

PR CI passed on the head of #46, including the release-script jobs on Linux and Windows. On an Android 15 emulator (`Medium_Phone`, API 35), `PilotSheetCaptureTest` captured the 49 new figures with their pt-BR names in both themes, and the owner approved the sheet.

Not verified:
- the 1.6.0 APK updating from Build 43 with the in-app updater, which needs the published release;
- the instrumented suites other than the figure sheet capture;
- the pt-BR detail screens of the new exercises on the emulator;
- a real phone: release checks ran on the emulator and the host only, at the owner's request.

## Release 1.5.20 / Build 43

This release adds 58 bodyweight exercises to the catalog (#44), each with anatomy, a pt-BR name and four execution tips in each language. 57 have a two-frame figure in a new figure table, `BodyweightExpansionFigures.kt`. The fire hydrant has none, because neither the side nor the front view shows the sideways leg lift. The figure DSL gains ring, towel and overhead views. Search gains four English gym terms and eight pt-BR aliases. The standing hip flexor raise is filed under core, because the app has no hip-flexor group. The new exercises are added to the catalog with new ids only. Room schema 7, the backup format, the DataStore keys, the update store, `applicationId` and the signing key are unchanged from 1.5.19. `compat-reviewer` found the catalog change safe, including the hip flexor raise's move to core. A custom exercise with the same name as a new one appears twice in the library, each with its own history.

The Windows workstation ran `build.ps1` end to end:
- **Host tests:** 1,403 Android host tests across the four modules, 0 failures, with the 22 known Windows skips. `:app` (603) ran fresh. `:shared` (328), `:screens` (346) and `:designsystem` (126) reused passing results from runs on the same final content.
- **Lint and builds:** lint, and the debug, release and androidTest builds.
- **`prepare-release`:** it accepted `Mooscles-v1.5.20.apk`: versionCode 43, the trusted signer, 3,642,354 bytes, 7,916 more than 1.5.19.
- **APK budget:** `tools/check-apk-budget.ps1` passed: 30,036 bytes over the base (limit 524,288), fonts 612,863 bytes compressed (limit 921,600), fonts and icons 891,912 bytes (limit 1,048,576).

PR CI passed on the merged head of #44, including the release-script jobs on Linux and Windows. On an Android 15 emulator (`Medium_Phone`, API 35), `PilotSheetCaptureTest` captured the 57 new figures with their pt-BR names in both themes, and the owner approved the sheet.

Not verified:
- the 1.5.20 APK updating from Build 42 with the in-app updater, which needs the published release;
- the instrumented suites other than the figure sheet capture;
- the pt-BR detail screens of the new exercises on the emulator;
- a real phone: release checks ran on the emulator and the host only, at the owner's request.

## Release 1.5.19 / Build 42

This release adds 43 barbell exercises to the catalog (#42), each with anatomy, a pt-BR name, four execution tips in each language and a two-frame figure in a new figure table, `BarbellExpansionFigures.kt`. It also adds search aliases for six exercises the catalog already had and three pt-BR weightlifting terms. The new exercises are appended to the catalog with new ids only. Room schema 7, the backup format, the DataStore keys, the update store, `applicationId` and the signing key are unchanged from 1.5.18. `compat-reviewer` found the catalog change and the version bump safe. A custom exercise with the same name as a new one appears twice in the library, each with its own history. A backup made on 1.5.19 imports into 1.5.18 without loss, with the new exercises under their stored English names.

The Windows workstation ran `build.ps1` end to end:
- **Host tests:** 1,402 Android host tests across the four modules, 0 failures, with the 22 known Windows skips. `:app` (603) and `:screens` (346) ran fresh. `:shared` (327) and `:designsystem` (126) reused passing results from runs on the same final content.
- **Lint and builds:** lint, and the debug, release and androidTest builds.
- **`prepare-release`:** it accepted `Mooscles-v1.5.19.apk`: versionCode 42, the trusted signer, 3,634,438 bytes, 21,340 more than 1.5.18.
- **APK budget:** `tools/check-apk-budget.ps1` passed: 22,120 bytes over the base (limit 524,288), fonts 612,863 bytes compressed (limit 921,600), fonts and icons 891,912 bytes (limit 1,048,576).

PR CI passed on the merged head, including the release-script jobs on Linux and Windows. On an Android 15 emulator (`Medium_Phone`, API 35), `PilotSheetCaptureTest` captured the 43 new figures with their pt-BR names in both themes, and the owner approved the sheet. A test race found by CI is fixed in the same PR: `ShellNavigationHostTest` now waits for the History list's background query.

Not verified:
- the 1.5.19 APK updating from Build 41 with the in-app updater, which needs the published release;
- the instrumented suites other than the figure sheet capture;
- a real phone: release checks ran on the emulator and the host only, at the owner's request.

## Release 1.5.18 / Build 41

This release has no app changes. Since 1.5.17, only test code and the CI workflow changed (#38, #39, #40). Every Compose test now uses the v2 test rules, whose effect dispatcher resumes on the test thread. That fixes the `DiscardNavigationHostTest` flake, where an effect resumed on a background worker and recomposed off the main thread. A new host test, `ComposeTestRuleVersionTest`, fails on any v1 Compose test import. Room schema 7, the backup format, the DataStore keys, the update store and the app's code, resources and R8 rules are unchanged from 1.5.17.

The Windows workstation ran `build.ps1` end to end:
- **Host tests:** 1,400 Android host tests across the four modules, 0 failures, with the 22 known Windows skips. `:app` ran 603 tests. `:shared` (325), `:designsystem` (126) and `:screens` (346) are unchanged since 1.5.17, so Gradle reused their passing results.
- **Lint and builds:** lint, and the debug, release and androidTest builds.
- **`prepare-release`:** it accepted `Mooscles-v1.5.18.apk`: versionCode 41, the trusted signer `0cd093b2…bb35`, 3,613,098 bytes, the same size as 1.5.17.

Main CI passed for each of the three merged changes; the last run passed with 1,400 host tests. On an Android 15 emulator (`Medium_Phone`, API 35), the two `:app` instrumented tests that moved to the v2 rule passed (4 tests in `UiFeatureSmokeTest` and `UiFlowTest`).

Not verified:
- the 1.5.18 APK updating from Build 40 with the in-app updater, which needs the published release. This is also the first update installed by 1.5.17's updater, so it is the first real run of the Install-tap fix (#33);
- the other instrumented suites;
- a real phone: release checks ran on the emulator and the host only, at the owner's request.

## Release 1.5.17 / Build 40

A saved workout's start and end times can now be edited from its detail screen, in edit mode (#35). The typed `HH:MM` end lands on the start's day, or the next day for an overnight workout, so a workout finished late can be corrected. The repository rewrites only `startedAt` or `endedAt` of a finished workout, in one write transaction, after checking that the start is positive and not in the future and that the end is neither before the start nor in the future. Records are recalculated from the edited history. An Install tap made while returning from Android's "install unknown apps" screen now waits for the install lock instead of being dropped (#33). Room schema 7, the backup format, the DataStore keys and the update store are unchanged. The other changes are test-only: every `:app` host test now opens its own preferences store, which removes the CI stall where a write dropped by an earlier test hung later ones (#36), and two test diagnostics (#32, #34).

The Windows workstation ran `build.ps1` end to end: 1,398 Android host tests across the four modules (`:app` 601, `:shared` 325, `:designsystem` 126, `:screens` 346), 0 failures, with the 22 known Windows skips (`:designsystem` is unchanged, and Gradle reused its passing results); lint; the debug, release and androidTest builds; and `prepare-release`, which accepted `Mooscles-v1.5.17.apk` (versionCode 40, trusted signer, 3,613,098 bytes). New host tests cover the time parser, the repository's validation and backup round trip, the editor's draft, failure and late-echo handling, and the store isolation. On an Android 15 emulator (`Medium_Phone`, API 35), the `:screens` device tests for the workout detail screen passed (30 tests in `WorkoutDetailScreenTest`, including the time editor's layout and its Portuguese, large-font accessibility), as did the History accessibility, tap-budget and flow tests (7 tests).

Not verified: the time editor by hand on a device, the 1.5.17 APK updating from Build 39 with the in-app updater (needs the published release), the Install tap during the permission return on a device, the other instrumented suites, and a real phone (release checks ran on the emulator and the host only, at the owner's request).

## Release 1.5.16 / Build 39

Two updater fixes, with no other app change. When GitHub's API answers that the anonymous rate limit is reached (403/429), the updater now reads `releases/latest/download/update.json`, a plain download outside that limit. It takes the release tag from GitHub's redirect, so the stored APK and release links are the usual tagged ones. With prereleases included and nothing newer in stable, or when that file can't be trusted, the pause stays as before (#30). Returning from Android's "install unknown apps" screen no longer needs a second tap: the two foreground calls that raced for the install lock now run one at a time (#29). Room schema 7, the backup format, the DataStore keys and the update store are unchanged.

The Windows workstation ran `build.ps1` end to end: 1,374 Android host tests across the four modules (`:app` 582, `:shared` 325, `:designsystem` 126, `:screens` 341), 0 failures, with the 22 known Windows skips; lint; the debug, release and androidTest builds; and `prepare-release`, which accepted `Mooscles-v1.5.16.apk` (versionCode 39, trusted signer). New host tests: `AppViewModelInstallHostTest.grantedPermissionContinuesTheInstallWhenBothReturnPathsRace`, which failed before the fix, and three `ReleaseClientTest` cases for the fallback. The fallback's redirect chain was checked by hand against the real GitHub: `latest/download/update.json` → `releases/download/v1.5.15/update.json` → the asset host → Build 38's metadata.

On an Android 15 emulator, the 1.5.16 code was built once more as a temporary versionCode 37 (not committed) and installed fresh, with no install permission. It found the published Build 38 through the API, downloaded and verified it, and asked for the install permission. After one tap on "Allow from this source", enabling it in Android's settings and going back, the install continued straight to Android's Play Protect and installation step. Build 38 was installed with no crash.

Not verified: the fallback on a device while GitHub's limit is actually reached (this network had API requests left during the test), the 1.5.16 APK updating from Build 38 with the in-app updater (needs the published release), and the instrumented device suites (no screen changed).

## Release 1.5.15 / Build 38

The distributed APK moves from the `debug` build to `release`: not debuggable, shrunk and optimized by R8 without obfuscation (`app/proguard-rules.pro`), signed by the same local debug key. On the owner's moto g05 with a 208-workout history, the same code showed its data after 1.0 s instead of 6.3 s, and History, Records and Library scrolled with under 2% janky frames instead of 40–62% ([report](docs/superpowers/reports/2026-12-12-phone-performance.md)). The `preview` build is now built like the release.

On the Windows workstation, `build.ps1` passed end to end: the host tests of the four modules, lint, the debug, release and androidTest builds, and `prepare-release`. `prepare-release` accepted the release APK (3,612,442 bytes, not debuggable, trusted signer `0cd093b2…bb35`) and named it `Mooscles-v1.5.14.apk`. The 19 host tests that always fail on Windows (`ExercisePhotoStoreHostTest` at API 26, `RestTimerExerciseOwnershipPersistenceTest`) are now skipped on Windows hosts only (22 skips: the sdk 26 skip also covers its 3 passing cases); Linux CI still runs them. The APK budget passed against the new release baseline.

On an Android 15 emulator, the published Build 37 APK (SHA-256 matching the 1.5.14 release) was installed with a 208-workout history, an active workout with a completed set, a running rest timer and its scheduled update jobs. The release APK was then installed over it with `adb install -r`. The workout, the completed set and the running timer survived. WorkManager loaded Build 37's scheduled `UpdateCheckWorker` by class name. A manual update check ran the updater code path, which stopped at GitHub's rate limit for this network, as on the owner's phone. The release build then passed:
- backup export (209 workouts, 4 routines) and import planning of that 3.6 MB file ("already on this phone");
- finishing a workout, the summary, and the share card through the system share sheet;
- the rest notification while backgrounded, with −15 s, +15 s and Skip;
- an exercise's progress chart from Records;
- switching to Português (Brasil) and back;
- the component gallery (7 taps) and the open-source licences;
- a custom exercise with a camera photo, then a gallery photo, saved.

No crash or ANR of `com.mooscles` was logged. The optimized preview installed, was not debuggable and scheduled no update work.

CI passed on the change (runs 49056277298 and 49058012923): the host job with the release build, and the APK budget at 0 bytes of growth over the new base (3,612,318 bytes, CI's first release APK), plus the release-script jobs on Linux and Windows.

Not verified yet: the in-app updater downloading and installing a newer optimized build (needs the published Build 38), an import that writes new rows, the instrumented device suites on this branch (they run on `debug`, never on the distributed APK), and the owner's phone.

## Release 1.5.14 / Build 37

On an exercise card that shows a figure or a photo, the equipment line ("Plate-loaded machine · Shoulders") is now one paragraph whose first line is indented by the 16 dp equipment icon, with the icon centred on that line. A long line wraps back under the icon instead of into a narrow column beside it, so those cards are shorter in the active workout, the routine editor and a saved workout. The meta text and its semantics are unchanged; cards without an image still show the equipment icon as the thumbnail. Room schema 7, the backup format and the DataStore keys are unchanged.

The Windows workstation ran 1,370 Android host tests across the four modules (`:app` 578, `:shared` 325, `:designsystem` 126, `:screens` 341). The only failures were the 19 previously recorded Windows-only ones (`ExercisePhotoStoreHostTest` at API 26 and the temp-file rename in `RestTimerExerciseOwnershipPersistenceTest`). Lint, the debug, Preview and androidTest builds and design-token validation passed.

On an Android 15 emulator, the full device suites ran: `:designsystem` 311 tests passed, including the new `ExerciseCardTest.longMetaWrapsUnderTheEquipmentIcon`, and `:screens` 705 tests, 703 passed, 1 intentional skip and 1 failure, `SetTypeAndRemovalTest.undoDoesNotBringBackAStaleDraft`, whose class then passed in full on a rerun (14 tests). The app device tests were not run. The owner checked the wrapped equipment line on a Moto G05 with the Preview build. Release checks use Build 37, the original Android signing certificate and application ID `com.mooscles`.

## Release 1.5.13 / Build 36

The − and + buttons of a set's load step by 1 kg instead of 2.5 kg (5 lb stays 5 lb) in the active workout, the routine editor and a saved workout's editor, which share one step. A load off the 1 kg grid keeps its fraction (82.5 steps to 83.5). The routine editor's exercise menu no longer has Move to top and Move to bottom; dragging by the handle and the handle's four screen reader moves are unchanged. Room schema 7, the backup format and the DataStore keys are unchanged.

The Windows workstation ran 1,370 Android host tests across the four modules (`:app` 578, `:shared` 325, `:designsystem` 126, `:screens` 341). The only failures were the 19 previously recorded Windows-only ones (`ExercisePhotoStoreHostTest` at API 26 and the temp-file rename in `RestTimerExerciseOwnershipPersistenceTest`). Lint, the debug, Preview and androidTest builds, the APK budget and design-token validation passed.

On an Android 15 emulator, the screens device tests of the changed folders and the screens that reuse them passed: the `workout`, `routines` and `workoutdetail` packages and the workout, routines and history sweeps, tap budgets and flows (448 tests). Two device tests that covered the removed menu moves were retired (`TapBudgetTest.moveTheFifthExerciseToTheTop`, and the menu half of `RoutineEditorScreenTest`, now `menuHoldsNoMoves`); the routines flow reorders by dragging only. The rest of the screens device suite and the app device tests were not run, and the new step was not tried by hand. Release checks use Build 36, the original Android signing certificate and application ID `com.mooscles`.

## Release 1.5.12 / Build 35

Exercises in the active workout can be dragged to a new place by the grip handle on their card, as in the routine editor. Move up and Move down left the workout's and the routine editor's exercise menus; screen readers keep all four moves on the handle, and the routine editor keeps Move to top and Move to bottom. The order is written with the existing repository reorder, so Room schema 7, the backup format and the DataStore keys are unchanged.

The Windows workstation ran 1,370 Android host tests across the four modules (`:app` 578, `:shared` 325, `:designsystem` 126, `:screens` 341). The only failures were the 19 previously recorded Windows-only ones (`ExercisePhotoStoreHostTest` at API 26 and the temp-file rename in `RestTimerExerciseOwnershipPersistenceTest`). `SystemBarsThemeHostTest`, which had failed once under load, now waits for the app's dark theme and passed in the full run. Lint, the debug and Preview builds, and design-token validation passed.

On an Android 15 emulator, the whole screens device suite passed (1,024 tests, 1 intentional skip) and the app device tests passed (27 tests, 3 intentional skips). In the real debug app, an exercise of an 80-exercise workout was dragged below the next one: the cards collapsed while dragging, the new order was shown on release and was still there after a force-stop, and the exercise menu showed five items.

On a moto g05 with Android 15 in Brazilian Portuguese, the whole screens device suite ran: 1,017 of 1,024 passed, including the new drag, handle and menu tests. The 7 failures also fail on that phone with the previous `main`: four recreation tests that expect an English device language, `HistoryScreenTest.workoutListRestoresItsNonzeroOffsetAndNewSearchStillReturnsToTheTop`, `WorkoutAccessibilitySweepTest.recordToast` (the test process crashes) and the `ProgressIndexDeviceTimingTest` budget. The app device tests were not run on the phone, because they replace and uninstall the installed `com.mooscles`; the Preview build was installed beside it instead. Dragging by hand on the phone was left to the owner. Release checks use Build 35, the original Android signing certificate and application ID `com.mooscles`.

## Release 1.5.11 / Build 34

The Windows workstation ran 1,370 Android host tests across the four modules (`:app` 578, `:shared` 325, `:designsystem` 126, `:screens` 341). The only failures were the 19 previously recorded Windows-only ones: `ExercisePhotoStoreHostTest` at API 26 and the temp-file rename in `RestTimerExerciseOwnershipPersistenceTest`. Lint, the debug and Preview builds, and design-token validation passed. Six host tests that covered the removed First-record split were retired, so `MIN_HOST_TESTS` went from 1,373 to 1,370.

On an Android 15 emulator, the screens device tests in the packages these changes touch (records, progress, history, summary, workout detail, share, the progress flow and the tap budget) passed: 386 tests in 32 classes. The app device tests (`WorkoutRepositoryTest`, `RestTimerPersistenceTest`) passed: 27 tests. The design-system device suite was not rerun; its only change is a comment.

On a Redmi Note 12 with Android 15, 320 of 321 screens logic tests passed. The failure is the same `ProgressIndexDeviceTimingTest` budget seen since v1.5.9 (356.4 ms median against 60 ms). UI tests did not run on the phone because MIUI blocks test packages from starting activities, and the app device tests were not run there because they replace and uninstall the installed `com.mooscles`.

An isolated Preview with these changes was installed on the same phone. The owner's test workout, a first leg-extension session at 40 kg × 4, showed PRs 1 with a load record and no "First" label. Records are computed from saved sets, so Room schema 7, the backup format and the DataStore keys are unchanged. Release checks use Build 34, the original Android signing certificate and application ID `com.mooscles`. Release notes

## Release 1.5.10 / Build 33

The Windows workstation ran 1,373 Android host tests across the four modules. The only failures were the 19 previously recorded ones: `ExercisePhotoStoreHostTest` at API 26 and the temp-file rename in `RestTimerExerciseOwnershipPersistenceTest`, which pass on Linux CI. Lint, the debug, Preview and androidTest builds, and design-token validation passed. GitHub CI on the pull request passed host tests, lint, the debug build, the APK budget and the four release-script jobs.

All device tests passed on an Android 15 emulator: 429 design-system tests, 27 app tests (`WorkoutRepositoryTest`, `RestTimerPersistenceTest`) and the full 1,029-test screens suite. The screens suite ran in two parts after an interrupted Gradle daemon: 513 tests in 51 classes, then the remaining 40 classes with 516 tests. That suite includes `WorkoutAccessibilitySweepTest.restDocked`, which failed from v1.5.9 until the rest dock change, and `TapBudgetTest.sameAsLastWeekWithoutTarget`, which was updated to the prefilled set.

On a Redmi Note 12 with Android 15, the device logic tests passed: 119 design-system tests and 324 screens tests. `ProgressIndexDeviceTimingTest` missed its 60 ms median build budget on the phone. It measured 325.7 ms on this release and 358.7 ms on v1.5.9 with the same test, so the gap predates this release. UI tests and `ShareCardTimingTest` did not run on the phone because MIUI blocks test packages from starting activities. The app device tests were not run on the phone because they replace and uninstall the installed `com.mooscles`.

An isolated Preview with these changes was installed on the same phone for the owner's own checks. Before the empty-workout fix, the reported case (a cable crunch whose second set started at the 50 kg × 10 record instead of the Previous 45 kg × 15) was reproduced from that Preview's database. Its corrected start is covered by `RoutineTargetPersistenceTest.emptyWorkoutSetsCopyThePreviousColumnIncludingAddedSets`. After the fix, the owner tested the Preview on the phone and reported that it worked as intended: the new sets started with the expected weight and reps, and the cable crunch's second set started at the Previous 45 kg × 15. Release checks use Build 33, the original Android signing certificate, application ID `com.mooscles` and Room schema 7. Release notes

## Release 1.5.9 / Build 32

The feature checks used the same application code before the version bump. The layout and sharing changes passed 120 focused host tests and 79 Android 15 emulator tests. The target-prefill follow-up passed 259 focused host tests and 37 Android 15 emulator tests, including the prior layout and sharing regressions. These test selections overlap. Lint, design-token validation, and the APK budget check passed.

An isolated Preview on a Redmi Note 12 with Android 15 verified aligned set rows, the compact timer, PR selection in the exported PNG, four-page sharing, and the Android share chooser. In a synthetic bodyweight squat workout, the next quick workout filled both 5 kg and 12 reps. After a new 5.25 kg × 8 PR was saved and the app reopened, the next quick workout used the new pair. A routine-based PR updated its matching set and kept the other set's unweighted target. The phone ran the Preview variant with its own test data.

Release checks use Build 32, the original Android signing certificate, application ID `com.mooscles`, and Room schema 7. Release notes

## Recovery release 1.5.7 / Build 31

The runtime source matches the original `v1.5.7` tag at `ce87bcebec0cbd90103ab87b858089af5428ed7e`. The four source and test files from the Build 30 share-card change were restored from that tag. The separate Build 30 Robolectric test setup fix and later repository documentation are retained. Build 31 uses the original package, signer, Room schema 7, and updater format. Recovery notes

The share-card tests cover the restored per-load PR rows, the per-workout count, and the best working set. Recovery verification covers three independent paths: exact-commit Android CI and packaging, installation over Build 30 with synthetic saved workouts, and discovery through the public stable channel.

## Release 1.5.8 / Build 30

Feature verification passed **193 focused Android host tests** and **61 Android 15 emulator tests**. A synthetic workout with a prior **15 kg × 5** lateral raise record reproduced **5 kg × 8** in the card's Records list and a total of **5 PRs**. The corrected preview and actual PNG showed **4 PRs**, with **15 kg × 3** still listed as the workout's best set. A four-page export repeated the same PR total in every header. The emulator opened Android's share chooser and stopped there. Saved workout details still show per-load records.

The release increments the Android build number and keeps application ID `com.mooscles`, minimum API 26, Room schema 7, and the existing updater format. Release packaging uses the original signing certificate. The feature emulator run used synthetic data on the same application code before the version bump. GitHub Actions covers the release source, and public updater discovery is checked separately from installation. Release notes

The first pull request host run timed out in `UiFlowHostTest` while setting preferences on Robolectric's paused main thread before the activity started. The test now uses its existing asynchronous preference setup after launch, with the same values and assertions. The focused host test passed locally after the adjustment.

## Release 1.5.7 / Build 29

Build 29 adds swipe-to-remove with Undo in the Train routine editor and independent **Follow the record** targets for each planned set. The additive Room v6 → v7 migration adds the nullable `workout_sets.sourceRoutineSetId` column. Older workout sets keep their saved values with a missing origin, so an unlinked result leaves existing targets in place. Backup format v1 accepts older files and validates optional planned-set origins during import. The release uses application ID `com.mooscles`, minimum API 26, and the original debug signing certificate. Release notes · Implementation plan

Reused feature verification from November 17 includes **100 focused host checks** and **13 Android 15 emulator checks** for per-set targets, migration, backup, and workout completion. The earlier swipe implementation passed **13 focused host checks** and **50 Android 15 emulator checks** for navigation, removal, and Undo. These runs overlap, so the counts are individual results. The broader Windows run reproduced 19 known photo and rest-timer host failures. The final focused rerun passed.

Release verification uses a separate Preview app with synthetic data for the two phone flows. The production debug APK, signing and metadata checks, and public updater discovery are verified separately during the release process.

## Release 1.5.6 / Build 28

Weekly Sets by Muscle uses the existing saved History index. The feature run passed 34 History model tests, seven resource parity tests, all 20 History screen tests on an Android 15 emulator with synthetic workouts, lint, design tokens, and APK budgets. See the Weekly verification for the tested cases and screenshots.

Release checks cover Android CI, fresh debug packaging, the original signer, and public updater discovery from Build 26. Build 28 uses the existing `com.mooscles` application ID, schema 6, and update metadata format. Updater discovery and on-device installation are separate checks. Release notes

The JVM progress-index scaling check warms and alternates the full and half histories, then uses current-thread CPU time where the clock is suitable to reduce the effect of runner scheduling. Windows uses elapsed time because its JVM CPU clock reported coarse increments. The check keeps the original scaling threshold and elapsed-time build and query limits.

The History tab host tests now wait for the workout card after navigation. Tag CI for the unpublished Build 27 candidate twice reached an assertion while the History query was loading. Build 28 retains those assertions and uses a new tag for the corrected source.

## Release candidate 1.5.4 / Build 26

See the release notes, Phase 5B verification and performance comparison. The version bump preserves package `com.mooscles`, schema 6, the original distribution signer and the updater contract. Build 26 is above the latest distributed Build 25.

The previously verified Phase 5B source passed 20 affected Android History/Progress UI tests after the muscle-map change. The isolated offline upgrade preserved encoded data and preferences, exact set values and the running timer. Phone rendering measurements used an isolated Build 25 with synthetic data. Android-only local release preparation is separate from public delivery and installation.

The local candidate passed 934 Android host tests, clean APK packaging, lint, design-token checks and APK budgets. The APK matches the previous release's signing certificate. The exact merged source is packaged again before publication.

The owner approved a v1.5.4-only condition in [CI](.github/workflows/ci.yml). The release uses the `codex/phase5b-history` push with the `ci: prepare Android-only v1.5.4 release` subject, the same-repository PR titled `Release v1.5.4: Phase 5B (Android only)`, its merge to `main` from the Build 25 source using that merge subject, and the `v1.5.4` tag push. Only the iOS job is skipped for these events. Android and release-script checks stay enabled.

## Full release 1.5.3 / Build 25 — 2026-11-04

Combines the unchanged startup fast path/forward-entry fade removal from beta Build 24 with the PR-statistic follow-up. Fresh release checks select all relevant host classes across startup, state preservation, navigation, summary/sharing/localization and updater/signing, plus the retained affected Android screen classes, lint, common metadata, design tokens, clean packaging and APK budgets. Prior performance traces and real preview/chooser observations remain separately identified; they do not establish a general performance improvement.

The PC-only backup is outside the project and excluded from all commits and assets. Package `com.mooscles`, original debug signer, minimum API 26, schema 6 and saved formats stay compatible. Build 25 exceeds published beta 24 and the connected phone's stable 23. Final metadata must come from the fresh Build 25 APK, followed by independent draft/public asset downloads and actual stable-channel update discovery for installed Builds 23 and 24. Discovery is not installation verification.

The normal PR process is used for stable main. The release helper's broad default test run and clean-tree requirement are unsuitable for the preserved unrelated `gradle.properties` edit, so publication uses the equivalent guarded draft/upload/download-verify/publish path with the existing `prepare-release.ps1` signer checks. The final publication is explicitly `draft=false`, `prerelease=false`, Latest. Release notes.

Fresh local release verification passed **163 relevant host tests**, **22 affected Android 15 emulator screen tests**, common metadata, clean debug build, design tokens (169 files) and APK/font/icon budgets. Lint has **0 errors / 21 existing warnings**. The final APK is **24,964,066 bytes**, SHA-256 `2fd38c9bb10a8c7e0c7ecab3c35c7219ddf1b3c0cec8cb8e6ef1c41ce791784c`; its original `0cd093b2…bb35` signer is retained. Updater source matches both distributed v1.5.2 and beta Build 24. Final public discovery is exercised against the actual unchanged implementation after publication. Physical-phone production data remains untouched; prior phone evidence and final-version release checks are separate.

## Prerelease 1.5.3-beta.1 / Build 24

Reuses the unchanged implementation's 70 passing focused host tests, optimized Redmi Note 12 / Android 15 measurements, decoded early frames and state-preservation checks. These established less PR preparation CPU and removal of translucent forward-entry overlap, **not** a consistent overall startup or scrolling speedup. Initial layout and occasional shader compilation remain. The old literal starting overlay is not present in this checkout; skeleton placeholders are preserved.

Fresh release checks cover updater channel/metadata/signing policy, final versioned debug packaging, APK budgets, actual package/version/original certificate and metadata generated from the final bytes. Published assets must be independently downloaded and compared, and the unchanged distributed updater exercised against the public prerelease and stable channels. The prior full release v1.5.2 must remain Latest. Release notes.

Version 24 exceeds all inspected published metadata and connected production/test installations (maximum 23). Application ID `com.mooscles`, minimum API 26, schema 6, original debug signer, preferences, timer and updater formats remain unchanged. No additional production-phone installation or performance recording is performed merely for the version bump. Reused phone input/state checks and update discovery do not prove installation of this final APK; Android may require approval. Phase 5/5B remains paused.

The existing publication helper demands a completely clean tree and always reruns the broad build script. To preserve the unrelated `gradle.properties` edit and honor focused verification, this publication uses the authorized manual draft/assets/verification/publish fallback, with explicit `draft=false`, `prerelease=true` and `latest=false`, while retaining the existing `prepare-release.ps1` signer and artifact checks. Source/tag publication follows the existing development-branch PR-to-Test process; stable main is not merged for this prerelease.

Fresh local checks passed: **25 updater/signing tests** (ReleaseClientTest 15, ApkVerifierTest 10), clean debug build, lint (**0 errors / 21 warnings**) and all APK/font/icon budgets. Final APK: **24,963,682 bytes**, SHA-256 `f1df386d11b821296f5234da4f5e4856302fbc2cabf286eed955e26e0b07e901`. Package/version and the original `0cd093b2…bb35` signer were verified against the downloaded stable v1.5.2 APK. The updater source is unchanged from that distributed tag. Public delivery checks and repository CI are separate from these local results.

## Release 1.5.2 / Build 23

Shared-workout wordmark release. Reuses 22 passing host checks, 6 passing Android 15 device checks, real preview/chooser observations and PNG inspections for the unchanged implementation. Version-only preparation uses a fresh clean APK build, lint, package/version/original-signer and size checks, then metadata generated from the final APK. Source changes follow normal PR CI; publication includes independent asset downloads and stable updater-discovery verification.

The app remains `com.mooscles`, schema 6, minimum API 26, debug-signed with the original distribution certificate. Build 23 exceeds all inspected distributed metadata (maximum 22); no device is connected for this publication. Source artwork is 260×72 and can be soft when enlarged. Physical-device/iPhone installation and WhatsApp recipient UI were not repeated. Release notes. Phase 5/5B remains paused.

Fresh local preparation passed the clean debug build, lint (**0 errors / 21 warnings**), design tokens (169 files), and APK/font/icon budgets. The APK is 24,963,674 bytes, SHA-256 `bbef39264f7776699b3093ed87c38d34330ef47d4beee07a20b6a38e2b4e67c6`, using the original `0cd093b2…bb35` certificate. The unchanged implementation's 28 focused checks and recordings were reused, without another local full-suite or benchmark run.

## Release 1.5.1 / Build 22

Language selection and launcher-icon release, preserving `com.mooscles`, the original debug distribution signing identity, schema 6 and existing workout data. Phase 5/5B remains paused.

The unchanged implementation reuses its 70 passing focused checks and Android 15 emulator observations. New version information requires fresh packaging, package/version/signer verification and metadata generation; release preparation additionally checks Android lint and APK size. Release notes and limits distinguish reused implementation evidence, fresh artifact verification and unverified physical-device installation.

Fresh local release checks: **25 updater tests passed** (`ReleaseClientTest` 15, `ApkVerifierTest` 10); clean debug build passed; lint **0 errors / 21 warnings**; APK/font/icon budgets passed. The versioned APK is 24,948,237 bytes with SHA-256 `4577ec583d2050350749848c391b33f2bb01ce137b07999663557400db5a66da`, signed by the same `0cd093b2…bb35` certificate. All inspected distributed metadata and the authorized connected test phone were at Build 21 or lower. The phone was queried read-only; no new installation or data reset was performed for publication.

## Release 1.5.0 / Build 21

Version name **1.5.0**, version code **21**, above the 1.4.6 stable release (Build 17) and the 1.4.7 prereleases (Builds 18-20, beta.3 on 2026-10-31). It brings the whole redesign from the fork, phases 0 to 5A:

- Phases 0-1: export/import, records off the main thread, portable build scripts and CI, new toolchain (Room 2.8 with the SQLite driver) and the `:shared` Kotlin Multiplatform module: 1A, 1B, export/import, macOS build.
- Phase 2: the `:designsystem` module and Settings in Portuguese: report.
- Phase 3: active workout, summary, share card and app shell (`:screens`): report.
- Phase 4A: exercise library, detail, body map and custom exercise form: report.
- Phase 4B: routines, folders, editor, photos: report; and the exercise figures (20-exercise pilot to 285 of 287): final.
- Phase 5A: charts, exercise progress and the Records timeline: report.

Compatibility: Room goes from schema 5 to **6** through the additive `MIGRATION_5_6` (`routine_sets.warmup`, `INTEGER NOT NULL DEFAULT 0`), covered by host and iOS migration tests. No DataStore key changed. The `applicationId` (`com.mooscles`), the signing identity and the `update.json` contract are the same. The 1.4.7 beta features are not included.

Latest CI: run 41253719805 on the fork `main` at `1aa69bd`: host 1264 tests; iOS simulator `:shared` 280, `:designsystem` 414 and `:screens` 892.

Not verified:

- Anything on a physical phone: TalkBack, haptics, 120 Hz behaviour and the Samsung keyboard.
- Anything on an iPhone; iOS was only compiled and tested on the CI simulator.
- Performance was measured on the emulator only.
- The final release APK, signed with the original key, has not been installed over a real 1.4.6.

Release preparation (2026-11-01): `tools/publish-release.ps1` built the tagged commit `96336a6` in a clean worktree, ran **551** `:app` unit tests (0 failures) and debug lint (**0** errors), and produced `Mooscles-v1.5.0-debug.apk` (24,754,115 bytes, SHA-256 `7b7f7477…2306e`) signed only by the existing certificate `0cd093b2…bb35`, with `update.json` at versionCode 21. Before publishing, the official v1.4.6 APK from the GitHub release was installed on the Android 15 emulator, opened, and then replaced in place with this APK (`adb install -r`): the database went from `user_version` 5 to 6, the 287 catalog exercises and the default folder were kept, and the app opened on the new Train tab with no crash. This was an emulator with a fresh 1.4.6 install, not a phone with a real history.

## Release 1.4.6 / Build 17

This release skips historical PR baseline work for active sessions without eligible
completed working sets, shares historical indexes/baselines with value-based
invalidation, and consolidates set-editor draft persistence. The application ID,
existing debug signing certificate, Room schema 5, saved data formats and updater
implementation remain unchanged. VersionName is **1.4.6**, versionCode **17**,
above the highest published metadata build (16) and the prior local test builds.

The implementation passed **378 host tests across 55 suites**, debug lint
(zero errors / 21 warnings), and debug/instrumentation builds. Fifteen focused
regressions cover historical invalidation, equivalence with a frozen v1.4.5
calculation oracle, and exact-weight/draft restoration. Three focused checks
passed on a Redmi Note 12 running Android 15 in an isolated measurement package:
real saved-session editing and Activity recreation, repeated discard/folder/tab
navigation, and real keyboard/focus/timer placement. Production app data remained
unchanged across all eight database tables and both preference files. These
checks do not constitute installation of the final production release APK.

Eight R8-optimized physical-phone captures measured roughly 29–31% shorter Start
frame-commit readiness and 48% lower initial editor composition cost. Scrolling
deadline misses were essentially unchanged (2.712% to 2.722%). The readiness proxy,
small sample, trace limitations and two missing surface-token links are documented
in [PERFORMANCE.md](PERFORMANCE.md); no whole-screen scrolling fix is claimed.

Release preparation tests the exact clean committed-source archive, excluding
unrelated local Gradle settings. The existing guarded publisher verifies the
package/version/certificate and metadata, downloads draft assets to compare their
bytes, then publishes with `draft=false`, `prerelease=false` and Latest status.
Final build/public-delivery results belong under ignored `.tooling/release-v146*`.
The previously retained local release backup is outside the repository and is
not a release asset. Earlier verification sections remain historical records.

## Phase 5A charts, progress and Records (unreleased, fork branch) — 2026-10-31

Branch `feat/phase5a-progress` in the fork, not in a published release. It adds the chart components in `:designsystem` (own drawing, no library), the exercise progress screen (route `exercise/{id}?metric=`), the new Records tab as a timeline, the sparkline on the exercise detail's history card, and one shared progress index built off the main thread. The old Records and exercise history screens are gone. No data change: Room stays at version 6, no DataStore key changed, `versionCode` 16 and `versionName` 1.4.5 are the same. Full report: `docs/superpowers/reports/2026-10-31-phase5a-verificacao.md`.

Verified:

- Host and iOS simulator tests on CI: run 41232962795 at `096ec3c` (Push 2): host 1258, `:shared` 280, `:designsystem` 405 and `:screens` 877 on the iOS simulator, all passing (Push 1, run 41215063507 at `fe6cf43`: 1212, 280, 404 and 747). The current minimums in `ci.yml` (host 1260, `:designsystem` 411, `:screens` 886) come from the later commits (`8bddc89`, `d704237` to `4d5c529`), which have **not** been through CI yet.
- Android 15 emulator, full suites once (`a0eab5f`): `:designsystem` 405, `:screens` 881 (one opt-in skipped) and `:app` 25. One `UiFlowTest` failure (it assumed automatic rest was on in the data already on the emulator) was fixed in test code only and rerun. After that only the touched classes were rerun.
- Spike S1 (own charts instead of a library): approved on the emulator and on the iOS simulator (chart components 58,084 bytes of dex, under the 60 KiB limit); the scroll check with a chart on screen gave 4.0-5.4% janky frames against 3.4-4.6% for the same gesture without one.
- Touch budget (emulator, real view model and database): see the current record of an exercise 2 taps (the focus on the search field counts as a tap, as in the baseline measured on the old screens), from the record to the progress screen 2, see the estimated 1RM 3.
- Upgrade in place on the emulator from the fork's main (`596c5bd`, database v6) with network off: `user_version` 6 before and after, same schema, byte-identical preferences file (same MD5), the running rest kept its deadline, the same 208 workouts and 12,688 sets, 480 record events and 246 current records, and the export after matched the export before except `exportedAt`.
- Offline: on a fresh install with the network off and the large history imported, the Records tab, search, chips, every metric and period of the progress screen, "View data" and the history card sparkline worked; the branch adds no network call and no manifest change.
- Debug APK size (local build, CI base `e6ada6a`): +284,839 bytes. That is inside the limit for 5A and 5B together (524,288), and **22,695 bytes over the 5A-only goal** (262,144); 5B keeps 239,449. Measured before the Task 17 fixes and not measured again. No new dependency (the dependency tree diff is empty).
- Performance on the emulator (R8 build for the index): building the index on the large history took a median of 3.9 ms; the Records timeline with "Current only" scrolled with 3.2-3.7% janky frames (budget 5%). Queries and keystrokes were measured only on the debuggable test APK (p95 under 2.6 ms).
- Screen critique (Task 17): one high finding (the week started on Monday under a per-app language without a region) and seven medium ones fixed; the high one with a device test that failed on the old code. The Added weight measure is now called "Peso adicional" everywhere in Portuguese.
- The compatibility paths (`data/`, `timer/`, `shared/src/androidMain`, `updates/`, both `AppPreferences.kt`, both `build.gradle.kts`, `shared/schemas`) have an empty `git diff --stat` against main, so the `compat-reviewer` was not needed.

Not verified:

- The Library scroll used as the control measured 1.75-2.3% janky frames, against about 1% in phase 4A. It is **not attributable to 5A**: the Library code is unchanged, and the gesture had to move off the search field while the Mac was almost out of memory. It needs a recheck on the preview build on the S23.
- The chart was **not measured again** after Task 17 put its drawing in a `graphicsLayer`. The layer only avoids re-recording the drawing, but that is not a frame measurement.
- The queries and search keystrokes on the R8 build (only the index was measured there).
- The label drawn inside the "PR" and "First" badges cannot be measured for clipping; it was checked only in the 200% font captures.
- The first day of the week now comes from `LocaleManager.getSystemLocales()` on Android 13 and newer. The path below Android 13 (`Resources.getSystem()`) was not run, and the iOS path (`NSLocale`) was only compiled.
- The large test history uses ids that are not catalog ids, so some captures show the stored English names in Portuguese. That is the specified behaviour for such exercises, not a defect.
- Anything on an iPhone: VoiceOver reading the chart summaries and table rows, dragging on a chart, performance.
- Anything on a physical Android phone: a real TalkBack session, dragging the chart selection with a finger, 120 Hz, performance on the S23 Ultra, Android 8 to 14.
- Whether the charts motivate people to come back, and how good the estimated 1RM is for people who train.
- The full device suites after `a0eab5f` (only touched classes were rerun) and the whole `:app` host suite after Task 17: CI does that on the next push.
- The upgrade from a published APK signed with the original key: the key is not on this Mac, and v1.5.0 is not published. The rest notification in the background after the upgrade was not checked either.

## Phase 4B routines (unreleased, fork branch) — 2026-10-30

Branch `feat/phase4b-routines` in the fork, not in a published release. It adds the new Train tab (folders, routine cards), the routine editor (drag and drop, planned sets with warm-ups, per-exercise rest), the target line on the active workout card, the custom exercise photo (gallery or camera, Android only) and the multi-select exercise picker, in the `:screens` module (English and Brazilian Portuguese), the reorder component in `:designsystem`, and the routine commands in `:shared`. The old Train and routine screens are gone. Room moved from version 5 to **6** (`routine_sets.warmup`, `INTEGER NOT NULL DEFAULT 0`, additive `MIGRATION_5_6`; `6.json` is KSP-generated); the backup gains an optional `warmup` field and keeps format version 1. versionCode 16 and versionName 1.4.5 are unchanged; no DataStore key, updater contract or signing change. Full report, in Portuguese: docs/superpowers/reports/2026-10-30-phase4b-verificacao.md.

Verified:

- Host tests: 1086 on CI (run 41169992244, `a855a9e`), 0 failures; on the iOS simulator `:shared` 275 (including the 7 entry-point tests and the real v5 to v6 migration on the bundled SQLite driver), `:designsystem` 375 and `:screens` 641, all passing, including the routines end-to-end flow test. On run 41157443080 (`41a727a`) the first attempt of the host job hit the 45-minute job limit inside `:app:testDebugUnitTest` with no failure logged; the rerun passed in about 6 minutes. If it recurs, take a thread dump before guessing.
- Android 15 emulator, full suites once (`4694edc`): `:designsystem` 373, `:screens` 640 and `:app` 25. One harness-timing failure in the photo form tests and one race in `UiFlowTest` were fixed in test code only and rerun (8 consecutive green runs of the photo class, against 1 failure in 4 before); evidence, not certainty. Two merges landed after these runs (the iOS drag fix and the copper equipment color); only the affected classes were rerun (drag classes 80 of 80, figure test 10 of 10).
- Touch budget (emulator, real view model and database): build a 5-exercise routine 9 taps (13 on the old screens), move the 5th exercise to the top 2 (4), add a set like the one above 1 (1), mark a planned set as warm-up 2 (new), start a workout from a routine 1 (1).
- Upgrade in place on the emulator from the fork's main (`2359ab6`, database v5) with network off: `user_version` 6, none of the 21 planned sets became a warm-up, byte-identical preferences file (same MD5), the running rest kept its deadline, and the export after matched the export before except `exportedAt` and the new `"warmup": false`. Gallery and camera photo both worked without any permission prompt.
- Offline: on a fresh install with the network off, folders, the editor, the multi-select picker, the target line and a custom exercise with a gallery photo worked; the branch adds no network call, and the manifest gains only a `<queries>` entry for the camera intent (no new permission).
- Drag and drop (spike S2): the reorder component passed on the emulator and on the iOS simulator on CI, with the gesture cancellation covered on Android only. Photo pipeline (spike S4): upright, under 300 KB, about 16 MB native peak and no permission on emulators with API 26, 28 and 35.
- Debug APK size (local build, CI base `739a800`): phases 4A and 4B together +734,829 bytes (limit 1,048,576; 4B alone +284,661). No new dependency (the dependency tree diff is empty).
- Accessibility sweep in tests: labels, 48 dp targets, no clipped number or button text and the reorder actions on the handle, at font scales 1.0, 1.3, 2.0 and 2.01, at 320 and 412 dp, in both themes.
- The detail figure no longer asks for frames while it holds a pose (about 0.3 frame callbacks per second during pauses, 60 before; emulator).

Not verified:

- Performance is **not proven**. The Task 18 measurements ran while the Mac was under heavy load (the Library, which this phase did not touch, went from 0.5-1.5% janky in phase 4A to 36-62%), so the jank of dragging in the editor and of scrolling the workout cards cannot approve or fail the phase. Two clean runs of the Train tab scroll with 30 routines gave 2.83% and 4.35% (budget 5%), which is not a stable repetition. The Task 19 re-run (2026-10-31) was contaminated too: the control scroll measured 34.3-52.4% janky under a load average of 3.3-6.2 and 15.2 GB of swap, so the frame budgets stay unproven until a free machine or a physical phone measures them. Saving the new order after a drag is proven (Task 18).
- Anything on an iPhone: VoiceOver, dragging with a finger, the figure, performance. The photo picker and camera do not exist on iOS.
- Anything on a physical Android phone: a real TalkBack session for the reorder actions (the announcement was proved through the live region, not heard), the real camera, the One UI photo picker, photo orientation from other manufacturers, 120 Hz dragging, battery of the detail figure, Android 8 to 14.
- A HEIC photo on Android 9 (API 28) can come out sideways, and on Android 8 (API 26) it does not decode (the app shows the photo failure message). Accepted risk, measured only on emulators.
- Whether the figures, cues and names are good for people who train; the owner approved the 20 pilot figures (gate G1) on 2026-10-30, with the equipment drawn in copper, but the other figures depend on the batches that come next.
- The rest notification in the background after the upgrade, and the "Upgrade record" routine in the editor after the upgrade (only "Upgrade custom" was opened).
- The `present()` timing of the whole large history after this phase (the samples are one set or one order), and the full device suites after the last two merges.
- The release path from a published APK signed with the original key: the key is not on this Mac, and v1.5.0 is not published.
- Screen critique (Task 19): one high finding (the name sheet hid behind the keyboard) and three medium ones fixed, each with a test that failed first; device run of the 14 touched `:screens` classes 254/255, then the fixed class 23/23. Deferred: the editor list jumping about 40 dp when the first card is lifted (needs a real finger) and the grey system bars of sheets and dialogs in the light theme (their icons are right).
- The final whole-branch review found that the custom exercise form could reopen with the previous exercise after the save hand-over (the new exercise was then never created). Reproduced by `LibraryScreenTest.nextFormAfterTheHandOverStartsAfresh` (red before the fix) and fixed in `a855a9e`; the five touched classes passed 91/91 on the emulator.

## Phase 4A exercise library (unreleased, fork branch) — 2026-10-30

Branch `feat/phase4a-library` in the fork, not in a published release. It adds the new Library tab, exercise detail, custom exercise form and exercise picker (in the `:screens` module, English and Brazilian Portuguese), the figure renderer and body map in `:designsystem`, and the exercise data in `:shared` (anatomy, pt-BR names, aliases, bilingual search index and the `createCustomExercise` action) for all 287 catalog exercises, with figures for a pilot of 20. versionCode 16 and versionName 1.4.5 are unchanged; no Room schema, DataStore key, updater contract or signing change. Full report, in Portuguese: docs/superpowers/reports/2026-10-30-phase4a-verificacao.md.

Verified:

- Host tests: 935 on CI (run 41046481599, `2784ed1`, the merged phase 4A head), 0 failures; on iOS simulator `:shared` 259, `:designsystem` 340 and `:screens` 433, all passing on the first attempt, including the end-to-end library flow test with its screenshots.
- Android 15 emulator, full suites once: `:designsystem` 339 (one order-dependent test failure, fixed in test code and rerun), `:screens` 430 of 430 (1 opt-in capture skipped) and `:app` 25 with 0 failures (2 opt-in fixtures skipped); the classes touched afterwards were rerun.
- Touch budget: finding an exercise by muscle and opening it takes 3 taps (4 on the old screen); creating a custom exercise takes 4 taps plus typing (6 plus typing before).
- Upgrade in place on the emulator from the fork's main (`739a800`), with network off: database still version 5, byte-identical preferences file (same MD5), the running rest kept its deadline, and the export after matched the export before.
- Offline: on a fresh install with the network off, the library, search (Portuguese on an English screen), filters, detail (figure, map, cues), form and picker worked, and the branch adds no network call.
- Performance on the emulator (R8 build, catalog plus 300 custom exercises): a search keystroke median 0.50 ms and p95 1.25 ms (budget 4 and 8 ms); fast scroll of the whole library with figures 0.61% janky (budget 5%); the detail figure stops drawing frames in the background. Opening a tab or a detail is composed on the second frame after the tap, as on every route of the app shell (History behaves the same), not the next.
- Debug APK size (local build, CI base `739a800`): +450,168 bytes (limit 629,146). No new dependency (the dependency tree is identical).
- Accessibility sweep in tests: labels on every clickable node, 48 dp targets, no clipped number or button text, at font scales 1.0, 1.3, 2.0 and 2.01, at 320 and 412 dp, in both themes and both languages.
- Fixed along the way (pre-existing): after a recreation (language, theme, font size or density change) on a screen above another tab's root, the bottom bar marked Train.

Not verified:

- Anything on an iPhone: VoiceOver, the figure and the map on a device, performance, the real keyboard. The end-to-end library flow test on the iOS simulator had not run on CI when this was written.
- Anything on a physical Android phone: a real TalkBack session (the reading order comes from the accessibility tree and tests), 120 Hz, Android 8 to 14. The detail figure keeps the frame callbacks running at about 60 Hz while it holds a frame (13 draws per second); its battery cost was not measured.
- Whether the figures, cues and names are good for people who train, beyond the screen critique and the content review. Gate G1 (the owner approving the 20 pilot figures) is pending; the sheet was delivered on 2026-10-30.
- The `MSearchField` (and the phase 2 item #11, the field reading its value before its name) with a real TalkBack.
- The name shown by the automatic-rest timer and its notification stays the stored name (English), until the view-model messages are localized.
- The release path from a published APK signed with the original key: the key is not on this Mac, and v1.5.0 is not published.

## Phase 3 active workout redesign (unreleased, fork branch) — 2026-10-29

Branch `feat/phase3-active-workout` in the fork, not in a published release. It adds the `:screens` module (the new active workout, end-of-workout summary, share card and app shell, in shared Compose Multiplatform code, English and Brazilian Portuguese), the ongoing rest notification with actions, a new launcher icon and a side-by-side `preview` build. versionCode 16 and versionName 1.4.5 are unchanged; no Room schema, DataStore key, updater contract or signing change. Full report, in Portuguese: docs/superpowers/reports/2026-10-29-phase3-verificacao.md.

Verified:

- Host tests: 815 in 137 classes on CI (run 40958575207, `f646dfd`, the merged phase 3 head), 0 failures. One earlier CI host run failed only on the known wall-clock timing test `WorkoutCalculationsBatchTimingTest` (see the phase 2 notes).
- Shared screen and design system UI tests on the Android 15 emulator (Pixel 8 profile), full suites once at the end of the phase: `:screens` 294 of 294 and `:designsystem` 295 of 295; `:app` instrumented tests 25 with 0 failures (2 opt-in fixtures skipped) — `UiFlowTest` timed out once at the routine-save wait right after an emulator restart and passed when rerun alone.
- iOS simulator (CI, run 40958575207): `:shared` 224, `:screens` 293 and `:designsystem` 295, all passing, including an end-to-end active workout test over the real view model, Room database and DataStore, which also saves screenshots of each state. The expanded timer's ring now picks the largest type that fits its circle, so iOS-sized 200% text no longer reaches the ring (it failed once on CI before that fix).
- Tap budget: no measured flow takes more taps than the old workout screen (for example, completing a set equal to last week's: 6 → 1; one load step up: 8 → 3).
- Accessibility sweep in tests: labels on every clickable node, 48 dp targets (56 dp for workout actions), no clipped number or button text, at font scales 1.0, 1.3, 2.0 and 2.01, at 320 and 412 dp, in both themes.
- Upgrade in place on the emulator from the fork's main (`4f2911c`), in Portuguese and pounds, with an active workout and a running rest: same sets, byte-identical preferences file (same MD5), the rest ended at its saved deadline, the ongoing notification appeared in the background with its three actions, and the export after matched the export before except for the finished workout.
- The `preview` build installed beside the debug app: separate launcher entry and empty data, the real app's preferences file unchanged, and no update work scheduled.
- Performance on the emulator (R8 build, 208-workout history): the set check fills on the next frame with no database or presentation work on the main thread; timer ticks recompose no card, row or tab; fast-scroll p95 25 ms against 26 ms on main. Start to editable workout: median 306 ms against 252 ms on main, within this emulator's noise but in the slower direction.
- Debug APK size (CI clean build): +532,492 bytes over the post-phase-2 main (limit 1 MiB). Only new dependency: `kotlinx-datetime` 0.8.0.
- Fixed along the way (pre-existing): the status and navigation bar icons turned dark over the dark theme after rotating between the two landscape orientations.

Not verified:

- Anything on a physical Android phone: a real TalkBack session (none of the 11 spec items was heard with TalkBack; the reading order comes from the accessibility tree and tests), haptics, 60 fps on a reference device, the notification on the lock screen, Android 8 to 14. The owner has not yet installed the `preview` build.
- The timer's hidden announcement node holding no text between announcements was checked only at the semantics level, not with real TalkBack or `AccessibilityNodeInfo`.
- Start to editable workout on a real device (+54 ms median on the emulator, within noise).
- On a cold start, the system bars follow the system theme for about 1–2 seconds until preferences load (pre-existing).
- Anything on an iPhone: VoiceOver, haptics, the real keyboard (the simulator does not open one; tests inject insets), the back gesture, performance and a visual review.
- The release path from a published APK signed with the original key: the key is not on this Mac, and v1.5.0 is not published.
- Exercise names, the old screens (Train, routines, library, history, records), the old share preview and the updater and backup messages stay in English on a Portuguese phone, as decided.

## Phase 2 design system and Settings (unreleased, fork branch) — 2026-10-28

Branch `feat/phase2-design-system` in the fork, not in a published release. It adds the `:designsystem` module (tokens, components, fonts, icons, English and Brazilian Portuguese strings, a hidden component gallery and an open-source licenses screen) and rebuilds Settings with it. versionCode 16 and versionName 1.4.5 are unchanged; no Room, DataStore, updater or signing change. Full report, in Portuguese: docs/superpowers/reports/2026-10-28-phase2-verificacao.md.

Verified:

- Host tests: `:app` 377, `:designsystem` 66, all passing. The last green CI host run before the final critique fixes ran 611 tests (`:app`, `:shared` and `:designsystem`).
- Design system UI and common tests on the Android 15 emulator (Pixel 8 profile): 189 of 189.
- Contrast: all 50 text and non-text pairs of the spec meet WCAG 2.2 AA in both themes, computed from the tokens by `ContrastTokensTest`; the component combinations changed by the screen critique by `ComponentColorsTest`.
- Fonts: tabular figures in Barlow Condensed and the Inter weight axis measured on the emulator and the iOS simulator (CI) in the font spike; `TnumRegressionTest` and a HarfBuzz check keep them in CI.
- Debug APK size (clean build): +1,323,135 bytes over the post-1B base (limit 1.5 MiB); fonts 645,546 bytes compressed (limit 900 KiB); fonts and icons 835,411 bytes (limit 1 MiB).
- Dependencies: no existing `:app` runtime dependency changed version; Compose Multiplatform 1.12.2 resolves to the Jetpack Compose 1.12.1 the app already used.
- Upgrade in place on the emulator, from the fork's main (`4f698a8`) to this branch, with an active workout and a running rest timer: the preferences file stayed byte-identical, the workout resumed and the timer kept its deadline.
- Settings in English and Portuguese, light and dark, at 200% font scale; the gallery's pages in both themes and at 200%; reduced motion turning springs into fades. Screenshots are in the report folder.
- Fixed along the way: rotating the screen after opening the app from the update notification crashed with "Navigation graph has not been set" (pre-existing).

Not verified:

- A real TalkBack session: the emulator could not be driven with TalkBack, so reading order comes from the accessibility node tree and tests.
- VoiceOver, haptics and rendering on a real iPhone; haptics on a physical Android phone; contrast under bright gym lighting; spring motion at 60 fps on a reference device.
- Visual review of the gallery on iOS (there is no iOS app yet); the iOS CI job for the design system tests is pending its final run.
- Updater and backup messages in Portuguese: they still come in English from the shared view-model until phase 6, as decided.
- The release path from a published APK signed with the original key to this build.

## Release 1.4.5 / Build 16

This release adds locally saved routine folders, fixes Train navigation after
discard, and positions the existing timer using keyboard insets. The package
remains `com.mooscles`, versionName is **1.4.5**, versionCode is **16**, and the
existing debug distribution variant/certificate are retained. Build 16 exceeds
the previous published Build 15 and the connected test installation's Build 15.
The normal publication process tests a clean committed-source copy, verifies the
APK and generated update metadata, checks uploaded bytes in a draft, then
publishes a full release explicitly marked Latest.

The implementation passed 43 focused host checks before release preparation,
debug lint (zero errors / 21 warnings), and debug/instrumentation builds. The
Android 15 emulator navigation/folder UI check passed. Real keyboard placement
was explicitly skipped because Gboard rendered only its small control bar, not
a docked keypad; host inset geometry/countdown checks passed. A large-fixture
startup input timeout was observed in the unchanged UI-thread PR calculation
path. No improvement to that existing limitation is claimed by this release.

The actual emulator migrated from Room schema 4 to 5, preserving every original
routine/workout value, PR checkpoint, active session and preference/timer byte.
Retained data included five routines, 994 planned sets, 208 completed workouts,
one active workout and 12,672 workout sets. The additive migration keeps all
original tables and adds default membership in My routines. Host tests cover
historical migrations, file reopening and folder movement without changing
prescriptions/history. Destructive migrations, uninstalling and storage clearing
are not used.

Final full-suite/build/publication results and the new APK/metadata hashes are
recorded under ignored `.tooling/release-v145-*`. The previous feature-check
report under `app/build/outputs/features-fix/` describes its earlier local
Build 15 binary. Previous release records below remain historical.

## Release 1.4.4 / Build 15

This update restores workout/card presentation to the UI thread and suppresses
unchanged display preferences after timer or unrelated DataStore writes.
Repository loading remains in the background. Application ID `com.mooscles`,
Room schema v4, saved formats, updater source and the trusted signing certificate
are unchanged. VersionName is **1.4.4**, versionCode **15**, above the previous
distributed Build 14 and the connected emulator's installed Build 14.

The implementation passed 14 focused host tests, debug lint and debug,
instrumentation and optimized builds before release preparation. A real-file
preference regression covers timer start/clear/reset suppression, actual setting
changes and reopening. A Main-looper regression checks a persisted set edit.
The prior Android 15 emulator comparison confirmed three worker presentation
passes became one main-thread pass per Start and timer reset no longer caused
presentation. Timing results were mixed; a consistent performance improvement
was not demonstrated. See [PERFORMANCE.md](PERFORMANCE.md).

Release preparation uses a clean archive of the intended commit, preserving
unrelated IDE settings in the original checkout. The existing guarded publisher
reruns the full host suite, debug lint and distribution build, verifies package,
version and certificate, generates `update.json` and a checksum, checks uploaded
bytes in a draft, then publishes a full release explicitly marked Latest.
The APK is a **debug build**, retained for existing-installation compatibility.
Final logs, hashes and public-delivery checks belong under ignored
`.tooling/release-v144-*`; historical records below describe earlier binaries.
Android may require source permission and installation approval.

## Release 1.4.3 / Build 14

The responsiveness update is distributed with versionName **1.4.3**, versionCode **14**, application ID **com.mooscles**, minimum API 26 and target API 35. Published release metadata was inventoried before preparation: the highest existing build was 13; v1.4.2 was already used, making v1.4.3 the next unused patch. The current release keeps the established debug distribution variant and trusted certificate. The optimized performance variant remains a local measurement target.

The versioned source passed `testDebugUnitTest`, `lintDebug`, `lintPerformance`, `assembleDebug`, `assembleDebugAndroidTest` and `assemblePerformance`. Results: **347 tests in 49 suites; zero failures/errors/skips**; debug lint **0 errors/21 warnings**; performance lint **0 errors/22 warnings**, including the documented API 29+ profiling attribute warning. Room schema v4/migrations, saved session formats, preference keys, application ID, signing identity, and updater source remain compatible.

Verified distribution APK: `D:\Programing\Mooscles\app\build\outputs\release\Mooscles-v1.4.3-debug.apk` — **19,664,935 bytes**; SHA-256 **30aaee3083b362ead531158104778daa0f978b6903efe23bced615276c69077f**. The ordinary `app/build/outputs/apk/debug/app-debug.apk` contains identical bytes. Existing certificate SHA-256: `0cd093b2696ea51b9a948e85311478cd6fad200de8aef775fbedfc301e22bb35`; APK Signature Scheme v2 verifies successfully. `update.json` uses the unchanged seven-field schema and the exact APK filename, package, version, size and checksum; the adjacent `.sha256` agrees.

Local optimized test APK: `D:\Programing\Mooscles\app\build\outputs\apk\performance\app-performance.apk`. It is non-debuggable, R8-optimized, resource-shrunk, and profileable by shell on API 29+. No Android device is connected and the available emulator cannot boot; device profiling, installation, installed UI behavior and device-level data retention remain unverified. Host storage-transition tests do not substitute for device installation. Android may require source permission/installation confirmation.

Before publication, the frozen updater classes shipped by earlier versions passed **12 discovery cases**, one simulated future-update case and four identity-policy checks with the final Build 14 metadata. Builds 5, 11, 12 and 13 select Build 14 on the stable channel; Builds 14 and 15 reject it. The updater source is identical across those prior builds and the current update.

Publication uses the existing guarded helper: commit the intended source, normally push `main` and the unique `v1.4.3` tag, rerun checks on that exact clean commit, create a draft with APK/metadata/checksum, verify uploaded bytes, then explicitly publish with `draft=false`, `prerelease=false` and Latest. Public asset downloads, the latest-release endpoint and live old-updater discovery are verified after publication. Previous tags/releases and unrelated local IDE settings are preserved. Local evidence is recorded under `.tooling/release-v143-*`; no APKs, keys, credentials or machine-specific configuration enter the source commit.

## Responsiveness implementation validation — initial Build 13 (historical)

Baseline application source: `4c362999d3c33fdcb6cfd90ed86e16850e795d43`. The local update preserves application ID `com.mooscles`, versionName `1.4.1`, versionCode `13`, Room schema v4, saved preference keys, and the existing signing identity. The published recovery record below describes the earlier binary; these local optimization changes have their own rebuilt artifacts.

Routine start now uses five bulk SELECTs for both three and forty exercise occurrences, verified with real Room query callbacks. The former implementation required `3 + 2N` SELECTs (nine and eighty-three respectively, derived from its source). Each independent set and duplicate occurrence still receives its own saved identity and target pair inside the original transaction. Commands read focused rows and durable preferences, avoiding both full-archive command lookups and settings delayed by background UI projection. Broad observation retains a coherent seven-table snapshot; list comparison/deduplication and presentation preparation run off the main thread. Calculation-local indexes replace repeated archive filtering. History/record caches invalidate by actual saved content, units and catalog changes, while unchanged cards/sets retain their object identities.

The active screen is lazy per heading, individual set and footer. Saveable drafts retain blanks, invalid input, exact kg and optimistic completion through disposal, unit switches and delayed save acknowledgments. Timer progress is collected only by the dock; elapsed time has an isolated metric. Decorative segments use a background rather than a touch-intercepting Surface; the existing rest-dialog pointer tests and complete Activity workout flow pass unchanged in their assertions. Start coalesces repeated requests, reports loading/errors, and waits for the matching persisted session.

| Final check | Result |
| --- | --- |
| Full unit, Room, DataStore and Compose host suite | **PASS — 347 tests, 49 suites; zero failures/errors/skips** |
| Debug lint | **PASS — 0 errors, 21 existing warnings** |
| Optimized performance lint | **PASS — 0 errors, 22 warnings**; additional warning notes shell profiling requires API 29+ while normal app minimum remains API 26 |
| Debug, instrumented-test and optimized APK builds | **PASS** |
| Debug/optimized package and certificate | **PASS — com.mooscles; 1.4.1 / code 13; existing certificate; APK v2 signatures** |
| Optimized target flags | **PASS — R8 optimization/resource shrinking; non-debuggable; profileable by shell** |
| Comparable historical optimized APK | **PASS — baseline application source unchanged; identical measurement configuration** |
| Device startup, scroll/timer frame timing, PSS and repeated-cycle performance | **UNVERIFIED — no connected device; available emulator cannot boot** |
| Instrumentation execution and installed optimized behavior | **UNVERIFIED — instrumentation APK compiled only** |

Verified artifacts:

- Debug: `D:\Programing\Mooscles\app\build\outputs\apk\debug\app-debug.apk` — 20,074,692 bytes; SHA-256 `02298110c2cebc932de920e3f5faf98339744076c7d936bd12fe5fdb1b6900cc`.
- Optimized: `D:\Programing\Mooscles\app\build\outputs\apk\performance\app-performance.apk` — 2,023,784 bytes; SHA-256 `310746fe0537bf311f8247cd7f12d485b17cf72b58983fff07beda5fd5ec4b57`.
- Instrumentation: `D:\Programing\Mooscles\app\build\outputs\apk\androidTest\debug\app-debug-androidTest.apk` — 1,290,433 bytes; compiled opt-in fixture setup included.
- Historical optimized baseline: `D:\Programing\Mooscles\.tooling\performance-baseline-project\app\build\outputs\apk\performance\app-performance.apk` — 2,007,400 bytes; SHA-256 `b9df649cdd6ce4b1b36046d7178d9a8052d18989360af51cc02eb0cdd5c4eb39`.

Both application APKs retain certificate SHA-256 `0cd093b2696ea51b9a948e85311478cd6fad200de8aef775fbedfc301e22bb35`. The build helper also produced matching local debug update metadata. Existing build-output filenames are reusable slots; historical hashes below identify earlier binaries rather than current slot contents. The unrelated pre-existing `gradle.properties` edit remains byte-for-byte unchanged.

No device performance conclusions are drawn from host tests, APK size or build success. [PERFORMANCE.md](PERFORMANCE.md) records all unavailable before/after metrics, typical/large deterministic fixtures, and matching optimized build/capture steps. Broad snapshots still include archived sets; runtime traces are needed to decide whether further data partitioning is warranted. Evidence: `.tooling/performance-full-tests.log`, `.tooling/performance-build-lint-checks.log`, `.tooling/performance-final-artifacts.json`, `.tooling/performance-final-tests.json` and the Gradle reports under `app/build/reports`.

## Published recovery release — 1.4.1 / build 13 (historical verification)

Restored functionality comes from original `v1.4.1` / Build 11, commit **87152e11925a221f828896c5dc082d09c10c6494**. This is a new forward commit after distributed v1.4.2 (`f5aa3f2096cb33b665ca815e3aaf65549f897a38`), never a reset or replacement of either release. The UI screens and repository match the historical source. Build 12's prepared-presentation cache, drag ordering window, saveable-draft additions and discard-to-Train navigation are removed.

The actual APK is **versionName 1.4.1 / versionCode 13**, with unique tag **v1.4.1-build13** and filename **Mooscles-v1.4.1-build13-debug.apk**. The maximum previously distributed code is 12 (all nine public releases inventoried; v1.0.0's code 3 verified from source and its APK). No connected test installation was present. Actual installed-version reporting reads the package and displays Build 13 rather than Build 11.

Compatibility differences from the original snapshot are limited to the newer build identity and preserved nullable timer exercise-instance ownership. The three timer classes, the optional `TimerUi` field and auto-rest's instance-ID argument keep Build 12's saved owner readable through timer adjustments, reset, reopening and cleanup. The timer's internal clear wrapper retains the same visible behavior. The publisher adds optional build-number tags and filenames, so the original v1.4.1 tag/assets remain intact.

Database entities, migrations, schema v4, core preferences and updater implementation are identical between original v1.4.1 and v1.4.2. Schema Git blob: `aa9f6dc6dc595072bf99034210e19555e937a660`; Room identity: `fa80dd71df6c40254d9d1b07ebd3f1a6`. No database downgrade, destructive migration, storage clearing or uninstall is used. Tests create a real database from the immutable distributed v1.4.2 schema and reopen it with the restored repository, preserving reordered duplicate instances, independent targets, precise weights, routines, history, PRs, checkpoints and partially completed sessions. Additional real-file tests read literal v1.4.2 training/updater/timer formats, including adjusted and paused intervals. Existing v1/v2/v3 → v4 migration checks remain in the full suite.

Actual public v1.4.1 and v1.4.2 APK disassembly was compared for eleven updater classes. Their discovery, metadata, identity validation, scheduling and installation logic match. The shipped updater selects the highest eligible **metadata versionCode**, independently of semantic versionName or tag ordering. Its frozen Build 12 classes accept this lower display version with code 13, reject mismatched code/name/certificate, and discover a simulated future Build 14. The original updater remains in the restored application; no discovery fix exists only in the new APK.

Final build command: `build.ps1` with bundled JDK 21 / Gradle 8.14.5.

| Check | Result |
| --- | --- |
| Full restored host unit, persistence, Compose and native graphics suite | **PASS — 325 tests; zero failures, errors or skips** |
| Android lint | **PASS — 0 errors; 21 existing warnings** |
| Debug APK and instrumented-test APK | **PASS — compiled and packaged** |
| Actual APK identity | **com.mooscles; versionName 1.4.1; versionCode 13; minimum API 26; target API 35** |
| Signing identity | **PASS — existing Android Debug certificate; APK Signature Scheme v2** |
| Versioned APK and updater metadata/checksum | **PASS — actual package/version, filename, size and SHA-256 agree** |
| Build 12 → restored saved-data transition | **PASS — real host SQLite/DataStore files; no destructive migration** |
| Captured installed-updater validation | **PASS — ten discovery scenarios, one future-update scenario and four identity checks** |
| Actual Android upgrade and restored installed UI | **Not verified — no connected device; isolated emulator could not boot** |

An actual installation was attempted as a verification setup, not claimed as completed: official Emulator 37.2.12 and Android 26 x86_64 were installed only inside ignored `.tooling`, with an isolated AVD. All three driver-free headless configurations crashed before guest boot (`0xC0000005` / exit -1073741819). The hypervisor check reports the Android Emulator hypervisor driver missing. No APK was installed, no app storage was cleared, and no host driver/system setting changed. Therefore actual Build 12 → 13 installation, installed UI behavior and instrumented execution remain unverified. Host storage-transition and discovery validation do not substitute for a device installation claim.

Verified local APK: `D:\Programing\Mooscles\app\build\outputs\release\Mooscles-v1.4.1-build13-debug.apk` — **19,632,163 bytes**. SHA-256: `9cae0fb07af6e7e2849469eb01a0a010cc0a0c3524a2884555a82b29fe711eab`. Trusted certificate SHA-256 remains `0cd093b2696ea51b9a948e85311478cd6fad200de8aef775fbedfc301e22bb35`. Normal and versioned debug APKs have identical bytes. APKs, metadata, keystores and local configuration remain excluded from source.

Distribution: [v1.4.1-build13 full GitHub Release](https://github.com/ReiTut/Mooscles/releases/tag/v1.4.1-build13), explicitly `draft=false`, `prerelease=false` and Latest. The existing helper validates the exact clean tagged commit, verifies downloaded draft assets before publication, and uses `-UseBuildTag` for this unique recovery identity. Public verification checks Latest, downloaded APK/metadata/checksum and captured Build 12 stable-channel discovery. Existing download preferences and Android installation approval still apply; ongoing training delays installation.

## Prior release — 1.4.2 / build 12

The workout presentation worker prepares every exercise, ordered set, target, rest value, previous-performance summary and record badge before publishing an interactive new or restored session. Database snapshots remain transactional; expensive presentation uses `Dispatchers.Default`. Indexed history/set lookups replace repeated whole-table scans. Bounded caches reuse unchanged workout/card/set objects; timer/updater copies and the isolated elapsed clock do not rebuild the exercise list. Lazy rendering keeps composition bounded, with saveable input drafts scoped to persistent exercise/set IDs.

After a successful discard, the command waits for durable session deletion, timer clearing and refreshed no-active presentation before emitting navigation success. Train becomes selected, live/saved Workout destinations are cleared, and Back or app restoration cannot reopen the deleted session. Failed database deletion or timer clearing shows an error without success navigation. Discarded provisional records do not enter completed history or update routine targets. Alerts and notifications are cancelled.

Both routine and active-workout screens have **Add Exercise / Reorder Exercises** controls. The separate compact ordering window keeps the full editor mounted behind it, supports drag handles with held-edge autoscroll, accessible moves, Save Changes and Cancel/Back. Reordering validates exact instance membership and updates positions atomically. Duplicate catalog movements keep independent sets, targets, rest settings and progress. Routine target editing retains its existing autosave behavior; only confirming the ordering window saves its order. Active reordering changes only the session, with no changes to routine/history snapshots or countdown state. A nullable DataStore exercise-instance owner supplements the timer's workout ID; legacy timers keep a null owner rather than guessing by name. Room schema v4 is unchanged.

Final command: `build.ps1`, using bundled JDK 21 and Gradle 8.14.5.

| Check | Result |
| --- | --- |
| Complete host unit, persistence, Compose and native graphics suite | **PASS — 351 tests; zero failures, errors or skips** |
| Android lint | **PASS — 0 errors; 21 existing warnings** |
| Debug APK and instrumented-test APK | **PASS — compiled and packaged** |
| Actual APK identity | **com.mooscles; version 1.4.2; version code 12; minimum API 26; target API 35** |
| Signing identity | **PASS — existing Android Debug certificate retained; APK Signature Scheme v2** |
| Versioned APK, update.json and checksum | **PASS — package/version, filename, size and SHA-256 agree; normal debug APK has identical bytes** |
| Ordering visual review | **PASS — native 360dp and 430dp captures; duplicate/long names, handles and Save/Cancel remain readable** |
| Real Android device, IME, frame timing and instrumented execution | **Not run — no connected device and no local emulator binary available** |

Forty focused tests cover complete worker preparation and restoration, exact compatibility with the previous PR/history presentation (including randomized/tied/near-equal load cases), cache identity and invalidation, repeated fast scrolling and input restoration, discard navigation and storage failures, atomic ordering/rollback, duplicates, future routine order, reopened session order and persistent timer ownership. Actual ViewModel tests confirm that preparation runs on a DefaultDispatcher worker, and that auto-rest retains the exact repeated exercise instance through reorder and ViewModel recreation.

Host CPU benchmark: **30 historical sessions, 48 exercises per session, 5,952 sets**. The final run measured **8,482.5 ms** for the previous preparation and **51.6 ms** for indexed preparation. **120 cached snapshots took 94.4 ms total and built zero extra cards**. See `app/build/reports/workout-preparation-benchmark.txt`. This is a synthetic host CPU comparison, not device startup or frame-rate timing.

The 40-exercise/160-set Compose test performs **24 fast swipes and six end-to-end jumps**, verifies bounded composition and offscreen inputs, then forces actual saved-state disposal/restoration and confirms an unpersisted invalid numeric draft survives that restoration and saved reorder. The final run's functional scrolling loop took **2,834 ms of host wall time**; this is not an Android frame/jank measurement. See `app/build/outputs/workout-performance/scroll-host.txt`. The held-edge ordering test moves beyond twelve positions from the original viewport while holding the pointer stationary, then confirms all thirty distinct instance IDs remain in the saved order.

Native screenshots under `app/build/outputs/workout-order-previews/` (`order-360dp.png`, `order-430dp.png`) were inspected. Existing native workout/dock previews also pass. No device scrolling, keyboard or installation claim is made from these host checks.

Verified APK: `D:\Programing\Mooscles\app\build\outputs\release\Mooscles-v1.4.2-debug.apk` — **19,697,699 bytes**. SHA-256: `739a637f5489b1b2a88878b920f6c06ad0d0229e6ab29899c95f0d15784db931`. Signing certificate SHA-256 remains `0cd093b2696ea51b9a948e85311478cd6fad200de8aef775fbedfc301e22bb35`. Build outputs, metadata, local configuration and signing material remain ignored.

Distribution: [v1.4.2 full GitHub Release](https://github.com/ReiTut/Mooscles/releases/tag/v1.4.2), with the existing debug variant, update.json and checksum as assets. The publication helper verifies the exact clean tagged source, checks downloaded draft assets, then explicitly publishes with `draft=false`, `prerelease=false` and Latest status. Stable updater discovery uses version code 12; downloads respect saved preferences and Android may require installation approval. Public verification checks the latest-release endpoint, downloaded asset bytes, package identity, signing certificate and metadata.

## Prior release — 1.4.1 / build 11

The floating rest timer now shows a green determinate progress bar. Countdown and progress use the same clock. DataStore persists the adjusted interval basis separately from the original reset duration: accepted +/- changes preserve elapsed time, pause freezes the fraction, resume continues it, reset restores the original full interval, and completion/skip empty the bar. Remaining time stays within 0:00–5:00 and progress within 0–1. Tests cover custom durations, fractional seconds, capped/negative adjustments, legacy stores, real file reopening, background time, controller recreation and session cleanup.

The **Rest M:SS min** action beside **Add set** opens a focused fixed-colon Save/Cancel editor for that workout-exercise instance's configured duration. It never reads the bottom timer's remainder or issues countdown commands. Saving updates the inline label and persists the next-rest override; cancelling discards the draft. Other exercise instances and routine defaults remain unchanged. The dialog is owned outside the lazy list so scrolling, card disposal or a smaller keyboard-sized viewport cannot destroy its draft; removing/replacing the selected exercise safely closes it.

Routine-based workouts now persist their stable source routine ID. Only that routine card shows **Resume active**; duplicate names, renames and reordering cannot move the association. Other Start actions protect the active session and offer an explicit resume. Free workouts and legacy sessions with unknown sources use the general Resume workout action. Room v4 adds only nullable `workouts.sourceRoutineId`, with no cascade or guessed backfill. Real v1/v2/v3 → v4 migrations preserve existing plans, targets, history and active snapshots.

Final command: `build.ps1` using bundled JDK 21 and Gradle 8.14.5.

| Check | Result |
| --- | --- |
| Full host unit, persistence, Compose and native graphics suite | **PASS — 311 tests; zero failures, errors or skips** |
| Android lint | **PASS — 0 errors; 21 existing warnings** |
| Debug APK and instrumented-test APK | **PASS — compiled and packaged** |
| APK identity | **com.mooscles; version 1.4.1; version code 11; minimum API 26; target API 35** |
| APK signing compatibility | **PASS — same existing Android Debug certificate; APK Signature Scheme v2** |
| Versioned APK, update.json and checksum | **PASS — actual version, filename, size and SHA-256 agree; normal APK has identical bytes** |
| Native layout review | **PASS — inline label/progress, long names, scrolling and constrained 550dp app viewport; dock and footer remain outside exercise rows** |
| Physical keyboard, device installation and instrumented execution | **Not run — no connected device; emulator hypervisor driver unavailable** |

The 33 additional tests cover the new timer state/persistence/controller behavior, workout-source migration and reopening, independent exercise-rest overrides, stable-ID card actions, dialog interactions, lazy-card disposal and native layout. The real Activity → Room → workout → rest → history test changes the next rest during a running interval, asserts the live state is unchanged, completes another set to verify the new duration, and verifies final timer cleanup plus the unchanged routine default. ViewModel recreation preserves source ID, elapsed start time, sets, rest override and countdown.

Native graphics previews are under `app/build/outputs/rest-timer-previews/`: `inline-label-and-progress.png`, `long-exercise-name-and-timer.png`, and `rest-label-constrained-viewport.png`. These were inspected. Focus, numeric input, fixed-colon advancement, validation, cancellation, saving and dialog survival are exercised by legacy-graphics Compose tests. Native focused-dialog capture is unavailable because that graphics mode does not become idle in this host. The constrained viewport simulates keyboard space and does not display a real IME.

Verified APK: `D:\Programing\Mooscles\app\build\outputs\release\Mooscles-v1.4.1-debug.apk` — **20,032,522 bytes**. SHA-256: `63aae24da5be85a99cf1e99c8668f154f0d4350e0861a5dc68079d09a248b70a`. Signing certificate SHA-256 remains `0cd093b2696ea51b9a948e85311478cd6fad200de8aef775fbedfc301e22bb35`. Generated metadata/checksum and build outputs remain ignored.

Distribution: [v1.4.1 full GitHub Release](https://github.com/ReiTut/Mooscles/releases/tag/v1.4.1), with the existing debug APK, update.json and checksum as assets. The publication helper rebuilds/checks the exact tagged commit, verifies downloaded draft assets, then explicitly publishes with `draft=false`, `prerelease=false` and Latest status. Stable discovery uses version code 11; automatic download/install respects saved preferences and Android approval. Publication verification checks the latest-release endpoint and independently downloads the public assets.

## Prior release — 1.4.0 / build 10

Routine targets now persist as ordered individual set rows. New exercises have two inherited rows; editing either value makes the whole row custom. Row menus can restore PR defaults or remove a set. Future eligible records update inherited rows using both values from one actual completed working set. Custom prescriptions, including explicit blank bodyweight, remain unchanged. Historical record corrections/deletions refresh inherited defaults on initialization/finalization without stale checkpoint suppression.

Room schema v3 adds only `routine_sets`. Real on-disk v1 → v3 and v2 → v3 tests verify that every legacy target pair and set count is copied exactly into custom rows, retaining rest durations and independent completed/active snapshots. Reopening, duplication and future workout initialization preserve each corresponding row and inheritance mode. Routine edits never rewrite an active workout or completed performance.

Exercise menus include **Edit Rest Timer**, with the existing fixed-colon editor, two-digit seconds and 0:00–5:00 validation. Rest is saved per routine exercise and displayed near its heading. Missing/new values use 120 seconds, and saved custom durations within the existing limit are preserved. Adjustment buttons reset the input mask to the adjusted value, including after an invalid typed draft.

The catalog contains 287 distinct entries. The existing selectorized shoulder-press ID is renamed to **Seated Overhead Press (Machine)**. Ten genuine missing variations and shared alias search are available to existing installations without resetting custom exercises, load conventions, records or snapshots.

Final command: `build.ps1 -Tasks @(':app:testDebugUnitTest', ':app:lintDebug', ':app:assembleDebug', ':app:assembleDebugAndroidTest')` with the bundled JDK 21 and Gradle 8.14.5.

| Check | Result |
| --- | --- |
| Full host unit, persistence, native graphics and Compose suite | **PASS — 278 tests; zero failures, errors or skips** |
| Android lint | **PASS — 0 errors; 21 existing warnings** |
| Debug APK and instrumented-test APK | **PASS — compiled and packaged** |
| Actual APK identity | **com.mooscles; version 1.4.0; version code 10; minimum API 26** |
| APK signing compatibility | **PASS — existing certificate, APK Signature Scheme v2** |
| Release copy, generated metadata and checksum | **PASS — identical APK bytes and matching size/SHA-256** |
| Native visual inspection | **PASS — independent example rows, multiple exercises, wrapped long names, focused fields and accessible Add Set in a verified 360dp viewport** |
| Physical device installation and real keyboard | **Not run — no connected device; emulator hypervisor driver unavailable** |

The 13 focused editor tests include independent input, autosave ordering, exact kg behind rounded lb, explicit bodyweight/custom behavior, PR-default restoration, replacement, add/remove limits, rest controls and constrained scrolling. A native graphics test renders four previews under `app/build/outputs/routine-editor-previews/`. The constrained viewport simulates space above a keyboard; it does not display a real Android IME. The full Activity → Room → workout → rest timer → history test and updated instrumented test source use the new per-set editor. Instrumented tests were compiled but could not be executed without a device.

Verified APK: `D:\Programing\Mooscles\app\build\outputs\release\Mooscles-v1.4.0-debug.apk` — **19,599,399 bytes**. SHA-256: `2f5162ad32d193194708266fa970ebec07541b95999e1aab0e1a02a9e70b41db`. The normal debug APK has identical bytes. `update.json` and `Mooscles-v1.4.0-debug.apk.sha256` were generated from that APK. Signing certificate SHA-256 remains `0cd093b2696ea51b9a948e85311478cd6fad200de8aef775fbedfc301e22bb35`. Outputs/signing material remain ignored.

Distribution: [v1.4.0 full GitHub Release](https://github.com/ReiTut/Mooscles/releases/tag/v1.4.0), with the existing debug APK, update.json and checksum as assets. The existing publication helper rebuilds/checks the exact tagged commit, downloads and verifies draft assets, then explicitly publishes with `draft=false`, `prerelease=false` and Latest status. Stable discovery uses the existing updater and version code 10; automatic download/install remains subject to saved preferences and Android approval. Publication verification also checks the latest-release endpoint and downloads the public assets independently.

## Prior release — 1.3.1 / build 9

The timer uses the persisted active workout to control visibility and lifecycle. One dock remains above the footer across routes and scrolling. Finishing/discarding a session, orphaned startup state and stale receivers clear countdowns and cancel alarms, sounds and notifications. Unfinished sessions retain their timer; saved rest durations, workout data and Room schema v2 are unchanged.

| Check | Result |
| --- | --- |
| Host unit, persistence, native graphics and Compose tests | **PASS — 246 tests; zero failures, errors or skips** |
| Android lint | **PASS — 0 errors; 21 existing warnings** |
| Debug APK and instrumented-test APK | **PASS — compiled and packaged** |
| Actual APK identity | **com.mooscles; version 1.3.1; version code 9; minimum API 26** |
| Signature | **PASS — existing certificate retained, APK Signature Scheme v2** |
| Routine-code/hosting components | **Absent from source and final APK** |
| Physical device installation | **Not run — no connected device; emulator hypervisor driver unavailable** |

Ten focused timer tests were added: three on-disk persistence cases, four controller lifecycle/alarm/notification cases and three Compose visibility/placement cases. The full workout flow also verifies durable cleanup after completion. Its test resets AndroidX's process-wide ViewModel factory before Activity creation and after teardown, observes the Activity's actual application/database and verifies it matches the ViewModel. This prevents another Robolectric application's cached factory from leaking between tests; production code is unchanged by this test-isolation fix.

The full test suite passed through `build.ps1 -Tasks @(':app:testDebugUnitTest')`; lint and both APKs passed through `build.ps1 -Tasks @(':app:lintDebug', ':app:assembleDebug', ':app:assembleDebugAndroidTest')`. Existing workout-image sharing remains packaged. New routine-code and hosting work was removed as requested.

Verified APK: `D:\Programing\Mooscles\app\build\outputs\release\Mooscles-v1.3.1-debug.apk` — **19,566,627 bytes**. SHA-256: `37a70601f4b88932ffe4e3bb0fc3bca24a30a915bf592e69791104b2294e4f26`. The normal debug APK has identical bytes. Generated update.json and checksum files match the APK; outputs and credentials remain ignored. The existing signing certificate SHA-256 is `0cd093b2696ea51b9a948e85311478cd6fad200de8aef775fbedfc301e22bb35`.

Distribution uses a full GitHub Release marked Latest, with the existing debug variant and signing identity: [v1.3.1](https://github.com/ReiTut/Mooscles/releases/tag/v1.3.1). APK, update.json and checksum are attached as release assets. The publication helper verifies draft assets before publishing explicitly with `draft=false`, `prerelease=false` and Latest status. The sections below document the prior 1.3.0 baseline.

## Prior 1.3.0 baseline

Release build: **Mooscles 1.3.0**, Android version code **8**, application ID `com.mooscles`. The existing Android Debug signing identity and Room schema v2 are retained. Icon replacement and workout sharing do not change saved workout tables or preferences. The official stable distribution uses the verified debug APK, generated update.json and SHA-256 checksum; release channel and build type are independent.

Final command: `./build.ps1`, using Gradle 8.14.5 and bundled Adoptium JDK 21.

| Check | Result |
| --- | --- |
| Host unit, persistence, native graphics and Compose tests | **PASS — 236 tests; zero failures, errors or skips** |
| Android lint | **PASS — 0 errors; 21 warnings (19 dependency advisories and 2 compatibility/resource advisories)** |
| Debug APK | **PASS** |
| Instrumented test APK | **PASS — compiled and packaged** |
| APK signature | **PASS — APK Signature Scheme v2; same existing certificate** |
| Generated release APK and update.json | **PASS — actual package/version/minSdk/size/SHA-256 agree** |
| APK freshness | **PASS — no production source/build inputs newer than final APK** |
| Real on-disk Room v1 → v2 migration | **PASS — old plans, history and active snapshots preserved; existing PRs backfilled** |
| Device upgrade / real installation | **Not run — no connected device; emulator hypervisor driver unavailable** |

## v1.3.0 launcher icon and workout sharing

The supplied JPG is copied unchanged into `artwork/`. The final transparent foreground retains the actual source RGB pixels, including dumbbell highlights, while removing the edge-connected neutral checkerboard. Circular, rounded-square and monochrome mask previews plus a dark splash layout were inspected. Actual APK resource inspection confirms an adaptive launcher XML with background, foreground and monochrome layers, the correct manifest icon/roundIcon references, and five-density legacy PNGs. Adaptive XML remains in `mipmap-anydpi-v26` alongside legacy PNGs so the APK selects it correctly; the resulting ObsoleteSdkInt warning is retained. The other compatibility warning concerns the inlined API-29 LineBreaker constant used by the API-23 StaticLayout builder, not a runtime call to a newer API.

Finished summaries and history details expose Share workout. A saved snapshot feeds the same existing duration/volume/PR calculations into a 1080px native Canvas export. The preview precedes every explicit destination action. WhatsApp, Business, fallback chooser, PNG MIME type, single/multiple streams, scoped FileProvider URIs, temporary read grants, cache retention renewal and error/retry/close behavior are host-tested. No contacts or storage permissions were added, and the APK retains its existing package/signing identity.

Thirty-seven focused sharing tests were added: 19 card data/best-set/bodyweight/PR tests, 5 native renderer/pagination/cache tests, 6 intent/provider/retention tests, 6 preview/action tests, and 1 real Room-to-native-PNG integration test. All prior 199 tests continue to pass. The integration sample derives workout #2, two bench sets, three bodyweight sets, 22 kg × 6, Bodyweight × 12, 44:00, 272 kg and two PR exercises from actual saved sample history; export leaves the saved snapshot unchanged.

Visual review covered `representative-kg.png`, short/multiple-PR cards, wrapped long names in pounds, and all three pages of a 48-exercise workout, including the final statistics. Files are under `app/build/outputs/share-previews/`; icon previews are under `app/build/outputs/icon-previews/`. These are synthetic test data, not private user workouts. Physical launcher/splash display, Android recipient selection and WhatsApp/Business behavior were not tested on a device. See [artwork/README.md](artwork/README.md).

## v1.2.0 routine targets and rest defaults

Completed eligible working-set records now persist their actual weight/repetition pair to every routine referencing the same exercise ID and load convention. Highest eligible weight takes priority; the best repetitions at that load come from the same real set. Same-weight repetition improvements advance the target; lower-weight repetitions do not replace the record load. Bodyweight repetition records save a null weight target, displayed blank. Warm-ups, assistance, unfinished sets, active workouts and discarded workouts are excluded.

The repository synchronizes existing history on feature initialization and new records atomically with workout completion. Durable consumed-record checkpoints preserve later manual target edits until a newer qualifying PR. New/replaced routine references inherit eligible records. Saved target weight and reps appear in the routine editor, ViewModel presentation and future unfinished workout sets. Existing routine set counts/order/rest durations, active workouts and completed snapshots remain unchanged. Routine plans have one standard working-set prescription per exercise, without separate per-set warm-up/back-off prescriptions.

The default rest is 120 seconds / **2:00** across repository creation paths, preferences, UI models, timer initialization and missing-value fallbacks. Explicit saved durations including 90 and 135 seconds remain unchanged. The fixed colon, two seconds digits and 300-second maximum remain intact. Empty plans and newly added sets retain blank reps; routine workouts now initialize reps from saved targets.

Thirty-six focused tests were added: 13 selector/policy tests, 12 repository persistence tests, one real schema migration test, four editor tests, one actual Room → ViewModel → future workout test, and five rest-default/preservation tests. Existing UI-flow expectations were updated for saved rep targets. Final verification executed the full 199-test suite, lint, debug assembly and instrumented-test APK assembly successfully.

## v1.1.1 PR-counter correction

“Exercises with PRs” includes every distinct exercise variation with either first records or records beaten. Multiple Weight PR/Reps PR badges and multiple load-specific records for one exercise still count once. The first-record labels and separate beaten-record categories remain intact.

The screenshot regression reproduces three first-record badges (bench Weight PR, bench Reps PR, bodyweight wide-grip pull-up Reps PR), five completed sets and 560 kg total volume. The domain summary, displayed Material 3 metric and real Room-to-ViewModel saved/reopened result all show **2 exercises with PRs**. Empty records show zero; mixed first/beaten records and duplicate badges preserve distinct exercise counts.

Existing saved workouts recalculate their corrected totals when reopened. No Room migration, history rewrite or reset is needed. Five new focused tests cover this correction; all earlier updater and workout tests still pass.

## Updater behavior

- Official public GitHub Releases API for `ReiTut/Mooscles`, without embedded credentials or workout uploads. Stable releases are the default in v1.1.0; prereleases require an explicit Settings preference. Drafts are always excluded. Promoting v1.1.1 to stable makes its existing version-code-6 metadata eligible for version-code-5 v1.1.0 installations without enabling prereleases or replacing the updater.
- Foreground checks are throttled to one hour; manual checks are throttled to 30 seconds. Persistent GitHub rate-limit deadlines take precedence. ETag response caches survive restart; temporary failures use backoff.
- Unique WorkManager 2.10.5 periodic work checks about every six hours with a network constraint. Unique download work respects Wi-Fi-only preferences (unmetered Wi-Fi by default), persists progress, and supports cancellation/retry. Interrupted transfers restart safely into private temporary files and reverify the complete download.
- Update selection uses Android versionCode and strict update.json metadata. It selects only the named APK with matching asset size, then verifies downloaded SHA-256, package identity, version, minimum SDK and compatible signing certificates before staging it for installation.
- PackageInstaller stages, persists and commits a single session. Eligible Android self-updates request installation without user action; required approval is recorded and shown through Settings/notification. The app only opens source permission or system confirmation after a user gesture. Cancellation and failed sessions wait for user retry.
- New training activity and installation share a gate. Installation waits for an active workout to be saved and a running or paused rest timer to stop. An already expired timer restored by a background worker does not block an idle app. Approval becomes available again after training, including with automatic updates disabled.
- Startup and MY_PACKAGE_REPLACED reconcile the installed version and remove obsolete updater files/state. Recovery abandons orphaned uncommitted self-update sessions. Cleanup does not touch Room, training preferences, history, saved active workouts or timers.
- The Material 3 Settings section shows installed/available versions, last check, preferences/channel, notes, download progress, readiness, approval, success and failure states.

## Focused tests

The earlier 97 workout/timer/persistence/UI tests and 66 updater tests still pass. The new target/default feature adds 36 tests:

| Suite | Tests |
| --- | ---: |
| Releases, metadata, versionCode, channels, ETag, HTTP failures and rate limits | 15 |
| APK contents, identity and signing compatibility | 10 |
| Android installation status policy | 3 |
| System approval validation and session lifecycle | 5 |
| Actual manager upgrade cleanup/data preservation/permission/callback/recovery | 6 |
| Actual DataStore persistence, check serialization, retry state and deferral | 18 |
| Actual WorkManager uniqueness, six-hour interval, network constraints and cancellation | 3 |
| Material 3 update interface actions and retry states | 4 |
| Running, paused and expired rest installation guards | 2 |
| **New updater tests** | **66** |
| PR routine synchronization, migration, editor and rest-default tests | 36 |
| Launcher/share feature tests | 37 |
| **Total including existing tests** | **236** |

Upgrade preservation tests use real on-disk Room databases and DataStore files: saved routines with explicit set counts, completed history and derived PRs, active workouts, exercise settings, preferences and timer deadlines survive simulated installed-version changes and update cleanup. These tests do not substitute for an actual Android package replacement.

Reports:

- `app/build/reports/tests/testDebugUnitTest/index.html`
- `app/build/test-results/testDebugUnitTest/`
- `app/build/reports/lint-results-debug.html`

## Verified delivery assets

**APK:** `D:\Programing\Mooscles\app\build\outputs\release\Mooscles-v1.3.0-debug.apk`

**Metadata:** `D:\Programing\Mooscles\app\build\outputs\release\update.json`

- Package: `com.mooscles`; version `1.3.0`; version code `8`
- Size: **19987998 bytes**
- APK SHA-256: `183dbda9c3dfe81a31a7699175b1177fa1a8763b25da91e19db781251a95cbfc`
- Existing debug certificate SHA-256: `0cd093b2696ea51b9a948e85311478cd6fad200de8aef775fbedfc301e22bb35`
- Android 8.0 / API 26 or newer; compile/target API 35
- The normal `app/build/outputs/apk/debug/app-debug.apk` has identical bytes.
- Adjacent `Mooscles-v1.3.0-debug.apk.sha256` supports manual verification.

APKs, generated metadata, build outputs, SDK paths, keystores, passwords and credentials remain excluded from source control.

## Release process and prerequisites

`build.ps1` generates the versioned APK, update.json and checksum after successful debug assembly. `tools/prepare-release.ps1` verifies the actual APK, existing signer and increasing version code; negative checks reject a wrong package, signer or reused version code. `tools/publish-release.ps1` requires a clean tested source commit and exact local/remote tag, reruns checks, prepares and verifies all uploaded assets, and defaults to a draft official release as explicitly requested by the owner. Publishing requires its explicit `-Publish` option and marks the official release Latest. The release workflow also independently downloads and verifies uploaded assets before publication. APK preparation reports its debug build type separately from the distribution channel.

The older v1.0.0 prerelease has an APK and checksum but no update.json; the updater safely skips such older releases. The v1.1.1 distribution includes the APK, generated update.json and checksum. Future releases also need both the exact versioned APK and its generated update.json. The owner explicitly authorized promoting v1.1.1 to the official stable/latest GitHub release while retaining these exact assets and their debug signing identity for compatibility. Stable releases are eligible on v1.1.0's default update channel without enabling Include prereleases. GitHub release promotion is separate from the tested source tag and does not rebuild the APK, move the tag or establish production signing. See [UPDATES.md](UPDATES.md).

Promotion verification confirmed `draft=false`, `prerelease=false`, and v1.1.1 as the repository's latest release. The exact existing APK and update metadata were downloaded and independently checked for size, SHA-256, package/version and signing identity. The local build/check workflow passed again with unchanged outputs; the 163-test reports still have zero failures, errors or skips, and lint has zero errors. The v1.1.1 source tag still points to tested commit `a01ea38cb4a423726d98a1ab1fceb8f47997a55a`.

A live unauthenticated check using the actual compiled ReleaseClient (identical to v1.1.0's source) selected stable v1.1.1/code 6 for installed v1.1.0/code 5 with `includePrereleases=false`. Installed codes 6 and 7 were offered no update or downgrade. All three checks returned no diagnostics. This verifies public release discovery and compatibility metadata, not a physical-device installation. Automatic updates still respect saved preferences, user cancellations, Wi-Fi requirements and Android installation approval.

An installed version without the updater must install this updater-enabled APK once. Future updates then use the selected channel and preferences. Android may require Allow from this source and installation confirmation. Six-hour scheduling is approximate, not immediate release delivery.

## Checks unavailable on this machine

The device inventory was empty, and the installed emulator reported **Android Emulator hypervisor driver is not installed on this machine**. A real APK replacement, Android source-permission screen, system confirmation, OS background timing, notifications and device rendering could not be exercised. Installation state transitions, persistence, signing policy, training deferral and scheduling are host-tested; physical upgrade validation remains required on a suitable device.

After connecting an authorized Android device or enabling emulator acceleration, run:

```powershell
./build.ps1 -Tasks ':app:connectedDebugAndroidTest'
```

Exercise a future higher-versionCode APK signed with the same key and containing valid update.json through a test GitHub Release/channel. Never uninstall the app, clear storage or change the signing key to simulate success.
