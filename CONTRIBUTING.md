# Contributing

## Local Validation

Run the same checks as CI before pushing:

```powershell
.\gradlew.bat :app:compileDebugSources :app:lintDebug :app:testDebugUnitTest :app:assembleDebug
```

For a full local APK pass:

```powershell
.\gradlew.bat :app:assembleDebug :app:assembleRelease
```

## Repository Hygiene

- Do not commit `local.properties`, `keystore.properties`, `keystore/`, APK/AAB outputs, or Android build directories.
- Keep `app/libs/mainactivity-prebuilt.jar` until real `MainActivity.kt` source is restored.
- Keep `tools/recovery/broken-mainactivity/` as recovery context; generated decompiler downloads under `tools/decompile/` are ignored.
- Update `README.md` and `TASK_STATE.md` after each substantial gameplay, UI, build, or release change.

## Current Source Limitation

`MainActivity.kt` source is currently unavailable, so menu/activity changes are constrained by the prebuilt jar fallback. Prefer gameplay/rendering/resource work in editable source files until the activity source is restored.
