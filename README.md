# Android Simple Rogue Game Trial

A tiny sprite-based survival action game for Android inspired by Vampire Survivors, built with Kotlin and a custom `View` canvas.

## Latest Update Snapshot (2026-05-15)
- Added selectable in-canvas HUD density modes:
  - `HUD+` detailed run panel
  - `HUD` compact run panel
  - `MIN` small HP/XP/wave strip
  - `UI` clean mode that hides HUD, banners, control guides, stick visuals, aim hint, and damage overlay
- Added a tiny `UI` restore button in clean mode so the no-HUD view can be toggled back without leaving the run.
- Enlarged hero and enemy presentation:
  - Heroes render larger with stronger silhouette readability
  - Enemy sizes now vary by archetype, with bigger tanks/golems/siege units and leaner swarm/runner types
  - Bosses and elites receive larger model scaling and brighter accent treatment
- Added extra model animation/detail overlays:
  - Weapon/arm accent sway based on travel direction
  - Footstep/stride strokes tied to movement phase
  - Chest/core glow accents per hero/enemy type
  - High-detail motion wake on animated models
- Added more baked-in procedural model detail: shoulder plates, sashes, weapon highlights, enemy body bands, core marks, and leg detail.
- Added repository hygiene and GitHub CI setup:
  - Expanded `.gitignore` for Android build outputs, local IDE files, signing material, APK/AAB artifacts, and decompiler downloads
  - Added `.gitattributes` and `.editorconfig`
  - Added GitHub Actions validation for compile, lint, unit tests, and debug APK build
  - Added Dependabot config for GitHub Actions and Gradle dependency updates
  - Added `keystore.properties.example` and `CONTRIBUTING.md`
- Added travel-vector character/enemy animation:
  - Player leans, flips, and stride-bobs based on joystick movement
  - Enemies lean/stride based on their travel vector toward or around the player
  - Projectiles get directional trails and moving shadows
  - Shadows stretch and offset opposite travel direction for better 2.5D grounding
- Added higher-detail procedural character/enemy model sprites:
  - Distinct hero color/model variants for the full hero roster
  - Distinct enemy silhouettes for humanoids, runners, brutes, shielders, casters, ghosts, crawlers, lancers, artillery units, and sappers
  - Story-elite and boss-phase tint variants now apply to the more detailed enemy models
- Added in-canvas viewport controls:
  - `+` zooms in
  - `-` zooms out
  - Perspective button cycles `TOP`, `ISO`, `WIDE`, and `CINE`
- Added two more perspective modes:
  - Wide tactical isometric view for more map awareness
  - Cinematic close isometric view with stronger height/parallax
- Added XML layout transitions so existing menu/shop/pause panel visibility changes animate where Android's layout transition system can apply them.
- Added an in-canvas combat HUD with HP/XP bars, wave/time/kills, run coins, combo state, active objective, map event, run twist, and layout variant.
- Added randomized run twists for replay variety:
  - Steady Ledger
  - Gold Survey
  - Scholar Storm
  - Relic Weather
  - Hunter Night
  - Sanctuary Pact
- Added randomized map layout variants layered onto every biome:
  - Ancient Grid
  - Broken Ring
  - Cache Trail
  - Rift Scatter
  - Open Arc
- Run twists now influence economy, XP, enemy pressure, spawn pacing, pickup density, and objective rewards.
- Layout variants add extra obstacle patterns, hazard pockets, and secret trails so repeated maps vary more between runs.
- Updated global button styling and UI colors for stronger menu/shop/pause readability.
- Recovered build after `MainActivity.kt` corruption by packaging previously compiled `MainActivity` classes into a local prebuilt jar.
- Upgraded run rendering to a pseudo-isometric style with depth projection.
- Added 3D-styled terrain visuals: diamond floor tiles, horizon haze, and world-frame projection.
- Added extruded obstacle rendering with side faces, top caps, and ground shadows.
- Added elevated entity presentation (shadowed sprites, lifted projectiles/pickups, perspective beams).
- Added explicit live HUD evolution/doctrine status (`Evo stage + stage name + active doctrine`).
- Added game-over recap lines for evolution peak/current stage, active doctrine, and doctrine encounter count.
- Added evolution dividend payout at run banking (extra coins from evolution stage, doctrines, phases, convoys, objectives).
- Added persistent `Archive Dividend` shop tier that scales evolution dividend payouts and survives across runs.
- Added hero questlines with objective-based tier progression per hero.
- Added capital project economy sinks and late-game inflation pressure.
- Added story path + doctrine meta loop (`Warden`, `Broker`, `Paradox`) with unlockable endings.
- Added prestige loop (paradox cores + prestige rank) for long-term progression resets.
- Added enemy evolution stages plus rotating evolution doctrines:
  - Predator Pack
  - Bulwark Matrix
  - Necro Swarm
  - Siege Battery
  - Paradox Synthesis
- Added doctrine-aware spawn pressure, affix scaling, and doctrine death reactions.
- Added doctrine champion deployments on higher evolution waves.
- Added evolution doctrine codex tracking in Journal plus new evolution achievements.
- Added doctrine-influenced map miniboss variants and escort pressure on high evolution stages.
- Added `Doctrine Intel Relay` shop offer for targeted evolution/director codex decoding.
- Added doctrine-specific miniboss loot bonuses tied to active evolution doctrine.
- Added doctrine-driven boss phase mutators (extra summons/effects during phase shifts).
- Added doctrine-specific boss loot tables and doctrine bonus caches on boss kills.
- Added doctrine-exclusive anomaly events that trigger from active evolution doctrines.

## Features
- Twin-stick touch controls (left stick move, right stick aim).
- Multiple weapons with evolutions:
  - Bolt -> Arcane Bolt
  - Spread Shot -> Bladestorm
  - Aura -> Inferno Aura
  - Prism Ring -> Spectrum Ring
  - Comet Strike -> Starfall
- XP gem drops and level-up choice panel.
- Persistent meta-currency banked at game over / restart.
- Run-currency earned from elites, waves, pickups, and upgrades.
- Hero roster with unlocks, hero passives, and hero mastery progression:
  - Vanguard, Ranger, Arcanist, Warden, Shadow, Tempest
  - Paladin, Assassin, Druid, Engineer, Celestial, Sentinel
  - Chronomancer, Revenant, Alchemist
- Hero questline progression per hero:
  - Quest points + objective directives are both required to tier up
  - Questlines scale by selected hero archetype and run performance
  - Quest status appears in menu, run-over summary, and journal
- Permanent meta-upgrade shop (spend persistent coins):
  - Vitality Matrix (+max HP)
  - Swiftstride (+move speed)
  - Magnet Core (+pickup range)
  - Arcane Arsenal (+starting damage)
  - Prosperity Pact (+coin income)
- Rotating market offers and reroll economy:
  - Hero contracts (new hero unlocks)
  - Hero mastery drills
  - Sigil infusions (convert story sigils into permanent power)
  - Endless research tracks (power / coin / luck / threat)
  - High-cost dynasty offers for late-game coin sinks (seal brokerage, endowments, investment spikes)
  - Capital projects (Rift Treasury / Hero Expedition) for long-tail economy pressure
  - Archive Dividend investment tier for scaling end-of-run evolution dividends
  - Doctrine Intel Relay for prioritized evolution/director/variant codex decoding
- Story path, doctrine, and ending loop:
  - Path oath selection (Warden / Broker / Paradox)
  - Path doctrine upgrades + path-specific market offers
  - Multiple endings with hidden convergence ending
  - Prestige reset loop with paradox cores for long-run replayability
- Campaign act scaling and weekly mutator modifiers for run variety.
- Expanded Arcane Seal protocol tree (8 protocols) with paged bounty-board browsing.
- World pickups that randomly spawn:
  - Coin cache (currency)
  - Magnet relic (collect all XP)
  - Heal orb
  - Nova relic (burst damage)
  - Fury relic (temporary overdrive)
- Pickup rarity tiers: Common / Rare / Epic (scaled rewards and stronger effects).
- Multiple enemy archetypes with distinct behavior:
  - Grunt (baseline chaser)
  - Runner (fast, lighter)
  - Tank (slow, heavy)
  - Strafer (zig-zag movement)
  - Berserker (accelerates near player)
  - Shielder (projectile-resistant)
  - Blinker (short-range teleport)
  - Summoner (calls reinforcements)
  - Juggernaut (late-wave heavy)
  - Lancer (dash engager)
  - Wraith (phase-like drifter)
  - Golem (very tanky bruiser)
  - Necromancer (elite summoner)
  - Swarmer (high-count pressure unit)
  - Artillerist (mid-range bombardment pressure)
  - Leech (sustain hunter that recovers in close range)
  - Sapper (detonation brute with death-blast threat)
  - Siege Beast (late-wave siege bruiser)
- Map system with gameplay-altering layouts and obstacle collision:
  - Meadow Ruins
  - Crystal Cave
  - Ashen Wasteland
  - Frost Garden
  - Void Archive
  - Sunken Temple
  - Sky Citadel
  - Abyss Forge
- Secrets + lore fragment loop:
  - Hidden caches per map (direction hints as waves progress)
  - Lore fragments from secrets/bosses/elites/wave thresholds
  - Map unlock economy (coins + fragments)
  - Lore archive entries that decode as progression milestones are met
- Enemy affix system (fast / armored / regenerating / splitter / volatile).
- Wave director with stronger pools and periodic mini/major bosses.
- Combat directives and evolution doctrines that rotate pressure patterns during a run.
- Enemy evolution stage system (Dormant -> Endless Extinction) with doctrine transitions.
- Doctrine champion events that inject elite doctrine-specific threats in later waves.
- Evolution dividend economy payout that scales with end-of-run evolution performance.
- Doctrine-specific miniboss loot tables and bonus rewards per active doctrine.
- Doctrine-driven boss phase mutators that alter reinforcements and phase pressure.
- Doctrine-specific boss loot tables and reward modifiers (economy/sustain/offense based on doctrine).
- Doctrine-exclusive anomaly events layered into the wave anomaly system.
- Dynamic run objectives (3 per run, contract/map weighted):
  - Kill, elite, boss, pickup, secret, and wave directives
  - Survival-time directives and higher-tier 4-objective runs as story progress grows
  - Objective completion rewards (coins + lore fragments + story sigils)
  - Full-clear objective bonus rewards
- Unique map boss archetypes with map-specific ability patterns and reward drops.
- New boss archetypes for endgame maps:
  - Storm Sovereign (Sky Citadel)
  - Abyssal Forgemaster (Abyss Forge)
- Story elite captains that appear as progression pressure rises (extra lore/sigil rewards).
- Expanded lore archive and chapter track with endgame progression tiers (up to Chapter VIII).
- Multi-phase bosses (phase shifts at HP thresholds with escalating mechanics).
- Chapter-gated enemy families so deeper monster tiers unlock with story progress.
- Map-specific elite miniboss incursions that appear on later wave intervals.
- Doctrine-influenced miniboss variants with doctrine-tagged banners and optional escort spawns.
- Boss intro narration now reflects map lore and chapter progression pressure.
- Smarter obstacle-aware enemy steering (reroute + anti-stuck behavior around dense layouts).
- Wave anomaly events every 6 waves (economy surges, combat modifiers, rift breaches).
- Secret caches now trigger map-specific events (healing boons, eruptions, archive sigils, etc.).
- Endless enemy spawning and chase behavior.
- Wave progression every 15 seconds.
- Persistent Journal with lifetime discovery metadata:
  - Weapon/skill unlock + evolution records
  - Monster encyclopedia with lifetime kill counts
  - Map discovery and unlock tracking
  - Lore archive / secret progression
  - Story chapter chronicle with unlock requirements and chapter rewards
  - Story path + doctrine + ending progression ledger
  - Protocol ledger pages and director doctrine discovery stats
  - Evolution doctrine codex + best evolution stage record
  - Lifetime objective + sigil progression stats
  - Lifetime story-elite kills and boss phase-shift stats
  - Achievement log with progress and reward payouts
- PNG sprite-sheet rendering (`res/drawable-nodpi/spritesheet.png`) with procedural fallback.
- Higher-detail procedural model sprites for heroes and enemy archetype families.
- Travel-vector animation for models:
  - Directional lean and horizontal flipping
  - Stride bob / squash timing
  - Directional shadows and fast-unit motion trails
- Pseudo-isometric camera projection for world rendering (2.5D style while keeping current gameplay logic).
- Story-elite and boss-phase sprite variants for stronger combat readability.
- Beam strike effects and fury aura visuals with intensity scaling.
- Main menu flow:
  - Start Run
  - Map selection + unlocks
  - Meta Shop (between runs)
  - Journal
  - Dedicated Bounty Board screen with rotation history, rerolls, and paged protocol management
  - Arcane Seal economy for exclusive relic protocol unlocks
- Main menu, shop, and options overlays are scrollable on smaller screens.
- Canvas combat HUD:
  - HP and XP bars
  - Wave/time/kills
  - Run coins and combo tier
  - Active objective
  - Active map event
  - Active run twist and layout variant
- In-canvas viewport controls:
  - Zoom in/out buttons
  - Perspective cycle button (`TOP` / `ISO` / `WIDE` / `CINE`)
- In-run pause menu:
  - Resume / return to menu
  - Toggle control scheme (Strict Split / Flexible Dual)
  - Toggle aim mode (Manual / Auto)
- Shared options panel (main menu + pause):
  - HUD detail (Minimal / Standard / Detailed)
  - FX detail (Low / Medium / High)
  - Control guide overlay toggle
  - Aim hint arrow toggle
  - Damage overlay toggle
- Return-to-menu button during runs.
- Run-over panel with detailed summary and menu return button.
- Run-over summary now includes evolution peak/current doctrine context and evolution dividend payout.
- Random run twists change payout/threat/relic pacing each retry.
- Random layout variants add repeat-run level variety within each biome.

## Controls
- Touch and drag on the left half of the game board: Move.
- Touch and drag on the right half of the game board: Aim.
- Choose one upgrade when the level-up panel appears.
- `Start Run` from the main menu.
- `Prev Hero` / `Next Hero` to browse heroes.
- `Unlock Hero` when viewing a locked hero with enough coins.
- `Prev Contract` / `Next Contract` to choose run difficulty/economy profile.
- `Prev Map` / `Next Map` to choose the biome.
- `Unlock Map` when the selected map is locked (coins + lore fragments).
- `Meta Shop` from the main menu (between runs).
- `Journal` from the main menu.
- `Bounty Board` from the main menu for directives, protocol pages, and rerolls.
- `Return To Menu` during/after a run.
- `Pause` in-run to tune controls if movement/aim feels inconsistent.
- Use the small in-canvas `+` / `-` buttons on the right side to zoom the map.
- Use the in-canvas perspective button to cycle top-down, standard isometric, wide tactical, and cinematic views.
- Use the in-canvas HUD button to cycle `HUD+`, `HUD`, `MIN`, and clean `UI` restore mode.
- In pause menu:
  - `Control Scheme: Strict Split` to lock move to left and aim to right.
  - `Control Scheme: Flexible Dual` to let first touch move and second touch aim.
  - `Aim Mode: Auto` to disable manual aim stick and use auto-targeting.
- `Options` from main menu or pause to tune HUD/FX detail and overlays.
- Control-zone split overlay is now optional (`Control Guides`), off by default.
- On game over, review run summary and return via the in-run game-over panel.

## Project Location
`C:\Users\bvarb\vscode_ws\android-simple-rogue-game-trial`

## Open and Run
1. Open the folder in Android Studio.
2. Let Gradle sync.
3. Run the `app` configuration on an emulator or Android device.

## Build APKs
1. Debug + release:
   `.\gradlew.bat :app:assembleDebug :app:assembleRelease`
2. Debug APK:
   `app\build\outputs\apk\debug\app-debug.apk`
3. Release APK:
   `app\build\outputs\apk\release\app-release.apk`

## Validation / CI
- Local CI-equivalent validation:
  `.\gradlew.bat :app:compileDebugSources :app:lintDebug :app:testDebugUnitTest :app:assembleDebug`
- GitHub Actions workflow:
  `.github\workflows\android-ci.yml`
- CI validates debug compilation, Android lint, JVM unit tests, and debug APK packaging.
- CI uploads lint reports and the debug APK as workflow artifacts.
- Dependabot checks GitHub Actions and Gradle dependencies weekly via:
  `.github\dependabot.yml`

## Git Hygiene
- Keep generated build output, APK/AAB artifacts, IDE files, local SDK paths, and signing material out of Git.
- `keystore.properties` and `keystore\` are intentionally ignored.
- Use `keystore.properties.example` as the safe template for local signing setup.
- Keep `app\libs\mainactivity-prebuilt.jar` tracked until real `MainActivity.kt` source is restored.
- Generated decompiler downloads under `tools\decompile\` are ignored; recovery notes under `tools\recovery\` are preserved.

## Publish To GitHub
- Local repository branch:
  `main`
- Intended remote:
  `https://github.com/bvarbanov90/android-simple-rogue-game-trial.git`
- If GitHub CLI is not authenticated, run:
  `gh auth login`
- Then create the public GitHub repository and push:
  `gh repo create bvarbanov90/android-simple-rogue-game-trial --public --source . --remote origin --push --description "Android Kotlin roguelike survival game prototype"`
- If the repository already exists, push with:
  `git push -u origin main`

## Build Release APK Only
1. Run:
   `.\gradlew.bat :app:assembleRelease`
2. Output APK:
   `app\build\outputs\apk\release\app-release.apk`

## Java / Android Studio Setup Notes
- Android Studio is installed at:
  `C:\Program Files\Android\Android Studio`
- CI uses `actions/setup-java` with Temurin JDK 17.
- Local Windows terminal builds use the `gradlew.bat` fallback when `JAVA_HOME` is not already set.
- `gradle.properties` intentionally does not track a machine-specific `org.gradle.java.home` path so GitHub Actions can build on Linux.
- You can build from a fresh terminal without manually exporting `JAVA_HOME`.

## Recovery Note (MainActivity)
- Current builds use `app/libs/mainactivity-prebuilt.jar` for `MainActivity` and its nested classes.
- Corrupted source backups were moved to:
  - `tools/recovery/broken-mainactivity/MainActivity.decompiled.java`
  - `tools/recovery/broken-mainactivity/MainActivity.empty.kt`
- If you want to edit menu/UI/game-loop logic again, restore `MainActivity` source from version control/local history first, then remove the prebuilt-jar dependency from `app/build.gradle.kts`.

## Install Release APK
1. Connect your phone with USB debugging enabled.
2. Run:
   `adb install -r app\build\outputs\apk\release\app-release.apk`

## Signing Files
- Signing config file:
  `keystore.properties`
- Keystore file:
  `keystore\simple-rogue-release.jks`
- Back up both files in a safe place. You need them for all future updates.

## README Upkeep
- After each gameplay/progression pass, update:
  - `Latest Update Snapshot`
  - `Features` (new systems, hero/enemy/map additions)
  - `Controls` (new menu actions and toggles)
  - `Build APKs` (if output path/task changes)
- Keep this date stamp current: `Latest Update Snapshot (YYYY-MM-DD)`.
