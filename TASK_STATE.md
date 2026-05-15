# Task State (Compact)

Updated: 2026-05-15
Project: `android-simple-rogue-game-trial`

## Current Status
- Build is healthy after the latest repo/CI pass (`:app:compileDebugSources`, `:app:lintDebug`, `:app:testDebugUnitTest`, and `:app:assembleDebug` passed).
- Local Git repository exists on branch `main`.
- Initial repo commit exists:
  - `f2f32e2 Initial Android rogue-like project with CI`
- `origin` is set to:
  - `https://github.com/bvarbanov90/android-simple-rogue-game-trial.git`
- `gradle.properties` does not track machine-specific `org.gradle.java.home`; CI supplies JDK 17 through `actions/setup-java`.
- GitHub CLI is installed but not authenticated; publishing is blocked until `gh auth login` is completed or the remote repo is created manually.
- APK outputs exist:
  - `app/build/outputs/apk/debug/app-debug.apk`
  - `app/build/outputs/apk/release/app-release.apk`
- `GameBoardView.kt` includes camera-mode logic plus the new in-canvas combat HUD.
- `GameBoardView.kt` now includes in-canvas zoom controls and perspective cycling (`TOP`, `ISO`, `WIDE`, `CINE`).
- `GameBoardView.kt` now includes selectable HUD density modes (`HUD+`, `HUD`, `MIN`, clean `UI` restore mode).
- `GameBoardView.kt` now renders higher-detail procedural hero and enemy model sprites.
- `GameBoardView.kt` now animates models with travel-vector lean, stride bob, flipping, directional shadows, motion trails, accent weapon/footstep overlays, and model core glows.
- `RogueGame.kt` now has randomized run twists and map layout variants for replay variety.

## Critical Recovery Context
- `MainActivity.kt` source was corrupted/lost.
- App currently compiles using prebuilt activity classes:
  - `app/libs/mainactivity-prebuilt.jar`
- Broken sources were preserved:
  - `tools/recovery/broken-mainactivity/MainActivity.empty.kt`
  - `tools/recovery/broken-mainactivity/MainActivity.decompiled.java`

## Open Tasks (Priority)
1. Restore real `MainActivity` source from local history/version control.
2. Remove prebuilt-jar dependency from `app/build.gradle.kts` once source is restored.
3. Re-enable normal feature work in menu/options/game-loop (currently constrained by jar fallback).
4. Complete camera toggle UI wiring in activity/options once source is restored.
5. Rebuild debug/release and smoke-test on device.

## Latest Completed Work
- Initialized local Git repository on `main`.
- Created initial project commit with Android source, Gradle wrapper, prebuilt activity jar, recovery notes, and CI/config files.
- Installed GitHub CLI via `winget`; `gh repo create ... --push` is blocked because `gh` has no authenticated GitHub session yet.
- Added intended GitHub remote URL for `bvarbanov90/android-simple-rogue-game-trial`.
- Removed tracked Windows-only `org.gradle.java.home` to keep GitHub Actions portable.
- Added GitHub Actions CI workflow for compile, lint, unit tests, and debug APK build.
- Added Dependabot config for GitHub Actions and Gradle dependencies.
- Added `.gitattributes`, `.editorconfig`, stronger `.gitignore`, `CONTRIBUTING.md`, and `keystore.properties.example`.
- Documented validation, CI, and Git hygiene in `README.md`.
- Added in-canvas HUD mode cycling with detailed, compact, minimal, and clean/no-HUD modes.
- Clean mode hides HUD, banners, control guides, stick overlays, aim hint, and damage overlay while keeping a tiny `UI` restore button.
- Enlarged hero/enemy rendering and added enemy archetype size scaling for stronger readability.
- Added per-hero/per-enemy accent colors plus elite/boss accent brightening.
- Added animated model overlays for weapon sway, footstep motion, core glows, and high-detail motion wakes.
- Added more baked-in procedural model details to hero and enemy sprites.
- Added travel-vector animation for player, enemies, projectiles, pickups, and gems.
- Added directional/stretched shadows and fast-unit motion trails.
- Added higher-detail procedural model sprites for all hero types and enemy archetype families.
- Routed story-elite and boss-phase variants through the new enemy model sprites.
- Added in-canvas zoom in/out controls and perspective cycling.
- Added wide tactical and cinematic isometric projection profiles.
- Enabled XML layout transitions for existing menu/shop/pause panel visibility changes.
- Added canvas HUD: HP/XP bars, wave/time/kills, coins, combo, objective, event/twist/layout labels.
- Added run twists: Steady Ledger, Gold Survey, Scholar Storm, Relic Weather, Hunter Night, Sanctuary Pact.
- Added map layout variants: Ancient Grid, Broken Ring, Cache Trail, Rift Scatter, Open Arc.
- Updated global button styling and UI colors.

## Next Safe Resume Point
- Source restore remains the main blocker for deeper menu/shop UI rewrites. Gameplay/rendering/resource work can continue in editable files.
- To finish publishing, run `gh auth login`, then `gh repo create bvarbanov90/android-simple-rogue-game-trial --public --source . --remote origin --push --description "Android Kotlin roguelike survival game prototype"`.
