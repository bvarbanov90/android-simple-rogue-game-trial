# Task State (Compact)

Updated: 2026-05-15
Project: `android-simple-rogue-game-trial`

## Current Status
- Build is healthy after the latest HUD/model pass (`:app:compileDebugSources`, `:app:assembleDebug`, and `:app:assembleRelease` passed).
- Git repository setup is in progress with Android-focused ignore rules, CI workflow, Dependabot config, repo metadata, and safe signing-template files.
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
- GitHub publishing is blocked unless a remote repository exists or `gh`/API credentials with repo-creation permissions are available locally.
