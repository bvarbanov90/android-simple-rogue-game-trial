package com.example.simplerogue

import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin
import kotlin.random.Random

class RogueGame {

    enum class WeaponType {
        BOLT,
        SPREAD,
        AURA,
        PRISM,
        COMET
    }

    enum class ShotStyle {
        BOLT,
        SPREAD,
        PRISM,
        NOVA
    }

    enum class PassiveTag {
        OFFENSE,
        DEFENSE,
        MOBILITY,
        ECONOMY,
        ARCANE,
        CONTROL
    }

    data class PassiveCatalogEntry(
        val id: String,
        val title: String,
        val description: String,
        val tags: Set<PassiveTag>,
        val maxLevel: Int = 5
    )

    enum class PickupType {
        COIN,
        MAGNET,
        HEAL,
        NOVA_RELIC,
        FURY
    }

    enum class PickupRarity {
        COMMON,
        RARE,
        EPIC
    }

    enum class EnemyKind {
        GRUNT,
        RUNNER,
        TANK,
        STRAFER,
        BERSERKER,
        SHIELDER,
        BLINKER,
        JUGGERNAUT,
        SUMMONER,
        LANCER,
        WRAITH,
        GOLEM,
        NECROMANCER,
        SWARMER,
        ARTILLERIST,
        LEECH,
        SAPPER,
        STALKER,
        SIEGE_BEAST
    }

    enum class EnemyAffix {
        FAST,
        ARMORED,
        REGENERATING,
        SPLITTER,
        VOLATILE
    }

    private enum class EnemyEvolutionDoctrine {
        DORMANT,
        PREDATOR_PACK,
        BULWARK_MATRIX,
        NECRO_SWARM,
        SIEGE_BATTERY,
        PARADOX_SYNTHESIS
    }

    enum class HeroType {
        VANGUARD,
        RANGER,
        ARCANIST,
        WARDEN,
        SHADOW,
        TEMPEST,
        PALADIN,
        ASSASSIN,
        DRUID,
        ENGINEER,
        CELESTIAL,
        SENTINEL,
        CHRONOMANCER,
        REVENANT,
        ALCHEMIST
    }

    enum class MapTheme(
        val title: String,
        val description: String
    ) {
        MEADOW_RUINS("Meadow Ruins", "Open lanes with scattered stone circles."),
        CRYSTAL_CAVE("Crystal Cave", "Dense crystal clusters and shard corridors."),
        ASHEN_WASTELAND("Ashen Wasteland", "Lava vents and tight volcanic choke points."),
        FROST_GARDEN("Frost Garden", "Frozen hedges with circular dueling arenas."),
        VOID_ARCHIVE("Void Archive", "Arcane obelisks with unstable ritual zones."),
        SUNKEN_TEMPLE("Sunken Temple", "Flooded chambers and broken sanctum walls."),
        SKY_CITADEL("Sky Citadel", "Floating bastions with wind-cut lanes."),
        ABYSS_FORGE("Abyss Forge", "Molten foundries with blast-chamber choke points.")
    }

    enum class ObstacleKind {
        ROCK,
        CRYSTAL,
        LAVA_VENT,
        FROST_TREE,
        OBELISK,
        RUIN_PILLAR
    }

    enum class BossArchetype {
        GROVE_TITAN,
        SHARD_SERPENT,
        ASH_BEHEMOTH,
        FROST_REGENT,
        VOID_PROPHET,
        TIDAL_MONARCH,
        STORM_SOVEREIGN,
        ABYSSAL_FORGEMASTER
    }

    enum class BossVariant {
        CRIMSON_REVENANT,
        IRON_WARDEN,
        STORM_WEAVER,
        CHRONO_TYRANT,
        BLIGHT_MATRIARCH,
        DUSK_REAPER,
        TITAN_FORGE,
        VOID_ORACLE
    }

    enum class ObjectiveType {
        KILL_ENEMIES,
        KILL_ELITES,
        KILL_BOSSES,
        COLLECT_PICKUPS,
        FIND_SECRETS,
        REACH_WAVE,
        SURVIVE_TIME
    }

    enum class HazardType {
        BLOOM_FIELD,
        SHARD_STORM,
        EMBER_VENT,
        FROST_PATCH,
        VOID_RIFT,
        TIDAL_STREAM,
        WIND_LANE,
        FORGE_CORE
    }

    enum class MapEventType {
        MEADOW_HARVEST,
        CRYSTAL_RESONANCE,
        ASHEN_OVERHEAT,
        FROST_WHITEOUT,
        VOID_CONVERGENCE,
        TIDAL_SURGE,
        SKY_GALE,
        FORGE_MELTDOWN
    }

    enum class StoryPathMode {
        NONE,
        WARDEN,
        BROKER,
        PARADOX
    }

    enum class RunContract(
        val title: String,
        val description: String,
        val threatMultiplier: Float = 1f,
        val spawnMultiplier: Float = 1f,
        val enemyHpMultiplier: Float = 1f,
        val enemyDamageMultiplier: Float = 1f,
        val playerHpMultiplier: Float = 1f,
        val playerDamageMultiplier: Float = 1f,
        val coinMultiplier: Float = 1f,
        val xpMultiplier: Float = 1f,
        val pickupSpawnMultiplier: Float = 1f,
        val bossRush: Boolean = false
    ) {
        STANDARD(
            title = "Expedition",
            description = "Baseline run with balanced progression."
        ),
        BOUNTY(
            title = "Bounty Hunt",
            description = "Higher pressure for richer payouts.",
            threatMultiplier = 1.22f,
            spawnMultiplier = 1.08f,
            enemyHpMultiplier = 1.10f,
            enemyDamageMultiplier = 1.08f,
            coinMultiplier = 1.48f,
            xpMultiplier = 1.16f
        ),
        GLASS(
            title = "Glass Cannon",
            description = "Fragile body, overwhelming offense.",
            threatMultiplier = 1.18f,
            spawnMultiplier = 1.04f,
            enemyHpMultiplier = 1.06f,
            enemyDamageMultiplier = 1.16f,
            playerHpMultiplier = 0.65f,
            playerDamageMultiplier = 1.42f,
            coinMultiplier = 1.70f,
            xpMultiplier = 1.20f
        ),
        HORDE(
            title = "Horde Protocol",
            description = "Swarm-heavy waves with faster scaling.",
            threatMultiplier = 1.16f,
            spawnMultiplier = 1.44f,
            enemyHpMultiplier = 0.90f,
            enemyDamageMultiplier = 0.94f,
            coinMultiplier = 1.58f,
            xpMultiplier = 1.35f,
            pickupSpawnMultiplier = 1.25f
        ),
        TITAN(
            title = "Titan Siege",
            description = "Fewer enemies, deadlier elites and bosses.",
            threatMultiplier = 1.30f,
            spawnMultiplier = 0.88f,
            enemyHpMultiplier = 1.48f,
            enemyDamageMultiplier = 1.28f,
            playerDamageMultiplier = 1.08f,
            coinMultiplier = 1.76f,
            xpMultiplier = 1.28f,
            pickupSpawnMultiplier = 0.86f,
            bossRush = true
        ),
        CURSED(
            title = "Cursed Riches",
            description = "High-risk contract with massive economy.",
            threatMultiplier = 1.56f,
            spawnMultiplier = 1.20f,
            enemyHpMultiplier = 1.22f,
            enemyDamageMultiplier = 1.24f,
            playerHpMultiplier = 0.92f,
            playerDamageMultiplier = 1.10f,
            coinMultiplier = 2.00f,
            xpMultiplier = 1.24f,
            pickupSpawnMultiplier = 0.74f
        )
    }

    data class MetaUpgrades(
        val vitalityLevel: Int = 0,
        val swiftnessLevel: Int = 0,
        val magnetismLevel: Int = 0,
        val arsenalLevel: Int = 0,
        val prosperityLevel: Int = 0,
        val researchPowerLevel: Int = 0,
        val researchCoinLevel: Int = 0,
        val researchLuckLevel: Int = 0,
        val researchThreatLevel: Int = 0
    ) {
        fun sanitized(): MetaUpgrades {
            return copy(
                vitalityLevel = vitalityLevel.coerceIn(0, 80),
                swiftnessLevel = swiftnessLevel.coerceIn(0, 80),
                magnetismLevel = magnetismLevel.coerceIn(0, 80),
                arsenalLevel = arsenalLevel.coerceIn(0, 80),
                prosperityLevel = prosperityLevel.coerceIn(0, 80),
                researchPowerLevel = researchPowerLevel.coerceIn(0, 500),
                researchCoinLevel = researchCoinLevel.coerceIn(0, 500),
                researchLuckLevel = researchLuckLevel.coerceIn(0, 500),
                researchThreatLevel = researchThreatLevel.coerceIn(0, 500)
            )
        }
    }

    data class Enemy(
        var x: Float,
        var y: Float,
        var hp: Int,
        val maxHp: Int,
        val speed: Float,
        val contactDamage: Float,
        val gemValue: Int,
        val kind: EnemyKind,
        val affix: EnemyAffix? = null,
        val isElite: Boolean = false,
        val isStoryElite: Boolean = false,
        val isBoss: Boolean = false,
        val isMajorBoss: Boolean = false,
        val bossArchetype: BossArchetype? = null,
        val bossVariant: BossVariant? = null,
        var phaseStage: Int = 0,
        var behaviorPhase: Float = 0f,
        var auxCooldown: Float = 0f,
        var lifetime: Float = 0f,
        var rerouteTimer: Float = 0f,
        var rerouteDirX: Float = 0f,
        var rerouteDirY: Float = 0f,
        var signatureCooldown: Float = 0f
    )

    data class Projectile(
        var x: Float,
        var y: Float,
        val vx: Float,
        val vy: Float,
        var ttl: Float,
        val damage: Int,
        var remainingPierce: Int,
        val style: ShotStyle,
        val intensity: Float
    )

    data class Gem(var x: Float, var y: Float, val value: Int)

    data class BeamFx(
        var x1: Float,
        var y1: Float,
        var x2: Float,
        var y2: Float,
        var ttl: Float,
        val style: ShotStyle,
        val intensity: Float
    )

    data class WorldPickup(
        var x: Float,
        var y: Float,
        val type: PickupType,
        val rarity: PickupRarity,
        val fromRelicConvoy: Boolean = false
    )

    data class MapObstacle(
        var x: Float,
        var y: Float,
        val radius: Float,
        val kind: ObstacleKind
    )

    data class SecretSpot(
        var x: Float,
        var y: Float,
        var discovered: Boolean = false
    )

    data class HazardZone(
        var x: Float,
        var y: Float,
        val radius: Float,
        val type: HazardType
    )

    data class ActiveMapEvent(
        val type: MapEventType,
        var remaining: Float,
        val duration: Float
    )

    data class UpgradeOption(val id: String, val title: String, val description: String)

    data class RunObjective(
        val id: String,
        val title: String,
        val description: String,
        val type: ObjectiveType,
        val target: Int,
        var progress: Int = 0,
        var completed: Boolean = false,
        val rewardCoins: Int,
        val rewardFragments: Int
    )

    data class RunTelemetry(
        val discoveredWeapons: Set<WeaponType>,
        val evolvedWeapons: Set<WeaponType>,
        val discoveredEnemies: Set<EnemyKind>,
        val discoveredPickups: Set<PickupType>,
        val discoveredPassives: Set<String>,
        val passiveBestLevels: Map<String, Int>,
        val passiveSynergyTiers: Map<String, Int>,
        val discoveredMapEvents: Set<MapEventType>,
        val killsByEnemy: Map<EnemyKind, Int>,
        val mapEventBestWave: Map<MapEventType, Int>,
        val mapEventKills: Map<MapEventType, Int>,
        val eliteKills: Int,
        val storyEliteKills: Int,
        val bossKills: Int,
        val bossPhaseShifts: Int,
        val signatureNemesisKills: Int,
        val discoveredBossVariants: Set<BossVariant>,
        val encounteredDirectives: Set<String>,
        val discoveredEvolutionDoctrines: Set<String>,
        val mapTheme: MapTheme,
        val highestEvolutionStage: Int,
        val currentEvolutionStage: Int,
        val currentEvolutionStageName: String,
        val currentEvolutionDoctrine: String,
        val secretsFound: Int,
        val loreFragments: Int,
        val objectivesCompleted: Int,
        val objectivesTotal: Int,
        val storySigils: Int,
        val bestComboStreak: Int,
        val highestComboTier: Int,
        val relicConvoysTriggered: Int,
        val relicConvoysCaptured: Int
    )

    companion object {
        const val WORLD_WIDTH = 64f
        const val WORLD_HEIGHT = 64f
        const val PLAYER_RADIUS = 0.55f
        const val ENEMY_RADIUS = 0.5f
        const val PROJECTILE_RADIUS = 0.2f
        const val GEM_RADIUS = 0.22f
        const val PICKUP_RADIUS = 0.34f

        private const val BASE_PLAYER_HP = 100f

        private val PASSIVE_CATALOG = listOf(
            PassiveCatalogEntry(
                id = "sigil_blade",
                title = "Sigil Blade",
                description = "Arcane offense core. Raises damage and critical pressure.",
                tags = setOf(PassiveTag.OFFENSE, PassiveTag.ARCANE)
            ),
            PassiveCatalogEntry(
                id = "guardian_plating",
                title = "Guardian Plating",
                description = "Reactive defense shell. Improves armor and sustain.",
                tags = setOf(PassiveTag.DEFENSE, PassiveTag.CONTROL)
            ),
            PassiveCatalogEntry(
                id = "raider_boots",
                title = "Raider Boots",
                description = "Kinetic movement rig. Improves speed and dodge tempo.",
                tags = setOf(PassiveTag.MOBILITY, PassiveTag.CONTROL)
            ),
            PassiveCatalogEntry(
                id = "gilded_idol",
                title = "Gilded Idol",
                description = "Treasury siphon. Increases run economy scaling.",
                tags = setOf(PassiveTag.ECONOMY, PassiveTag.ARCANE)
            ),
            PassiveCatalogEntry(
                id = "focus_lens",
                title = "Focus Lens",
                description = "Precision conduit. Improves fire rate and XP flow.",
                tags = setOf(PassiveTag.ARCANE, PassiveTag.MOBILITY)
            ),
            PassiveCatalogEntry(
                id = "blood_chalice",
                title = "Blood Chalice",
                description = "Predator engine. Improves execute and lifesteal.",
                tags = setOf(PassiveTag.OFFENSE, PassiveTag.DEFENSE)
            ),
            PassiveCatalogEntry(
                id = "magnet_orb",
                title = "Magnet Orb",
                description = "Collection field. Improves pickup control and XP gain.",
                tags = setOf(PassiveTag.ECONOMY, PassiveTag.CONTROL)
            ),
            PassiveCatalogEntry(
                id = "void_emblem",
                title = "Void Emblem",
                description = "High-risk catalyst for critical and damage scaling.",
                tags = setOf(PassiveTag.OFFENSE, PassiveTag.ARCANE, PassiveTag.CONTROL)
            ),
            PassiveCatalogEntry(
                id = "storm_coil",
                title = "Storm Coil",
                description = "Kinetic arc driver. Improves fire cadence and dash pressure.",
                tags = setOf(PassiveTag.MOBILITY, PassiveTag.OFFENSE)
            ),
            PassiveCatalogEntry(
                id = "aegis_totem",
                title = "Aegis Totem",
                description = "Defensive treasury ward. Mixes armor with economy scaling.",
                tags = setOf(PassiveTag.DEFENSE, PassiveTag.ECONOMY)
            ),
            PassiveCatalogEntry(
                id = "chronicle_quill",
                title = "Chronicle Quill",
                description = "Archive cipher that boosts XP, luck, and objective pressure.",
                tags = setOf(PassiveTag.ARCANE, PassiveTag.ECONOMY, PassiveTag.CONTROL)
            ),
            PassiveCatalogEntry(
                id = "reaper_lantern",
                title = "Reaper Lantern",
                description = "Execution-focused relic for elite clear and burst pacing.",
                tags = setOf(PassiveTag.OFFENSE, PassiveTag.CONTROL)
            )
        )

        fun passiveCatalog(): List<PassiveCatalogEntry> = PASSIVE_CATALOG
    }

    private enum class CombatDirective {
        PRESSURE,
        FLANK,
        SIEGE,
        HUNT,
        SWARM
    }

    private enum class RunTwist(
        val title: String,
        val summary: String,
        val coinMultiplier: Float = 1f,
        val xpMultiplier: Float = 1f,
        val threatMultiplier: Float = 1f,
        val spawnMultiplier: Float = 1f,
        val pickupMultiplier: Float = 1f,
        val objectiveMultiplier: Float = 1f
    ) {
        STEADY_EXPEDITION(
            title = "Steady Ledger",
            summary = "Balanced rewards and baseline pressure."
        ),
        GOLD_SURVEY(
            title = "Gold Survey",
            summary = "Richer payouts with quicker enemy escalation.",
            coinMultiplier = 1.20f,
            threatMultiplier = 1.08f,
            spawnMultiplier = 1.05f,
            objectiveMultiplier = 1.10f
        ),
        SCHOLAR_STORM(
            title = "Scholar Storm",
            summary = "More XP and faster level curves under denser packs.",
            xpMultiplier = 1.18f,
            threatMultiplier = 1.05f,
            spawnMultiplier = 1.08f,
            objectiveMultiplier = 1.06f
        ),
        RELIC_WEATHER(
            title = "Relic Weather",
            summary = "More world relics and convoy opportunities.",
            pickupMultiplier = 1.24f,
            coinMultiplier = 1.08f,
            objectiveMultiplier = 1.05f
        ),
        HUNTER_NIGHT(
            title = "Hunter Night",
            summary = "Faster waves with better objective rewards.",
            coinMultiplier = 1.12f,
            xpMultiplier = 1.08f,
            threatMultiplier = 1.14f,
            spawnMultiplier = 1.13f,
            objectiveMultiplier = 1.18f
        ),
        SANCTUARY_PACT(
            title = "Sanctuary Pact",
            summary = "Softer pressure, lower economy, safer objective chasing.",
            coinMultiplier = 0.92f,
            xpMultiplier = 0.96f,
            threatMultiplier = 0.94f,
            spawnMultiplier = 0.94f,
            pickupMultiplier = 1.10f,
            objectiveMultiplier = 1.04f
        )
    }

    private enum class MapLayoutVariant(
        val title: String,
        val summary: String
    ) {
        ANCIENT_GRID("Ancient Grid", "structured lanes"),
        BROKEN_RING("Broken Ring", "circular pressure pockets"),
        CACHE_TRAIL("Cache Trail", "extra secret routes"),
        RIFT_SCATTER("Rift Scatter", "hazard-heavy pockets"),
        OPEN_ARC("Open Arc", "wide kiting lanes")
    }

    private val random = Random(System.currentTimeMillis())
    private var metaUpgrades = MetaUpgrades()
    private var selectedHero = HeroType.VANGUARD
    private var selectedHeroMasteryLevel = 0
    private var selectedRunContract = RunContract.STANDARD
    private var selectedMapTheme = MapTheme.MEADOW_RUINS
    private var storyPathMode = StoryPathMode.NONE
    private var storyPathPoints = 0
    private var prestigeLoopRank = 0
    private var paradoxCoreTier = 0
    private var storyProgressTier = 0
    private var lifetimeObjectivePressure = 0
    private var unlockedRelicProtocols: Set<String> = emptySet()
    private var relicProtocolAmplifierTier = 0
    private var campaignEnemyHpMultiplier = 1f
    private var campaignEnemyDamageMultiplier = 1f
    private var campaignCoinMultiplier = 1f
    private var campaignXpMultiplier = 1f
    private var campaignDirectiveLabel = ""
    private var weeklySpawnMultiplier = 1f
    private var weeklyPickupMultiplier = 1f
    private var weeklyPlayerDamageMultiplier = 1f
    private var weeklyMutatorLabel = ""
    private var talentWarfareTier = 0
    private var talentSurvivalTier = 0
    private var talentLogisticsTier = 0
    private var evolutionRecipeTier = 0
    private var evolutionDividendTier = 0
    private var combatDirective = CombatDirective.PRESSURE
    private var combatDirectiveTimer = 0f
    private var combatDirectiveIntensity = 1f
    private var activeRunTwist = RunTwist.STEADY_EXPEDITION
    private var activeLayoutVariant = MapLayoutVariant.ANCIENT_GRID

    private val enemySpatialBuckets = mutableMapOf<Long, MutableList<Int>>()
    private var enemySpatialCellSize = 4.6f

    var playerX: Float = WORLD_WIDTH / 2f
        private set
    var playerY: Float = WORLD_HEIGHT / 2f
        private set

    private var moveX: Float = 0f
    private var moveY: Float = 0f

    private var aimX: Float = 1f
    private var aimY: Float = 0f
    private var manualAimActive = false

    private var moveSpeed: Float = 7.2f
    private var pickupRange: Float = 1.5f
    private var fireRateMultiplier: Float = 1f
    private var projectileDamageBonus: Int = 0
    private var runDamageMultiplier: Float = 1f
    private var runCoinMultiplier: Float = 1f
    private var runXpMultiplier: Float = 1f
    private var bonusThreatMultiplier: Float = 1f
    private var critChance: Float = 0f
    private var critDamageBonus: Float = 0.45f
    private var lifeSteal: Float = 0f
    private var armor: Float = 0f
    private var dodgeChance: Float = 0f
    private var executeChance: Float = 0f
    private var luck: Int = 0
    private var mapEnemySpeedMultiplier: Float = 1f
    private var mapThreatMultiplier: Float = 1f
    private var mapPickupMultiplier: Float = 1f
    private var storyEliteSpawnBonusChance: Float = 0f

    var maxPlayerHp: Float = BASE_PLAYER_HP
        private set
    var playerHp: Float = maxPlayerHp
        private set

    var runCurrency: Int = 0
        private set
    private var runCurrencyClaimed = false
    private var lastClaimEvolutionBonus = 0

    var isGameOver: Boolean = false
        private set

    var elapsedSeconds: Float = 0f
        private set
    var kills: Int = 0
        private set
    var wave: Int = 1
        private set

    var level: Int = 1
        private set
    var xp: Int = 0
        private set
    var xpToNext: Int = 10
        private set

    var latestEvent: String = "Left stick to move. Right stick to aim."
        private set
    private var activeRunBanner: String = ""
    private var activeRunBannerTimer: Float = 0f

    var isChoosingUpgrade: Boolean = false
        private set
    val activeRunBannerText: String
        get() = if (activeRunBannerTimer > 0f) activeRunBanner else ""

    val isFuryActive: Boolean
        get() = furyTimer > 0f
    val furyVisualStrength: Float
        get() = if (furyTimer > 0f) furyPower else 0f
    val heroResourceGauge: Float
        get() = when (selectedHero) {
            HeroType.CHRONOMANCER -> (heroChronoPulseTimer / 4.2f).coerceIn(0f, 1f)
            HeroType.REVENANT -> (heroRevenantSoul / 24f).coerceIn(0f, 1f)
            HeroType.ALCHEMIST -> (1f - heroAlchemistCooldown / 11.5f).coerceIn(0f, 1f)
            else -> 0f
        }
    val heroResourcePercent: Int
        get() = (heroResourceGauge * 100f).toInt().coerceIn(0, 100)
    val activeMetaUpgrades: MetaUpgrades
        get() = metaUpgrades
    val activeHero: HeroType
        get() = selectedHero
    val activeRunContract: RunContract
        get() = selectedRunContract
    val activeMapTheme: MapTheme
        get() = selectedMapTheme
    val critChancePercent: Int
        get() = (critChance.coerceIn(0f, 0.75f) * 100f).toInt()
    val critDamageMultiplier: Float
        get() = 1.5f + critDamageBonus
    val lifeStealPercent: Int
        get() = (lifeSteal.coerceIn(0f, 0.4f) * 100f).toInt()
    val armorPercent: Int
        get() = (armor.coerceIn(0f, 0.75f) * 100f).toInt()
    val dodgePercent: Int
        get() = (dodgeChance.coerceIn(0f, 0.6f) * 100f).toInt()
    val executePercent: Int
        get() = (executeChance.coerceIn(0f, 0.45f) * 100f).toInt()
    val luckValue: Int
        get() = luck
    val runCoinMultiplierValue: Float
        get() = runCoinMultiplier
    val runXpMultiplierValue: Float
        get() = runXpMultiplier
    val legendaryMutatorTierValue: Int
        get() = legendaryMutatorTier
    val evolutionDividendTierValue: Int
        get() = evolutionDividendTier
    val enemyEvolutionStageValue: Int
        get() = currentEvolutionStage
    val runHighestEvolutionStageValue: Int
        get() = runHighestEvolutionStage.coerceAtLeast(currentEvolutionStage)
    val enemyEvolutionStageName: String
        get() = waveEvolutionStageName(currentEvolutionStage)
    val enemyEvolutionDoctrineLabel: String
        get() = if (currentEvolutionStage <= 0 || activeEvolutionDoctrine == EnemyEvolutionDoctrine.DORMANT) {
            "Dormant"
        } else {
            evolutionDoctrineName(activeEvolutionDoctrine)
        }
    val enemyEvolutionStatusSummary: String
        get() = "Evo $currentEvolutionStage ${waveEvolutionStageName(currentEvolutionStage)} | Doc $enemyEvolutionDoctrineLabel"
    val lastRunEvolutionDividendCoins: Int
        get() = lastClaimEvolutionBonus.coerceAtLeast(0)
    val runSecretsFoundCount: Int
        get() = runSecretsFound
    val runObjectivesCompletedCount: Int
        get() = runObjectivesCompleted
    val runObjectivesTotalCount: Int
        get() = activeObjectives.size
    val runStorySigilsEarned: Int
        get() = runStorySigils
    val runStoryEliteKillsCount: Int
        get() = runStoryEliteKills
    val runBossPhaseShiftsCount: Int
        get() = runBossPhaseShifts
    val comboStreakValue: Int
        get() = comboStreak
    val comboTierValue: Int
        get() = comboTier
    val comboWindowPercent: Int
        get() = if (comboWindowMax <= 0f) 0 else ((comboWindow / comboWindowMax) * 100f).toInt().coerceIn(0, 100)
    val runBestComboStreakValue: Int
        get() = runBestComboStreak
    val runHighestComboTierValue: Int
        get() = runHighestComboTier
    val runRelicConvoysTriggeredCount: Int
        get() = runRelicConvoysTriggered
    val runRelicConvoysCapturedCount: Int
        get() = runRelicConvoysCaptured
    val passiveSlotsText: String
        get() = "${equippedPassiveCount()}/$passiveSlotCap"
    val passiveLoadoutSummary: String
        get() {
            val equipped = passiveCatalog()
                .mapNotNull { passive ->
                    val level = passiveLevels[passive.id] ?: 0
                    if (level > 0) "${passive.title} Lv$level" else null
                }
            return if (equipped.isEmpty()) {
                "No relics equipped"
            } else {
                equipped.joinToString(", ")
            }
        }
    val passiveSynergySummary: String
        get() {
            if (passiveSynergyTiers.isEmpty()) {
                return "No active tag synergies"
            }
            val parts = passiveSynergyTiers
                .toList()
                .sortedByDescending { it.second }
                .map { (tag, tier) ->
                    val tierText = when (tier) {
                        1 -> "I"
                        2 -> "II"
                        else -> "III"
                    }
                    "${tag.name.lowercase().replaceFirstChar { it.uppercase() }} $tierText"
                }
            return parts.joinToString(" | ")
        }
    val runObjectiveSummary: String
        get() {
            if (activeObjectives.isEmpty()) {
                return "Objectives offline"
            }
            val focus = activeObjectives.firstOrNull { !it.completed } ?: activeObjectives.last()
            val detail = if (focus.completed) "Done" else "${focus.progress}/${focus.target}"
            return "Obj ${runObjectivesCompleted}/${activeObjectives.size}: ${focus.title} $detail"
        }
    val runObjectiveDetails: String
        get() {
            if (activeObjectives.isEmpty()) {
                return "No active objectives."
            }
            return activeObjectives.joinToString(" | ") { objective ->
                val state = if (objective.completed) "done" else "${objective.progress}/${objective.target}"
                "${objective.title} $state"
            }
        }
    val activeMapEventSummary: String
        get() {
            val event = activeMapEvent ?: return "No map event"
            return "${mapEventName(event.type)} ${event.remaining.toInt().coerceAtLeast(0)}s"
        }
    val activeRunTwistSummary: String
        get() = "${activeRunTwist.title} | ${activeLayoutVariant.title}"

    fun runTelemetry(): RunTelemetry {
        return RunTelemetry(
            discoveredWeapons = runDiscoveredWeapons.toSet(),
            evolvedWeapons = runEvolvedWeapons.toSet(),
            discoveredEnemies = runDiscoveredEnemies.toSet(),
            discoveredPickups = runDiscoveredPickups.toSet(),
            discoveredPassives = runDiscoveredPassives.toSet(),
            passiveBestLevels = runPassiveBestLevels.toMap(),
            passiveSynergyTiers = passiveSynergyTiers.mapKeys { it.key.name }.toMap(),
            discoveredMapEvents = runDiscoveredMapEvents.toSet(),
            killsByEnemy = runKillsByEnemy.toMap(),
            mapEventBestWave = runMapEventBestWave.toMap(),
            mapEventKills = runMapEventKillCounts.toMap(),
            eliteKills = runEliteKills,
            storyEliteKills = runStoryEliteKills,
            bossKills = runBossKills,
            bossPhaseShifts = runBossPhaseShifts,
            signatureNemesisKills = runSignatureNemesisKills,
            discoveredBossVariants = runDiscoveredBossVariants.toSet(),
            encounteredDirectives = runEncounteredDirectives.toSet(),
            discoveredEvolutionDoctrines = runDiscoveredEvolutionDoctrines.toSet(),
            mapTheme = selectedMapTheme,
            highestEvolutionStage = runHighestEvolutionStage.coerceAtLeast(currentEvolutionStage),
            currentEvolutionStage = currentEvolutionStage,
            currentEvolutionStageName = waveEvolutionStageName(currentEvolutionStage),
            currentEvolutionDoctrine = enemyEvolutionDoctrineLabel,
            secretsFound = runSecretsFound,
            loreFragments = runLoreFragments,
            objectivesCompleted = runObjectivesCompleted,
            objectivesTotal = activeObjectives.size,
            storySigils = runStorySigils,
            bestComboStreak = runBestComboStreak,
            highestComboTier = runHighestComboTier,
            relicConvoysTriggered = runRelicConvoysTriggered,
            relicConvoysCaptured = runRelicConvoysCaptured
        )
    }

    private var pendingLevelUps = 0
    private val _levelUpChoices = mutableListOf<UpgradeOption>()
    val levelUpChoices: List<UpgradeOption>
        get() = _levelUpChoices

    val enemies = mutableListOf<Enemy>()
    val projectiles = mutableListOf<Projectile>()
    val gems = mutableListOf<Gem>()
    val beamEffects = mutableListOf<BeamFx>()
    val worldPickups = mutableListOf<WorldPickup>()
    val mapObstacles = mutableListOf<MapObstacle>()
    private val mapHazardZones = mutableListOf<HazardZone>()
    val mapHazards: List<HazardZone>
        get() = mapHazardZones
    private val secretSpots = mutableListOf<SecretSpot>()
    private val runDiscoveredWeapons = mutableSetOf<WeaponType>()
    private val runEvolvedWeapons = mutableSetOf<WeaponType>()
    private val runDiscoveredEnemies = mutableSetOf<EnemyKind>()
    private val runDiscoveredPickups = mutableSetOf<PickupType>()
    private val runDiscoveredPassives = mutableSetOf<String>()
    private val runPassiveBestLevels = mutableMapOf<String, Int>()
    private val passiveLevels = mutableMapOf<String, Int>()
    private var passiveSlotCap = 3
    private val passiveTagCounts = mutableMapOf<PassiveTag, Int>()
    private val passiveSynergyTiers = mutableMapOf<PassiveTag, Int>()
    private var appliedPassiveMoveSpeedBonus = 0f
    private var appliedPassivePickupBonus = 0f
    private var appliedPassiveFireRateBonus = 0f
    private var appliedPassiveDamageBonus = 0f
    private var appliedPassiveCoinBonus = 0f
    private var appliedPassiveXpBonus = 0f
    private var appliedPassiveCritBonus = 0f
    private var appliedPassiveArmorBonus = 0f
    private var appliedPassiveDodgeBonus = 0f
    private var appliedPassiveExecuteBonus = 0f
    private var appliedPassiveLifeStealBonus = 0f
    private var appliedPassiveProjectileDamageBonus = 0
    private val runDiscoveredMapEvents = mutableSetOf<MapEventType>()
    private val runKillsByEnemy = mutableMapOf<EnemyKind, Int>()
    private val runMapEventBestWave = mutableMapOf<MapEventType, Int>()
    private val runMapEventKillCounts = mutableMapOf<MapEventType, Int>()
    private val runDiscoveredBossVariants = mutableSetOf<BossVariant>()
    private val runEncounteredDirectives = mutableSetOf<String>()
    private val runDiscoveredEvolutionDoctrines = mutableSetOf<String>()
    private val activeObjectives = mutableListOf<RunObjective>()
    private var runEliteKills = 0
    private var runStoryEliteKills = 0
    private var runBossKills = 0
    private var runBossPhaseShifts = 0
    private var runSignatureNemesisKills = 0
    private var runSecretsFound = 0
    private var runObjectivesCompleted = 0
    private var runStorySigils = 0
    private var comboStreak = 0
    private var comboTier = 0
    private var comboWindow = 0f
    private var comboWindowMax = 0f
    private var runBestComboStreak = 0
    private var runHighestComboTier = 0
    private var runRelicConvoysTriggered = 0
    private var runRelicConvoysCaptured = 0
    private var objectivesAllClearGranted = false
    private var signatureObjectiveId = ""
    private var signatureObjectiveCompleted = false
    private var signatureNemesisPending = false
    private var signatureNemesisSpawned = false
    private var signatureNemesisCooldown = 0f
    var runLoreFragments: Int = 0
        private set

    private var boltLevel = 1
    private var spreadLevel = 0
    private var auraLevel = 0
    private var prismLevel = 0
    private var cometLevel = 0

    private var boltEvolved = false
    private var spreadEvolved = false
    private var auraEvolved = false
    private var prismEvolved = false
    private var cometEvolved = false

    private var spawnCooldown = 0f
    private var boltCooldown = 0f
    private var spreadCooldown = 0f
    private var auraTickCooldown = 0f
    private var prismCooldown = 0f
    private var cometCooldown = 0f
    private var contactDamageCooldown = 0f
    private var pickupSpawnCooldown = 5f
    private var heroChronoPulseCooldown = 0f
    private var heroChronoPulseTimer = 0f
    private var heroRevenantSoul = 0
    private var heroRevenantBurstCooldown = 0f
    private var heroRevenantBurstActive = false
    private var heroAlchemistCooldown = 0f
    private var relicConvoyCooldown = 0f
    private var relicConvoyClaimWindow = 0f
    private var relicConvoyClaimed = false

    private var waveTimer = 15f
    private var furyTimer = 0f
    private var furyPower = 1f
    private var frostSlowTimer = 0f
    private var hazardContactCooldown = 0f
    private var hazardMoveMultiplier = 1f
    private var hazardDamageMultiplier = 1f
    private var hazardXpMultiplier = 1f
    private var hazardCoinMultiplier = 1f
    private var hazardDodgeBonus = 0f
    private var activeMapEvent: ActiveMapEvent? = null
    private var mapEventMoveMultiplier = 1f
    private var mapEventDamageMultiplier = 1f
    private var mapEventXpMultiplier = 1f
    private var mapEventCoinMultiplier = 1f
    private var mapEventEnemySpeedMultiplier = 1f
    private var mapEventEnemyDamageMultiplier = 1f
    private var mapEventSpawnRateMultiplier = 1f
    private var mapEventDodgeBonus = 0f
    private var lastAnomalyWave = 0
    private var lastMapEventWave = 0
    private var prismRotation = 0f
    private var lastMiniBossWave = 0
    private var lastBossWave = 0
    private var lastStoryEliteWave = 0
    private var lastMapMinibossWave = 0
    private var lastDoctrineChampionWave = 0
    private var currentThreatTier = 0
    private var currentEvolutionStage = 0
    private var runHighestEvolutionStage = 0
    private var activeEvolutionDoctrine = EnemyEvolutionDoctrine.DORMANT
    private var lastEvolutionDoctrineWave = 0
    private var legendaryMutatorTier = 0

    init {
        resetRun()
    }

    fun applyMetaUpgrades(value: MetaUpgrades) {
        metaUpgrades = value.sanitized()
    }

    fun setHero(type: HeroType, masteryLevel: Int) {
        selectedHero = type
        selectedHeroMasteryLevel = masteryLevel.coerceAtLeast(0)
    }

    fun setRunContract(contract: RunContract) {
        selectedRunContract = contract
    }

    fun setMapTheme(theme: MapTheme) {
        selectedMapTheme = theme
    }

    fun setStoryProgress(chaptersUnlocked: Int, lifetimeObjectivesCompleted: Int) {
        storyProgressTier = chaptersUnlocked.coerceIn(0, 99)
        lifetimeObjectivePressure = lifetimeObjectivesCompleted.coerceAtLeast(0)
    }

    fun setStoryBranch(path: String, points: Int, prestigeRank: Int, paradoxCores: Int) {
        storyPathMode = runCatching { StoryPathMode.valueOf(path.trim().uppercase()) }
            .getOrDefault(StoryPathMode.NONE)
        storyPathPoints = points.coerceAtLeast(0)
        prestigeLoopRank = prestigeRank.coerceAtLeast(0)
        paradoxCoreTier = paradoxCores.coerceAtLeast(0)
    }

    fun setUnlockedRelicProtocols(ids: Set<String>) {
        unlockedRelicProtocols = ids
            .asSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .toSet()
    }

    fun setRelicProtocolAmplifierTier(tier: Int) {
        relicProtocolAmplifierTier = tier.coerceIn(0, 80)
    }

    fun setMetaTalents(warfareTier: Int, survivalTier: Int, logisticsTier: Int) {
        talentWarfareTier = warfareTier.coerceIn(0, 500)
        talentSurvivalTier = survivalTier.coerceIn(0, 500)
        talentLogisticsTier = logisticsTier.coerceIn(0, 500)
    }

    fun setEvolutionRecipeTier(tier: Int) {
        evolutionRecipeTier = tier.coerceIn(0, 200)
    }

    fun setEvolutionDividendTier(tier: Int) {
        evolutionDividendTier = tier.coerceIn(0, 240)
    }

    fun setCampaignModifiers(
        enemyHpMultiplier: Float,
        enemyDamageMultiplier: Float,
        coinMultiplier: Float,
        xpMultiplier: Float,
        directiveLabel: String
    ) {
        campaignEnemyHpMultiplier = enemyHpMultiplier.coerceIn(0.85f, 3.2f)
        campaignEnemyDamageMultiplier = enemyDamageMultiplier.coerceIn(0.85f, 3.2f)
        campaignCoinMultiplier = coinMultiplier.coerceIn(1f, 3.2f)
        campaignXpMultiplier = xpMultiplier.coerceIn(1f, 3.2f)
        campaignDirectiveLabel = directiveLabel.trim()
    }

    fun setWeeklyMutator(
        spawnMultiplier: Float,
        pickupMultiplier: Float,
        playerDamageMultiplier: Float,
        label: String
    ) {
        weeklySpawnMultiplier = spawnMultiplier.coerceIn(0.72f, 1.65f)
        weeklyPickupMultiplier = pickupMultiplier.coerceIn(0.70f, 1.70f)
        weeklyPlayerDamageMultiplier = playerDamageMultiplier.coerceIn(0.75f, 1.55f)
        weeklyMutatorLabel = label.trim()
    }

    private fun hasRelicProtocol(id: String): Boolean {
        return id in unlockedRelicProtocols
    }

    private fun passiveLevel(id: String): Int {
        return passiveLevels[id] ?: 0
    }

    private fun equippedPassiveCount(): Int {
        return passiveLevels.values.count { it > 0 }
    }

    private fun refreshPassiveSlotCap(): Int {
        val previous = passiveSlotCap
        passiveSlotCap = when {
            level >= 40 -> 6
            level >= 26 -> 5
            level >= 12 -> 4
            else -> 3
        }
        return passiveSlotCap - previous
    }

    private fun passiveTierFromCount(count: Int): Int {
        return when {
            count >= 4 -> 3
            count >= 3 -> 2
            count >= 2 -> 1
            else -> 0
        }
    }

    private fun recalculatePassiveBonuses() {
        moveSpeed -= appliedPassiveMoveSpeedBonus
        pickupRange -= appliedPassivePickupBonus
        fireRateMultiplier -= appliedPassiveFireRateBonus
        runDamageMultiplier -= appliedPassiveDamageBonus
        runCoinMultiplier -= appliedPassiveCoinBonus
        runXpMultiplier -= appliedPassiveXpBonus
        critChance -= appliedPassiveCritBonus
        armor -= appliedPassiveArmorBonus
        dodgeChance -= appliedPassiveDodgeBonus
        executeChance -= appliedPassiveExecuteBonus
        lifeSteal -= appliedPassiveLifeStealBonus
        projectileDamageBonus -= appliedPassiveProjectileDamageBonus

        appliedPassiveMoveSpeedBonus = 0f
        appliedPassivePickupBonus = 0f
        appliedPassiveFireRateBonus = 0f
        appliedPassiveDamageBonus = 0f
        appliedPassiveCoinBonus = 0f
        appliedPassiveXpBonus = 0f
        appliedPassiveCritBonus = 0f
        appliedPassiveArmorBonus = 0f
        appliedPassiveDodgeBonus = 0f
        appliedPassiveExecuteBonus = 0f
        appliedPassiveLifeStealBonus = 0f
        appliedPassiveProjectileDamageBonus = 0

        passiveTagCounts.clear()
        passiveSynergyTiers.clear()

        var moveBonus = 0f
        var pickupBonus = 0f
        var fireRateBonus = 0f
        var damageBonus = 0f
        var coinBonus = 0f
        var xpBonus = 0f
        var critBonus = 0f
        var armorBonus = 0f
        var dodgeBonus = 0f
        var executeBonus = 0f
        var lifeStealBonus = 0f
        var projectileBonus = 0

        for (passive in passiveCatalog()) {
            val level = passiveLevel(passive.id)
            if (level <= 0) {
                continue
            }
            runDiscoveredPassives.add(passive.id)
            runPassiveBestLevels[passive.id] = max(runPassiveBestLevels[passive.id] ?: 0, level)
            for (tag in passive.tags) {
                passiveTagCounts[tag] = (passiveTagCounts[tag] ?: 0) + 1
            }
            when (passive.id) {
                "sigil_blade" -> {
                    damageBonus += level * 0.045f
                    critBonus += level * 0.006f
                    projectileBonus += level / 2
                }

                "guardian_plating" -> {
                    armorBonus += level * 0.012f
                    lifeStealBonus += level * 0.0025f
                }

                "raider_boots" -> {
                    moveBonus += level * 0.10f
                    dodgeBonus += level * 0.006f
                }

                "gilded_idol" -> {
                    coinBonus += level * 0.04f
                    xpBonus += level * 0.015f
                }

                "focus_lens" -> {
                    fireRateBonus += level * 0.035f
                    critBonus += level * 0.004f
                    xpBonus += level * 0.02f
                }

                "blood_chalice" -> {
                    lifeStealBonus += level * 0.005f
                    executeBonus += level * 0.008f
                }

                "magnet_orb" -> {
                    pickupBonus += level * 0.28f
                    xpBonus += level * 0.018f
                }

                "void_emblem" -> {
                    damageBonus += level * 0.04f
                    critBonus += level * 0.007f
                    dodgeBonus += level * 0.003f
                }

                "storm_coil" -> {
                    fireRateBonus += level * 0.028f
                    moveBonus += level * 0.08f
                    damageBonus += level * 0.022f
                }

                "aegis_totem" -> {
                    armorBonus += level * 0.010f
                    coinBonus += level * 0.022f
                    lifeStealBonus += level * 0.002f
                }

                "chronicle_quill" -> {
                    xpBonus += level * 0.030f
                    critBonus += level * 0.003f
                    executeBonus += level * 0.004f
                }

                "reaper_lantern" -> {
                    executeBonus += level * 0.010f
                    damageBonus += level * 0.026f
                    projectileBonus += level / 3
                }
            }
        }

        for ((tag, count) in passiveTagCounts) {
            val tier = passiveTierFromCount(count)
            if (tier <= 0) {
                continue
            }
            passiveSynergyTiers[tag] = tier
            when (tag) {
                PassiveTag.OFFENSE -> when (tier) {
                    1 -> {
                        damageBonus += 0.08f
                        projectileBonus += 1
                    }

                    2 -> {
                        damageBonus += 0.16f
                        projectileBonus += 2
                    }

                    else -> {
                        damageBonus += 0.24f
                        projectileBonus += 3
                    }
                }

                PassiveTag.DEFENSE -> when (tier) {
                    1 -> {
                        armorBonus += 0.03f
                        lifeStealBonus += 0.008f
                    }

                    2 -> {
                        armorBonus += 0.06f
                        lifeStealBonus += 0.016f
                    }

                    else -> {
                        armorBonus += 0.10f
                        lifeStealBonus += 0.026f
                    }
                }

                PassiveTag.MOBILITY -> when (tier) {
                    1 -> {
                        moveBonus += 0.24f
                        pickupBonus += 0.25f
                    }

                    2 -> {
                        moveBonus += 0.48f
                        pickupBonus += 0.55f
                    }

                    else -> {
                        moveBonus += 0.75f
                        pickupBonus += 0.90f
                    }
                }

                PassiveTag.ECONOMY -> when (tier) {
                    1 -> {
                        coinBonus += 0.10f
                        xpBonus += 0.06f
                    }

                    2 -> {
                        coinBonus += 0.20f
                        xpBonus += 0.12f
                    }

                    else -> {
                        coinBonus += 0.32f
                        xpBonus += 0.20f
                    }
                }

                PassiveTag.ARCANE -> when (tier) {
                    1 -> {
                        fireRateBonus += 0.08f
                        critBonus += 0.015f
                    }

                    2 -> {
                        fireRateBonus += 0.16f
                        critBonus += 0.03f
                    }

                    else -> {
                        fireRateBonus += 0.24f
                        critBonus += 0.05f
                    }
                }

                PassiveTag.CONTROL -> when (tier) {
                    1 -> {
                        dodgeBonus += 0.02f
                        executeBonus += 0.02f
                    }

                    2 -> {
                        dodgeBonus += 0.04f
                        executeBonus += 0.04f
                    }

                    else -> {
                        dodgeBonus += 0.07f
                        executeBonus += 0.06f
                    }
                }
            }
        }

        appliedPassiveMoveSpeedBonus = moveBonus
        appliedPassivePickupBonus = pickupBonus
        appliedPassiveFireRateBonus = fireRateBonus
        appliedPassiveDamageBonus = damageBonus
        appliedPassiveCoinBonus = coinBonus
        appliedPassiveXpBonus = xpBonus
        appliedPassiveCritBonus = critBonus
        appliedPassiveArmorBonus = armorBonus
        appliedPassiveDodgeBonus = dodgeBonus
        appliedPassiveExecuteBonus = executeBonus
        appliedPassiveLifeStealBonus = lifeStealBonus
        appliedPassiveProjectileDamageBonus = projectileBonus

        moveSpeed += appliedPassiveMoveSpeedBonus
        pickupRange += appliedPassivePickupBonus
        fireRateMultiplier += appliedPassiveFireRateBonus
        runDamageMultiplier += appliedPassiveDamageBonus
        runCoinMultiplier += appliedPassiveCoinBonus
        runXpMultiplier += appliedPassiveXpBonus
        critChance += appliedPassiveCritBonus
        armor += appliedPassiveArmorBonus
        dodgeChance += appliedPassiveDodgeBonus
        executeChance += appliedPassiveExecuteBonus
        lifeSteal += appliedPassiveLifeStealBonus
        projectileDamageBonus += appliedPassiveProjectileDamageBonus

        fireRateMultiplier = fireRateMultiplier.coerceAtLeast(0.65f)
        runDamageMultiplier = runDamageMultiplier.coerceIn(1f, 4.5f)
        runCoinMultiplier = runCoinMultiplier.coerceIn(0.85f, 6f)
        runXpMultiplier = runXpMultiplier.coerceIn(0.85f, 6f)
        critChance = critChance.coerceIn(0f, 0.75f)
        armor = armor.coerceIn(0f, 0.75f)
        dodgeChance = dodgeChance.coerceIn(0f, 0.6f)
        executeChance = executeChance.coerceIn(0f, 0.45f)
        lifeSteal = lifeSteal.coerceIn(0f, 0.4f)
    }

    private fun applyPassiveUpgrade(passiveId: String): Boolean {
        val passive = passiveCatalog().firstOrNull { it.id == passiveId } ?: return false
        val currentLevel = passiveLevel(passive.id)
        if (currentLevel <= 0 && equippedPassiveCount() >= passiveSlotCap) {
            latestEvent = "Passive slots full ($passiveSlotsText)."
            return false
        }
        if (currentLevel >= passive.maxLevel) {
            latestEvent = "${passive.title} already at max rank."
            return false
        }

        val newLevel = currentLevel + 1
        passiveLevels[passive.id] = newLevel
        runDiscoveredPassives.add(passive.id)
        runPassiveBestLevels[passive.id] = max(runPassiveBestLevels[passive.id] ?: 0, newLevel)
        recalculatePassiveBonuses()
        val mode = if (currentLevel == 0) "equipped" else "upgraded"
        latestEvent = "${passive.title} $mode (Lv$newLevel). $passiveSlotsText slots."
        return true
    }

    private fun pushRunBanner(text: String, duration: Float = 2.8f) {
        if (text.isBlank()) {
            return
        }
        activeRunBanner = text.trim()
        activeRunBannerTimer = duration.coerceIn(0.6f, 8f)
    }

    private fun heroMaxHpMultiplier(): Float {
        return when (selectedHero) {
            HeroType.VANGUARD -> 1.10f
            HeroType.RANGER -> 0.92f
            HeroType.ARCANIST -> 0.94f
            HeroType.WARDEN -> 1.28f
            HeroType.SHADOW -> 0.90f
            HeroType.TEMPEST -> 0.96f
            HeroType.PALADIN -> 1.34f
            HeroType.ASSASSIN -> 0.84f
            HeroType.DRUID -> 1.02f
            HeroType.ENGINEER -> 1.12f
            HeroType.CELESTIAL -> 0.98f
            HeroType.SENTINEL -> 1.20f
            HeroType.CHRONOMANCER -> 0.96f
            HeroType.REVENANT -> 1.06f
            HeroType.ALCHEMIST -> 0.94f
        }
    }

    private fun heroMoveSpeedBonus(): Float {
        return when (selectedHero) {
            HeroType.VANGUARD -> 0.18f
            HeroType.RANGER -> 0.45f
            HeroType.ARCANIST -> 0.12f
            HeroType.WARDEN -> -0.22f
            HeroType.SHADOW -> 0.62f
            HeroType.TEMPEST -> 0.26f
            HeroType.PALADIN -> -0.28f
            HeroType.ASSASSIN -> 0.90f
            HeroType.DRUID -> 0.22f
            HeroType.ENGINEER -> -0.08f
            HeroType.CELESTIAL -> 0.34f
            HeroType.SENTINEL -> -0.12f
            HeroType.CHRONOMANCER -> 0.38f
            HeroType.REVENANT -> 0.16f
            HeroType.ALCHEMIST -> 0.28f
        }
    }

    private fun heroPickupBonus(): Float {
        return when (selectedHero) {
            HeroType.VANGUARD -> 0.12f
            HeroType.RANGER -> 0.16f
            HeroType.ARCANIST -> 0.28f
            HeroType.WARDEN -> 0f
            HeroType.SHADOW -> 0.22f
            HeroType.TEMPEST -> 0.14f
            HeroType.PALADIN -> 0.08f
            HeroType.ASSASSIN -> 0.24f
            HeroType.DRUID -> 0.42f
            HeroType.ENGINEER -> 0.18f
            HeroType.CELESTIAL -> 0.30f
            HeroType.SENTINEL -> 0.20f
            HeroType.CHRONOMANCER -> 0.26f
            HeroType.REVENANT -> 0.20f
            HeroType.ALCHEMIST -> 0.46f
        }
    }

    private fun heroBaseDamageBonus(): Int {
        return when (selectedHero) {
            HeroType.VANGUARD -> 1
            HeroType.RANGER -> 0
            HeroType.ARCANIST -> 1
            HeroType.WARDEN -> 1
            HeroType.SHADOW -> 0
            HeroType.TEMPEST -> 1
            HeroType.PALADIN -> 1
            HeroType.ASSASSIN -> 1
            HeroType.DRUID -> 0
            HeroType.ENGINEER -> 2
            HeroType.CELESTIAL -> 1
            HeroType.SENTINEL -> 2
            HeroType.CHRONOMANCER -> 1
            HeroType.REVENANT -> 2
            HeroType.ALCHEMIST -> 1
        }
    }

    private fun heroFireRateBonus(): Float {
        return when (selectedHero) {
            HeroType.VANGUARD -> 0f
            HeroType.RANGER -> 0.10f
            HeroType.ARCANIST -> 0.08f
            HeroType.WARDEN -> -0.05f
            HeroType.SHADOW -> 0.18f
            HeroType.TEMPEST -> 0.12f
            HeroType.PALADIN -> -0.08f
            HeroType.ASSASSIN -> 0.22f
            HeroType.DRUID -> 0.06f
            HeroType.ENGINEER -> 0.14f
            HeroType.CELESTIAL -> 0.16f
            HeroType.SENTINEL -> 0.05f
            HeroType.CHRONOMANCER -> 0.14f
            HeroType.REVENANT -> 0.10f
            HeroType.ALCHEMIST -> 0.08f
        }
    }

    private fun heroMasteryDamageBonus(): Int {
        return selectedHeroMasteryLevel / 5
    }

    private fun heroMasteryFireRateBonus(): Float {
        return selectedHeroMasteryLevel * 0.01f
    }

    private fun runtimeFireRateMultiplier(): Float {
        var multiplier = 1f
        if (selectedHero == HeroType.CHRONOMANCER && heroChronoPulseTimer > 0f) {
            multiplier += 0.18f + selectedHeroMasteryLevel * 0.003f
        }
        if (selectedHero == HeroType.REVENANT && heroRevenantSoul >= 12) {
            multiplier += 0.08f
        }
        return multiplier.coerceIn(1f, 1.8f)
    }

    private fun addRevenantSoulCharge(amount: Int) {
        if (selectedHero != HeroType.REVENANT || amount <= 0 || heroRevenantBurstActive) {
            return
        }
        heroRevenantSoul = (heroRevenantSoul + amount).coerceIn(0, 60)
    }

    private fun triggerRevenantBurst() {
        if (selectedHero != HeroType.REVENANT || heroRevenantSoul <= 0) {
            return
        }
        val soulPower = heroRevenantSoul
        val radius = (2.6f + soulPower * 0.09f).coerceIn(2.8f, 6.2f)
        val baseDamage = scaledOutgoingDamage(3 + wave / 8 + projectileDamageBonus / 2 + soulPower / 5)
        var defeated = 0
        heroRevenantBurstActive = true
        var enemyIndex = enemies.lastIndex
        while (enemyIndex >= 0) {
            val enemy = enemies[enemyIndex]
            if (distance(playerX, playerY, enemy.x, enemy.y) <= radius + ENEMY_RADIUS) {
                var appliedDamage = baseDamage.toFloat()
                if (enemy.isBoss) {
                    appliedDamage *= 0.60f
                }
                if (enemy.affix == EnemyAffix.ARMORED) {
                    appliedDamage *= 0.82f
                }
                enemy.hp -= appliedDamage.toInt().coerceAtLeast(1)
                if (enemy.hp <= 0) {
                    killEnemy(enemyIndex)
                    defeated += 1
                }
            }
            enemyIndex -= 1
        }
        heroRevenantBurstActive = false

        val heal = (maxPlayerHp * (0.03f + soulPower * 0.0012f)).coerceAtMost(maxPlayerHp * 0.15f)
        playerHp = (playerHp + heal).coerceAtMost(maxPlayerHp)
        heroRevenantSoul = 0
        heroRevenantBurstCooldown = 3.6f
        pushRunBanner("Revenant Soul Burst", duration = 1.8f)
        latestEvent = if (defeated > 0) {
            "Soul burst annihilated $defeated enemies."
        } else {
            "Soul burst fortified your lifeforce."
        }
    }

    private fun updateHeroArchetypeEffects(deltaTime: Float) {
        heroChronoPulseCooldown -= deltaTime
        heroChronoPulseTimer -= deltaTime
        heroRevenantBurstCooldown -= deltaTime
        heroAlchemistCooldown -= deltaTime
        if (heroChronoPulseTimer < 0f) {
            heroChronoPulseTimer = 0f
        }
        if (heroRevenantBurstCooldown < 0f) {
            heroRevenantBurstCooldown = 0f
        }
        if (heroAlchemistCooldown < 0f) {
            heroAlchemistCooldown = 0f
        }

        when (selectedHero) {
            HeroType.CHRONOMANCER -> {
                if (heroChronoPulseCooldown <= 0f) {
                    heroChronoPulseCooldown = (9.6f - selectedHeroMasteryLevel * 0.03f).coerceAtLeast(6.6f)
                    heroChronoPulseTimer = (2.8f + selectedHeroMasteryLevel * 0.01f).coerceAtMost(4.2f)
                    beamEffects.add(
                        BeamFx(
                            x1 = (playerX - 2.2f).coerceIn(0.5f, WORLD_WIDTH - 0.5f),
                            y1 = playerY,
                            x2 = (playerX + 2.2f).coerceIn(0.5f, WORLD_WIDTH - 0.5f),
                            y2 = playerY,
                            ttl = 0.18f,
                            style = ShotStyle.PRISM,
                            intensity = 1.22f
                        )
                    )
                    beamEffects.add(
                        BeamFx(
                            x1 = playerX,
                            y1 = (playerY - 2.2f).coerceIn(0.5f, WORLD_HEIGHT - 0.5f),
                            x2 = playerX,
                            y2 = (playerY + 2.2f).coerceIn(0.5f, WORLD_HEIGHT - 0.5f),
                            ttl = 0.18f,
                            style = ShotStyle.PRISM,
                            intensity = 1.22f
                        )
                    )
                    latestEvent = "Chrono pulse slows the battlefield."
                    pushRunBanner("Chrono Pulse", duration = 1.5f)
                }
            }

            HeroType.REVENANT -> {
                if (heroRevenantSoul >= 18 && heroRevenantBurstCooldown <= 0f) {
                    triggerRevenantBurst()
                }
            }

            HeroType.ALCHEMIST -> {
                if (heroAlchemistCooldown <= 0f) {
                    heroAlchemistCooldown = (11.5f - selectedHeroMasteryLevel * 0.04f).coerceAtLeast(7.5f)
                    val type = when (random.nextInt(100)) {
                        in 0..29 -> PickupType.COIN
                        in 30..57 -> PickupType.HEAL
                        in 58..79 -> PickupType.MAGNET
                        in 80..92 -> PickupType.NOVA_RELIC
                        else -> PickupType.FURY
                    }
                    val rarity = when {
                        wave >= 50 && random.nextFloat() < 0.32f -> PickupRarity.EPIC
                        wave >= 24 && random.nextFloat() < 0.45f -> PickupRarity.RARE
                        else -> PickupRarity.COMMON
                    }
                    if (spawnWorldPickupNear(playerX, playerY, type, rarity)) {
                        latestEvent = "Catalyst brew spawned a ${rarity.name.lowercase()} relic."
                        pushRunBanner("Catalyst Brew", duration = 1.4f)
                    } else {
                        val fallback = awardRunCurrency(
                            8 + wave / 2 + selectedHeroMasteryLevel / 3,
                            multiplier = 1.08f
                        )
                        latestEvent = "Catalyst brew crystallized into +$fallback coins."
                    }
                }
            }

            else -> Unit
        }
    }

    private fun metaHpBonus(): Float = metaUpgrades.vitalityLevel * 14f + metaUpgrades.researchPowerLevel * 0.35f

    private fun metaSpeedBonus(): Float = metaUpgrades.swiftnessLevel * 0.18f

    private fun metaPickupBonus(): Float = metaUpgrades.magnetismLevel * 0.24f

    private fun metaDamageBonus(): Int = metaUpgrades.arsenalLevel + metaUpgrades.researchPowerLevel / 6

    private fun metaCoinMultiplier(): Float =
        1f +
            metaUpgrades.prosperityLevel * 0.08f +
            metaUpgrades.researchCoinLevel * 0.015f +
            metaUpgrades.researchThreatLevel * 0.01f

    private fun threatMultiplier(): Float {
        val fromResearch = 1f + metaUpgrades.researchThreatLevel * 0.01f
        val fromWave = 1f + wave * 0.015f
        val fromStory = 1f + storyProgressTier * 0.008f + (lifetimeObjectivePressure / 5000f).coerceIn(0f, 0.32f)
        val fromCampaign = 1f + (campaignEnemyDamageMultiplier - 1f) * 0.5f + (campaignEnemyHpMultiplier - 1f) * 0.35f
        return fromResearch *
            fromWave *
            fromStory *
            fromCampaign *
            selectedRunContract.threatMultiplier *
            bonusThreatMultiplier *
            mapThreatMultiplier
    }

    private fun waveThreatTier(forWave: Int = wave): Int {
        return when {
            forWave >= 72 -> 4
            forWave >= 54 -> 3
            forWave >= 36 -> 2
            forWave >= 20 -> 1
            else -> 0
        }
    }

    private fun waveThreatTierName(tier: Int): String {
        return when (tier.coerceIn(0, 4)) {
            1 -> "Rift Pressure"
            2 -> "Siege Protocol"
            3 -> "Cataclysm Order"
            4 -> "Apocalypse Loop"
            else -> "Baseline"
        }
    }

    private fun waveThreatTierHint(tier: Int): String {
        return when (tier.coerceIn(0, 4)) {
            1 -> "Elite frequency and affix pressure increased."
            2 -> "Enemy armor and damage scaling accelerated."
            3 -> "Enemy packs reinforce faster with higher rank rolls."
            4 -> "Maximum threat state: all enemy stats are heavily amplified."
            else -> ""
        }
    }

    private fun waveEvolutionStage(forWave: Int = wave): Int {
        val baseStage = when {
            forWave >= 132 -> 6
            forWave >= 108 -> 5
            forWave >= 84 -> 4
            forWave >= 62 -> 3
            forWave >= 42 -> 2
            forWave >= 24 -> 1
            else -> 0
        }
        val storyBonus = (storyProgressTier / 4).coerceIn(0, 2)
        val mutatorBonus = (legendaryMutatorTier / 2).coerceIn(0, 2)
        return (baseStage + storyBonus + mutatorBonus).coerceIn(0, 6)
    }

    private fun waveEvolutionStageName(stage: Int): String {
        return when (stage.coerceIn(0, 6)) {
            1 -> "Adaptive Brood"
            2 -> "Predator Cadence"
            3 -> "War-Machine Escalation"
            4 -> "Apex Mutation"
            5 -> "Sovereign Phalanx"
            6 -> "Endless Extinction"
            else -> "Dormant"
        }
    }

    private fun waveEvolutionStageHint(stage: Int): String {
        return when (stage.coerceIn(0, 6)) {
            1 -> "Elite species start appearing in baseline packs."
            2 -> "Spawn surges become denser and affixes roll more often."
            3 -> "Enemy stat growth shifts to late-cycle scaling rules."
            4 -> "High-grade units dominate composition and reinforcement tempo."
            5 -> "Nemesis-grade pressure bleeds into standard waves."
            6 -> "Maximum evolution: multi-affix pressure and apex pack frequency."
            else -> ""
        }
    }

    private fun evolutionDoctrineName(doctrine: EnemyEvolutionDoctrine): String {
        return when (doctrine) {
            EnemyEvolutionDoctrine.DORMANT -> "Dormant"
            EnemyEvolutionDoctrine.PREDATOR_PACK -> "Predator Pack"
            EnemyEvolutionDoctrine.BULWARK_MATRIX -> "Bulwark Matrix"
            EnemyEvolutionDoctrine.NECRO_SWARM -> "Necro Swarm"
            EnemyEvolutionDoctrine.SIEGE_BATTERY -> "Siege Battery"
            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> "Paradox Synthesis"
        }
    }

    private fun evolutionDoctrineHint(doctrine: EnemyEvolutionDoctrine): String {
        return when (doctrine) {
            EnemyEvolutionDoctrine.DORMANT -> "No active doctrine."
            EnemyEvolutionDoctrine.PREDATOR_PACK ->
                "Runner/stalker families gain pursuit speed and fast-affix pressure."
            EnemyEvolutionDoctrine.BULWARK_MATRIX ->
                "Heavy families gain fortified HP curves and armored reinforcements."
            EnemyEvolutionDoctrine.NECRO_SWARM ->
                "Summoner-necro lines reinforce with recursive spawn pressure."
            EnemyEvolutionDoctrine.SIEGE_BATTERY ->
                "Artillery/sapper lines gain volatile siege-impact scaling."
            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS ->
                "All families gain hybrid mutation scaling and frequent affix pressure."
        }
    }

    private fun doctrinePoolForStage(stage: Int): List<EnemyEvolutionDoctrine> {
        if (stage <= 0) {
            return emptyList()
        }
        val scaled = stage.coerceIn(1, 6)
        val pool = mutableListOf(
            EnemyEvolutionDoctrine.PREDATOR_PACK,
            EnemyEvolutionDoctrine.BULWARK_MATRIX
        )
        if (scaled >= 2) {
            pool.add(EnemyEvolutionDoctrine.NECRO_SWARM)
        }
        if (scaled >= 3) {
            pool.add(EnemyEvolutionDoctrine.SIEGE_BATTERY)
        }
        if (scaled >= 5) {
            pool.add(EnemyEvolutionDoctrine.PARADOX_SYNTHESIS)
        }
        when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> pool.add(EnemyEvolutionDoctrine.PREDATOR_PACK)
            MapTheme.CRYSTAL_CAVE -> pool.add(EnemyEvolutionDoctrine.NECRO_SWARM)
            MapTheme.ASHEN_WASTELAND -> pool.add(EnemyEvolutionDoctrine.SIEGE_BATTERY)
            MapTheme.FROST_GARDEN -> pool.add(EnemyEvolutionDoctrine.BULWARK_MATRIX)
            MapTheme.VOID_ARCHIVE -> {
                pool.add(EnemyEvolutionDoctrine.NECRO_SWARM)
                if (scaled >= 4) {
                    pool.add(EnemyEvolutionDoctrine.PARADOX_SYNTHESIS)
                }
            }
            MapTheme.SUNKEN_TEMPLE -> pool.add(EnemyEvolutionDoctrine.NECRO_SWARM)
            MapTheme.SKY_CITADEL -> pool.add(EnemyEvolutionDoctrine.PREDATOR_PACK)
            MapTheme.ABYSS_FORGE -> pool.add(EnemyEvolutionDoctrine.SIEGE_BATTERY)
        }
        return pool
    }

    private fun activateEvolutionDoctrine(stage: Int, forceDifferent: Boolean = false): String {
        if (stage <= 0) {
            activeEvolutionDoctrine = EnemyEvolutionDoctrine.DORMANT
            return ""
        }
        val pool = doctrinePoolForStage(stage)
        if (pool.isEmpty()) {
            return ""
        }
        var picked = pool[random.nextInt(pool.size)]
        if (forceDifferent && pool.size > 1) {
            repeat(4) {
                if (picked == activeEvolutionDoctrine) {
                    picked = pool[random.nextInt(pool.size)]
                }
            }
        }
        if (!forceDifferent && picked == activeEvolutionDoctrine && random.nextFloat() < 0.72f) {
            return ""
        }
        activeEvolutionDoctrine = picked
        lastEvolutionDoctrineWave = wave
        val name = evolutionDoctrineName(picked)
        runDiscoveredEvolutionDoctrines.add(name)
        val hint = evolutionDoctrineHint(picked)
        pushRunBanner("Doctrine: $name", duration = 2.1f)
        return " Evolution Doctrine: $name. $hint"
    }

    private fun applyLegendaryMutatorTier(tier: Int): String {
        return when (tier.coerceIn(1, 4)) {
            1 -> {
                runCoinMultiplier = (runCoinMultiplier + 0.10f).coerceAtMost(6f)
                runDamageMultiplier = (runDamageMultiplier + 0.08f).coerceAtMost(4.5f)
                bonusThreatMultiplier = (bonusThreatMultiplier + 0.06f).coerceAtMost(3f)
                "Mutator I: Blood Contract online (+coin, +damage, +threat)."
            }

            2 -> {
                runXpMultiplier = (runXpMultiplier + 0.10f).coerceAtMost(6f)
                bonusThreatMultiplier = (bonusThreatMultiplier + 0.08f).coerceAtMost(3f)
                mapEnemySpeedMultiplier = (mapEnemySpeedMultiplier + 0.03f).coerceAtMost(1.2f)
                "Mutator II: Siege Doctrine online (+XP, +enemy speed)."
            }

            3 -> {
                runCoinMultiplier = (runCoinMultiplier + 0.14f).coerceAtMost(6f)
                storyEliteSpawnBonusChance += 0.10f
                bonusThreatMultiplier = (bonusThreatMultiplier + 0.10f).coerceAtMost(3f)
                "Mutator III: Chrono Escalation online (+elites, +economy, +threat)."
            }

            else -> {
                runDamageMultiplier = (runDamageMultiplier + 0.16f).coerceAtMost(4.5f)
                runXpMultiplier = (runXpMultiplier + 0.14f).coerceAtMost(6f)
                bonusThreatMultiplier = (bonusThreatMultiplier + 0.12f).coerceAtMost(3f)
                mapThreatMultiplier = (mapThreatMultiplier + 0.06f).coerceAtMost(1.3f)
                "Mutator IV: Apex Loop online (+damage, +XP, +max threat)."
            }
        }
    }

    private fun triggerLegendaryMutatorsIfNeeded(): String {
        val targetTier = when {
            wave >= 120 -> 4
            wave >= 90 -> 3
            wave >= 60 -> 2
            wave >= 30 -> 1
            else -> 0
        }
        if (targetTier <= legendaryMutatorTier) {
            return ""
        }
        val notes = mutableListOf<String>()
        for (tier in (legendaryMutatorTier + 1)..targetTier) {
            notes += applyLegendaryMutatorTier(tier)
            pushRunBanner("Legendary Mutator $tier", duration = 2.4f)
        }
        legendaryMutatorTier = targetTier
        return notes.joinToString(" ")
    }

    private fun effectiveLuckScore(): Int {
        val contractBias = when (selectedRunContract) {
            RunContract.CURSED -> -8
            RunContract.BOUNTY -> 2
            RunContract.HORDE -> 4
            RunContract.TITAN -> -2
            RunContract.GLASS -> 0
            RunContract.STANDARD -> 0
        }
        return metaUpgrades.prosperityLevel * 3 + metaUpgrades.researchLuckLevel + luck * 6 + contractBias
    }

    private fun pickupRewardMultiplier(rarity: PickupRarity): Float {
        return when (rarity) {
            PickupRarity.COMMON -> 1f
            PickupRarity.RARE -> 1.65f
            PickupRarity.EPIC -> 2.55f
        }
    }

    private fun pickupIntensity(rarity: PickupRarity): Float {
        return when (rarity) {
            PickupRarity.COMMON -> 1f
            PickupRarity.RARE -> 1.45f
            PickupRarity.EPIC -> 2.05f
        }
    }

    private fun comboTierForStreak(streak: Int): Int {
        return when {
            streak >= 140 -> 4
            streak >= 90 -> 3
            streak >= 48 -> 2
            streak >= 20 -> 1
            else -> 0
        }
    }

    private fun comboRewardMultiplier(): Float {
        if (comboTier <= 0 || comboStreak <= 0) {
            return 1f
        }
        val tierBonus = comboTier * 0.09f
        val streakBonus = (comboStreak.coerceAtMost(220) / 400f)
        return 1f + tierBonus + streakBonus
    }

    private fun comboXpMultiplier(): Float {
        if (comboTier <= 0 || comboStreak <= 0) {
            return 1f
        }
        val tierBonus = comboTier * 0.07f
        val streakBonus = (comboStreak.coerceAtMost(220) / 520f)
        return 1f + tierBonus + streakBonus
    }

    private fun registerComboKill(enemy: Enemy) {
        val gain = when {
            enemy.isBoss && enemy.isMajorBoss -> 14
            enemy.isBoss -> 10
            enemy.isStoryElite -> 7
            enemy.isElite -> 5
            enemy.kind == EnemyKind.STALKER || enemy.kind == EnemyKind.SIEGE_BEAST -> 2
            else -> 1
        }
        if (gain <= 0) {
            return
        }
        comboStreak = (comboStreak + gain).coerceAtMost(320)
        runBestComboStreak = max(runBestComboStreak, comboStreak)
        val nextTier = comboTierForStreak(comboStreak)
        if (nextTier > comboTier) {
            comboTier = nextTier
            runHighestComboTier = max(runHighestComboTier, comboTier)
            val bonusCoins = awardRunCurrency(
                base = 10 + comboTier * 6 + wave / 3,
                multiplier = 1.08f + comboTier * 0.06f
            )
            val bonusXp = (5 + comboTier * 3 + wave / 5).coerceAtLeast(4)
            addXp(bonusXp, allowComboBonus = false)
            pushRunBanner("Combo Tier $comboTier", duration = 2.0f + comboTier * 0.15f)
            latestEvent = "Combo Tier $comboTier online. +$bonusCoins coins and +$bonusXp XP."
        } else if (comboTier > 0 && comboStreak % 25 == 0) {
            val drip = awardRunCurrency(2 + comboTier, multiplier = 1.03f, allowComboBonus = true)
            latestEvent = "Momentum chain holding. +$drip combo coins."
        }
        comboWindowMax = (2.8f + comboTier * 0.26f + if (enemy.isElite || enemy.isBoss) 0.65f else 0f).coerceIn(2.5f, 5.2f)
        comboWindow = comboWindowMax
        runHighestComboTier = max(runHighestComboTier, comboTier)
    }

    private fun updateComboState(deltaTime: Float) {
        if (comboStreak <= 0) {
            comboTier = 0
            comboWindow = 0f
            comboWindowMax = 0f
            return
        }
        if (comboWindow > 0f) {
            comboWindow -= deltaTime
            if (comboWindow > 0f) {
                return
            }
        }

        if (comboStreak >= 26) {
            comboStreak = (comboStreak * 0.55f).toInt().coerceAtLeast(12)
            val cooledTier = comboTierForStreak(comboStreak)
            if (cooledTier < comboTier) {
                comboTier = cooledTier
            }
            comboWindowMax = 1.3f
            comboWindow = comboWindowMax
            return
        }

        comboStreak = 0
        comboTier = 0
        comboWindow = 0f
        comboWindowMax = 0f
    }

    private fun scheduleNextRelicConvoy(initial: Boolean = false) {
        val baseWindow = if (initial) {
            20f + random.nextFloat() * 7f
        } else {
            24f + random.nextFloat() * 10f
        }
        val waveReduction = (wave * 0.16f).coerceAtMost(9f)
        val chapterReduction = (storyProgressTier * 0.18f).coerceAtMost(4f)
        val mutatorReduction = legendaryMutatorTier * 0.7f
        relicConvoyCooldown = (baseWindow - waveReduction - chapterReduction - mutatorReduction).coerceIn(8f, 32f)
    }

    private fun weaponEvolutionRequirement(): Int {
        val reduction = evolutionRecipeTier / 16
        return (5 - reduction).coerceIn(3, 5)
    }

    private fun combatDirectiveLabel(directive: CombatDirective): String {
        return when (directive) {
            CombatDirective.PRESSURE -> "Pressure Formation"
            CombatDirective.FLANK -> "Flanking Formation"
            CombatDirective.SIEGE -> "Siege Formation"
            CombatDirective.HUNT -> "Hunter Formation"
            CombatDirective.SWARM -> "Swarm Formation"
        }
    }

    private fun rollRunTwist(): RunTwist {
        val pool = RunTwist.values()
        val bias = when (selectedRunContract) {
            RunContract.CURSED -> listOf(RunTwist.GOLD_SURVEY, RunTwist.HUNTER_NIGHT)
            RunContract.HORDE -> listOf(RunTwist.SCHOLAR_STORM, RunTwist.HUNTER_NIGHT)
            RunContract.TITAN -> listOf(RunTwist.RELIC_WEATHER, RunTwist.SANCTUARY_PACT)
            RunContract.BOUNTY -> listOf(RunTwist.GOLD_SURVEY, RunTwist.RELIC_WEATHER)
            RunContract.GLASS -> listOf(RunTwist.SCHOLAR_STORM, RunTwist.GOLD_SURVEY)
            RunContract.STANDARD -> emptyList()
        }
        return if (bias.isNotEmpty() && random.nextFloat() < 0.42f) {
            bias[random.nextInt(bias.size)]
        } else {
            pool[random.nextInt(pool.size)]
        }
    }

    private fun rollLayoutVariant(): MapLayoutVariant {
        val pool = MapLayoutVariant.values()
        return pool[random.nextInt(pool.size)]
    }

    private fun applyRunTwistEffects() {
        runCoinMultiplier *= activeRunTwist.coinMultiplier
        runXpMultiplier *= activeRunTwist.xpMultiplier
        bonusThreatMultiplier *= activeRunTwist.threatMultiplier
        mapPickupMultiplier *= activeRunTwist.pickupMultiplier

        when (activeRunTwist) {
            RunTwist.STEADY_EXPEDITION -> Unit
            RunTwist.GOLD_SURVEY -> {
                luck += 1
                storyEliteSpawnBonusChance += 0.03f
            }

            RunTwist.SCHOLAR_STORM -> {
                fireRateMultiplier += 0.03f
                pickupRange += 0.25f
            }

            RunTwist.RELIC_WEATHER -> {
                pickupRange += 0.45f
                luck += 2
            }

            RunTwist.HUNTER_NIGHT -> {
                runDamageMultiplier += 0.06f
                moveSpeed += 0.20f
            }

            RunTwist.SANCTUARY_PACT -> {
                armor = (armor + 0.04f).coerceAtMost(0.75f)
                maxPlayerHp *= 1.06f
                playerHp = (playerHp + maxPlayerHp * 0.10f).coerceAtMost(maxPlayerHp)
            }
        }
    }

    private fun updateCombatDirector(deltaTime: Float) {
        combatDirectiveTimer -= deltaTime
        if (combatDirectiveTimer > 0f) {
            return
        }

        val pressure =
            threatMultiplier() +
                wave / 55f +
                storyProgressTier * 0.02f +
                legendaryMutatorTier * 0.09f +
                campaignEnemyDamageMultiplier * 0.15f
        val roll = random.nextInt(100)
        combatDirective = when {
            wave >= 60 && roll < 23 -> CombatDirective.SWARM
            wave >= 42 && roll < 46 -> CombatDirective.FLANK
            wave >= 28 && roll < 68 -> CombatDirective.SIEGE
            wave >= 16 && roll < 84 -> CombatDirective.HUNT
            else -> CombatDirective.PRESSURE
        }
        combatDirectiveIntensity = (1f + pressure * 0.07f).coerceIn(1f, 1.58f)
        combatDirectiveTimer = (9.6f - wave * 0.035f - legendaryMutatorTier * 0.15f).coerceIn(4.8f, 10f)
        runEncounteredDirectives.add(combatDirectiveLabel(combatDirective))

        if (wave >= 8 && random.nextFloat() < 0.38f) {
            pushRunBanner("Director: ${combatDirectiveLabel(combatDirective)}", duration = 1.8f)
        }
    }

    private fun directorSpawnBoost(): Float {
        return when (combatDirective) {
            CombatDirective.PRESSURE -> 1.04f
            CombatDirective.FLANK -> 1.08f
            CombatDirective.SIEGE -> 0.96f
            CombatDirective.HUNT -> 1.06f
            CombatDirective.SWARM -> 1.20f
        } * combatDirectiveIntensity.coerceIn(1f, 1.6f)
    }

    private fun rollDirectiveSpawnKind(): EnemyKind? {
        val pool = when (combatDirective) {
            CombatDirective.PRESSURE -> listOf(EnemyKind.BERSERKER, EnemyKind.LANCER, EnemyKind.SHIELDER)
            CombatDirective.FLANK -> listOf(EnemyKind.RUNNER, EnemyKind.STALKER, EnemyKind.BLINKER, EnemyKind.STRAFER)
            CombatDirective.SIEGE -> listOf(EnemyKind.TANK, EnemyKind.JUGGERNAUT, EnemyKind.SIEGE_BEAST, EnemyKind.GOLEM)
            CombatDirective.HUNT -> listOf(EnemyKind.STALKER, EnemyKind.WRAITH, EnemyKind.LEECH, EnemyKind.ARTILLERIST)
            CombatDirective.SWARM -> listOf(EnemyKind.SWARMER, EnemyKind.RUNNER, EnemyKind.SUMMONER, EnemyKind.LEECH)
        }
        val gated = pool
            .map { enforceEnemyFamilyGate(it) }
            .filter { wave >= enemyUnlockWave(it) }
        if (gated.isEmpty()) {
            return null
        }
        return gated[random.nextInt(gated.size)]
    }

    private fun spatialKey(cellX: Int, cellY: Int): Long {
        return (cellX.toLong() shl 32) xor (cellY.toLong() and 0xffffffffL)
    }

    private fun rebuildEnemySpatialBuckets() {
        enemySpatialBuckets.clear()
        if (enemies.isEmpty()) {
            return
        }
        val invCell = 1f / enemySpatialCellSize.coerceAtLeast(0.6f)
        for (index in enemies.indices) {
            val enemy = enemies[index]
            val cellX = (enemy.x * invCell).toInt()
            val cellY = (enemy.y * invCell).toInt()
            val key = spatialKey(cellX, cellY)
            enemySpatialBuckets.getOrPut(key) { mutableListOf() }.add(index)
        }
    }

    private fun nearbyEnemyIndices(x: Float, y: Float, radius: Float): List<Int> {
        if (enemySpatialBuckets.isEmpty()) {
            return emptyList()
        }
        val invCell = 1f / enemySpatialCellSize.coerceAtLeast(0.6f)
        val centerX = (x * invCell).toInt()
        val centerY = (y * invCell).toInt()
        val range = (radius * invCell).toInt().coerceAtLeast(1)
        val radiusSq = radius * radius
        val output = mutableListOf<Int>()
        for (cx in (centerX - range)..(centerX + range)) {
            for (cy in (centerY - range)..(centerY + range)) {
                val bucket = enemySpatialBuckets[spatialKey(cx, cy)] ?: continue
                for (index in bucket) {
                    val enemy = enemies.getOrNull(index) ?: continue
                    val dSq = squaredDistance(enemy.x, enemy.y, x, y)
                    if (dSq <= radiusSq) {
                        output += index
                    }
                }
            }
        }
        return output
    }

    private fun nearestEnemyTo(x: Float, y: Float, radius: Float): Enemy? {
        if (enemies.isEmpty()) {
            return null
        }
        if (enemySpatialBuckets.isEmpty()) {
            rebuildEnemySpatialBuckets()
        }
        val nearby = nearbyEnemyIndices(x, y, radius)
        if (nearby.isEmpty()) {
            return enemies.minByOrNull { squaredDistance(it.x, it.y, x, y) }
        }
        var bestEnemy: Enemy? = null
        var bestDist = Float.MAX_VALUE
        for (index in nearby) {
            val enemy = enemies.getOrNull(index) ?: continue
            val dist = squaredDistance(enemy.x, enemy.y, x, y)
            if (dist < bestDist) {
                bestDist = dist
                bestEnemy = enemy
            }
        }
        return bestEnemy
    }

    private fun awardRunCurrency(base: Int, multiplier: Float = 1f, allowComboBonus: Boolean = false): Int {
        if (base <= 0) {
            return 0
        }

        val comboMultiplier = if (allowComboBonus) comboRewardMultiplier() else 1f
        val totalMultiplier =
            (
                metaCoinMultiplier() *
                    runCoinMultiplier *
                    selectedRunContract.coinMultiplier *
                    multiplier *
                    comboMultiplier *
                    campaignCoinMultiplier *
                    hazardCoinMultiplier *
                    mapEventCoinMultiplier
                ).coerceAtLeast(1f)
        val amount = (base.toFloat() * totalMultiplier).toInt().coerceAtLeast(1)
        runCurrency += amount
        return amount
    }

    fun resetRun() {
        playerX = WORLD_WIDTH / 2f
        playerY = WORLD_HEIGHT / 2f
        moveX = 0f
        moveY = 0f
        aimX = 1f
        aimY = 0f
        manualAimActive = false
        passiveLevels.clear()
        passiveTagCounts.clear()
        passiveSynergyTiers.clear()
        passiveSlotCap = 3
        appliedPassiveMoveSpeedBonus = 0f
        appliedPassivePickupBonus = 0f
        appliedPassiveFireRateBonus = 0f
        appliedPassiveDamageBonus = 0f
        appliedPassiveCoinBonus = 0f
        appliedPassiveXpBonus = 0f
        appliedPassiveCritBonus = 0f
        appliedPassiveArmorBonus = 0f
        appliedPassiveDodgeBonus = 0f
        appliedPassiveExecuteBonus = 0f
        appliedPassiveLifeStealBonus = 0f
        appliedPassiveProjectileDamageBonus = 0

        moveSpeed = (7.2f + metaSpeedBonus() + heroMoveSpeedBonus()).coerceAtLeast(5.4f)
        pickupRange = 1.5f + metaPickupBonus() + heroPickupBonus()
        fireRateMultiplier = (1f + heroFireRateBonus() + heroMasteryFireRateBonus()).coerceAtLeast(0.72f)
        projectileDamageBonus = metaDamageBonus() + heroBaseDamageBonus() + heroMasteryDamageBonus()
        runDamageMultiplier = selectedRunContract.playerDamageMultiplier * weeklyPlayerDamageMultiplier
        runCoinMultiplier = 1f
        runXpMultiplier = 1f
        bonusThreatMultiplier = 1f
        mapEnemySpeedMultiplier = 1f
        mapThreatMultiplier = 1f
        mapPickupMultiplier = 1f
        storyEliteSpawnBonusChance = 0f
        critChance = 0.03f + selectedHeroMasteryLevel * 0.002f
        critDamageBonus = 0.45f + selectedHeroMasteryLevel * 0.01f
        lifeSteal = 0f
        armor = 0f
        dodgeChance = 0f
        executeChance = 0.02f
        luck = (metaUpgrades.researchLuckLevel / 35).coerceAtMost(8)
        activeRunTwist = rollRunTwist()
        activeLayoutVariant = rollLayoutVariant()

        maxPlayerHp = (BASE_PLAYER_HP + metaHpBonus()) * heroMaxHpMultiplier() * selectedRunContract.playerHpMultiplier
        playerHp = maxPlayerHp

        moveSpeed += talentSurvivalTier * 0.015f
        pickupRange += talentLogisticsTier * 0.020f
        fireRateMultiplier += talentWarfareTier * 0.0028f
        projectileDamageBonus += talentWarfareTier / 18
        runDamageMultiplier += talentWarfareTier * 0.004f
        runCoinMultiplier += talentLogisticsTier * 0.006f
        runXpMultiplier += talentLogisticsTier * 0.005f
        armor = (armor + talentSurvivalTier * 0.0016f).coerceAtMost(0.75f)
        maxPlayerHp *= 1f + talentSurvivalTier * 0.0025f
        playerHp = maxPlayerHp

        runCurrency = 0
        runCurrencyClaimed = false
        lastClaimEvolutionBonus = 0

        isGameOver = false
        elapsedSeconds = 0f
        kills = 0
        wave = 1
        waveTimer = 15f
        lastMiniBossWave = 0
        lastBossWave = 0
        lastStoryEliteWave = 0
        lastMapMinibossWave = 0
        lastDoctrineChampionWave = 0
        lastAnomalyWave = 0
        currentThreatTier = waveThreatTier(wave)
        currentEvolutionStage = waveEvolutionStage(wave)
        runHighestEvolutionStage = currentEvolutionStage
        activeEvolutionDoctrine = EnemyEvolutionDoctrine.DORMANT
        lastEvolutionDoctrineWave = 0
        legendaryMutatorTier = 0

        level = 1
        xp = 0
        xpToNext = nextXpForLevel(level)
        pendingLevelUps = 0
        isChoosingUpgrade = false
        _levelUpChoices.clear()

        enemies.clear()
        projectiles.clear()
        gems.clear()
        beamEffects.clear()
        worldPickups.clear()
        runDiscoveredWeapons.clear()
        runEvolvedWeapons.clear()
        runDiscoveredEnemies.clear()
        runDiscoveredPickups.clear()
        runDiscoveredPassives.clear()
        runPassiveBestLevels.clear()
        runDiscoveredMapEvents.clear()
        runKillsByEnemy.clear()
        runMapEventBestWave.clear()
        runMapEventKillCounts.clear()
        runDiscoveredBossVariants.clear()
        runEncounteredDirectives.clear()
        runDiscoveredEvolutionDoctrines.clear()
        activeObjectives.clear()
        runEliteKills = 0
        runStoryEliteKills = 0
        runBossKills = 0
        runBossPhaseShifts = 0
        runSignatureNemesisKills = 0
        runSecretsFound = 0
        runObjectivesCompleted = 0
        runStorySigils = 0
        comboStreak = 0
        comboTier = 0
        comboWindow = 0f
        comboWindowMax = 0f
        runBestComboStreak = 0
        runHighestComboTier = 0
        runRelicConvoysTriggered = 0
        runRelicConvoysCaptured = 0
        objectivesAllClearGranted = false
        signatureObjectiveId = ""
        signatureObjectiveCompleted = false
        signatureNemesisPending = false
        signatureNemesisSpawned = false
        signatureNemesisCooldown = 0f
        runLoreFragments = 0
        mapObstacles.clear()
        mapHazardZones.clear()
        secretSpots.clear()

        boltLevel = 1
        spreadLevel = 0
        auraLevel = 0
        prismLevel = 0
        cometLevel = 0
        heroChronoPulseCooldown = 0f
        heroChronoPulseTimer = 0f
        heroRevenantSoul = 0
        heroRevenantBurstCooldown = 0f
        heroRevenantBurstActive = false
        heroAlchemistCooldown = 0f

        when (selectedHero) {
            HeroType.VANGUARD -> {
                boltLevel = 2
                armor += 0.08f
                lifeSteal += 0.01f
            }

            HeroType.RANGER -> {
                spreadLevel = 1
                critChance += 0.04f
                executeChance += 0.02f
            }

            HeroType.ARCANIST -> {
                prismLevel = 1
                critDamageBonus += 0.22f
                luck += 2
            }

            HeroType.WARDEN -> {
                auraLevel = 1
                armor += 0.14f
                maxPlayerHp *= 1.08f
                playerHp = maxPlayerHp
            }

            HeroType.SHADOW -> {
                spreadLevel = 1
                fireRateMultiplier += 0.05f
                dodgeChance += 0.06f
                critChance += 0.05f
            }

            HeroType.TEMPEST -> {
                cometLevel = 1
                critDamageBonus += 0.26f
                runXpMultiplier += 0.08f
            }

            HeroType.PALADIN -> {
                auraLevel = 1
                boltLevel = 2
                armor += 0.20f
                lifeSteal += 0.03f
            }

            HeroType.ASSASSIN -> {
                spreadLevel = 1
                critChance += 0.10f
                executeChance += 0.06f
                dodgeChance += 0.06f
            }

            HeroType.DRUID -> {
                auraLevel = 1
                prismLevel = 1
                luck += 3
                runXpMultiplier += 0.10f
            }

            HeroType.ENGINEER -> {
                boltLevel = 3
                prismLevel = 1
                runCoinMultiplier += 0.10f
                fireRateMultiplier += 0.05f
            }

            HeroType.CELESTIAL -> {
                cometLevel = 1
                prismLevel = 1
                critDamageBonus += 0.32f
                pickupRange += 0.6f
            }

            HeroType.SENTINEL -> {
                auraLevel = 1
                boltLevel = 2
                prismLevel = 1
                armor += 0.16f
                runCoinMultiplier += 0.06f
            }

            HeroType.CHRONOMANCER -> {
                prismLevel = 1
                cometLevel = 1
                runXpMultiplier += 0.10f
                heroChronoPulseCooldown = 3.8f
            }

            HeroType.REVENANT -> {
                boltLevel = 2
                auraLevel = 1
                lifeSteal += 0.02f
                executeChance += 0.04f
                heroRevenantSoul = 6
            }

            HeroType.ALCHEMIST -> {
                spreadLevel = 1
                prismLevel = 1
                luck += 4
                runCoinMultiplier += 0.08f
                heroAlchemistCooldown = 4.5f
            }
        }

        when (selectedRunContract) {
            RunContract.STANDARD -> {}
            RunContract.BOUNTY -> runCoinMultiplier += 0.10f
            RunContract.GLASS -> {
                critChance += 0.04f
                dodgeChance += 0.02f
            }

            RunContract.HORDE -> runXpMultiplier += 0.08f
            RunContract.TITAN -> armor += 0.05f
            RunContract.CURSED -> {
                executeChance += 0.03f
                luck += 1
            }
        }

        when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> {
                mapPickupMultiplier = 1.02f
            }

            MapTheme.CRYSTAL_CAVE -> {
                pickupRange += 0.5f
                runXpMultiplier += 0.10f
                mapPickupMultiplier = 1.15f
            }

            MapTheme.ASHEN_WASTELAND -> {
                runDamageMultiplier += 0.12f
                mapThreatMultiplier = 1.10f
            }

            MapTheme.FROST_GARDEN -> {
                armor += 0.05f
                mapEnemySpeedMultiplier = 0.90f
            }

            MapTheme.VOID_ARCHIVE -> {
                critDamageBonus += 0.24f
                runCoinMultiplier += 0.12f
                mapThreatMultiplier = 1.08f
            }

            MapTheme.SUNKEN_TEMPLE -> {
                lifeSteal += 0.025f
                moveSpeed -= 0.18f
                mapPickupMultiplier = 1.08f
            }

            MapTheme.SKY_CITADEL -> {
                moveSpeed += 0.34f
                fireRateMultiplier += 0.06f
                dodgeChance += 0.03f
                mapEnemySpeedMultiplier = 1.03f
                mapThreatMultiplier = 1.06f
            }

            MapTheme.ABYSS_FORGE -> {
                runDamageMultiplier += 0.16f
                armor += 0.04f
                mapThreatMultiplier = 1.14f
                mapPickupMultiplier = 0.94f
            }
        }

        applyRunTwistEffects()

        val protocolAmp = (1f + relicProtocolAmplifierTier * 0.08f).coerceIn(1f, 4f)
        val protocolUtilityAmp = (1f + relicProtocolAmplifierTier * 0.05f).coerceIn(1f, 3f)
        if (hasRelicProtocol("relay_overclock")) {
            runDamageMultiplier += 0.12f * protocolAmp
            runXpMultiplier += 0.08f * protocolUtilityAmp
            fireRateMultiplier += 0.05f * protocolUtilityAmp
        }
        if (hasRelicProtocol("sigil_compass")) {
            storyEliteSpawnBonusChance += 0.14f * protocolUtilityAmp
            runCoinMultiplier += 0.06f * protocolUtilityAmp
        }
        if (hasRelicProtocol("vault_interest")) {
            mapPickupMultiplier += 0.08f * protocolUtilityAmp
            awardRunCurrency((18f * protocolAmp).toInt().coerceAtLeast(18), multiplier = 1.02f)
        }
        if (hasRelicProtocol("chronicle_hoard")) {
            runCoinMultiplier += 0.08f * protocolUtilityAmp
            runStorySigils += (1 + relicProtocolAmplifierTier / 10).coerceAtMost(4)
            runLoreFragments += (1 + relicProtocolAmplifierTier / 8).coerceAtMost(4)
        }
        if (hasRelicProtocol("kinetic_boots")) {
            moveSpeed += 0.45f * protocolUtilityAmp
            dodgeChance = (dodgeChance + 0.03f * protocolUtilityAmp).coerceAtMost(0.6f)
        }
        if (hasRelicProtocol("warded_shell")) {
            armor = (armor + 0.05f * protocolUtilityAmp).coerceAtMost(0.75f)
            playerHp = (playerHp + maxPlayerHp * (0.08f * protocolUtilityAmp)).coerceAtMost(maxPlayerHp)
        }
        if (hasRelicProtocol("scavenger_net")) {
            pickupRange += 0.8f * protocolUtilityAmp
            mapPickupMultiplier += 0.10f * protocolUtilityAmp
        }
        if (hasRelicProtocol("overdrive_seal")) {
            runDamageMultiplier += 0.14f * protocolAmp
            bonusThreatMultiplier += 0.07f * protocolUtilityAmp
        }

        val pathTier = (storyPathPoints / 60).coerceIn(0, 6)
        when (storyPathMode) {
            StoryPathMode.NONE -> Unit
            StoryPathMode.WARDEN -> {
                armor += 0.04f + pathTier * 0.010f
                maxPlayerHp *= 1f + 0.03f + pathTier * 0.008f
                playerHp = (playerHp + maxPlayerHp * 0.08f).coerceAtMost(maxPlayerHp)
                runXpMultiplier += 0.04f + pathTier * 0.02f
            }

            StoryPathMode.BROKER -> {
                runCoinMultiplier += 0.14f + pathTier * 0.05f
                runXpMultiplier += 0.03f + pathTier * 0.012f
                mapPickupMultiplier += 0.08f + pathTier * 0.02f
                pickupRange += 0.38f + pathTier * 0.10f
            }

            StoryPathMode.PARADOX -> {
                runXpMultiplier += 0.10f + pathTier * 0.03f
                runDamageMultiplier += 0.05f + pathTier * 0.02f
                storyEliteSpawnBonusChance += 0.08f + pathTier * 0.03f
                bonusThreatMultiplier += 0.03f + pathTier * 0.02f
                critChance += 0.02f + pathTier * 0.004f
            }
        }

        if (prestigeLoopRank > 0 || paradoxCoreTier > 0) {
            runDamageMultiplier += prestigeLoopRank * 0.03f + paradoxCoreTier * 0.0025f
            runCoinMultiplier += prestigeLoopRank * 0.02f + paradoxCoreTier * 0.003f
            runXpMultiplier += prestigeLoopRank * 0.02f + paradoxCoreTier * 0.003f
            luck += (prestigeLoopRank / 2) + (paradoxCoreTier / 4)
            storyEliteSpawnBonusChance += prestigeLoopRank * 0.01f
        }

        critChance = critChance.coerceIn(0f, 0.75f)
        critDamageBonus = critDamageBonus.coerceIn(0.35f, 3.5f)
        lifeSteal = lifeSteal.coerceIn(0f, 0.4f)
        armor = armor.coerceIn(0f, 0.75f)
        dodgeChance = dodgeChance.coerceIn(0f, 0.6f)
        executeChance = executeChance.coerceIn(0f, 0.45f)
        runCoinMultiplier = runCoinMultiplier.coerceIn(1f, 6f)
        runXpMultiplier = runXpMultiplier.coerceIn(1f, 6f)
        luck = luck.coerceIn(0, 40)
        mapEnemySpeedMultiplier = mapEnemySpeedMultiplier.coerceIn(0.7f, 1.2f)
        mapThreatMultiplier = mapThreatMultiplier.coerceIn(0.8f, 1.3f)
        mapPickupMultiplier = mapPickupMultiplier.coerceIn(0.7f, 1.4f)
        refreshPassiveSlotCap()
        recalculatePassiveBonuses()

        generateMapLayout()
        generateRunObjectives()

        boltEvolved = false
        spreadEvolved = false
        auraEvolved = false
        prismEvolved = false
        cometEvolved = false
        trackWeaponState(WeaponType.BOLT)
        trackWeaponState(WeaponType.SPREAD)
        trackWeaponState(WeaponType.AURA)
        trackWeaponState(WeaponType.PRISM)
        trackWeaponState(WeaponType.COMET)

        spawnCooldown =
            0.25f /
                (selectedRunContract.spawnMultiplier * weeklySpawnMultiplier * activeRunTwist.spawnMultiplier)
                    .coerceAtLeast(0.55f)
        boltCooldown = 0.1f
        spreadCooldown = 0.4f
        auraTickCooldown = 0.4f
        prismCooldown = 0.6f
        cometCooldown = 1.4f
        contactDamageCooldown = 0f
        pickupSpawnCooldown =
            6f /
                (selectedRunContract.pickupSpawnMultiplier * mapPickupMultiplier * weeklyPickupMultiplier)
                    .coerceAtLeast(0.55f)
        relicConvoyClaimWindow = 0f
        relicConvoyClaimed = false
        scheduleNextRelicConvoy(initial = true)

        furyTimer = 0f
        furyPower = 1f
        frostSlowTimer = 0f
        hazardContactCooldown = 0f
        hazardMoveMultiplier = 1f
        hazardDamageMultiplier = 1f
        hazardXpMultiplier = 1f
        hazardCoinMultiplier = 1f
        hazardDodgeBonus = 0f
        activeMapEvent = null
        mapEventMoveMultiplier = 1f
        mapEventDamageMultiplier = 1f
        mapEventXpMultiplier = 1f
        mapEventCoinMultiplier = 1f
        mapEventEnemySpeedMultiplier = 1f
        mapEventEnemyDamageMultiplier = 1f
        mapEventSpawnRateMultiplier = 1f
        mapEventDodgeBonus = 0f
        lastMapEventWave = 0
        prismRotation = 0f
        combatDirective = CombatDirective.PRESSURE
        combatDirectiveIntensity = 1f
        combatDirectiveTimer = 0.6f
        runEncounteredDirectives.add(combatDirectiveLabel(combatDirective))
        enemySpatialCellSize = when (selectedMapTheme) {
            MapTheme.CRYSTAL_CAVE,
            MapTheme.VOID_ARCHIVE,
            MapTheme.ABYSS_FORGE -> 4.2f
            else -> 4.8f
        }
        enemySpatialBuckets.clear()

        latestEvent =
            "${selectedRunContract.title} on ${selectedMapTheme.title}: $selectedHero entered the run. " +
                "Twist: ${activeRunTwist.title}. Layout: ${activeLayoutVariant.title}."
        if (campaignDirectiveLabel.isNotEmpty()) {
            latestEvent = "$latestEvent Directive: $campaignDirectiveLabel"
        }
        if (weeklyMutatorLabel.isNotEmpty()) {
            latestEvent = "$latestEvent Weekly Mutator: $weeklyMutatorLabel"
        }
        activeRunBanner = ""
        activeRunBannerTimer = 0f
        pushRunBanner("Run Twist: ${activeRunTwist.title}", duration = 2.8f)
    }

    fun claimRunCurrency(): Int {
        if (runCurrencyClaimed) {
            return 0
        }

        runCurrencyClaimed = true
        val survivalBonus = (elapsedSeconds / 6f).toInt()
        val combatBonus = kills / 3
        val levelBonus = level * 2
        val comboBonus = runBestComboStreak / 4 + runHighestComboTier * 10
        val convoyBonus = runRelicConvoysCaptured * 14 + runRelicConvoysTriggered * 4
        val endBonusBase = survivalBonus + combatBonus + levelBonus + comboBonus + convoyBonus
        val dangerBonus = when (selectedRunContract) {
            RunContract.STANDARD -> 1f
            RunContract.BOUNTY -> 1.05f
            RunContract.GLASS -> 1.12f
            RunContract.HORDE -> 1.08f
            RunContract.TITAN -> 1.18f
            RunContract.CURSED -> 1.22f
        }
        val endBonusMultiplier =
            metaCoinMultiplier() * runCoinMultiplier * selectedRunContract.coinMultiplier * dangerBonus
        val endBonus = (endBonusBase.toFloat() * endBonusMultiplier).toInt()
        val baseEvolutionDividend = if (runHighestEvolutionStage <= 0) {
            0
        } else {
            (
                runHighestEvolutionStage * 28 +
                    runDiscoveredEvolutionDoctrines.size * 34 +
                    runBossPhaseShifts * 12 +
                    runRelicConvoysCaptured * 10 +
                    runObjectivesCompleted * 8
                )
                .coerceAtLeast(0)
        }
        val evolutionDividend = if (baseEvolutionDividend <= 0) {
            0
        } else {
            val tierScale = 1f + evolutionDividendTier.coerceAtLeast(0) * 0.03f
            (baseEvolutionDividend.toFloat() * tierScale).toInt() +
                evolutionDividendTier.coerceAtLeast(0) * runHighestEvolutionStage * 4
        }
        lastClaimEvolutionBonus = evolutionDividend
        return runCurrency + endBonus + evolutionDividend
    }

    private fun generateMapLayout() {
        mapObstacles.clear()
        mapHazardZones.clear()
        secretSpots.clear()

        fun ringObstacles(
            centerX: Float,
            centerY: Float,
            radius: Float,
            count: Int,
            obstacleRadius: Float,
            kind: ObstacleKind
        ) {
            for (i in 0 until count) {
                val angle = i * (360f / count)
                val dir = directionFromAngle(angle)
                addObstacle(
                    x = centerX + dir.first * radius,
                    y = centerY + dir.second * radius,
                    radius = obstacleRadius,
                    kind = kind
                )
            }
        }

        when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> {
                ringObstacles(16f, 16f, 5f, 6, 0.9f, ObstacleKind.RUIN_PILLAR)
                ringObstacles(48f, 46f, 6f, 8, 0.85f, ObstacleKind.RUIN_PILLAR)
                addObstacle(22f, 44f, 1.2f, ObstacleKind.ROCK)
                addObstacle(39f, 18f, 1.3f, ObstacleKind.ROCK)
                addSecretSpot(7f, 56f)
                addSecretSpot(58f, 7f)
                addSecretSpot(31f, 7f)
                addHazardZone(32f, 32f, 3.8f, HazardType.BLOOM_FIELD)
                addHazardZone(12f, 50f, 2.4f, HazardType.BLOOM_FIELD)
            }

            MapTheme.CRYSTAL_CAVE -> {
                for (x in 11..53 step 7) {
                    val y = if ((x / 7) % 2 == 0) 22f else 42f
                    addObstacle(x.toFloat(), y, 1.0f, ObstacleKind.CRYSTAL)
                }
                ringObstacles(32f, 32f, 9.5f, 10, 0.82f, ObstacleKind.CRYSTAL)
                addSecretSpot(5.5f, 6f)
                addSecretSpot(58.5f, 57f)
                addSecretSpot(32f, 54f)
                addHazardZone(22f, 32f, 3.0f, HazardType.SHARD_STORM)
                addHazardZone(42f, 32f, 3.0f, HazardType.SHARD_STORM)
            }

            MapTheme.ASHEN_WASTELAND -> {
                for (x in 10..54 step 9) {
                    for (y in 12..50 step 12) {
                        if ((x + y) % 3 == 0) {
                            addObstacle(x.toFloat(), y.toFloat(), 1.0f, ObstacleKind.LAVA_VENT)
                        }
                    }
                }
                ringObstacles(32f, 32f, 12f, 12, 0.8f, ObstacleKind.ROCK)
                addSecretSpot(13f, 8f)
                addSecretSpot(54f, 54f)
                addSecretSpot(8f, 33f)
                addHazardZone(32f, 12f, 2.8f, HazardType.EMBER_VENT)
                addHazardZone(32f, 52f, 2.8f, HazardType.EMBER_VENT)
            }

            MapTheme.FROST_GARDEN -> {
                ringObstacles(20f, 20f, 5.5f, 8, 0.95f, ObstacleKind.FROST_TREE)
                ringObstacles(44f, 44f, 5.5f, 8, 0.95f, ObstacleKind.FROST_TREE)
                ringObstacles(20f, 44f, 4f, 6, 0.85f, ObstacleKind.FROST_TREE)
                ringObstacles(44f, 20f, 4f, 6, 0.85f, ObstacleKind.FROST_TREE)
                addSecretSpot(32f, 58f)
                addSecretSpot(6f, 32f)
                addSecretSpot(58f, 31f)
                addHazardZone(32f, 20f, 2.8f, HazardType.FROST_PATCH)
                addHazardZone(32f, 44f, 2.8f, HazardType.FROST_PATCH)
            }

            MapTheme.VOID_ARCHIVE -> {
                for (x in 8..56 step 8) {
                    addObstacle(x.toFloat(), 14f, 0.9f, ObstacleKind.OBELISK)
                    addObstacle(x.toFloat(), 50f, 0.9f, ObstacleKind.OBELISK)
                }
                for (y in 20..44 step 8) {
                    addObstacle(14f, y.toFloat(), 0.9f, ObstacleKind.OBELISK)
                    addObstacle(50f, y.toFloat(), 0.9f, ObstacleKind.OBELISK)
                }
                ringObstacles(32f, 32f, 6.8f, 6, 1.1f, ObstacleKind.OBELISK)
                addSecretSpot(32f, 5.5f)
                addSecretSpot(5.5f, 32f)
                addSecretSpot(58.5f, 32f)
                addHazardZone(32f, 32f, 3.2f, HazardType.VOID_RIFT)
                addHazardZone(32f, 14f, 2.2f, HazardType.VOID_RIFT)
            }

            MapTheme.SUNKEN_TEMPLE -> {
                for (x in 9..55 step 9) {
                    addObstacle(x.toFloat(), 24f, 1.1f, ObstacleKind.RUIN_PILLAR)
                    addObstacle(x.toFloat(), 40f, 1.1f, ObstacleKind.RUIN_PILLAR)
                }
                addObstacle(20f, 32f, 1.35f, ObstacleKind.ROCK)
                addObstacle(44f, 32f, 1.35f, ObstacleKind.ROCK)
                ringObstacles(32f, 32f, 3.8f, 4, 0.9f, ObstacleKind.RUIN_PILLAR)
                addSecretSpot(8f, 8f)
                addSecretSpot(56f, 56f)
                addSecretSpot(32f, 32f)
                addHazardZone(12f, 32f, 2.6f, HazardType.TIDAL_STREAM)
                addHazardZone(52f, 32f, 2.6f, HazardType.TIDAL_STREAM)
            }

            MapTheme.SKY_CITADEL -> {
                for (x in 10..54 step 11) {
                    ringObstacles(x.toFloat(), 14f, 2.2f, 4, 0.7f, ObstacleKind.OBELISK)
                    ringObstacles(x.toFloat(), 50f, 2.2f, 4, 0.7f, ObstacleKind.OBELISK)
                }
                addObstacle(32f, 24f, 1.15f, ObstacleKind.CRYSTAL)
                addObstacle(32f, 40f, 1.15f, ObstacleKind.CRYSTAL)
                addSecretSpot(6f, 17f)
                addSecretSpot(58f, 48f)
                addSecretSpot(32f, 6f)
                addSecretSpot(32f, 58f)
                addHazardZone(32f, 14f, 3.2f, HazardType.WIND_LANE)
                addHazardZone(32f, 50f, 3.2f, HazardType.WIND_LANE)
            }

            MapTheme.ABYSS_FORGE -> {
                for (x in 11..53 step 7) {
                    addObstacle(x.toFloat(), 18f, 0.95f, ObstacleKind.LAVA_VENT)
                    addObstacle(x.toFloat(), 46f, 0.95f, ObstacleKind.LAVA_VENT)
                }
                ringObstacles(20f, 32f, 5.2f, 8, 0.86f, ObstacleKind.ROCK)
                ringObstacles(44f, 32f, 5.2f, 8, 0.86f, ObstacleKind.ROCK)
                addObstacle(32f, 32f, 1.4f, ObstacleKind.RUIN_PILLAR)
                addSecretSpot(7f, 7f)
                addSecretSpot(57f, 57f)
                addSecretSpot(7f, 57f)
                addSecretSpot(57f, 7f)
                addHazardZone(20f, 32f, 3.0f, HazardType.FORGE_CORE)
                addHazardZone(44f, 32f, 3.0f, HazardType.FORGE_CORE)
            }
        }

        applyLayoutVariant()
    }

    private fun applyLayoutVariant() {
        val obstacleKind = layoutVariantObstacleKind()
        val hazardType = layoutVariantHazardType()

        when (activeLayoutVariant) {
            MapLayoutVariant.ANCIENT_GRID -> {
                for (i in 0 until 5) {
                    val offset = i * 8f
                    addObstacle(12f + offset, 18f + (i % 2) * 7f, 0.68f, obstacleKind)
                    addObstacle(52f - offset, 46f - (i % 2) * 7f, 0.68f, obstacleKind)
                }
            }

            MapLayoutVariant.BROKEN_RING -> {
                for (i in 0 until 14) {
                    if (i % 5 == 1) {
                        continue
                    }
                    val dir = directionFromAngle(i * (360f / 14f) + 8f)
                    addObstacle(32f + dir.first * 14.5f, 32f + dir.second * 14.5f, 0.74f, obstacleKind)
                }
                addHazardZone(32f, 32f, 2.2f, hazardType)
            }

            MapLayoutVariant.CACHE_TRAIL -> {
                for (i in 0 until 4) {
                    val x = 10f + i * 14f
                    val y = if (i % 2 == 0) 10f + i * 7f else 54f - i * 7f
                    addSecretSpot(x, y)
                    addObstacle((x + 4f).coerceAtMost(WORLD_WIDTH - 3f), y, 0.62f, obstacleKind)
                }
            }

            MapLayoutVariant.RIFT_SCATTER -> {
                addHazardZone(18f, 18f, 2.2f, hazardType)
                addHazardZone(46f, 46f, 2.2f, hazardType)
                addHazardZone(18f, 48f, 1.9f, hazardType)
                addObstacle(46f, 18f, 0.82f, obstacleKind)
                addObstacle(32f, 52f, 0.74f, obstacleKind)
            }

            MapLayoutVariant.OPEN_ARC -> {
                for (i in 0 until 7) {
                    val dirA = directionFromAngle(210f + i * 13f)
                    val dirB = directionFromAngle(30f + i * 13f)
                    addObstacle(18f + dirA.first * 7f, 18f + dirA.second * 7f, 0.58f, obstacleKind)
                    addObstacle(46f + dirB.first * 7f, 46f + dirB.second * 7f, 0.58f, obstacleKind)
                }
            }
        }
    }

    private fun layoutVariantObstacleKind(): ObstacleKind {
        return when (selectedMapTheme) {
            MapTheme.CRYSTAL_CAVE,
            MapTheme.SKY_CITADEL -> ObstacleKind.CRYSTAL
            MapTheme.ASHEN_WASTELAND,
            MapTheme.ABYSS_FORGE -> ObstacleKind.LAVA_VENT
            MapTheme.FROST_GARDEN -> ObstacleKind.FROST_TREE
            MapTheme.VOID_ARCHIVE -> ObstacleKind.OBELISK
            MapTheme.MEADOW_RUINS,
            MapTheme.SUNKEN_TEMPLE -> ObstacleKind.RUIN_PILLAR
        }
    }

    private fun layoutVariantHazardType(): HazardType {
        return when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> HazardType.BLOOM_FIELD
            MapTheme.CRYSTAL_CAVE -> HazardType.SHARD_STORM
            MapTheme.ASHEN_WASTELAND -> HazardType.EMBER_VENT
            MapTheme.FROST_GARDEN -> HazardType.FROST_PATCH
            MapTheme.VOID_ARCHIVE -> HazardType.VOID_RIFT
            MapTheme.SUNKEN_TEMPLE -> HazardType.TIDAL_STREAM
            MapTheme.SKY_CITADEL -> HazardType.WIND_LANE
            MapTheme.ABYSS_FORGE -> HazardType.FORGE_CORE
        }
    }

    private fun addObstacle(x: Float, y: Float, radius: Float, kind: ObstacleKind) {
        val px = x.coerceIn(2f, WORLD_WIDTH - 2f)
        val py = y.coerceIn(2f, WORLD_HEIGHT - 2f)
        if (distance(px, py, WORLD_WIDTH / 2f, WORLD_HEIGHT / 2f) < 2.2f) {
            return
        }
        if (mapObstacles.any { distance(px, py, it.x, it.y) < radius + it.radius + 0.45f }) {
            return
        }
        mapObstacles.add(MapObstacle(px, py, radius.coerceIn(0.5f, 1.8f), kind))
    }

    private fun addSecretSpot(x: Float, y: Float) {
        val px = x.coerceIn(1.5f, WORLD_WIDTH - 1.5f)
        val py = y.coerceIn(1.5f, WORLD_HEIGHT - 1.5f)
        if (mapObstacles.any { distance(px, py, it.x, it.y) < it.radius + 1.2f }) {
            return
        }
        secretSpots.add(SecretSpot(px, py, discovered = false))
    }

    private fun addHazardZone(x: Float, y: Float, radius: Float, type: HazardType) {
        val px = x.coerceIn(2f, WORLD_WIDTH - 2f)
        val py = y.coerceIn(2f, WORLD_HEIGHT - 2f)
        val clampedRadius = radius.coerceIn(1.4f, 4.5f)
        if (mapHazardZones.any { distance(px, py, it.x, it.y) < clampedRadius + it.radius + 0.9f }) {
            return
        }
        mapHazardZones.add(HazardZone(px, py, clampedRadius, type))
    }

    private fun hazardsAt(x: Float, y: Float, radius: Float): List<HazardZone> {
        return mapHazardZones.filter { distance(x, y, it.x, it.y) <= radius + it.radius }
    }

    private fun generateRunObjectives() {
        activeObjectives.clear()
        runObjectivesCompleted = 0
        runStorySigils = 0
        objectivesAllClearGranted = false

        val progressionPressure = (
            storyProgressTier * 3 +
                (lifetimeObjectivePressure / 35).coerceAtMost(12) +
                (metaUpgrades.researchThreatLevel / 90).coerceAtMost(6)
            ).coerceAtMost(30)
        val rewardScale = (
            1f +
                progressionPressure * 0.015f +
                (selectedRunContract.threatMultiplier - 1f) * 0.35f
            ) * activeRunTwist.objectiveMultiplier
        val clampedRewardScale = rewardScale.coerceIn(1f, 2.15f)
        fun scaledCoins(base: Int): Int = (base * clampedRewardScale).toInt().coerceAtLeast(base)

        val killTarget = when (selectedRunContract) {
            RunContract.HORDE -> 170
            RunContract.TITAN -> 110
            RunContract.CURSED -> 145
            RunContract.BOUNTY -> 130
            RunContract.GLASS -> 125
            RunContract.STANDARD -> 120
        } + when (selectedMapTheme) {
            MapTheme.CRYSTAL_CAVE -> 10
            MapTheme.VOID_ARCHIVE -> 14
            MapTheme.SUNKEN_TEMPLE -> 12
            MapTheme.SKY_CITADEL -> 16
            MapTheme.ABYSS_FORGE -> 20
            MapTheme.MEADOW_RUINS,
            MapTheme.ASHEN_WASTELAND,
            MapTheme.FROST_GARDEN -> 0
        } + progressionPressure * 2
        val eliteTarget = when (selectedRunContract) {
            RunContract.TITAN -> 4
            RunContract.CURSED -> 3
            else -> 2
        } + (progressionPressure / 10)
        val bossTarget = (if (selectedRunContract.bossRush) 3 else 2) + (progressionPressure / 16)
        val pickupTarget = when (selectedMapTheme) {
            MapTheme.CRYSTAL_CAVE -> 8
            MapTheme.VOID_ARCHIVE -> 7
            MapTheme.SKY_CITADEL -> 8
            MapTheme.ABYSS_FORGE -> 6
            else -> 6
        } + (progressionPressure / 9)
        val secretTarget = when (selectedMapTheme) {
            MapTheme.SUNKEN_TEMPLE,
            MapTheme.VOID_ARCHIVE,
            MapTheme.SKY_CITADEL,
            MapTheme.ABYSS_FORGE -> 2
            else -> 1
        } + (progressionPressure / 18)
        val waveTarget = when (selectedRunContract) {
            RunContract.HORDE -> 9
            RunContract.TITAN -> 10
            RunContract.CURSED -> 10
            else -> 8
        } + (progressionPressure / 4)
        val surviveSecondsTarget = when (selectedRunContract) {
            RunContract.HORDE -> 140
            RunContract.TITAN -> 170
            RunContract.CURSED -> 165
            RunContract.BOUNTY -> 150
            RunContract.GLASS -> 135
            RunContract.STANDARD -> 145
        } + progressionPressure * 3

        val pool = mutableListOf(
            RunObjective(
                id = "cull",
                title = "Cull the Swarm",
                description = "Defeat $killTarget enemies.",
                type = ObjectiveType.KILL_ENEMIES,
                target = killTarget,
                rewardCoins = scaledCoins(80 + killTarget / 3),
                rewardFragments = 1
            ),
            RunObjective(
                id = "hunters_mark",
                title = "Hunter's Mark",
                description = "Defeat $eliteTarget elite enemies.",
                type = ObjectiveType.KILL_ELITES,
                target = eliteTarget,
                rewardCoins = scaledCoins(95 + eliteTarget * 24),
                rewardFragments = 1
            ),
            RunObjective(
                id = "boss_bounty",
                title = "Boss Bounty",
                description = "Defeat $bossTarget bosses.",
                type = ObjectiveType.KILL_BOSSES,
                target = bossTarget,
                rewardCoins = scaledCoins(120 + bossTarget * 36),
                rewardFragments = 2
            ),
            RunObjective(
                id = "relic_survey",
                title = "Relic Survey",
                description = "Collect $pickupTarget world relics.",
                type = ObjectiveType.COLLECT_PICKUPS,
                target = pickupTarget,
                rewardCoins = scaledCoins(85 + pickupTarget * 14),
                rewardFragments = 1
            ),
            RunObjective(
                id = "cache_hunt",
                title = "Cache Hunt",
                description = "Discover $secretTarget hidden caches.",
                type = ObjectiveType.FIND_SECRETS,
                target = secretTarget,
                rewardCoins = scaledCoins(92 + secretTarget * 34),
                rewardFragments = 2
            ),
            RunObjective(
                id = "frontline_hold",
                title = "Frontline Hold",
                description = "Reach wave $waveTarget.",
                type = ObjectiveType.REACH_WAVE,
                target = waveTarget,
                rewardCoins = scaledCoins(98 + waveTarget * 10),
                rewardFragments = 1
            ),
            RunObjective(
                id = "expedition_endure",
                title = "Expedition Endure",
                description = "Survive for $surviveSecondsTarget seconds.",
                type = ObjectiveType.SURVIVE_TIME,
                target = surviveSecondsTarget,
                rewardCoins = scaledCoins(110 + surviveSecondsTarget / 2),
                rewardFragments = 1
            )
        )

        val mapSignatureObjective = when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> RunObjective(
                id = "map_signature_meadow",
                title = "Ruin Bloom Protocol",
                description = "Discover ${secretTarget + 1} hidden caches in the meadow ring.",
                type = ObjectiveType.FIND_SECRETS,
                target = secretTarget + 1,
                rewardCoins = scaledCoins(128 + secretTarget * 48),
                rewardFragments = 3
            )

            MapTheme.CRYSTAL_CAVE -> RunObjective(
                id = "map_signature_crystal",
                title = "Resonance Sweep",
                description = "Collect ${pickupTarget + 2} relics while shard corridors pulse.",
                type = ObjectiveType.COLLECT_PICKUPS,
                target = pickupTarget + 2,
                rewardCoins = scaledCoins(132 + pickupTarget * 24),
                rewardFragments = 2
            )

            MapTheme.ASHEN_WASTELAND -> RunObjective(
                id = "map_signature_ashen",
                title = "Forgebreaker Hunt",
                description = "Defeat ${eliteTarget + 1} elite units in ash lanes.",
                type = ObjectiveType.KILL_ELITES,
                target = eliteTarget + 1,
                rewardCoins = scaledCoins(138 + eliteTarget * 44),
                rewardFragments = 2
            )

            MapTheme.FROST_GARDEN -> RunObjective(
                id = "map_signature_frost",
                title = "Whiteout Vigil",
                description = "Survive ${surviveSecondsTarget + 28} seconds in frost zones.",
                type = ObjectiveType.SURVIVE_TIME,
                target = surviveSecondsTarget + 28,
                rewardCoins = scaledCoins(140 + surviveSecondsTarget / 2),
                rewardFragments = 3
            )

            MapTheme.VOID_ARCHIVE -> RunObjective(
                id = "map_signature_void",
                title = "Archive Exorcism",
                description = "Defeat ${bossTarget + 1} bosses inside the archive breach.",
                type = ObjectiveType.KILL_BOSSES,
                target = bossTarget + 1,
                rewardCoins = scaledCoins(168 + bossTarget * 52),
                rewardFragments = 4
            )

            MapTheme.SUNKEN_TEMPLE -> RunObjective(
                id = "map_signature_sunken",
                title = "Sunken Relic Dive",
                description = "Find ${secretTarget + 1} hidden sanctum caches.",
                type = ObjectiveType.FIND_SECRETS,
                target = secretTarget + 1,
                rewardCoins = scaledCoins(138 + secretTarget * 52),
                rewardFragments = 3
            )

            MapTheme.SKY_CITADEL -> RunObjective(
                id = "map_signature_sky",
                title = "Citadel Breakthrough",
                description = "Reach wave ${waveTarget + 2} while gale corridors rotate.",
                type = ObjectiveType.REACH_WAVE,
                target = waveTarget + 2,
                rewardCoins = scaledCoins(146 + waveTarget * 18),
                rewardFragments = 3
            )

            MapTheme.ABYSS_FORGE -> RunObjective(
                id = "map_signature_abyss",
                title = "Abyss Purge",
                description = "Defeat ${killTarget + 70} enemies under forge overload.",
                type = ObjectiveType.KILL_ENEMIES,
                target = killTarget + 70,
                rewardCoins = scaledCoins(182 + killTarget / 2),
                rewardFragments = 4
            )
        }

        fun takeObjective(id: String): RunObjective? {
            val index = pool.indexOfFirst { it.id == id }
            return if (index >= 0) pool.removeAt(index) else null
        }

        val preferred = mutableListOf<String>()
        when (selectedRunContract) {
            RunContract.HORDE -> preferred.add("cull")
            RunContract.TITAN -> preferred.add("boss_bounty")
            RunContract.CURSED -> preferred.add("hunters_mark")
            RunContract.BOUNTY -> preferred.add("relic_survey")
            RunContract.GLASS -> preferred.add("expedition_endure")
            RunContract.STANDARD -> preferred.add("cull")
        }
        when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> preferred.add("cache_hunt")
            MapTheme.CRYSTAL_CAVE -> preferred.add("relic_survey")
            MapTheme.ASHEN_WASTELAND -> preferred.add("hunters_mark")
            MapTheme.FROST_GARDEN -> preferred.add("expedition_endure")
            MapTheme.VOID_ARCHIVE -> preferred.add("boss_bounty")
            MapTheme.SUNKEN_TEMPLE -> preferred.add("cache_hunt")
            MapTheme.SKY_CITADEL -> preferred.add("frontline_hold")
            MapTheme.ABYSS_FORGE -> preferred.add("hunters_mark")
        }

        val objectiveSlots = if (storyProgressTier >= 4 || lifetimeObjectivePressure >= 120) 4 else 3
        signatureObjectiveId = mapSignatureObjective.id
        signatureObjectiveCompleted = false
        signatureNemesisPending = false
        signatureNemesisSpawned = false
        signatureNemesisCooldown = 0f
        activeObjectives.add(mapSignatureObjective)
        for (id in preferred) {
            takeObjective(id)?.also { activeObjectives.add(it) }
            if (activeObjectives.size >= objectiveSlots) {
                break
            }
        }
        while (activeObjectives.size < objectiveSlots && pool.isNotEmpty()) {
            activeObjectives.add(pool.removeAt(random.nextInt(pool.size)))
        }

        for (objective in activeObjectives) {
            objective.progress = objectiveProgressSeed(objective.type).coerceAtMost(objective.target)
            if (objective.progress >= objective.target) {
                completeRunObjective(objective, silent = true)
            }
        }
    }

    private fun objectiveProgressSeed(type: ObjectiveType): Int {
        return when (type) {
            ObjectiveType.KILL_ENEMIES -> kills
            ObjectiveType.KILL_ELITES -> runEliteKills
            ObjectiveType.KILL_BOSSES -> runBossKills
            ObjectiveType.COLLECT_PICKUPS -> 0
            ObjectiveType.FIND_SECRETS -> runSecretsFound
            ObjectiveType.REACH_WAVE -> wave
            ObjectiveType.SURVIVE_TIME -> elapsedSeconds.toInt()
        }
    }

    private fun registerObjectiveProgress(type: ObjectiveType, amount: Int = 1, absoluteValue: Int? = null) {
        if (activeObjectives.isEmpty()) {
            return
        }
        for (objective in activeObjectives) {
            if (objective.type != type || objective.completed) {
                continue
            }
            objective.progress = if (absoluteValue != null) {
                max(objective.progress, absoluteValue).coerceAtMost(objective.target)
            } else {
                (objective.progress + amount).coerceAtMost(objective.target)
            }
            if (objective.progress >= objective.target) {
                completeRunObjective(objective)
            }
        }
    }

    private fun completeRunObjective(objective: RunObjective, silent: Boolean = false) {
        if (objective.completed) {
            return
        }

        objective.completed = true
        runObjectivesCompleted += 1
        val coins = awardRunCurrency(objective.rewardCoins, multiplier = 1.05f)
        runLoreFragments += objective.rewardFragments
        runStorySigils += 1
        applyObjectiveCompletionBonus(objective.type)
        val signatureRewardNote = applyMapSignatureObjectiveReward(objective.id, silent)

        if (!silent) {
            latestEvent =
                "Objective complete: ${objective.title}. +$coins coins, +${objective.rewardFragments} lore, +1 sigil.$signatureRewardNote"
        }

        if (!objectivesAllClearGranted && activeObjectives.isNotEmpty() && runObjectivesCompleted >= activeObjectives.size) {
            objectivesAllClearGranted = true
            val perfectBonus = awardRunCurrency(45 + wave * 2, multiplier = 1.18f)
            runLoreFragments += 2
            runStorySigils += 1
            runXpMultiplier = (runXpMultiplier + 0.10f).coerceAtMost(6f)
            if (!silent) {
                latestEvent = "All objectives completed! +$perfectBonus bonus coins, +2 lore, +1 sigil."
            }
        }
    }

    private fun applyMapSignatureObjectiveReward(objectiveId: String, silent: Boolean): String {
        if (!objectiveId.startsWith("map_signature_") || silent) {
            return ""
        }
        signatureObjectiveCompleted = true
        if (!signatureNemesisSpawned && !signatureNemesisPending) {
            signatureNemesisPending = true
            signatureNemesisCooldown = (5.8f - wave * 0.035f).coerceIn(2.8f, 5.8f)
        }
        var relicDrops = 0
        fun drop(type: PickupType, rarity: PickupRarity) {
            if (spawnWorldPickupNear(playerX, playerY, type, rarity)) {
                relicDrops += 1
            }
        }

        val note = when (objectiveId) {
            "map_signature_meadow" -> {
                runCoinMultiplier = (runCoinMultiplier + 0.14f).coerceAtMost(6f)
                runXpMultiplier = (runXpMultiplier + 0.06f).coerceAtMost(6f)
                drop(PickupType.COIN, PickupRarity.RARE)
                drop(PickupType.HEAL, PickupRarity.COMMON)
                "Ruin Bloom active: coin flow amplified."
            }

            "map_signature_crystal" -> {
                runXpMultiplier = (runXpMultiplier + 0.16f).coerceAtMost(6f)
                pickupRange += 0.25f
                drop(PickupType.MAGNET, PickupRarity.RARE)
                drop(PickupType.NOVA_RELIC, PickupRarity.RARE)
                "Crystal resonance synced: relic routing accelerated."
            }

            "map_signature_ashen" -> {
                runDamageMultiplier = (runDamageMultiplier + 0.14f).coerceAtMost(4.5f)
                critDamageBonus = (critDamageBonus + 0.12f).coerceAtMost(3.2f)
                drop(PickupType.FURY, PickupRarity.RARE)
                "Ash overdrive engaged: strike output increased."
            }

            "map_signature_frost" -> {
                armor = (armor + 0.04f).coerceAtMost(0.75f)
                dodgeChance = (dodgeChance + 0.03f).coerceAtMost(0.6f)
                drop(PickupType.HEAL, PickupRarity.RARE)
                drop(PickupType.MAGNET, PickupRarity.COMMON)
                "Frost aegis online: defense and evasion improved."
            }

            "map_signature_void" -> {
                critChance = (critChance + 0.03f).coerceAtMost(0.75f)
                luck = (luck + 2).coerceAtMost(40)
                runDamageMultiplier = (runDamageMultiplier + 0.08f).coerceAtMost(4.5f)
                drop(PickupType.NOVA_RELIC, PickupRarity.EPIC)
                "Archive exorcism complete: crit and anomaly pressure improved."
            }

            "map_signature_sunken" -> {
                lifeSteal = (lifeSteal + 0.02f).coerceAtMost(0.6f)
                playerHp = (playerHp + maxPlayerHp * 0.15f).coerceAtMost(maxPlayerHp)
                drop(PickupType.HEAL, PickupRarity.RARE)
                drop(PickupType.FURY, PickupRarity.COMMON)
                "Temple dive reward: sustain systems empowered."
            }

            "map_signature_sky" -> {
                moveSpeed += 0.35f
                dodgeChance = (dodgeChance + 0.03f).coerceAtMost(0.6f)
                drop(PickupType.MAGNET, PickupRarity.RARE)
                drop(PickupType.COIN, PickupRarity.COMMON)
                "Citadel breakthrough: mobility corridor secured."
            }

            "map_signature_abyss" -> {
                runDamageMultiplier = (runDamageMultiplier + 0.18f).coerceAtMost(4.5f)
                runXpMultiplier = (runXpMultiplier + 0.12f).coerceAtMost(6f)
                armor = (armor + 0.03f).coerceAtMost(0.75f)
                drop(PickupType.FURY, PickupRarity.RARE)
                drop(PickupType.NOVA_RELIC, PickupRarity.RARE)
                "Abyss purge complete: siege output and XP scaling boosted."
            }

            else -> ""
        }
        if (note.isNotEmpty()) {
            pushRunBanner("Map Signature Reward", duration = 2.7f)
        }
        if (note.isEmpty()) {
            return ""
        }
        val nemesisSignal = if (signatureNemesisPending) {
            " Signature signal detected: ${mapSignatureNemesisTitle()} inbound."
        } else {
            ""
        }
        return " $note${if (relicDrops > 0) " Relic drops: $relicDrops." else ""}$nemesisSignal"
    }

    private fun mapSignatureNemesisTitle(): String {
        return when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> "Verdant Breaker"
            MapTheme.CRYSTAL_CAVE -> "Prismatic Tyrant"
            MapTheme.ASHEN_WASTELAND -> "Cinder Colossus"
            MapTheme.FROST_GARDEN -> "Whiteout Regent"
            MapTheme.VOID_ARCHIVE -> "Archive Nullifier"
            MapTheme.SUNKEN_TEMPLE -> "Tide Devourer"
            MapTheme.SKY_CITADEL -> "Tempest Harrier"
            MapTheme.ABYSS_FORGE -> "Forge Cataclyst"
        }
    }

    private fun mapSignatureNemesisKind(): EnemyKind {
        return when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> EnemyKind.BERSERKER
            MapTheme.CRYSTAL_CAVE -> EnemyKind.BLINKER
            MapTheme.ASHEN_WASTELAND -> EnemyKind.JUGGERNAUT
            MapTheme.FROST_GARDEN -> EnemyKind.SHIELDER
            MapTheme.VOID_ARCHIVE -> EnemyKind.NECROMANCER
            MapTheme.SUNKEN_TEMPLE -> EnemyKind.LEECH
            MapTheme.SKY_CITADEL -> EnemyKind.STALKER
            MapTheme.ABYSS_FORGE -> EnemyKind.SIEGE_BEAST
        }
    }

    private fun mapSignatureNemesisAffix(): EnemyAffix {
        return when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> EnemyAffix.REGENERATING
            MapTheme.CRYSTAL_CAVE -> EnemyAffix.FAST
            MapTheme.ASHEN_WASTELAND -> EnemyAffix.VOLATILE
            MapTheme.FROST_GARDEN -> EnemyAffix.ARMORED
            MapTheme.VOID_ARCHIVE -> EnemyAffix.SPLITTER
            MapTheme.SUNKEN_TEMPLE -> EnemyAffix.REGENERATING
            MapTheme.SKY_CITADEL -> EnemyAffix.FAST
            MapTheme.ABYSS_FORGE -> EnemyAffix.VOLATILE
        }
    }

    private data class SignatureNemesisCurve(
        val hpScale: Float,
        val speedScale: Float,
        val damageScale: Float,
        val abilityCooldownScale: Float,
        val abilityDamageScale: Float,
        val summonChance: Float
    )

    private fun signatureNemesisCurve(): SignatureNemesisCurve {
        val waveBand = when {
            wave >= 90 -> 4
            wave >= 68 -> 3
            wave >= 44 -> 2
            wave >= 24 -> 1
            else -> 0
        }
        val storyBand = when {
            storyProgressTier >= 10 -> 3
            storyProgressTier >= 7 -> 2
            storyProgressTier >= 4 -> 1
            else -> 0
        }
        val globalAmp = (1f + waveBand * 0.08f + storyBand * 0.05f).coerceIn(1f, 1.72f)
        val mapBase = when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> SignatureNemesisCurve(1.06f, 1.04f, 1.03f, 1.00f, 1.02f, 0.38f)
            MapTheme.CRYSTAL_CAVE -> SignatureNemesisCurve(1.00f, 1.14f, 1.06f, 0.90f, 1.08f, 0.30f)
            MapTheme.ASHEN_WASTELAND -> SignatureNemesisCurve(1.20f, 0.92f, 1.16f, 1.06f, 1.18f, 0.22f)
            MapTheme.FROST_GARDEN -> SignatureNemesisCurve(1.14f, 0.94f, 1.02f, 1.04f, 1.00f, 0.18f)
            MapTheme.VOID_ARCHIVE -> SignatureNemesisCurve(1.10f, 1.00f, 1.10f, 0.94f, 1.12f, 0.42f)
            MapTheme.SUNKEN_TEMPLE -> SignatureNemesisCurve(1.08f, 1.02f, 1.04f, 0.96f, 1.04f, 0.34f)
            MapTheme.SKY_CITADEL -> SignatureNemesisCurve(0.98f, 1.18f, 1.10f, 0.84f, 1.12f, 0.28f)
            MapTheme.ABYSS_FORGE -> SignatureNemesisCurve(1.22f, 0.96f, 1.20f, 1.08f, 1.20f, 0.46f)
        }
        return SignatureNemesisCurve(
            hpScale = (mapBase.hpScale * globalAmp).coerceIn(0.95f, 2.8f),
            speedScale = (mapBase.speedScale * (1f + waveBand * 0.03f)).coerceIn(0.82f, 1.45f),
            damageScale = (mapBase.damageScale * globalAmp).coerceIn(0.95f, 2.6f),
            abilityCooldownScale = (mapBase.abilityCooldownScale * (1f - waveBand * 0.03f + storyBand * 0.02f)).coerceIn(0.62f, 1.35f),
            abilityDamageScale = (mapBase.abilityDamageScale * (1f + waveBand * 0.05f)).coerceIn(1f, 2.2f),
            summonChance = (mapBase.summonChance + storyBand * 0.05f + waveBand * 0.04f).coerceIn(0.16f, 0.88f)
        )
    }

    private fun maybeSpawnSignatureNemesis(deltaTime: Float) {
        if (!signatureObjectiveCompleted || !signatureNemesisPending || signatureNemesisSpawned || isGameOver) {
            return
        }
        signatureNemesisCooldown -= deltaTime
        if (signatureNemesisCooldown > 0f) {
            return
        }
        if (enemies.any { it.isStoryElite && it.phaseStage >= 3 }) {
            signatureNemesisPending = false
            signatureNemesisSpawned = true
            return
        }
        if (enemies.size >= 92) {
            signatureNemesisCooldown = 1.2f
            return
        }
        if (spawnSignatureNemesis()) {
            signatureNemesisPending = false
            signatureNemesisSpawned = true
        } else {
            signatureNemesisCooldown = 1.4f
        }
    }

    private fun spawnSignatureNemesis(): Boolean {
        val kind = mapSignatureNemesisKind()
        val affix = mapSignatureNemesisAffix()
        val title = mapSignatureNemesisTitle()
        val curve = signatureNemesisCurve()
        repeat(14) {
            val side = random.nextInt(4)
            val (x, y) = when (side) {
                0 -> 1f to (random.nextFloat() * (WORLD_HEIGHT - 2f) + 1f)
                1 -> (WORLD_WIDTH - 1f) to (random.nextFloat() * (WORLD_HEIGHT - 2f) + 1f)
                2 -> (random.nextFloat() * (WORLD_WIDTH - 2f) + 1f) to 1f
                else -> (random.nextFloat() * (WORLD_WIDTH - 2f) + 1f) to (WORLD_HEIGHT - 1f)
            }
            if (distance(x, y, playerX, playerY) < 8.2f) {
                return@repeat
            }
            if (collidesObstacle(x, y, ENEMY_RADIUS + 0.2f)) {
                return@repeat
            }

            val threat = threatMultiplier() * (1.22f + storyProgressTier * 0.05f)
            var hp = (34 + wave * 4 + storyProgressTier * 5 + lifetimeObjectivePressure / 12).coerceAtLeast(64)
            hp = (hp * threat * selectedRunContract.enemyHpMultiplier * campaignEnemyHpMultiplier).toInt().coerceAtLeast(120)
            var speed = (2.0f + wave * 0.034f) * mapEnemySpeedMultiplier
            var damage = (18f + wave * 0.76f + storyProgressTier * 2.5f) *
                selectedRunContract.enemyDamageMultiplier *
                campaignEnemyDamageMultiplier
            when (kind) {
                EnemyKind.BERSERKER -> {
                    speed *= 1.10f
                    damage *= 1.12f
                }

                EnemyKind.BLINKER -> {
                    speed *= 1.18f
                }

                EnemyKind.JUGGERNAUT -> {
                    hp = (hp * 1.25f).toInt()
                    speed *= 0.82f
                    damage *= 1.22f
                }

                EnemyKind.SHIELDER -> {
                    hp = (hp * 1.18f).toInt()
                    speed *= 0.90f
                }

                EnemyKind.NECROMANCER -> {
                    hp = (hp * 1.12f).toInt()
                    speed *= 0.88f
                }

                EnemyKind.LEECH -> {
                    speed *= 1.12f
                    damage *= 1.08f
                }

                EnemyKind.STALKER -> {
                    speed *= 1.16f
                }

                EnemyKind.SIEGE_BEAST -> {
                    hp = (hp * 1.24f).toInt()
                    speed *= 0.84f
                    damage *= 1.16f
                }

                else -> Unit
            }
            when (affix) {
                EnemyAffix.FAST -> speed *= 1.14f
                EnemyAffix.ARMORED -> hp = (hp * 1.22f).toInt()
                EnemyAffix.REGENERATING -> hp = (hp * 1.10f).toInt()
                EnemyAffix.SPLITTER -> hp = (hp * 1.08f).toInt()
                EnemyAffix.VOLATILE -> damage *= 1.16f
            }
            hp = (hp * curve.hpScale).toInt().coerceAtLeast(128)
            speed = (speed * curve.speedScale).coerceIn(1.2f, 9.8f)
            damage *= curve.damageScale

            enemies.add(
                Enemy(
                    x = x,
                    y = y,
                    hp = hp,
                    maxHp = hp,
                    speed = speed,
                    contactDamage = damage,
                    gemValue = (8 + wave / 4).coerceAtLeast(8),
                    kind = kind,
                    affix = affix,
                    isElite = true,
                    isStoryElite = true,
                    isBoss = false,
                    phaseStage = 3,
                    behaviorPhase = random.nextFloat() * 6.28318f,
                    signatureCooldown = 1.4f * curve.abilityCooldownScale
                )
            )
            runDiscoveredEnemies.add(kind)
            latestEvent = "Signature Nemesis arrived: $title."
            pushRunBanner("Signature Nemesis: $title", duration = 3.4f)
            return true
        }
        return false
    }

    private fun signatureNemesisSpeedMultiplier(): Float {
        return signatureNemesisCurve().speedScale
    }

    private fun applySignatureNemesisAbility(
        enemy: Enemy,
        deltaTime: Float,
        distanceToPlayer: Float,
        summoned: MutableList<Enemy>
    ): Float {
        val curve = signatureNemesisCurve()
        enemy.signatureCooldown -= deltaTime
        if (enemy.signatureCooldown > 0f) {
            return 0f
        }
        var bonusDamage = 0f
        var cooldownBase = 3.2f
        when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> {
                cooldownBase = 3.6f
                if (summoned.size + enemies.size < 94 && random.nextFloat() < curve.summonChance) {
                    spawnSummonedMinion(enemy.x, enemy.y, EnemyKind.RUNNER)?.also { summoned.add(it) }
                }
                enemy.hp = (enemy.hp + (1 + wave / 20)).coerceAtMost(enemy.maxHp)
            }

            MapTheme.CRYSTAL_CAVE -> {
                cooldownBase = 2.8f
                bonusDamage = max(bonusDamage, enemy.contactDamage * 0.58f)
                beamEffects.add(
                    BeamFx(
                        x1 = enemy.x,
                        y1 = enemy.y,
                        x2 = playerX,
                        y2 = playerY,
                        ttl = 0.20f,
                        style = ShotStyle.PRISM,
                        intensity = 1.02f
                    )
                )
            }

            MapTheme.ASHEN_WASTELAND -> {
                cooldownBase = 3.2f
                if (distanceToPlayer <= 5.4f) {
                    bonusDamage = max(bonusDamage, enemy.contactDamage * 0.66f)
                }
                beamEffects.add(
                    BeamFx(
                        x1 = enemy.x,
                        y1 = enemy.y,
                        x2 = playerX,
                        y2 = playerY,
                        ttl = 0.14f,
                        style = ShotStyle.NOVA,
                        intensity = 1.08f
                    )
                )
            }

            MapTheme.FROST_GARDEN -> {
                cooldownBase = 3.4f
                frostSlowTimer = max(frostSlowTimer, 1.5f)
                if (distanceToPlayer <= 4.6f) {
                    bonusDamage = max(bonusDamage, enemy.contactDamage * 0.42f)
                }
            }

            MapTheme.VOID_ARCHIVE -> {
                cooldownBase = 3.3f
                if (summoned.size + enemies.size < 96 && random.nextFloat() < curve.summonChance) {
                    val type = if (random.nextFloat() < 0.62f) EnemyKind.SWARMER else EnemyKind.WRAITH
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
                bonusDamage = max(bonusDamage, enemy.contactDamage * 0.36f)
            }

            MapTheme.SUNKEN_TEMPLE -> {
                cooldownBase = 3.1f
                enemy.hp = (enemy.hp + (2 + wave / 22)).coerceAtMost(enemy.maxHp)
                if (distanceToPlayer <= 3.8f) {
                    bonusDamage = max(bonusDamage, enemy.contactDamage * 0.40f)
                }
            }

            MapTheme.SKY_CITADEL -> {
                cooldownBase = 2.6f
                val angle = random.nextFloat() * 360f
                val dir = directionFromAngle(angle)
                val tx = (playerX + dir.first * 2.4f).coerceIn(1f, WORLD_WIDTH - 1f)
                val ty = (playerY + dir.second * 2.4f).coerceIn(1f, WORLD_HEIGHT - 1f)
                if (!collidesObstacle(tx, ty, ENEMY_RADIUS)) {
                    enemy.x = tx
                    enemy.y = ty
                }
                bonusDamage = max(bonusDamage, enemy.contactDamage * 0.38f)
                beamEffects.add(
                    BeamFx(
                        x1 = enemy.x,
                        y1 = enemy.y,
                        x2 = playerX,
                        y2 = playerY,
                        ttl = 0.13f,
                        style = ShotStyle.BOLT,
                        intensity = 1.12f
                    )
                )
            }

            MapTheme.ABYSS_FORGE -> {
                cooldownBase = 3.5f
                if (summoned.size + enemies.size < 94 && random.nextFloat() < curve.summonChance) {
                    val type = if (random.nextFloat() < 0.54f) EnemyKind.SAPPER else EnemyKind.GOLEM
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
                bonusDamage = max(bonusDamage, enemy.contactDamage * 0.52f)
            }
        }
        enemy.signatureCooldown = (cooldownBase * curve.abilityCooldownScale).coerceIn(1.45f, 6.4f)
        return bonusDamage * curve.abilityDamageScale
    }

    private fun applyObjectiveCompletionBonus(type: ObjectiveType) {
        when (type) {
            ObjectiveType.KILL_ENEMIES -> {
                runDamageMultiplier = (runDamageMultiplier + 0.06f).coerceAtMost(4.5f)
            }

            ObjectiveType.KILL_ELITES -> {
                critChance = (critChance + 0.015f).coerceAtMost(0.75f)
            }

            ObjectiveType.KILL_BOSSES -> {
                armor = (armor + 0.03f).coerceAtMost(0.75f)
                playerHp = (playerHp + maxPlayerHp * 0.10f).coerceAtMost(maxPlayerHp)
            }

            ObjectiveType.COLLECT_PICKUPS -> {
                runCoinMultiplier = (runCoinMultiplier + 0.08f).coerceAtMost(6f)
            }

            ObjectiveType.FIND_SECRETS -> {
                luck = (luck + 1).coerceAtMost(40)
            }

            ObjectiveType.REACH_WAVE -> {
                runXpMultiplier = (runXpMultiplier + 0.08f).coerceAtMost(6f)
            }

            ObjectiveType.SURVIVE_TIME -> {
                dodgeChance = (dodgeChance + 0.02f).coerceAtMost(0.6f)
                armor = (armor + 0.02f).coerceAtMost(0.75f)
            }
        }
    }

    private fun collidesObstacle(x: Float, y: Float, radius: Float): Boolean {
        return mapObstacles.any { distance(x, y, it.x, it.y) <= radius + it.radius }
    }

    private fun obstacleSpeedFactorAt(x: Float, y: Float): Float {
        var factor = 1f
        for (obstacle in mapObstacles) {
            val d = distance(x, y, obstacle.x, obstacle.y)
            if (d <= obstacle.radius + 1.4f) {
                factor = minOf(factor, 0.86f)
            }
        }
        return factor
    }

    private fun navigateEnemyDirection(
        enemy: Enemy,
        desiredDirX: Float,
        desiredDirY: Float,
        stepDistance: Float,
        ignoreObstacleCollision: Boolean
    ): Pair<Float, Float> {
        if (ignoreObstacleCollision || stepDistance <= 0f) {
            return desiredDirX to desiredDirY
        }

        fun canMove(dirX: Float, dirY: Float): Boolean {
            val nx = (enemy.x + dirX * stepDistance).coerceIn(0.5f, WORLD_WIDTH - 0.5f)
            val ny = (enemy.y + dirY * stepDistance).coerceIn(0.5f, WORLD_HEIGHT - 0.5f)
            return !collidesObstacle(nx, ny, ENEMY_RADIUS * 0.92f)
        }

        if (canMove(desiredDirX, desiredDirY)) {
            return desiredDirX to desiredDirY
        }

        val candidateAngles = floatArrayOf(
            16f, -16f, 28f, -28f, 42f, -42f, 58f, -58f, 76f, -76f, 98f, -98f, 124f, -124f, 148f, -148f
        )
        var bestScore = -9_999f
        var bestDir: Pair<Float, Float>? = null
        for (angle in candidateAngles) {
            val rotated = rotate(desiredDirX, desiredDirY, angle)
            if (!canMove(rotated.first, rotated.second)) {
                continue
            }
            val alignment = rotated.first * desiredDirX + rotated.second * desiredDirY
            val probeX = enemy.x + rotated.first * stepDistance
            val probeY = enemy.y + rotated.second * stepDistance
            val nearestObstacleDistance = mapObstacles
                .minOfOrNull { distance(probeX, probeY, it.x, it.y) - it.radius } ?: 2f
            val score = alignment + nearestObstacleDistance * 0.05f
            if (score > bestScore) {
                bestScore = score
                bestDir = rotated
            }
        }
        if (bestDir != null) {
            return bestDir
        }

        val nearestObstacle = mapObstacles.minByOrNull { distance(enemy.x, enemy.y, it.x, it.y) }
        if (nearestObstacle != null) {
            val awayX = enemy.x - nearestObstacle.x
            val awayY = enemy.y - nearestObstacle.y
            val awayLen = hypot(awayX.toDouble(), awayY.toDouble()).toFloat().coerceAtLeast(0.001f)
            val tangent = if (((enemy.behaviorPhase * 100f).toInt() and 1) == 0) {
                (-awayY / awayLen) to (awayX / awayLen)
            } else {
                (awayY / awayLen) to (-awayX / awayLen)
            }
            if (canMove(tangent.first, tangent.second)) {
                return tangent
            }
            if (canMove(-tangent.first, -tangent.second)) {
                return -tangent.first to -tangent.second
            }
            val away = awayX / awayLen to awayY / awayLen
            if (canMove(away.first, away.second)) {
                return away
            }
        }

        val randomDir = directionFromAngle(enemy.behaviorPhase * 57.2958f + random.nextFloat() * 180f)
        if (canMove(randomDir.first, randomDir.second)) {
            return randomDir
        }
        return 0f to 0f
    }

    fun setMovement(x: Float, y: Float) {
        moveX = x
        moveY = y
    }

    fun setAim(x: Float, y: Float) {
        val magnitude = hypot(x.toDouble(), y.toDouble()).toFloat()
        if (magnitude > 0.05f) {
            aimX = x / magnitude
            aimY = y / magnitude
            manualAimActive = true
        } else {
            manualAimActive = false
        }
    }

    fun update(deltaTimeRaw: Float) {
        val deltaTime = deltaTimeRaw.coerceIn(0f, 0.05f)
        if (deltaTime <= 0f || isGameOver) {
            return
        }

        maybeOpenLevelUp()
        if (isChoosingUpgrade) {
            return
        }

        elapsedSeconds += deltaTime
        registerObjectiveProgress(ObjectiveType.SURVIVE_TIME, absoluteValue = elapsedSeconds.toInt())

        spawnCooldown -= deltaTime
        boltCooldown -= deltaTime
        spreadCooldown -= deltaTime
        auraTickCooldown -= deltaTime
        prismCooldown -= deltaTime
        cometCooldown -= deltaTime
        contactDamageCooldown -= deltaTime
        hazardContactCooldown -= deltaTime
        pickupSpawnCooldown -= deltaTime
        waveTimer -= deltaTime
        furyTimer -= deltaTime
        frostSlowTimer -= deltaTime
        activeRunBannerTimer -= deltaTime
        if (furyTimer <= 0f) {
            furyTimer = 0f
            furyPower = 1f
        } else {
            furyPower = max(1f, furyPower - deltaTime * 0.03f)
        }
        if (frostSlowTimer < 0f) {
            frostSlowTimer = 0f
        }
        if (activeRunBannerTimer < 0f) {
            activeRunBannerTimer = 0f
            activeRunBanner = ""
        }

        updateComboState(deltaTime)
        updateCombatDirector(deltaTime)
        updateMapEventState(deltaTime)
        updateMapHazards(deltaTime)
        updatePlayer(deltaTime)
        updateHeroArchetypeEffects(deltaTime)
        spawnEnemiesIfNeeded()
        spawnWorldPickupIfNeeded()
        maybeSpawnSignatureNemesis(deltaTime)
        updateRelicConvoys(deltaTime)
        rebuildEnemySpatialBuckets()
        fireWeaponsIfNeeded()
        updateProjectiles(deltaTime)
        updateAuraDamage()
        updateEnemies(deltaTime)
        updateGems(deltaTime)
        updateWorldPickups()
        updateSecretSpots()
        updateBeamEffects(deltaTime)
        updateWave()

        maybeOpenLevelUp()
    }

    private fun mapEventName(type: MapEventType): String {
        return when (type) {
            MapEventType.MEADOW_HARVEST -> "Meadow Harvest"
            MapEventType.CRYSTAL_RESONANCE -> "Crystal Resonance"
            MapEventType.ASHEN_OVERHEAT -> "Ashen Overheat"
            MapEventType.FROST_WHITEOUT -> "Frost Whiteout"
            MapEventType.VOID_CONVERGENCE -> "Void Convergence"
            MapEventType.TIDAL_SURGE -> "Tidal Surge"
            MapEventType.SKY_GALE -> "Sky Gale"
            MapEventType.FORGE_MELTDOWN -> "Forge Meltdown"
        }
    }

    private fun updateMapEventState(deltaTime: Float) {
        mapEventMoveMultiplier = 1f
        mapEventDamageMultiplier = 1f
        mapEventXpMultiplier = 1f
        mapEventCoinMultiplier = 1f
        mapEventEnemySpeedMultiplier = 1f
        mapEventEnemyDamageMultiplier = 1f
        mapEventSpawnRateMultiplier = 1f
        mapEventDodgeBonus = 0f

        val event = activeMapEvent ?: return
        event.remaining -= deltaTime
        if (event.remaining <= 0f) {
            activeMapEvent = null
            latestEvent = "${mapEventName(event.type)} dissipated."
            pushRunBanner("Event Ended: ${mapEventName(event.type)}", duration = 1.8f)
            return
        }
        runDiscoveredMapEvents.add(event.type)
        runMapEventBestWave[event.type] = max(runMapEventBestWave[event.type] ?: 0, wave)

        when (event.type) {
            MapEventType.MEADOW_HARVEST -> {
                mapEventCoinMultiplier = 1.10f
                mapEventXpMultiplier = 1.08f
                mapEventEnemySpeedMultiplier = 1.04f
            }

            MapEventType.CRYSTAL_RESONANCE -> {
                mapEventDamageMultiplier = 1.14f
                mapEventXpMultiplier = 1.12f
                mapEventEnemySpeedMultiplier = 1.10f
            }

            MapEventType.ASHEN_OVERHEAT -> {
                mapEventDamageMultiplier = 1.16f
                mapEventCoinMultiplier = 1.12f
                mapEventMoveMultiplier = 0.94f
                mapEventEnemyDamageMultiplier = 1.12f
            }

            MapEventType.FROST_WHITEOUT -> {
                mapEventMoveMultiplier = 0.88f
                mapEventEnemySpeedMultiplier = 0.80f
                mapEventEnemyDamageMultiplier = 0.92f
                mapEventDodgeBonus = 0.05f
            }

            MapEventType.VOID_CONVERGENCE -> {
                mapEventDamageMultiplier = 1.12f
                mapEventXpMultiplier = 1.10f
                mapEventCoinMultiplier = 1.08f
                mapEventEnemySpeedMultiplier = 1.12f
                mapEventSpawnRateMultiplier = 1.14f
            }

            MapEventType.TIDAL_SURGE -> {
                mapEventMoveMultiplier = 1.12f
                mapEventCoinMultiplier = 1.10f
                mapEventEnemySpeedMultiplier = 1.06f
                mapEventEnemyDamageMultiplier = 0.90f
            }

            MapEventType.SKY_GALE -> {
                mapEventMoveMultiplier = 1.20f
                mapEventDodgeBonus = 0.08f
                mapEventXpMultiplier = 1.06f
                mapEventEnemySpeedMultiplier = 1.14f
                mapEventSpawnRateMultiplier = 1.12f
            }

            MapEventType.FORGE_MELTDOWN -> {
                mapEventDamageMultiplier = 1.18f
                mapEventCoinMultiplier = 1.16f
                mapEventEnemySpeedMultiplier = 1.16f
                mapEventEnemyDamageMultiplier = 1.16f
                mapEventSpawnRateMultiplier = 1.16f
            }
        }

        mapEventMoveMultiplier = mapEventMoveMultiplier.coerceIn(0.78f, 1.28f)
        mapEventDamageMultiplier = mapEventDamageMultiplier.coerceIn(0.9f, 1.4f)
        mapEventXpMultiplier = mapEventXpMultiplier.coerceIn(0.9f, 1.35f)
        mapEventCoinMultiplier = mapEventCoinMultiplier.coerceIn(0.9f, 1.35f)
        mapEventEnemySpeedMultiplier = mapEventEnemySpeedMultiplier.coerceIn(0.72f, 1.25f)
        mapEventEnemyDamageMultiplier = mapEventEnemyDamageMultiplier.coerceIn(0.82f, 1.3f)
        mapEventSpawnRateMultiplier = mapEventSpawnRateMultiplier.coerceIn(0.82f, 1.3f)
        mapEventDodgeBonus = mapEventDodgeBonus.coerceIn(0f, 0.16f)
    }

    private fun updateMapHazards(deltaTime: Float) {
        hazardMoveMultiplier = 1f
        hazardDamageMultiplier = 1f
        hazardXpMultiplier = 1f
        hazardCoinMultiplier = 1f
        hazardDodgeBonus = 0f
        if (mapHazardZones.isEmpty()) {
            return
        }

        val active = hazardsAt(playerX, playerY, PLAYER_RADIUS * 0.45f)
        if (active.isEmpty()) {
            return
        }

        for (hazard in active) {
            when (hazard.type) {
                HazardType.BLOOM_FIELD -> {
                    playerHp = (playerHp + 2.8f * deltaTime).coerceAtMost(maxPlayerHp)
                    hazardXpMultiplier *= 1.02f
                }

                HazardType.SHARD_STORM -> {
                    hazardXpMultiplier *= 1.08f
                    if (random.nextFloat() < deltaTime * 0.55f) {
                        beamEffects.add(
                            BeamFx(
                                x1 = playerX,
                                y1 = playerY,
                                x2 = playerX + random.nextFloat() * 2f - 1f,
                                y2 = playerY + random.nextFloat() * 2f - 1f,
                                ttl = 0.08f,
                                style = ShotStyle.PRISM,
                                intensity = 0.7f
                            )
                        )
                    }
                }

                HazardType.EMBER_VENT -> {
                    hazardDamageMultiplier *= 1.06f
                    if (hazardContactCooldown <= 0f) {
                        playerHp = (playerHp - (2.2f + wave * 0.04f)).coerceAtLeast(0f)
                        hazardContactCooldown = 0.32f
                    }
                }

                HazardType.FROST_PATCH -> {
                    hazardMoveMultiplier *= 0.80f
                }

                HazardType.VOID_RIFT -> {
                    hazardCoinMultiplier *= 1.10f
                    hazardDamageMultiplier *= 1.04f
                }

                HazardType.TIDAL_STREAM -> {
                    playerHp = (playerHp + 3.4f * deltaTime).coerceAtMost(maxPlayerHp)
                    hazardCoinMultiplier *= 1.03f
                }

                HazardType.WIND_LANE -> {
                    hazardMoveMultiplier *= 1.16f
                    hazardDodgeBonus += 0.06f
                    hazardXpMultiplier *= 1.03f
                }

                HazardType.FORGE_CORE -> {
                    hazardDamageMultiplier *= 1.12f
                    hazardCoinMultiplier *= 1.06f
                    if (hazardContactCooldown <= 0f) {
                        playerHp = (playerHp - (2.9f + wave * 0.05f)).coerceAtLeast(0f)
                        hazardContactCooldown = 0.26f
                    }
                }
            }
        }

        hazardMoveMultiplier = hazardMoveMultiplier.coerceIn(0.68f, 1.35f)
        hazardDamageMultiplier = hazardDamageMultiplier.coerceIn(0.9f, 1.5f)
        hazardXpMultiplier = hazardXpMultiplier.coerceIn(0.9f, 1.4f)
        hazardCoinMultiplier = hazardCoinMultiplier.coerceIn(0.9f, 1.4f)
        hazardDodgeBonus = hazardDodgeBonus.coerceIn(0f, 0.16f)
        if (playerHp <= 0f) {
            isGameOver = true
            latestEvent = "Environmental hazard ended the run."
        }
    }

    fun chooseUpgrade(index: Int): Boolean {
        if (!isChoosingUpgrade || index !in _levelUpChoices.indices) {
            return false
        }

        applyUpgrade(_levelUpChoices[index])
        pendingLevelUps = (pendingLevelUps - 1).coerceAtLeast(0)

        if (pendingLevelUps > 0) {
            buildUpgradeChoices()
        } else {
            isChoosingUpgrade = false
            _levelUpChoices.clear()
        }

        return true
    }

    private fun updatePlayer(deltaTime: Float) {
        val magnitude = hypot(moveX.toDouble(), moveY.toDouble()).toFloat()
        if (magnitude <= 0.001f) {
            return
        }

        val nx = moveX / magnitude
        val ny = moveY / magnitude
        val obstacleSlow = obstacleSpeedFactorAt(playerX, playerY)
        val frostSlow = if (frostSlowTimer > 0f) 0.72f else 1f
        val step = moveSpeed * obstacleSlow * frostSlow * hazardMoveMultiplier * mapEventMoveMultiplier * deltaTime
        val nextX = (playerX + nx * step).coerceIn(1f, WORLD_WIDTH - 1f)
        val nextY = (playerY + ny * step).coerceIn(1f, WORLD_HEIGHT - 1f)

        if (!collidesObstacle(nextX, nextY, PLAYER_RADIUS * 0.95f)) {
            playerX = nextX
            playerY = nextY
            return
        }

        val xOnly = (playerX + nx * step).coerceIn(1f, WORLD_WIDTH - 1f)
        if (!collidesObstacle(xOnly, playerY, PLAYER_RADIUS * 0.95f)) {
            playerX = xOnly
        }
        val yOnly = (playerY + ny * step).coerceIn(1f, WORLD_HEIGHT - 1f)
        if (!collidesObstacle(playerX, yOnly, PLAYER_RADIUS * 0.95f)) {
            playerY = yOnly
        }
    }

    private fun spawnEnemiesIfNeeded() {
        if (spawnCooldown > 0f) {
            return
        }

        val threatTier = waveThreatTier()
        val evolutionStage = waveEvolutionStage()
        val doctrine = activeEvolutionDoctrine
        val pressure = threatMultiplier()
        val directorSpawn = directorSpawnBoost()
        val contractSpawn = (
            selectedRunContract.spawnMultiplier *
                weeklySpawnMultiplier *
                activeRunTwist.spawnMultiplier *
                mapEventSpawnRateMultiplier *
                directorSpawn
            ).coerceIn(0.6f, 2.4f)
        val baseSpawns = 1 + (wave / 6) + evolutionStage / 2
        val bonusFromPressure = (pressure - 1f).toInt().coerceAtLeast(0)
        val tierSpawnBonus = threatTier * 0.07f + evolutionStage * 0.05f
        val extraChance = (0.35f + (pressure - 1f) * 0.12f + (contractSpawn - 1f) * 0.22f + tierSpawnBonus).coerceIn(0.05f, 0.92f)
        val extra = if (wave >= 6 && random.nextFloat() < extraChance) 1 else 0
        val doctrineExtraChance = when (doctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> 0.18f + evolutionStage * 0.02f
            EnemyEvolutionDoctrine.NECRO_SWARM -> 0.16f + evolutionStage * 0.02f
            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> 0.22f + evolutionStage * 0.02f
            EnemyEvolutionDoctrine.BULWARK_MATRIX -> 0.10f + evolutionStage * 0.01f
            EnemyEvolutionDoctrine.SIEGE_BATTERY -> 0.12f + evolutionStage * 0.015f
            EnemyEvolutionDoctrine.DORMANT -> 0f
        }
        val doctrineExtra = if (wave >= 14 && random.nextFloat() < doctrineExtraChance.coerceAtMost(0.44f)) 1 else 0
        val rawSpawns = ((baseSpawns + bonusFromPressure + extra + doctrineExtra).toFloat() * contractSpawn)
        val maxSpawnsBase = if (contractSpawn >= 1.26f || selectedRunContract == RunContract.HORDE) 10 else 8
        val doctrineCapBonus = if (doctrine == EnemyEvolutionDoctrine.PARADOX_SYNTHESIS) 1 else 0
        val maxSpawns = (maxSpawnsBase + threatTier.coerceAtMost(3) + evolutionStage.coerceAtMost(4) + doctrineCapBonus)
            .coerceAtMost(17)
        val spawns = rawSpawns.toInt().coerceAtLeast(1).coerceAtMost(maxSpawns)
        repeat(spawns) { spawnEnemy() }

        if (wave >= 12 && random.nextFloat() < (0.12f + threatTier * 0.04f + evolutionStage * 0.03f).coerceAtMost(0.56f)) {
            val surgeKind = rollDirectiveSpawnKind()
            if (surgeKind != null) {
                val surgeCount = when (combatDirective) {
                    CombatDirective.SWARM -> if (evolutionStage >= 3) 4 else 3
                    CombatDirective.SIEGE -> if (evolutionStage >= 4) 3 else 2
                    else -> 1
                }
                repeat(surgeCount) {
                    spawnEnemy(kindOverride = surgeKind)
                }
            }
        }

        val mapEvent = activeMapEvent
        if (mapEvent != null) {
            val surgeChance = when (mapEvent.type) {
                MapEventType.MEADOW_HARVEST -> 0.42f
                MapEventType.CRYSTAL_RESONANCE -> 0.44f
                MapEventType.ASHEN_OVERHEAT -> 0.48f
                MapEventType.FROST_WHITEOUT -> 0.40f
                MapEventType.VOID_CONVERGENCE -> 0.46f
                MapEventType.TIDAL_SURGE -> 0.43f
                MapEventType.SKY_GALE -> 0.45f
                MapEventType.FORGE_MELTDOWN -> 0.50f
            } + threatTier * 0.03f + evolutionStage * 0.025f
            if (random.nextFloat() < surgeChance) {
                val surgeKind = rollMapEventSurgeKind()
                if (surgeKind != null) {
                    val surgeCount = when {
                        wave >= 52 || evolutionStage >= 4 -> 4
                        wave >= 36 || evolutionStage >= 2 -> 3
                        wave >= 24 -> 2
                        else -> 1
                    }
                    repeat(surgeCount) {
                        spawnEnemy(kindOverride = surgeKind)
                    }
                    if (random.nextFloat() < 0.24f) {
                        pushRunBanner("Event Surge: ${mapEventName(mapEvent.type)}", duration = 1.6f)
                    }
                }
            }
        }

        maybeSpawnWaveBoss()
        maybeSpawnStoryElite()

        val cooldownBase = 0.72f - elapsedSeconds / 220f - (pressure - 1f) * 0.05f - evolutionStage * 0.03f
        val doctrineTempo = when (doctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> 1.08f
            EnemyEvolutionDoctrine.NECRO_SWARM -> 1.06f
            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> 1.09f
            EnemyEvolutionDoctrine.BULWARK_MATRIX -> 0.96f
            EnemyEvolutionDoctrine.SIEGE_BATTERY -> 1.02f
            EnemyEvolutionDoctrine.DORMANT -> 1f
        }
        spawnCooldown = (cooldownBase / (contractSpawn * doctrineTempo).coerceAtLeast(0.55f)).coerceAtLeast(0.06f)
    }

    private fun spawnEnemy(kindOverride: EnemyKind? = null) {
        val side = random.nextInt(4)
        val (x, y) = when (side) {
            0 -> 1f to (random.nextFloat() * (WORLD_HEIGHT - 2f) + 1f)
            1 -> (WORLD_WIDTH - 1f) to (random.nextFloat() * (WORLD_HEIGHT - 2f) + 1f)
            2 -> (random.nextFloat() * (WORLD_WIDTH - 2f) + 1f) to 1f
            else -> (random.nextFloat() * (WORLD_WIDTH - 2f) + 1f) to (WORLD_HEIGHT - 1f)
        }
        if (collidesObstacle(x, y, ENEMY_RADIUS + 0.2f)) {
            return
        }

        if (distance(x, y, playerX, playerY) < 6f) {
            return
        }
        if (collidesObstacle(x, y, ENEMY_RADIUS + 0.05f)) {
            return
        }

        val threatTier = waveThreatTier()
        val evolutionStage = waveEvolutionStage()
        val doctrine = activeEvolutionDoctrine
        val kind = kindOverride?.let { enforceEnemyFamilyGate(it) } ?: rollEnemyKind()
        var affix = rollEnemyAffix(isElite = false, isBoss = false)
        if (affix == null && threatTier >= 2) {
            val doctrineAffixPressure = when (doctrine) {
                EnemyEvolutionDoctrine.PREDATOR_PACK -> 0.06f
                EnemyEvolutionDoctrine.BULWARK_MATRIX -> 0.04f
                EnemyEvolutionDoctrine.NECRO_SWARM -> 0.05f
                EnemyEvolutionDoctrine.SIEGE_BATTERY -> 0.06f
                EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> 0.08f
                EnemyEvolutionDoctrine.DORMANT -> 0f
            }
            val forcedAffixChance = (0.10f + threatTier * 0.05f + evolutionStage * 0.03f + doctrineAffixPressure).coerceAtMost(0.70f)
            if (random.nextFloat() < forcedAffixChance) {
                affix = rollEnemyAffix(isElite = true, isBoss = false) ?: EnemyAffix.FAST
            }
        }
        val doctrineRankPressure = when (doctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> 0.05f
            EnemyEvolutionDoctrine.BULWARK_MATRIX -> 0.04f
            EnemyEvolutionDoctrine.NECRO_SWARM -> 0.05f
            EnemyEvolutionDoctrine.SIEGE_BATTERY -> 0.05f
            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> 0.07f
            EnemyEvolutionDoctrine.DORMANT -> 0f
        }
        val rank = when {
            wave >= 78 && evolutionStage >= 5 && random.nextFloat() < (0.26f + doctrineRankPressure * 0.45f).coerceAtMost(0.44f) -> 7
            wave >= 52 && evolutionStage >= 3 && random.nextFloat() < (0.34f + doctrineRankPressure * 0.40f).coerceAtMost(0.52f) -> 6
            wave >= 36 && random.nextFloat() < (0.18f + threatTier * 0.05f + evolutionStage * 0.03f + doctrineRankPressure * 0.8f).coerceAtMost(0.76f) -> 5
            wave >= 20 && random.nextFloat() < (0.28f + threatTier * 0.03f + evolutionStage * 0.04f + doctrineRankPressure * 0.7f).coerceAtMost(0.80f) -> 4
            wave >= 12 && random.nextFloat() < (0.24f + evolutionStage * 0.03f + doctrineRankPressure * 0.5f).coerceAtMost(0.70f) -> 3
            wave >= 4 && random.nextFloat() < (0.45f + evolutionStage * 0.02f + doctrineRankPressure * 0.35f).coerceAtMost(0.82f) -> 2
            else -> 1
        }

        val baseHp = rank + (wave / 10)
        val baseSpeed = (1.8f + wave * 0.14f + random.nextFloat() * 0.65f).coerceAtMost(5.8f)
        val baseDamage = 8f + rank * 2.2f + wave * 0.35f

        val hp = when (kind) {
            EnemyKind.GRUNT -> baseHp
            EnemyKind.RUNNER -> (baseHp - 1).coerceAtLeast(1)
            EnemyKind.TANK -> baseHp + 3 + wave / 12
            EnemyKind.STRAFER -> baseHp + 1
            EnemyKind.BERSERKER -> baseHp + 2
            EnemyKind.SHIELDER -> baseHp + 2
            EnemyKind.BLINKER -> baseHp + 1
            EnemyKind.JUGGERNAUT -> baseHp + 6 + wave / 8
            EnemyKind.SUMMONER -> baseHp + 2
            EnemyKind.LANCER -> baseHp + 2
            EnemyKind.WRAITH -> baseHp + 1
            EnemyKind.GOLEM -> baseHp + 5 + wave / 10
            EnemyKind.NECROMANCER -> baseHp + 3
            EnemyKind.SWARMER -> (baseHp - 2).coerceAtLeast(1)
            EnemyKind.ARTILLERIST -> baseHp + 2 + wave / 16
            EnemyKind.LEECH -> (baseHp - 1).coerceAtLeast(1)
            EnemyKind.SAPPER -> baseHp + 4 + wave / 12
            EnemyKind.STALKER -> baseHp + 3 + wave / 14
            EnemyKind.SIEGE_BEAST -> baseHp + 8 + wave / 8
        }

        val speed = when (kind) {
            EnemyKind.GRUNT -> baseSpeed
            EnemyKind.RUNNER -> (baseSpeed * 1.30f).coerceAtMost(7.2f)
            EnemyKind.TANK -> (baseSpeed * 0.72f).coerceAtLeast(1.2f)
            EnemyKind.STRAFER -> (baseSpeed * 1.05f).coerceAtMost(6.2f)
            EnemyKind.BERSERKER -> (baseSpeed * 0.95f).coerceAtMost(5.9f)
            EnemyKind.SHIELDER -> (baseSpeed * 0.82f).coerceAtLeast(1.1f)
            EnemyKind.BLINKER -> (baseSpeed * 1.08f).coerceAtMost(6.8f)
            EnemyKind.JUGGERNAUT -> (baseSpeed * 0.60f).coerceAtLeast(1.0f)
            EnemyKind.SUMMONER -> (baseSpeed * 0.85f).coerceAtLeast(1.1f)
            EnemyKind.LANCER -> (baseSpeed * 1.12f).coerceAtMost(6.6f)
            EnemyKind.WRAITH -> (baseSpeed * 1.24f).coerceAtMost(7.4f)
            EnemyKind.GOLEM -> (baseSpeed * 0.65f).coerceAtLeast(1.0f)
            EnemyKind.NECROMANCER -> (baseSpeed * 0.90f).coerceAtLeast(1.1f)
            EnemyKind.SWARMER -> (baseSpeed * 1.42f).coerceAtMost(8.4f)
            EnemyKind.ARTILLERIST -> (baseSpeed * 0.88f).coerceAtLeast(1.2f)
            EnemyKind.LEECH -> (baseSpeed * 1.26f).coerceAtMost(8.6f)
            EnemyKind.SAPPER -> (baseSpeed * 0.80f).coerceAtLeast(1.05f)
            EnemyKind.STALKER -> (baseSpeed * 1.18f).coerceAtMost(8.2f)
            EnemyKind.SIEGE_BEAST -> (baseSpeed * 0.66f).coerceAtLeast(1.0f)
        }

        val damage = when (kind) {
            EnemyKind.GRUNT -> baseDamage
            EnemyKind.RUNNER -> baseDamage * 0.82f
            EnemyKind.TANK -> baseDamage * 1.25f
            EnemyKind.STRAFER -> baseDamage * 0.95f
            EnemyKind.BERSERKER -> baseDamage * 1.15f
            EnemyKind.SHIELDER -> baseDamage * 1.05f
            EnemyKind.BLINKER -> baseDamage * 1.12f
            EnemyKind.JUGGERNAUT -> baseDamage * 1.45f
            EnemyKind.SUMMONER -> baseDamage * 1.02f
            EnemyKind.LANCER -> baseDamage * 1.22f
            EnemyKind.WRAITH -> baseDamage * 1.10f
            EnemyKind.GOLEM -> baseDamage * 1.36f
            EnemyKind.NECROMANCER -> baseDamage * 1.08f
            EnemyKind.SWARMER -> baseDamage * 0.74f
            EnemyKind.ARTILLERIST -> baseDamage * 1.06f
            EnemyKind.LEECH -> baseDamage * 0.90f
            EnemyKind.SAPPER -> baseDamage * 1.22f
            EnemyKind.STALKER -> baseDamage * 1.18f
            EnemyKind.SIEGE_BEAST -> baseDamage * 1.40f
        }

        val gemValue = when (kind) {
            EnemyKind.GRUNT -> rank
            EnemyKind.RUNNER -> rank
            EnemyKind.TANK -> rank + 1
            EnemyKind.STRAFER -> rank + 1
            EnemyKind.BERSERKER -> rank + 2
            EnemyKind.SHIELDER -> rank + 2
            EnemyKind.BLINKER -> rank + 2
            EnemyKind.JUGGERNAUT -> rank + 3
            EnemyKind.SUMMONER -> rank + 2
            EnemyKind.LANCER -> rank + 2
            EnemyKind.WRAITH -> rank + 2
            EnemyKind.GOLEM -> rank + 3
            EnemyKind.NECROMANCER -> rank + 3
            EnemyKind.SWARMER -> rank
            EnemyKind.ARTILLERIST -> rank + 2
            EnemyKind.LEECH -> rank + 1
            EnemyKind.SAPPER -> rank + 2
            EnemyKind.STALKER -> rank + 2
            EnemyKind.SIEGE_BEAST -> rank + 3
        }.coerceAtLeast(1)

        val threat = threatMultiplier()
        var finalHp = (hp * threat * selectedRunContract.enemyHpMultiplier * campaignEnemyHpMultiplier).toInt().coerceAtLeast(1)
        var finalSpeed = (speed * (1f + (threat - 1f) * 0.35f) * mapEnemySpeedMultiplier).coerceAtMost(8.5f)
        var finalDamage = damage * (1f + (threat - 1f) * 0.52f) * selectedRunContract.enemyDamageMultiplier * campaignEnemyDamageMultiplier
        if (threatTier > 0) {
            finalHp = (finalHp * (1f + threatTier * 0.10f)).toInt().coerceAtLeast(1)
            finalSpeed = (finalSpeed * (1f + threatTier * 0.035f)).coerceAtMost(9.2f)
            finalDamage *= 1f + threatTier * 0.08f
        }
        if (evolutionStage > 0) {
            finalHp = (finalHp * (1f + evolutionStage * 0.09f)).toInt().coerceAtLeast(1)
            finalSpeed = (finalSpeed * (1f + evolutionStage * 0.022f)).coerceAtMost(9.4f)
            finalDamage *= 1f + evolutionStage * 0.08f
            if (affix == null && evolutionStage >= 5 && random.nextFloat() < 0.26f) {
                affix = rollEnemyAffix(isElite = true, isBoss = false) ?: EnemyAffix.REGENERATING
            }
        }
        if (doctrine != EnemyEvolutionDoctrine.DORMANT && evolutionStage > 0) {
            val doctrineIntensity = 1f + evolutionStage * 0.03f
            when (doctrine) {
                EnemyEvolutionDoctrine.PREDATOR_PACK -> {
                    if (isPredatorDoctrineFamily(kind)) {
                        finalSpeed = (finalSpeed * (1.10f * doctrineIntensity)).coerceAtMost(9.6f)
                        finalDamage *= 1.07f * doctrineIntensity
                    } else {
                        finalSpeed = (finalSpeed * (1.02f * doctrineIntensity)).coerceAtMost(9.4f)
                    }
                    if (affix == null && random.nextFloat() < (0.08f + evolutionStage * 0.02f).coerceAtMost(0.42f)) {
                        affix = EnemyAffix.FAST
                    }
                }

                EnemyEvolutionDoctrine.BULWARK_MATRIX -> {
                    if (isBulwarkDoctrineFamily(kind)) {
                        finalHp = (finalHp * (1.16f + evolutionStage * 0.012f)).toInt().coerceAtLeast(1)
                        finalSpeed = (finalSpeed * 0.95f).coerceAtLeast(0.95f)
                        finalDamage *= 1.08f * doctrineIntensity
                    } else {
                        finalHp = (finalHp * 1.05f).toInt().coerceAtLeast(1)
                    }
                    if (affix == null && random.nextFloat() < (0.10f + evolutionStage * 0.02f).coerceAtMost(0.44f)) {
                        affix = EnemyAffix.ARMORED
                    }
                }

                EnemyEvolutionDoctrine.NECRO_SWARM -> {
                    if (isNecroDoctrineFamily(kind)) {
                        finalHp = (finalHp * (1.10f + evolutionStage * 0.012f)).toInt().coerceAtLeast(1)
                        finalSpeed = (finalSpeed * 1.05f).coerceAtMost(9.5f)
                        finalDamage *= 1.06f * doctrineIntensity
                    }
                    if (affix == null && random.nextFloat() < (0.11f + evolutionStage * 0.02f).coerceAtMost(0.46f)) {
                        affix = EnemyAffix.REGENERATING
                    }
                }

                EnemyEvolutionDoctrine.SIEGE_BATTERY -> {
                    if (isSiegeDoctrineFamily(kind)) {
                        finalHp = (finalHp * (1.09f + evolutionStage * 0.012f)).toInt().coerceAtLeast(1)
                        finalDamage *= 1.14f * doctrineIntensity
                    }
                    if (kind == EnemyKind.SAPPER || kind == EnemyKind.ARTILLERIST || kind == EnemyKind.SIEGE_BEAST) {
                        finalSpeed = (finalSpeed * 0.97f).coerceAtLeast(0.92f)
                    }
                    if (affix == null && random.nextFloat() < (0.10f + evolutionStage * 0.02f).coerceAtMost(0.44f)) {
                        affix = EnemyAffix.VOLATILE
                    }
                }

                EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> {
                    finalHp = (finalHp * (1.08f + evolutionStage * 0.015f)).toInt().coerceAtLeast(1)
                    finalSpeed = (finalSpeed * 1.04f).coerceAtMost(9.6f)
                    finalDamage *= 1.10f * doctrineIntensity
                    if (affix == null && random.nextFloat() < (0.14f + evolutionStage * 0.024f).coerceAtMost(0.52f)) {
                        affix = when (random.nextInt(5)) {
                            0 -> EnemyAffix.FAST
                            1 -> EnemyAffix.ARMORED
                            2 -> EnemyAffix.REGENERATING
                            3 -> EnemyAffix.SPLITTER
                            else -> EnemyAffix.VOLATILE
                        }
                    }
                }

                EnemyEvolutionDoctrine.DORMANT -> Unit
            }
        }

        if (affix != null) {
            when (affix) {
                EnemyAffix.FAST -> {
                    finalSpeed = (finalSpeed * 1.22f).coerceAtMost(9f)
                }

                EnemyAffix.ARMORED -> {
                    finalHp = (finalHp * 1.34f).toInt()
                }

                EnemyAffix.REGENERATING -> {
                    finalHp = (finalHp * 1.10f).toInt()
                }

                EnemyAffix.SPLITTER -> {
                    finalHp = (finalHp * 1.18f).toInt()
                }

                EnemyAffix.VOLATILE -> {
                    finalDamage *= 1.12f
                }
            }
        }
        finalHp = finalHp.coerceAtLeast(1)
        finalSpeed = finalSpeed.coerceIn(0.85f, 9.6f)
        finalDamage = finalDamage.coerceAtLeast(1f)

        enemies.add(
            Enemy(
                x = x,
                y = y,
                hp = finalHp,
                maxHp = finalHp,
                speed = finalSpeed,
                contactDamage = finalDamage,
                gemValue = gemValue,
                kind = kind,
                affix = affix,
                behaviorPhase = random.nextFloat() * 6.28318f
            )
        )
        runDiscoveredEnemies.add(kind)
    }

    private fun maybeSpawnWaveBoss() {
        val miniInterval = if (selectedRunContract.bossRush) 4 else 5
        val majorInterval = if (selectedRunContract.bossRush) 8 else 10

        if (wave >= miniInterval && wave % miniInterval == 0 && lastMiniBossWave != wave) {
            spawnBoss(isMajor = false)
            lastMiniBossWave = wave
        }

        if (wave >= majorInterval && wave % majorInterval == 0 && lastBossWave != wave) {
            spawnBoss(isMajor = true)
            lastBossWave = wave
        }
    }

    private fun maybeSpawnStoryElite(force: Boolean = false): Boolean {
        if (!force && wave < 8) {
            return false
        }
        val threatTier = waveThreatTier()
        val evolutionStage = waveEvolutionStage()
        val activeCap = when {
            wave >= 70 || evolutionStage >= 4 || selectedRunContract == RunContract.HORDE -> 4
            wave >= 50 || evolutionStage >= 2 -> 3
            wave >= 34 || threatTier >= 2 -> 2
            else -> 1
        }
        val activeStoryElites = enemies.count { it.isStoryElite && !it.isBoss }
        if (activeStoryElites >= activeCap) {
            return false
        }
        if (!force && lastStoryEliteWave == wave) {
            return false
        }

        val pressureFromStory = storyProgressTier * 0.015f + (lifetimeObjectivePressure / 140f) * 0.01f
        val pressureFromContract = (threatMultiplier() - 1f) * 0.08f
        val pressureFromWave = (wave - 6).coerceAtLeast(0) * 0.004f
        val pressureFromTier = threatTier * 0.035f
        val pressureFromEvolution = evolutionStage * 0.028f
        val spawnChance = (
            0.10f +
                pressureFromStory +
                pressureFromContract +
                pressureFromWave +
                pressureFromTier +
                pressureFromEvolution +
                storyEliteSpawnBonusChance
            ).coerceIn(0.10f, 0.84f)
        if (!force && random.nextFloat() > spawnChance) {
            return false
        }

        repeat(10) {
            val side = random.nextInt(4)
            val (x, y) = when (side) {
                0 -> 1f to (random.nextFloat() * (WORLD_HEIGHT - 2f) + 1f)
                1 -> (WORLD_WIDTH - 1f) to (random.nextFloat() * (WORLD_HEIGHT - 2f) + 1f)
                2 -> (random.nextFloat() * (WORLD_WIDTH - 2f) + 1f) to 1f
                else -> (random.nextFloat() * (WORLD_WIDTH - 2f) + 1f) to (WORLD_HEIGHT - 1f)
            }
            if (distance(x, y, playerX, playerY) < 7.2f) {
                return@repeat
            }
            if (collidesObstacle(x, y, ENEMY_RADIUS + 0.16f)) {
                return@repeat
            }

            val kind = rollStoryEliteKind()
            val threat = threatMultiplier()
            val affix = rollEnemyAffix(isElite = true, isBoss = false) ?: EnemyAffix.FAST
            val baseHp = 14 + wave * 2 + storyProgressTier * 4 + lifetimeObjectivePressure / 15
            val baseSpeed = (2.2f + wave * 0.045f).coerceAtMost(6.2f)
            val baseDamage = 12f + wave * 0.52f + storyProgressTier * 1.8f
            var hp = (baseHp * threat * selectedRunContract.enemyHpMultiplier * campaignEnemyHpMultiplier * 1.10f).toInt()
                .coerceAtLeast(24)
            var speed = (baseSpeed * mapEnemySpeedMultiplier).coerceIn(1.4f, 8.8f)
            var damage = baseDamage * selectedRunContract.enemyDamageMultiplier * campaignEnemyDamageMultiplier
            if (evolutionStage > 0) {
                hp = (hp * (1f + evolutionStage * 0.10f)).toInt().coerceAtLeast(24)
                speed = (speed * (1f + evolutionStage * 0.018f)).coerceIn(1.4f, 9.2f)
                damage *= 1f + evolutionStage * 0.09f
            }
            when (kind) {
                EnemyKind.WRAITH -> {
                    speed *= 1.06f
                    damage *= 1.12f
                }

                EnemyKind.SUMMONER -> {
                    hp = (hp * 1.14f).toInt()
                    speed *= 0.92f
                }

                EnemyKind.JUGGERNAUT, EnemyKind.GOLEM -> {
                    hp = (hp * 1.20f).toInt()
                    speed *= 0.84f
                    damage *= 1.18f
                }

                EnemyKind.BLINKER -> {
                    speed *= 1.16f
                }

                EnemyKind.LANCER -> {
                    damage *= 1.10f
                }

                EnemyKind.NECROMANCER -> {
                    hp = (hp * 1.08f).toInt()
                    speed *= 0.90f
                }

                EnemyKind.ARTILLERIST -> {
                    hp = (hp * 1.12f).toInt()
                    speed *= 0.88f
                    damage *= 1.14f
                }

                EnemyKind.LEECH -> {
                    speed *= 1.16f
                    damage *= 1.04f
                }

                EnemyKind.SAPPER -> {
                    hp = (hp * 1.18f).toInt()
                    speed *= 0.82f
                    damage *= 1.20f
                }

                else -> {}
            }
            when (affix) {
                EnemyAffix.FAST -> speed = (speed * 1.18f).coerceAtMost(9.2f)
                EnemyAffix.ARMORED -> hp = (hp * 1.24f).toInt()
                EnemyAffix.REGENERATING -> hp = (hp * 1.12f).toInt()
                EnemyAffix.SPLITTER -> hp = (hp * 1.10f).toInt()
                EnemyAffix.VOLATILE -> damage *= 1.15f
            }

            enemies.add(
                Enemy(
                    x = x,
                    y = y,
                    hp = hp,
                    maxHp = hp,
                    speed = speed,
                    contactDamage = damage,
                    gemValue = (4 + wave / 7).coerceAtLeast(4),
                    kind = kind,
                    affix = affix,
                    isElite = true,
                    isStoryElite = true,
                    isBoss = false,
                    behaviorPhase = random.nextFloat() * 6.28318f
                )
            )
            runDiscoveredEnemies.add(kind)
            lastStoryEliteWave = wave
            latestEvent = storyEliteSpawnLine(kind, force)
            pushRunBanner("Story Elite: ${storyEliteTitle(kind)}", duration = if (force) 3.4f else 2.8f)
            return true
        }

        return false
    }

    private fun rollStoryEliteKind(): EnemyKind {
        val pool = mutableListOf(
            EnemyKind.BERSERKER,
            EnemyKind.SHIELDER,
            EnemyKind.BLINKER,
            EnemyKind.LANCER,
            EnemyKind.STRAFER
        )
        if (wave >= 14) {
            pool.add(EnemyKind.WRAITH)
        }
        if (wave >= 18) {
            pool.add(EnemyKind.SUMMONER)
        }
        if (wave >= 24) {
            pool.add(EnemyKind.JUGGERNAUT)
        }
        if (wave >= 26) {
            pool.add(EnemyKind.LEECH)
        }
        if (wave >= 30) {
            pool.add(EnemyKind.NECROMANCER)
        }
        if (wave >= 34) {
            pool.add(EnemyKind.ARTILLERIST)
        }
        if (wave >= 38) {
            pool.add(EnemyKind.GOLEM)
        }
        if (wave >= 42) {
            pool.add(EnemyKind.SAPPER)
        }
        if (wave >= 46) {
            pool.add(EnemyKind.STALKER)
        }
        if (wave >= 54) {
            pool.add(EnemyKind.SIEGE_BEAST)
        }
        when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> pool.add(EnemyKind.BERSERKER)
            MapTheme.CRYSTAL_CAVE -> pool.add(EnemyKind.BLINKER)
            MapTheme.ASHEN_WASTELAND -> pool.add(if (wave >= 32) EnemyKind.SAPPER else EnemyKind.JUGGERNAUT)
            MapTheme.FROST_GARDEN -> pool.add(EnemyKind.SHIELDER)
            MapTheme.VOID_ARCHIVE -> pool.add(if (wave >= 28) EnemyKind.ARTILLERIST else EnemyKind.WRAITH)
            MapTheme.SUNKEN_TEMPLE -> pool.add(if (wave >= 24) EnemyKind.LEECH else EnemyKind.NECROMANCER)
            MapTheme.SKY_CITADEL -> pool.add(if (wave >= 34) EnemyKind.STALKER else EnemyKind.ARTILLERIST)
            MapTheme.ABYSS_FORGE -> pool.add(if (wave >= 40) EnemyKind.SIEGE_BEAST else EnemyKind.SAPPER)
        }
        val gated = pool
            .asSequence()
            .map { enforceEnemyFamilyGate(it) }
            .filter {
                it !in setOf(
                    EnemyKind.GRUNT,
                    EnemyKind.RUNNER,
                    EnemyKind.SWARMER,
                    EnemyKind.TANK
                )
            }
            .toList()
        if (gated.isEmpty()) {
            return EnemyKind.BERSERKER
        }
        return gated[random.nextInt(gated.size)]
    }

    private fun storyEliteTitle(kind: EnemyKind): String {
        return when (kind) {
            EnemyKind.BERSERKER -> "Rift Marauder"
            EnemyKind.SHIELDER -> "Bastion Keeper"
            EnemyKind.BLINKER -> "Phase Assassin"
            EnemyKind.LANCER -> "Dread Lancer"
            EnemyKind.STRAFER -> "Orbit Hunter"
            EnemyKind.WRAITH -> "Echo Wraith"
            EnemyKind.SUMMONER -> "Legion Caller"
            EnemyKind.JUGGERNAUT -> "Siege Colossus"
            EnemyKind.NECROMANCER -> "Bone Curator"
            EnemyKind.GOLEM -> "Obsidian Sentinel"
            EnemyKind.ARTILLERIST -> "Star Mortar"
            EnemyKind.LEECH -> "Blood Leech"
            EnemyKind.SAPPER -> "Detonation Brute"
            EnemyKind.STALKER -> "Void Stalker"
            EnemyKind.SIEGE_BEAST -> "Siege Beast"
            EnemyKind.GRUNT -> "Story Grunt"
            EnemyKind.RUNNER -> "Story Runner"
            EnemyKind.TANK -> "Story Tank"
            EnemyKind.SWARMER -> "Story Swarmer"
        }
    }

    private fun storyEliteSpawnLine(kind: EnemyKind, forced: Boolean): String {
        val name = storyEliteTitle(kind)
        val mapFlavor = when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> "Ruin sigils lit up across the meadow."
            MapTheme.CRYSTAL_CAVE -> "Crystal halls started resonating."
            MapTheme.ASHEN_WASTELAND -> "Ash vents erupted with pressure."
            MapTheme.FROST_GARDEN -> "Garden wards fractured into ice mist."
            MapTheme.VOID_ARCHIVE -> "Archive glyphs stamped a threat order."
            MapTheme.SUNKEN_TEMPLE -> "Temple tides formed a hunt pattern."
            MapTheme.SKY_CITADEL -> "Citadel wind lanes shifted into a kill-box."
            MapTheme.ABYSS_FORGE -> "Forge conduits ignited a breach alarm."
        }
        val source = if (forced) "Anomaly breach" else "Rift directive"
        return "$source: $name deployed. $mapFlavor"
    }

    private fun doctrineChampionKind(): EnemyKind {
        val pool = when (activeEvolutionDoctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK ->
                listOf(EnemyKind.RUNNER, EnemyKind.STALKER, EnemyKind.WRAITH, EnemyKind.BLINKER)

            EnemyEvolutionDoctrine.BULWARK_MATRIX ->
                listOf(EnemyKind.SHIELDER, EnemyKind.TANK, EnemyKind.JUGGERNAUT, EnemyKind.GOLEM, EnemyKind.SIEGE_BEAST)

            EnemyEvolutionDoctrine.NECRO_SWARM ->
                listOf(EnemyKind.SUMMONER, EnemyKind.NECROMANCER, EnemyKind.LEECH, EnemyKind.WRAITH)

            EnemyEvolutionDoctrine.SIEGE_BATTERY ->
                listOf(EnemyKind.ARTILLERIST, EnemyKind.SAPPER, EnemyKind.SIEGE_BEAST, EnemyKind.LANCER)

            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS ->
                listOf(
                    EnemyKind.BLINKER,
                    EnemyKind.WRAITH,
                    EnemyKind.SAPPER,
                    EnemyKind.NECROMANCER,
                    EnemyKind.STALKER,
                    EnemyKind.SIEGE_BEAST
                )

            EnemyEvolutionDoctrine.DORMANT -> listOf(EnemyKind.BERSERKER)
        }
        val gated = pool
            .asSequence()
            .map { enforceEnemyFamilyGate(it) }
            .filter { isEnemyFamilyUnlocked(it) }
            .toList()
        if (gated.isEmpty()) {
            return EnemyKind.BERSERKER
        }
        return gated[random.nextInt(gated.size)]
    }

    private fun doctrineChampionAffix(): EnemyAffix {
        return when (activeEvolutionDoctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> EnemyAffix.FAST
            EnemyEvolutionDoctrine.BULWARK_MATRIX -> EnemyAffix.ARMORED
            EnemyEvolutionDoctrine.NECRO_SWARM -> EnemyAffix.REGENERATING
            EnemyEvolutionDoctrine.SIEGE_BATTERY -> EnemyAffix.VOLATILE
            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> {
                when (random.nextInt(5)) {
                    0 -> EnemyAffix.FAST
                    1 -> EnemyAffix.ARMORED
                    2 -> EnemyAffix.REGENERATING
                    3 -> EnemyAffix.SPLITTER
                    else -> EnemyAffix.VOLATILE
                }
            }

            EnemyEvolutionDoctrine.DORMANT -> EnemyAffix.ARMORED
        }
    }

    private fun maybeSpawnDoctrineChampion(): Boolean {
        if (activeEvolutionDoctrine == EnemyEvolutionDoctrine.DORMANT) {
            return false
        }
        val stage = waveEvolutionStage()
        if (stage < 2 || wave < 16 || wave % 6 != 0 || lastDoctrineChampionWave == wave) {
            return false
        }
        val eliteCap = (5 + stage / 2).coerceAtMost(8)
        val activeElites = enemies.count { it.isElite && !it.isBoss }
        if (activeElites >= eliteCap) {
            return false
        }
        val spawnChance = (0.30f + stage * 0.07f + if (activeMapEvent != null) 0.08f else 0f).coerceAtMost(0.82f)
        if (random.nextFloat() > spawnChance) {
            return false
        }

        val kind = doctrineChampionKind()
        val affix = doctrineChampionAffix()
        repeat(12) {
            val side = random.nextInt(4)
            val (x, y) = when (side) {
                0 -> 1f to (random.nextFloat() * (WORLD_HEIGHT - 2f) + 1f)
                1 -> (WORLD_WIDTH - 1f) to (random.nextFloat() * (WORLD_HEIGHT - 2f) + 1f)
                2 -> (random.nextFloat() * (WORLD_WIDTH - 2f) + 1f) to 1f
                else -> (random.nextFloat() * (WORLD_WIDTH - 2f) + 1f) to (WORLD_HEIGHT - 1f)
            }
            if (distance(x, y, playerX, playerY) < 8f) {
                return@repeat
            }
            if (collidesObstacle(x, y, ENEMY_RADIUS + 0.18f)) {
                return@repeat
            }

            val threat = threatMultiplier() * (1.10f + stage * 0.08f)
            var hp = (14 + wave * 2 + stage * 8).coerceAtLeast(34)
            hp = (hp * threat * selectedRunContract.enemyHpMultiplier * campaignEnemyHpMultiplier).toInt().coerceAtLeast(44)
            var speed = (2.1f + wave * 0.04f + stage * 0.08f) * mapEnemySpeedMultiplier
            var damage = (11f + wave * 0.50f + stage * 1.2f) *
                selectedRunContract.enemyDamageMultiplier *
                campaignEnemyDamageMultiplier

            if (isPredatorDoctrineFamily(kind)) {
                speed *= 1.16f
                damage *= 1.09f
            }
            if (isBulwarkDoctrineFamily(kind)) {
                hp = (hp * 1.24f).toInt()
                speed *= 0.88f
                damage *= 1.12f
            }
            if (isNecroDoctrineFamily(kind)) {
                hp = (hp * 1.12f).toInt()
                speed *= 1.05f
                damage *= 1.07f
            }
            if (isSiegeDoctrineFamily(kind)) {
                hp = (hp * 1.10f).toInt()
                speed *= 0.94f
                damage *= 1.16f
            }

            when (affix) {
                EnemyAffix.FAST -> speed *= 1.12f
                EnemyAffix.ARMORED -> hp = (hp * 1.20f).toInt()
                EnemyAffix.REGENERATING -> hp = (hp * 1.10f).toInt()
                EnemyAffix.SPLITTER -> hp = (hp * 1.08f).toInt()
                EnemyAffix.VOLATILE -> damage *= 1.16f
            }

            enemies.add(
                Enemy(
                    x = x,
                    y = y,
                    hp = hp.coerceAtLeast(1),
                    maxHp = hp.coerceAtLeast(1),
                    speed = speed.coerceIn(1.1f, 9.4f),
                    contactDamage = damage.coerceAtLeast(1f),
                    gemValue = (5 + wave / 6 + stage / 2).coerceAtLeast(6),
                    kind = kind,
                    affix = affix,
                    isElite = true,
                    isStoryElite = false,
                    isBoss = false,
                    behaviorPhase = random.nextFloat() * 6.28318f
                )
            )
            runDiscoveredEnemies.add(kind)
            lastDoctrineChampionWave = wave
            val title = storyEliteTitle(kind)
            latestEvent = "Evolution doctrine deployed a champion: $title."
            pushRunBanner("Doctrine Champion: $title", duration = 2.8f)
            return true
        }
        return false
    }

    private fun mapMinibossBaseKind(): EnemyKind {
        return when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> EnemyKind.BERSERKER
            MapTheme.CRYSTAL_CAVE -> EnemyKind.BLINKER
            MapTheme.ASHEN_WASTELAND -> EnemyKind.JUGGERNAUT
            MapTheme.FROST_GARDEN -> EnemyKind.SHIELDER
            MapTheme.VOID_ARCHIVE -> EnemyKind.WRAITH
            MapTheme.SUNKEN_TEMPLE -> EnemyKind.NECROMANCER
            MapTheme.SKY_CITADEL -> EnemyKind.ARTILLERIST
            MapTheme.ABYSS_FORGE -> EnemyKind.SAPPER
        }
    }

    private fun mapMinibossAffix(): EnemyAffix {
        return when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> EnemyAffix.REGENERATING
            MapTheme.CRYSTAL_CAVE -> EnemyAffix.FAST
            MapTheme.ASHEN_WASTELAND -> EnemyAffix.VOLATILE
            MapTheme.FROST_GARDEN -> EnemyAffix.ARMORED
            MapTheme.VOID_ARCHIVE -> EnemyAffix.SPLITTER
            MapTheme.SUNKEN_TEMPLE -> EnemyAffix.REGENERATING
            MapTheme.SKY_CITADEL -> EnemyAffix.FAST
            MapTheme.ABYSS_FORGE -> EnemyAffix.VOLATILE
        }
    }

    private fun doctrineMinibossKind(baseKind: EnemyKind, stage: Int): EnemyKind {
        if (activeEvolutionDoctrine == EnemyEvolutionDoctrine.DORMANT || stage <= 0) {
            return baseKind
        }
        return when (activeEvolutionDoctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> {
                if (isPredatorDoctrineFamily(baseKind)) baseKind else doctrineChampionKind()
            }

            EnemyEvolutionDoctrine.BULWARK_MATRIX -> {
                if (isBulwarkDoctrineFamily(baseKind)) baseKind else doctrineChampionKind()
            }

            EnemyEvolutionDoctrine.NECRO_SWARM -> {
                if (isNecroDoctrineFamily(baseKind)) baseKind else doctrineChampionKind()
            }

            EnemyEvolutionDoctrine.SIEGE_BATTERY -> {
                if (isSiegeDoctrineFamily(baseKind)) baseKind else doctrineChampionKind()
            }

            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> {
                if (stage >= 5 && random.nextFloat() < 0.40f) {
                    doctrineChampionKind()
                } else {
                    baseKind
                }
            }

            EnemyEvolutionDoctrine.DORMANT -> baseKind
        }
    }

    private fun doctrineMinibossAffix(baseAffix: EnemyAffix, stage: Int): EnemyAffix {
        if (activeEvolutionDoctrine == EnemyEvolutionDoctrine.DORMANT || stage <= 0) {
            return baseAffix
        }
        return when (activeEvolutionDoctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> EnemyAffix.FAST
            EnemyEvolutionDoctrine.BULWARK_MATRIX -> EnemyAffix.ARMORED
            EnemyEvolutionDoctrine.NECRO_SWARM -> EnemyAffix.REGENERATING
            EnemyEvolutionDoctrine.SIEGE_BATTERY -> EnemyAffix.VOLATILE
            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> doctrineChampionAffix()
            EnemyEvolutionDoctrine.DORMANT -> baseAffix
        }
    }

    private fun doctrineMinibossEscortKind(stage: Int): EnemyKind? {
        if (activeEvolutionDoctrine == EnemyEvolutionDoctrine.DORMANT || stage < 3) {
            return null
        }
        return when (activeEvolutionDoctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> EnemyKind.RUNNER
            EnemyEvolutionDoctrine.BULWARK_MATRIX -> EnemyKind.SHIELDER
            EnemyEvolutionDoctrine.NECRO_SWARM -> EnemyKind.SWARMER
            EnemyEvolutionDoctrine.SIEGE_BATTERY -> EnemyKind.SAPPER
            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> EnemyKind.BLINKER
            EnemyEvolutionDoctrine.DORMANT -> null
        }
    }

    private fun maybeSpawnMapEliteMiniboss(): Boolean {
        val interval = when {
            storyProgressTier >= 5 -> 7
            storyProgressTier >= 3 -> 8
            storyProgressTier >= 1 -> 9
            else -> 11
        }
        if (wave < interval || wave % interval != 0 || lastMapMinibossWave == wave) {
            return false
        }
        val existing = enemies.count { it.isStoryElite && !it.isBoss }
        if (existing >= 2) {
            return false
        }

        val evolutionStage = waveEvolutionStage()
        val requestedKind = doctrineMinibossKind(mapMinibossBaseKind(), evolutionStage)
        val kind = enforceEnemyFamilyGate(requestedKind)
        val affix = doctrineMinibossAffix(mapMinibossAffix(), evolutionStage)
        repeat(12) {
            val side = random.nextInt(4)
            val (x, y) = when (side) {
                0 -> 1f to (random.nextFloat() * (WORLD_HEIGHT - 2f) + 1f)
                1 -> (WORLD_WIDTH - 1f) to (random.nextFloat() * (WORLD_HEIGHT - 2f) + 1f)
                2 -> (random.nextFloat() * (WORLD_WIDTH - 2f) + 1f) to 1f
                else -> (random.nextFloat() * (WORLD_WIDTH - 2f) + 1f) to (WORLD_HEIGHT - 1f)
            }
            if (distance(x, y, playerX, playerY) < 8f) {
                return@repeat
            }
            if (collidesObstacle(x, y, ENEMY_RADIUS + 0.18f)) {
                return@repeat
            }

            val doctrineThreat = when (activeEvolutionDoctrine) {
                EnemyEvolutionDoctrine.PREDATOR_PACK -> 1.05f
                EnemyEvolutionDoctrine.BULWARK_MATRIX -> 1.07f
                EnemyEvolutionDoctrine.NECRO_SWARM -> 1.06f
                EnemyEvolutionDoctrine.SIEGE_BATTERY -> 1.08f
                EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> 1.10f
                EnemyEvolutionDoctrine.DORMANT -> 1f
            }
            val threat = threatMultiplier() * (1.18f + storyProgressTier * 0.06f + evolutionStage * 0.03f) * doctrineThreat
            var hp = (18 + wave * 3 + lifetimeObjectivePressure / 12).coerceAtLeast(26)
            hp = (hp * threat * selectedRunContract.enemyHpMultiplier * campaignEnemyHpMultiplier).toInt().coerceAtLeast(44)
            var speed = (2.0f + wave * 0.04f) * mapEnemySpeedMultiplier
            var damage = (14f + wave * 0.66f + storyProgressTier * 2.1f) *
                selectedRunContract.enemyDamageMultiplier *
                campaignEnemyDamageMultiplier
            when (kind) {
                EnemyKind.BERSERKER -> {
                    speed *= 1.08f
                    damage *= 1.12f
                }

                EnemyKind.BLINKER -> {
                    speed *= 1.18f
                }

                EnemyKind.JUGGERNAUT -> {
                    hp = (hp * 1.30f).toInt()
                    speed *= 0.82f
                    damage *= 1.24f
                }

                EnemyKind.SHIELDER -> {
                    hp = (hp * 1.18f).toInt()
                    speed *= 0.90f
                }

                EnemyKind.WRAITH -> {
                    speed *= 1.12f
                    damage *= 1.10f
                }

                EnemyKind.NECROMANCER -> {
                    hp = (hp * 1.16f).toInt()
                    speed *= 0.86f
                }

                else -> {}
            }
            when (activeEvolutionDoctrine) {
                EnemyEvolutionDoctrine.PREDATOR_PACK -> {
                    speed *= 1.12f
                    damage *= 1.08f
                }

                EnemyEvolutionDoctrine.BULWARK_MATRIX -> {
                    hp = (hp * 1.18f).toInt()
                    speed *= 0.90f
                    damage *= 1.10f
                }

                EnemyEvolutionDoctrine.NECRO_SWARM -> {
                    hp = (hp * 1.10f).toInt()
                    speed *= 1.04f
                    damage *= 1.06f
                }

                EnemyEvolutionDoctrine.SIEGE_BATTERY -> {
                    hp = (hp * 1.12f).toInt()
                    speed *= 0.96f
                    damage *= 1.14f
                }

                EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> {
                    hp = (hp * 1.15f).toInt()
                    speed *= 1.06f
                    damage *= 1.12f
                }

                EnemyEvolutionDoctrine.DORMANT -> Unit
            }
            when (affix) {
                EnemyAffix.FAST -> speed *= 1.15f
                EnemyAffix.ARMORED -> hp = (hp * 1.24f).toInt()
                EnemyAffix.REGENERATING -> hp = (hp * 1.10f).toInt()
                EnemyAffix.SPLITTER -> hp = (hp * 1.08f).toInt()
                EnemyAffix.VOLATILE -> damage *= 1.16f
            }
            val phaseStage = when {
                activeEvolutionDoctrine == EnemyEvolutionDoctrine.PARADOX_SYNTHESIS && evolutionStage >= 4 -> 2
                activeEvolutionDoctrine == EnemyEvolutionDoctrine.SIEGE_BATTERY && evolutionStage >= 5 -> 2
                activeEvolutionDoctrine == EnemyEvolutionDoctrine.BULWARK_MATRIX && evolutionStage >= 6 -> 2
                else -> 1
            }

            enemies.add(
                Enemy(
                    x = x,
                    y = y,
                    hp = hp,
                    maxHp = hp,
                    speed = speed.coerceIn(1.2f, 8.9f),
                    contactDamage = damage,
                    gemValue = (6 + wave / 5).coerceAtLeast(6),
                    kind = kind,
                    affix = affix,
                    isElite = true,
                    isStoryElite = true,
                    isBoss = false,
                    phaseStage = phaseStage,
                    behaviorPhase = random.nextFloat() * 6.28318f
                )
            )
            runDiscoveredEnemies.add(kind)
            lastMapMinibossWave = wave
            val escortKind = doctrineMinibossEscortKind(evolutionStage)
            if (escortKind != null && random.nextFloat() < (0.34f + evolutionStage * 0.03f).coerceAtMost(0.62f)) {
                val escortCount = if (activeEvolutionDoctrine == EnemyEvolutionDoctrine.PARADOX_SYNTHESIS && evolutionStage >= 5) 2 else 1
                repeat(escortCount) {
                    spawnDoctrineMinionNear(x, y, escortKind, elitePulse = true)
                }
            }
            val banner = when (selectedMapTheme) {
                MapTheme.MEADOW_RUINS -> "Meadow champion"
                MapTheme.CRYSTAL_CAVE -> "Crystal vanguard"
                MapTheme.ASHEN_WASTELAND -> "Ash warlord"
                MapTheme.FROST_GARDEN -> "Frost sentinel"
                MapTheme.VOID_ARCHIVE -> "Archive executioner"
                MapTheme.SUNKEN_TEMPLE -> "Temple high warden"
                MapTheme.SKY_CITADEL -> "Citadel harrier"
                MapTheme.ABYSS_FORGE -> "Forge annihilator"
            }
            val doctrineTag = if (activeEvolutionDoctrine == EnemyEvolutionDoctrine.DORMANT) {
                ""
            } else {
                " (${evolutionDoctrineName(activeEvolutionDoctrine)})"
            }
            latestEvent = "$banner entered the wave$doctrineTag."
            pushRunBanner("Map Miniboss: $banner$doctrineTag", duration = 3.2f)
            return true
        }
        return false
    }

    private fun spawnBoss(isMajor: Boolean) {
        val side = random.nextInt(4)
        val (x, y) = when (side) {
            0 -> 1f to (random.nextFloat() * (WORLD_HEIGHT - 2f) + 1f)
            1 -> (WORLD_WIDTH - 1f) to (random.nextFloat() * (WORLD_HEIGHT - 2f) + 1f)
            2 -> (random.nextFloat() * (WORLD_WIDTH - 2f) + 1f) to 1f
            else -> (random.nextFloat() * (WORLD_WIDTH - 2f) + 1f) to (WORLD_HEIGHT - 1f)
        }
        if (collidesObstacle(x, y, ENEMY_RADIUS + 0.2f)) {
            return
        }

        val archetype = mapBossArchetype()
        val variant = rollBossVariant(archetype, isMajor)
        val kind = mapBossKind(archetype, isMajor)
        val threat = threatMultiplier()
        val archetypeHpMultiplier = when (archetype) {
            BossArchetype.GROVE_TITAN -> 1.22f
            BossArchetype.SHARD_SERPENT -> 0.96f
            BossArchetype.ASH_BEHEMOTH -> 1.15f
            BossArchetype.FROST_REGENT -> 1.10f
            BossArchetype.VOID_PROPHET -> 1.04f
            BossArchetype.TIDAL_MONARCH -> 1.18f
            BossArchetype.STORM_SOVEREIGN -> 1.02f
            BossArchetype.ABYSSAL_FORGEMASTER -> 1.24f
        }
        val archetypeDamageMultiplier = when (archetype) {
            BossArchetype.GROVE_TITAN -> 1.08f
            BossArchetype.SHARD_SERPENT -> 1.12f
            BossArchetype.ASH_BEHEMOTH -> 1.18f
            BossArchetype.FROST_REGENT -> 1.06f
            BossArchetype.VOID_PROPHET -> 1.14f
            BossArchetype.TIDAL_MONARCH -> 1.10f
            BossArchetype.STORM_SOVEREIGN -> 1.16f
            BossArchetype.ABYSSAL_FORGEMASTER -> 1.20f
        }
        val baseHp = if (isMajor) 30 + wave * 4 else 14 + wave * 2
        val hp = (baseHp * threat * selectedRunContract.enemyHpMultiplier * archetypeHpMultiplier * campaignEnemyHpMultiplier)
            .toInt()
            .coerceAtLeast(if (isMajor) 80 else 28)
        val speedBase = if (isMajor) 1.38f else 2.28f
        val speed =
            (speedBase * (0.96f + selectedRunContract.spawnMultiplier * 0.08f) * mapEnemySpeedMultiplier).coerceAtMost(4.4f)
        val damage = (if (isMajor) 24f + wave * 0.9f else 15f + wave * 0.62f) *
            selectedRunContract.enemyDamageMultiplier *
            archetypeDamageMultiplier *
            campaignEnemyDamageMultiplier
        val affix = if (isMajor && wave >= 20) EnemyAffix.ARMORED else rollEnemyAffix(isElite = true, isBoss = true)

        enemies.add(
            Enemy(
                x = x,
                y = y,
                hp = hp,
                maxHp = hp,
                speed = speed,
                contactDamage = damage,
                gemValue = if (isMajor) 8 + wave / 4 else 5 + wave / 6,
                kind = kind,
                affix = affix,
                isElite = true,
                isBoss = true,
                isMajorBoss = isMajor,
                bossArchetype = archetype,
                bossVariant = variant,
                behaviorPhase = random.nextFloat() * 6.28318f
            )
        )
        runDiscoveredEnemies.add(kind)
        runDiscoveredBossVariants.add(variant)

        latestEvent = bossIntroLine(archetype, variant, isMajor)
        val bannerType = if (isMajor) "Major Boss" else "Boss"
        pushRunBanner("$bannerType: ${bossName(archetype, variant)}", duration = if (isMajor) 3.5f else 2.9f)
    }

    private fun mapBossArchetype(): BossArchetype {
        return when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> BossArchetype.GROVE_TITAN
            MapTheme.CRYSTAL_CAVE -> BossArchetype.SHARD_SERPENT
            MapTheme.ASHEN_WASTELAND -> BossArchetype.ASH_BEHEMOTH
            MapTheme.FROST_GARDEN -> BossArchetype.FROST_REGENT
            MapTheme.VOID_ARCHIVE -> BossArchetype.VOID_PROPHET
            MapTheme.SUNKEN_TEMPLE -> BossArchetype.TIDAL_MONARCH
            MapTheme.SKY_CITADEL -> BossArchetype.STORM_SOVEREIGN
            MapTheme.ABYSS_FORGE -> BossArchetype.ABYSSAL_FORGEMASTER
        }
    }

    private fun mapBossKind(archetype: BossArchetype, isMajor: Boolean): EnemyKind {
        return when (archetype) {
            BossArchetype.GROVE_TITAN -> if (isMajor) EnemyKind.GOLEM else EnemyKind.BERSERKER
            BossArchetype.SHARD_SERPENT -> if (isMajor) EnemyKind.WRAITH else EnemyKind.LANCER
            BossArchetype.ASH_BEHEMOTH -> if (isMajor) EnemyKind.JUGGERNAUT else EnemyKind.BERSERKER
            BossArchetype.FROST_REGENT -> if (isMajor) EnemyKind.GOLEM else EnemyKind.WRAITH
            BossArchetype.VOID_PROPHET -> if (isMajor) EnemyKind.NECROMANCER else EnemyKind.WRAITH
            BossArchetype.TIDAL_MONARCH -> if (isMajor) EnemyKind.JUGGERNAUT else EnemyKind.LANCER
            BossArchetype.STORM_SOVEREIGN -> if (isMajor) EnemyKind.ARTILLERIST else EnemyKind.BLINKER
            BossArchetype.ABYSSAL_FORGEMASTER -> if (isMajor) EnemyKind.SAPPER else EnemyKind.JUGGERNAUT
        }
    }

    private fun rollBossVariant(archetype: BossArchetype, isMajor: Boolean): BossVariant {
        val themedPool = when (archetype) {
            BossArchetype.GROVE_TITAN -> listOf(BossVariant.IRON_WARDEN, BossVariant.BLIGHT_MATRIARCH, BossVariant.CRIMSON_REVENANT)
            BossArchetype.SHARD_SERPENT -> listOf(BossVariant.STORM_WEAVER, BossVariant.DUSK_REAPER, BossVariant.VOID_ORACLE)
            BossArchetype.ASH_BEHEMOTH -> listOf(BossVariant.TITAN_FORGE, BossVariant.CRIMSON_REVENANT, BossVariant.IRON_WARDEN)
            BossArchetype.FROST_REGENT -> listOf(BossVariant.STORM_WEAVER, BossVariant.CHRONO_TYRANT, BossVariant.IRON_WARDEN)
            BossArchetype.VOID_PROPHET -> listOf(BossVariant.VOID_ORACLE, BossVariant.CHRONO_TYRANT, BossVariant.DUSK_REAPER)
            BossArchetype.TIDAL_MONARCH -> listOf(BossVariant.BLIGHT_MATRIARCH, BossVariant.CHRONO_TYRANT, BossVariant.CRIMSON_REVENANT)
            BossArchetype.STORM_SOVEREIGN -> listOf(BossVariant.STORM_WEAVER, BossVariant.DUSK_REAPER, BossVariant.VOID_ORACLE)
            BossArchetype.ABYSSAL_FORGEMASTER -> listOf(BossVariant.TITAN_FORGE, BossVariant.IRON_WARDEN, BossVariant.BLIGHT_MATRIARCH)
        }
        val weighted = themedPool.toMutableList().apply {
            if (isMajor) {
                add(BossVariant.CHRONO_TYRANT)
                add(BossVariant.TITAN_FORGE)
            }
            if (wave >= 40) {
                add(BossVariant.DUSK_REAPER)
                add(BossVariant.VOID_ORACLE)
            }
            if (wave >= 60) {
                add(BossVariant.CHRONO_TYRANT)
                add(BossVariant.VOID_ORACLE)
            }
        }
        return weighted[random.nextInt(weighted.size)]
    }

    private fun bossVariantTitle(variant: BossVariant?): String {
        return when (variant) {
            BossVariant.CRIMSON_REVENANT -> "Crimson Revenant"
            BossVariant.IRON_WARDEN -> "Iron Warden"
            BossVariant.STORM_WEAVER -> "Storm Weaver"
            BossVariant.CHRONO_TYRANT -> "Chrono Tyrant"
            BossVariant.BLIGHT_MATRIARCH -> "Blight Matriarch"
            BossVariant.DUSK_REAPER -> "Dusk Reaper"
            BossVariant.TITAN_FORGE -> "Titan Forge"
            BossVariant.VOID_ORACLE -> "Void Oracle"
            null -> "Prime"
        }
    }

    private fun bossName(archetype: BossArchetype?, variant: BossVariant? = null): String {
        val base = when (archetype) {
            BossArchetype.GROVE_TITAN -> "Grove Titan"
            BossArchetype.SHARD_SERPENT -> "Shard Serpent"
            BossArchetype.ASH_BEHEMOTH -> "Ash Behemoth"
            BossArchetype.FROST_REGENT -> "Frost Regent"
            BossArchetype.VOID_PROPHET -> "Void Prophet"
            BossArchetype.TIDAL_MONARCH -> "Tidal Monarch"
            BossArchetype.STORM_SOVEREIGN -> "Storm Sovereign"
            BossArchetype.ABYSSAL_FORGEMASTER -> "Abyssal Forgemaster"
            null -> "Apex Horror"
        }
        if (variant == null) {
            return base
        }
        return "$base, ${bossVariantTitle(variant)}"
    }

    private fun bossIntroLine(archetype: BossArchetype, variant: BossVariant, isMajor: Boolean): String {
        val name = bossName(archetype, variant)
        val mapLore = when (archetype) {
            BossArchetype.GROVE_TITAN -> "Ruin stones are reacting."
            BossArchetype.SHARD_SERPENT -> "Crystal veins are resonating."
            BossArchetype.ASH_BEHEMOTH -> "Lava vents burst open."
            BossArchetype.FROST_REGENT -> "Garden sigils turn to ice."
            BossArchetype.VOID_PROPHET -> "Archive glyphs begin to chant."
            BossArchetype.TIDAL_MONARCH -> "Temple waters surge violently."
            BossArchetype.STORM_SOVEREIGN -> "Citadel turbines release storm arcs."
            BossArchetype.ABYSSAL_FORGEMASTER -> "Forge crucibles crack and spill magma."
        }
        val chapterTone = when {
            storyProgressTier >= 5 -> "Final chronicle pressure."
            storyProgressTier >= 3 -> "Chapter-tier threat."
            storyProgressTier >= 1 -> "Archive threat escalating."
            else -> "Uncatalogued threat."
        }
        val directiveHint = activeObjectives.firstOrNull { it.type == ObjectiveType.KILL_BOSSES && !it.completed }?.let {
            " Directive ${it.progress + 1}/${it.target}."
        } ?: ""
        return if (isMajor) {
            "$name emerged as a major boss. $mapLore $chapterTone$directiveHint"
        } else {
            "$name entered the arena. $mapLore$directiveHint"
        }
    }

    private fun enemyUnlockWave(kind: EnemyKind): Int {
        return when (kind) {
            EnemyKind.GRUNT -> 1
            EnemyKind.RUNNER -> 3
            EnemyKind.SWARMER -> 4
            EnemyKind.TANK -> 6
            EnemyKind.STRAFER -> 8
            EnemyKind.BERSERKER -> 10
            EnemyKind.SHIELDER -> 12
            EnemyKind.LANCER -> 15
            EnemyKind.SUMMONER -> 18
            EnemyKind.BLINKER -> 22
            EnemyKind.WRAITH -> 26
            EnemyKind.LEECH -> 28
            EnemyKind.JUGGERNAUT -> 30
            EnemyKind.NECROMANCER -> 36
            EnemyKind.ARTILLERIST -> 38
            EnemyKind.GOLEM -> 42
            EnemyKind.SAPPER -> 46
            EnemyKind.STALKER -> 32
            EnemyKind.SIEGE_BEAST -> 52
        }
    }

    private fun addEnemyWeight(
        weights: MutableMap<EnemyKind, Int>,
        kind: EnemyKind,
        weight: Int,
        minWave: Int = enemyUnlockWave(kind)
    ) {
        if (weight <= 0 || wave < minWave) {
            return
        }
        val gated = enforceEnemyFamilyGate(kind)
        weights[gated] = (weights[gated] ?: 0) + weight
    }

    private fun addMapBiomeEnemyWeights(weights: MutableMap<EnemyKind, Int>) {
        when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> {
                addEnemyWeight(weights, EnemyKind.RUNNER, 8)
                addEnemyWeight(weights, EnemyKind.BERSERKER, 8)
                addEnemyWeight(weights, EnemyKind.SHIELDER, 5)
                addEnemyWeight(weights, EnemyKind.STRAFER, 4)
                addEnemyWeight(weights, EnemyKind.GOLEM, 3, minWave = 32)
            }

            MapTheme.CRYSTAL_CAVE -> {
                addEnemyWeight(weights, EnemyKind.BLINKER, 10)
                addEnemyWeight(weights, EnemyKind.WRAITH, 9)
                addEnemyWeight(weights, EnemyKind.ARTILLERIST, 8)
                addEnemyWeight(weights, EnemyKind.LANCER, 4)
                addEnemyWeight(weights, EnemyKind.SHIELDER, 3)
            }

            MapTheme.ASHEN_WASTELAND -> {
                addEnemyWeight(weights, EnemyKind.JUGGERNAUT, 10)
                addEnemyWeight(weights, EnemyKind.SAPPER, 9)
                addEnemyWeight(weights, EnemyKind.BERSERKER, 6)
                addEnemyWeight(weights, EnemyKind.TANK, 5)
                addEnemyWeight(weights, EnemyKind.NECROMANCER, 4)
            }

            MapTheme.FROST_GARDEN -> {
                addEnemyWeight(weights, EnemyKind.SHIELDER, 10)
                addEnemyWeight(weights, EnemyKind.LANCER, 8)
                addEnemyWeight(weights, EnemyKind.GOLEM, 8)
                addEnemyWeight(weights, EnemyKind.BLINKER, 4)
                addEnemyWeight(weights, EnemyKind.TANK, 4)
            }

            MapTheme.VOID_ARCHIVE -> {
                addEnemyWeight(weights, EnemyKind.WRAITH, 10)
                addEnemyWeight(weights, EnemyKind.SUMMONER, 9)
                addEnemyWeight(weights, EnemyKind.NECROMANCER, 8)
                addEnemyWeight(weights, EnemyKind.ARTILLERIST, 6)
                addEnemyWeight(weights, EnemyKind.BLINKER, 4)
            }

            MapTheme.SUNKEN_TEMPLE -> {
                addEnemyWeight(weights, EnemyKind.LEECH, 10)
                addEnemyWeight(weights, EnemyKind.NECROMANCER, 8)
                addEnemyWeight(weights, EnemyKind.SUMMONER, 7)
                addEnemyWeight(weights, EnemyKind.LANCER, 6)
                addEnemyWeight(weights, EnemyKind.SWARMER, 5)
            }

            MapTheme.SKY_CITADEL -> {
                addEnemyWeight(weights, EnemyKind.RUNNER, 9)
                addEnemyWeight(weights, EnemyKind.BLINKER, 9)
                addEnemyWeight(weights, EnemyKind.STALKER, 8)
                addEnemyWeight(weights, EnemyKind.ARTILLERIST, 8)
                addEnemyWeight(weights, EnemyKind.STRAFER, 7)
                addEnemyWeight(weights, EnemyKind.LANCER, 6)
            }

            MapTheme.ABYSS_FORGE -> {
                addEnemyWeight(weights, EnemyKind.JUGGERNAUT, 8)
                addEnemyWeight(weights, EnemyKind.SAPPER, 10)
                addEnemyWeight(weights, EnemyKind.SIEGE_BEAST, 8)
                addEnemyWeight(weights, EnemyKind.GOLEM, 8)
                addEnemyWeight(weights, EnemyKind.NECROMANCER, 6)
                addEnemyWeight(weights, EnemyKind.BERSERKER, 5)
            }
        }
    }

    private fun addContractEnemyWeights(weights: MutableMap<EnemyKind, Int>) {
        when (selectedRunContract) {
            RunContract.HORDE -> {
                addEnemyWeight(weights, EnemyKind.SWARMER, 14)
                addEnemyWeight(weights, EnemyKind.RUNNER, 10)
                addEnemyWeight(weights, EnemyKind.SUMMONER, 7)
                addEnemyWeight(weights, EnemyKind.LEECH, 6)
            }

            RunContract.TITAN -> {
                addEnemyWeight(weights, EnemyKind.TANK, 10)
                addEnemyWeight(weights, EnemyKind.JUGGERNAUT, 8)
                addEnemyWeight(weights, EnemyKind.SIEGE_BEAST, 7)
                addEnemyWeight(weights, EnemyKind.GOLEM, 7)
                addEnemyWeight(weights, EnemyKind.SAPPER, 4)
            }

            RunContract.GLASS -> {
                addEnemyWeight(weights, EnemyKind.RUNNER, 7)
                addEnemyWeight(weights, EnemyKind.BLINKER, 7)
                addEnemyWeight(weights, EnemyKind.STALKER, 6)
                addEnemyWeight(weights, EnemyKind.STRAFER, 6)
            }

            RunContract.BOUNTY -> {
                addEnemyWeight(weights, EnemyKind.LEECH, 6)
                addEnemyWeight(weights, EnemyKind.ARTILLERIST, 5)
                addEnemyWeight(weights, EnemyKind.SHIELDER, 4)
            }

            RunContract.CURSED -> {
                addEnemyWeight(weights, EnemyKind.SUMMONER, 8)
                addEnemyWeight(weights, EnemyKind.NECROMANCER, 8)
                addEnemyWeight(weights, EnemyKind.SAPPER, 6)
                addEnemyWeight(weights, EnemyKind.WRAITH, 5)
            }

            RunContract.STANDARD -> Unit
        }
    }

    private fun addEvolutionEnemyWeights(weights: MutableMap<EnemyKind, Int>, stage: Int) {
        if (stage <= 0) {
            return
        }
        val scaled = stage.coerceIn(0, 6)
        addEnemyWeight(weights, EnemyKind.BERSERKER, 2 + scaled * 2)
        addEnemyWeight(weights, EnemyKind.SHIELDER, 2 + scaled * 2)
        addEnemyWeight(weights, EnemyKind.LANCER, 2 + scaled * 2)
        if (scaled >= 2) {
            addEnemyWeight(weights, EnemyKind.JUGGERNAUT, 2 + scaled * 2)
            addEnemyWeight(weights, EnemyKind.SUMMONER, 2 + scaled * 2)
            addEnemyWeight(weights, EnemyKind.ARTILLERIST, 2 + scaled * 2)
        }
        if (scaled >= 3) {
            addEnemyWeight(weights, EnemyKind.GOLEM, 2 + scaled * 2)
            addEnemyWeight(weights, EnemyKind.SAPPER, 2 + scaled * 2)
            addEnemyWeight(weights, EnemyKind.STALKER, 2 + scaled * 2)
        }
        if (scaled >= 4) {
            addEnemyWeight(weights, EnemyKind.NECROMANCER, 3 + scaled * 3)
            addEnemyWeight(weights, EnemyKind.WRAITH, 2 + scaled * 2)
            addEnemyWeight(weights, EnemyKind.LEECH, 2 + scaled * 2)
        }
        if (scaled >= 5) {
            addEnemyWeight(weights, EnemyKind.SIEGE_BEAST, 2 + scaled * 3)
            addEnemyWeight(weights, EnemyKind.SAPPER, 4 + scaled * 2)
            addEnemyWeight(weights, EnemyKind.NECROMANCER, 4 + scaled * 2)
        }
    }

    private fun addDoctrineEnemyWeights(
        weights: MutableMap<EnemyKind, Int>,
        doctrine: EnemyEvolutionDoctrine,
        stage: Int
    ) {
        if (doctrine == EnemyEvolutionDoctrine.DORMANT || stage <= 0) {
            return
        }
        val scaled = stage.coerceIn(1, 6)
        when (doctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> {
                addEnemyWeight(weights, EnemyKind.RUNNER, 8 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.STALKER, 6 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.WRAITH, 5 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.BLINKER, 4 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.SWARMER, 4 + scaled)
            }

            EnemyEvolutionDoctrine.BULWARK_MATRIX -> {
                addEnemyWeight(weights, EnemyKind.TANK, 8 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.SHIELDER, 8 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.JUGGERNAUT, 6 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.GOLEM, 6 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.SIEGE_BEAST, 4 + scaled * 2)
            }

            EnemyEvolutionDoctrine.NECRO_SWARM -> {
                addEnemyWeight(weights, EnemyKind.SUMMONER, 8 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.NECROMANCER, 8 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.WRAITH, 6 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.LEECH, 6 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.SWARMER, 6 + scaled * 2)
            }

            EnemyEvolutionDoctrine.SIEGE_BATTERY -> {
                addEnemyWeight(weights, EnemyKind.ARTILLERIST, 8 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.SAPPER, 8 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.SIEGE_BEAST, 6 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.LANCER, 5 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.JUGGERNAUT, 4 + scaled)
            }

            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> {
                addEnemyWeight(weights, EnemyKind.BLINKER, 6 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.WRAITH, 6 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.NECROMANCER, 6 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.SAPPER, 6 + scaled * 2)
                addEnemyWeight(weights, EnemyKind.SIEGE_BEAST, 5 + scaled * 2)
            }

            EnemyEvolutionDoctrine.DORMANT -> Unit
        }
    }

    private fun addMapEventEnemyWeights(weights: MutableMap<EnemyKind, Int>) {
        val eventType = activeMapEvent?.type ?: return
        when (eventType) {
            MapEventType.MEADOW_HARVEST -> {
                addEnemyWeight(weights, EnemyKind.RUNNER, 12)
                addEnemyWeight(weights, EnemyKind.SWARMER, 12)
                addEnemyWeight(weights, EnemyKind.LEECH, 10)
                addEnemyWeight(weights, EnemyKind.BERSERKER, 7)
            }

            MapEventType.CRYSTAL_RESONANCE -> {
                addEnemyWeight(weights, EnemyKind.BLINKER, 14)
                addEnemyWeight(weights, EnemyKind.STALKER, 10)
                addEnemyWeight(weights, EnemyKind.WRAITH, 12)
                addEnemyWeight(weights, EnemyKind.ARTILLERIST, 10)
                addEnemyWeight(weights, EnemyKind.LANCER, 8)
            }

            MapEventType.ASHEN_OVERHEAT -> {
                addEnemyWeight(weights, EnemyKind.BERSERKER, 12)
                addEnemyWeight(weights, EnemyKind.JUGGERNAUT, 12)
                addEnemyWeight(weights, EnemyKind.SAPPER, 12)
                addEnemyWeight(weights, EnemyKind.TANK, 8)
            }

            MapEventType.FROST_WHITEOUT -> {
                addEnemyWeight(weights, EnemyKind.SHIELDER, 14)
                addEnemyWeight(weights, EnemyKind.TANK, 10)
                addEnemyWeight(weights, EnemyKind.GOLEM, 12)
                addEnemyWeight(weights, EnemyKind.LANCER, 8)
            }

            MapEventType.VOID_CONVERGENCE -> {
                addEnemyWeight(weights, EnemyKind.SUMMONER, 14)
                addEnemyWeight(weights, EnemyKind.WRAITH, 10)
                addEnemyWeight(weights, EnemyKind.NECROMANCER, 12)
                addEnemyWeight(weights, EnemyKind.ARTILLERIST, 8)
            }

            MapEventType.TIDAL_SURGE -> {
                addEnemyWeight(weights, EnemyKind.LEECH, 14)
                addEnemyWeight(weights, EnemyKind.LANCER, 10)
                addEnemyWeight(weights, EnemyKind.SWARMER, 10)
                addEnemyWeight(weights, EnemyKind.SUMMONER, 8)
            }

            MapEventType.SKY_GALE -> {
                addEnemyWeight(weights, EnemyKind.RUNNER, 12)
                addEnemyWeight(weights, EnemyKind.STRAFER, 12)
                addEnemyWeight(weights, EnemyKind.BLINKER, 12)
                addEnemyWeight(weights, EnemyKind.ARTILLERIST, 8)
            }

            MapEventType.FORGE_MELTDOWN -> {
                addEnemyWeight(weights, EnemyKind.SAPPER, 14)
                addEnemyWeight(weights, EnemyKind.SIEGE_BEAST, 10)
                addEnemyWeight(weights, EnemyKind.JUGGERNAUT, 12)
                addEnemyWeight(weights, EnemyKind.GOLEM, 12)
                addEnemyWeight(weights, EnemyKind.BERSERKER, 8)
            }
        }
    }

    private fun rollMapEventSurgeKind(): EnemyKind? {
        val eventType = activeMapEvent?.type ?: return null
        val pool = when (eventType) {
            MapEventType.MEADOW_HARVEST ->
                listOf(EnemyKind.RUNNER, EnemyKind.SWARMER, EnemyKind.LEECH, EnemyKind.BERSERKER)

            MapEventType.CRYSTAL_RESONANCE ->
                listOf(EnemyKind.BLINKER, EnemyKind.STALKER, EnemyKind.WRAITH, EnemyKind.ARTILLERIST)

            MapEventType.ASHEN_OVERHEAT ->
                listOf(EnemyKind.BERSERKER, EnemyKind.JUGGERNAUT, EnemyKind.SAPPER, EnemyKind.TANK)

            MapEventType.FROST_WHITEOUT ->
                listOf(EnemyKind.SHIELDER, EnemyKind.TANK, EnemyKind.GOLEM, EnemyKind.LANCER)

            MapEventType.VOID_CONVERGENCE ->
                listOf(EnemyKind.SUMMONER, EnemyKind.WRAITH, EnemyKind.NECROMANCER, EnemyKind.ARTILLERIST)

            MapEventType.TIDAL_SURGE ->
                listOf(EnemyKind.LEECH, EnemyKind.LANCER, EnemyKind.SWARMER, EnemyKind.SUMMONER)

            MapEventType.SKY_GALE ->
                listOf(EnemyKind.RUNNER, EnemyKind.STRAFER, EnemyKind.BLINKER, EnemyKind.ARTILLERIST)

            MapEventType.FORGE_MELTDOWN ->
                listOf(EnemyKind.SAPPER, EnemyKind.SIEGE_BEAST, EnemyKind.JUGGERNAUT, EnemyKind.GOLEM)
        }
        val gated = pool.map { enforceEnemyFamilyGate(it) }.filter { isEnemyFamilyUnlocked(it) }
        if (gated.isEmpty()) {
            return null
        }
        return gated[random.nextInt(gated.size)]
    }

    private fun rollWeightedEnemyKind(weights: Map<EnemyKind, Int>): EnemyKind {
        if (weights.isEmpty()) {
            return EnemyKind.GRUNT
        }
        val total = weights.values.sum().coerceAtLeast(1)
        var ticket = random.nextInt(total)
        for ((kind, weight) in weights) {
            ticket -= weight
            if (ticket < 0) {
                return kind
            }
        }
        return weights.keys.first()
    }

    private fun rollEnemyKind(): EnemyKind {
        val weights = linkedMapOf<EnemyKind, Int>()
        val lateWaveBoost = (wave / 10).coerceAtMost(8)
        val threatTier = waveThreatTier()
        val evolutionStage = waveEvolutionStage()

        addEnemyWeight(weights, EnemyKind.GRUNT, 34)
        addEnemyWeight(weights, EnemyKind.RUNNER, 12 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.SWARMER, 12 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.TANK, 12 + lateWaveBoost / 2)
        addEnemyWeight(weights, EnemyKind.STRAFER, 10 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.BERSERKER, 9 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.SHIELDER, 8 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.LANCER, 7 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.SUMMONER, 6 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.BLINKER, 7 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.WRAITH, 6 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.LEECH, 6 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.JUGGERNAUT, 5 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.NECROMANCER, 4 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.ARTILLERIST, 4 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.GOLEM, 3 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.SAPPER, 2 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.STALKER, 2 + lateWaveBoost)
        addEnemyWeight(weights, EnemyKind.SIEGE_BEAST, 1 + lateWaveBoost / 2)
        if (threatTier >= 1) {
            addEnemyWeight(weights, EnemyKind.SHIELDER, 4 + threatTier * 2)
            addEnemyWeight(weights, EnemyKind.LANCER, 4 + threatTier * 2)
            addEnemyWeight(weights, EnemyKind.BLINKER, 3 + threatTier * 2)
        }
        if (threatTier >= 2) {
            addEnemyWeight(weights, EnemyKind.JUGGERNAUT, 4 + threatTier * 3)
            addEnemyWeight(weights, EnemyKind.ARTILLERIST, 4 + threatTier * 2)
            addEnemyWeight(weights, EnemyKind.GOLEM, 3 + threatTier * 2)
        }
        if (threatTier >= 3) {
            addEnemyWeight(weights, EnemyKind.NECROMANCER, 4 + threatTier * 3)
            addEnemyWeight(weights, EnemyKind.SAPPER, 5 + threatTier * 3)
            addEnemyWeight(weights, EnemyKind.SUMMONER, 3 + threatTier * 2)
            addEnemyWeight(weights, EnemyKind.STALKER, 4 + threatTier * 2)
            addEnemyWeight(weights, EnemyKind.SIEGE_BEAST, 3 + threatTier * 2)
        }

        addMapBiomeEnemyWeights(weights)
        addContractEnemyWeights(weights)
        addEvolutionEnemyWeights(weights, evolutionStage)
        addDoctrineEnemyWeights(weights, activeEvolutionDoctrine, evolutionStage)
        addMapEventEnemyWeights(weights)

        val picked = rollWeightedEnemyKind(weights)
        return enforceEnemyFamilyGate(picked)
    }

    private fun chapterEnemyGateLevel(): Int {
        return when {
            storyProgressTier >= 6 -> 4
            storyProgressTier >= 4 -> 3
            storyProgressTier >= 2 -> 2
            storyProgressTier >= 1 -> 1
            else -> 0
        }
    }

    private fun isEnemyFamilyUnlocked(kind: EnemyKind): Boolean {
        val gate = chapterEnemyGateLevel()
        return when (kind) {
            EnemyKind.GRUNT,
            EnemyKind.RUNNER,
            EnemyKind.TANK,
            EnemyKind.STRAFER,
            EnemyKind.BERSERKER,
            EnemyKind.SWARMER -> true

            EnemyKind.SHIELDER,
            EnemyKind.LANCER -> gate >= 1

            EnemyKind.BLINKER,
            EnemyKind.WRAITH,
            EnemyKind.LEECH -> gate >= 2

            EnemyKind.SUMMONER,
            EnemyKind.JUGGERNAUT,
            EnemyKind.ARTILLERIST,
            EnemyKind.STALKER -> gate >= 3

            EnemyKind.NECROMANCER,
            EnemyKind.GOLEM,
            EnemyKind.SAPPER,
            EnemyKind.SIEGE_BEAST -> gate >= 4
        }
    }

    private fun fallbackEnemyForLockedFamily(kind: EnemyKind): EnemyKind {
        return when (kind) {
            EnemyKind.SHIELDER,
            EnemyKind.LANCER -> EnemyKind.BERSERKER

            EnemyKind.BLINKER,
            EnemyKind.WRAITH,
            EnemyKind.LEECH -> EnemyKind.STRAFER

            EnemyKind.SUMMONER,
            EnemyKind.JUGGERNAUT,
            EnemyKind.ARTILLERIST -> EnemyKind.TANK

            EnemyKind.STALKER -> EnemyKind.BLINKER

            EnemyKind.NECROMANCER,
            EnemyKind.GOLEM,
            EnemyKind.SAPPER,
            EnemyKind.SIEGE_BEAST -> EnemyKind.JUGGERNAUT

            else -> kind
        }
    }

    private fun enforceEnemyFamilyGate(kind: EnemyKind): EnemyKind {
        if (isEnemyFamilyUnlocked(kind)) {
            return kind
        }
        val fallback = fallbackEnemyForLockedFamily(kind)
        return if (isEnemyFamilyUnlocked(fallback)) fallback else EnemyKind.GRUNT
    }

    private fun isPredatorDoctrineFamily(kind: EnemyKind): Boolean {
        return when (kind) {
            EnemyKind.RUNNER,
            EnemyKind.STRAFER,
            EnemyKind.BLINKER,
            EnemyKind.WRAITH,
            EnemyKind.SWARMER,
            EnemyKind.LEECH,
            EnemyKind.STALKER,
            EnemyKind.LANCER -> true

            else -> false
        }
    }

    private fun isBulwarkDoctrineFamily(kind: EnemyKind): Boolean {
        return when (kind) {
            EnemyKind.TANK,
            EnemyKind.SHIELDER,
            EnemyKind.JUGGERNAUT,
            EnemyKind.GOLEM,
            EnemyKind.SIEGE_BEAST -> true

            else -> false
        }
    }

    private fun isNecroDoctrineFamily(kind: EnemyKind): Boolean {
        return when (kind) {
            EnemyKind.SUMMONER,
            EnemyKind.NECROMANCER,
            EnemyKind.WRAITH,
            EnemyKind.SWARMER,
            EnemyKind.LEECH -> true

            else -> false
        }
    }

    private fun isSiegeDoctrineFamily(kind: EnemyKind): Boolean {
        return when (kind) {
            EnemyKind.ARTILLERIST,
            EnemyKind.SAPPER,
            EnemyKind.SIEGE_BEAST,
            EnemyKind.JUGGERNAUT,
            EnemyKind.LANCER,
            EnemyKind.STRAFER -> true

            else -> false
        }
    }

    private fun rollEnemyAffix(isElite: Boolean, isBoss: Boolean): EnemyAffix? {
        var chance = when {
            isBoss -> 0.95f
            isElite -> 0.70f
            wave >= 20 -> 0.44f
            wave >= 12 -> 0.30f
            wave >= 8 -> 0.18f
            else -> 0f
        }
        val tierBonus = when {
            isBoss -> 0f
            isElite -> waveThreatTier() * 0.04f
            else -> waveThreatTier() * 0.06f
        }
        val evolutionBonus = when {
            isBoss -> 0f
            isElite -> waveEvolutionStage() * 0.03f
            else -> waveEvolutionStage() * 0.04f
        }
        val doctrineBonus = when {
            isBoss -> 0f
            activeEvolutionDoctrine == EnemyEvolutionDoctrine.PREDATOR_PACK -> if (isElite) 0.05f else 0.08f
            activeEvolutionDoctrine == EnemyEvolutionDoctrine.BULWARK_MATRIX -> if (isElite) 0.03f else 0.06f
            activeEvolutionDoctrine == EnemyEvolutionDoctrine.NECRO_SWARM -> if (isElite) 0.04f else 0.07f
            activeEvolutionDoctrine == EnemyEvolutionDoctrine.SIEGE_BATTERY -> if (isElite) 0.05f else 0.07f
            activeEvolutionDoctrine == EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> if (isElite) 0.07f else 0.10f
            else -> 0f
        }
        chance += tierBonus + evolutionBonus + doctrineBonus
        if (activeMapEvent != null) {
            val eventBonus = when (activeMapEvent?.type) {
                MapEventType.ASHEN_OVERHEAT,
                MapEventType.FORGE_MELTDOWN -> 0.14f

                MapEventType.VOID_CONVERGENCE,
                MapEventType.CRYSTAL_RESONANCE,
                MapEventType.SKY_GALE -> 0.12f

                MapEventType.MEADOW_HARVEST,
                MapEventType.FROST_WHITEOUT,
                MapEventType.TIDAL_SURGE -> 0.08f

                null -> 0f
            }
            chance = (chance + eventBonus).coerceAtMost(0.95f)
        }
        chance = chance.coerceAtMost(0.95f)
        if (chance <= 0f || random.nextFloat() > chance) {
            return null
        }

        return when (random.nextInt(6)) {
            0 -> EnemyAffix.FAST
            1 -> EnemyAffix.ARMORED
            2 -> EnemyAffix.REGENERATING
            3 -> EnemyAffix.SPLITTER
            else -> EnemyAffix.VOLATILE
        }
    }

    private fun spawnWorldPickupIfNeeded() {
        val pickupCap = (if (luck >= 8) 5 else 4) + if (activeRunTwist == RunTwist.RELIC_WEATHER) 1 else 0
        if (pickupSpawnCooldown > 0f || worldPickups.size >= pickupCap) {
            return
        }

        val spawn = randomPickupSpawn() ?: run {
            pickupSpawnCooldown = 4f
            return
        }

        val roll = random.nextInt(100)
        val type = when {
            roll < 32 -> PickupType.COIN
            roll < 56 -> PickupType.MAGNET
            roll < 76 -> PickupType.HEAL
            roll < 90 -> PickupType.NOVA_RELIC
            else -> PickupType.FURY
        }

        val rarity = rollPickupRarity()
        worldPickups.add(WorldPickup(spawn.first, spawn.second, type, rarity))
        val baseCooldown = random.nextFloat() * 6f + 8f
        val luckReduction = (1f - luck * 0.015f).coerceAtLeast(0.65f)
        pickupSpawnCooldown =
            (baseCooldown * luckReduction) /
                (selectedRunContract.pickupSpawnMultiplier * mapPickupMultiplier * weeklyPickupMultiplier)
                    .coerceAtLeast(0.55f)
    }

    private fun rollPickupRarity(): PickupRarity {
        val effectiveLuck = (effectiveLuckScore() + wave / 3).coerceIn(-25, 95)
        val commonThreshold = (70 - effectiveLuck).coerceIn(25, 84)
        val rareThreshold = (94 - effectiveLuck / 2).coerceIn(56, 95)
        val roll = random.nextInt(100)
        return when {
            roll < commonThreshold -> PickupRarity.COMMON
            roll < rareThreshold -> PickupRarity.RARE
            else -> PickupRarity.EPIC
        }
    }

    private fun randomPickupSpawn(): Pair<Float, Float>? {
        repeat(16) {
            val x = random.nextFloat() * (WORLD_WIDTH - 2f) + 1f
            val y = random.nextFloat() * (WORLD_HEIGHT - 2f) + 1f
            val farEnoughFromPlayer = distance(x, y, playerX, playerY) > 5f
            val farEnoughFromPickups = worldPickups.none { distance(x, y, it.x, it.y) < 2.5f }
            val clearOfObstacles = !collidesObstacle(x, y, PICKUP_RADIUS + 0.2f)
            if (farEnoughFromPlayer && farEnoughFromPickups && clearOfObstacles) {
                return x to y
            }
        }
        return null
    }

    private fun updateRelicConvoys(deltaTime: Float) {
        if (wave < 4 || isGameOver) {
            return
        }
        if (relicConvoyClaimWindow > 0f) {
            relicConvoyClaimWindow = (relicConvoyClaimWindow - deltaTime).coerceAtLeast(0f)
            if (relicConvoyClaimWindow <= 0f) {
                relicConvoyClaimed = false
            }
        }
        relicConvoyCooldown -= deltaTime
        val pickupCap = if (luck >= 8) 7 else 6
        if (relicConvoyCooldown <= 0f && worldPickups.size <= pickupCap) {
            val success = spawnRelicConvoy()
            if (!success) {
                relicConvoyCooldown = 6f
            }
        }
    }

    private fun relicConvoyLootTable(): List<PickupType> {
        return when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> listOf(PickupType.COIN, PickupType.HEAL, PickupType.MAGNET)
            MapTheme.CRYSTAL_CAVE -> listOf(PickupType.MAGNET, PickupType.COIN, PickupType.NOVA_RELIC)
            MapTheme.ASHEN_WASTELAND -> listOf(PickupType.FURY, PickupType.COIN, PickupType.NOVA_RELIC)
            MapTheme.FROST_GARDEN -> listOf(PickupType.HEAL, PickupType.MAGNET, PickupType.FURY)
            MapTheme.VOID_ARCHIVE -> listOf(PickupType.NOVA_RELIC, PickupType.MAGNET, PickupType.FURY)
            MapTheme.SUNKEN_TEMPLE -> listOf(PickupType.HEAL, PickupType.FURY, PickupType.COIN)
            MapTheme.SKY_CITADEL -> listOf(PickupType.MAGNET, PickupType.COIN, PickupType.FURY)
            MapTheme.ABYSS_FORGE -> listOf(PickupType.NOVA_RELIC, PickupType.FURY, PickupType.COIN)
        }
    }

    private fun spawnRelicConvoy(): Boolean {
        val center = randomPickupSpawn() ?: return false
        val lootTable = relicConvoyLootTable()
        val convoyStrength = when {
            wave >= 64 -> 8
            wave >= 42 -> 7
            wave >= 24 -> 6
            else -> 5
        }
        var spawned = 0
        repeat(convoyStrength) { index ->
            val angle = index * (360f / convoyStrength) + random.nextFloat() * 26f
            val dir = directionFromAngle(angle)
            val radius = 0.8f + random.nextFloat() * 1.5f
            val px = (center.first + dir.first * radius).coerceIn(1f, WORLD_WIDTH - 1f)
            val py = (center.second + dir.second * radius).coerceIn(1f, WORLD_HEIGHT - 1f)
            val type = lootTable[random.nextInt(lootTable.size)]
            val rarity = when {
                index == 0 -> PickupRarity.EPIC
                random.nextFloat() < 0.62f -> PickupRarity.RARE
                else -> PickupRarity.COMMON
            }
            if (spawnWorldPickupNear(px, py, type, rarity, fromRelicConvoy = true)) {
                spawned += 1
            }
        }
        if (spawned <= 0) {
            return false
        }

        val guardCount = when {
            wave >= 58 -> 5
            wave >= 30 -> 4
            else -> 3
        }
        repeat(guardCount) {
            val guardKind = when (random.nextInt(7)) {
                0 -> EnemyKind.SWARMER
                1 -> EnemyKind.RUNNER
                2 -> EnemyKind.LEECH
                3 -> EnemyKind.ARTILLERIST
                4 -> EnemyKind.SAPPER
                5 -> EnemyKind.STALKER
                else -> EnemyKind.BERSERKER
            }
            val guard = spawnSummonedMinion(center.first, center.second, guardKind) ?: return@repeat
            val tuned = if (wave >= 22 && random.nextFloat() < 0.34f) {
                val upgradedHp = (guard.hp * 1.30f).toInt().coerceAtLeast(guard.hp + 2)
                guard.copy(
                    hp = upgradedHp,
                    maxHp = upgradedHp,
                    gemValue = (guard.gemValue + 1).coerceAtLeast(2),
                    isElite = true,
                    affix = rollEnemyAffix(isElite = true, isBoss = false)
                )
            } else {
                guard
            }
            enemies.add(tuned)
            runDiscoveredEnemies.add(tuned.kind)
        }

        runRelicConvoysTriggered += 1
        relicConvoyClaimWindow = 18f + min(8f, wave * 0.05f)
        relicConvoyClaimed = false
        scheduleNextRelicConvoy(initial = false)
        val convoyTag = when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> "Meadow convoy"
            MapTheme.CRYSTAL_CAVE -> "Crystal convoy"
            MapTheme.ASHEN_WASTELAND -> "Ash convoy"
            MapTheme.FROST_GARDEN -> "Frost convoy"
            MapTheme.VOID_ARCHIVE -> "Archive convoy"
            MapTheme.SUNKEN_TEMPLE -> "Temple convoy"
            MapTheme.SKY_CITADEL -> "Citadel convoy"
            MapTheme.ABYSS_FORGE -> "Forge convoy"
        }
        latestEvent = "$convoyTag deployed with $spawned relic drops."
        pushRunBanner("Relic Convoy Deployed", duration = 2.6f)
        return true
    }

    private fun fireWeaponsIfNeeded() {
        val direction = resolveAimDirection()
        val aimTarget = resolveAimTarget(direction.first, direction.second)

        val furyRateBoost = if (furyTimer > 0f) 1.55f + (furyPower - 1f) * 0.2f else 1f
        val rateMultiplier = fireRateMultiplier * furyRateBoost * runtimeFireRateMultiplier()
        val furyDamageBonus = if (furyTimer > 0f) {
            1 + ((furyPower - 1f) * 2.2f).toInt().coerceAtLeast(0)
        } else {
            0
        }
        val globalIntensityBoost = if (furyTimer > 0f) furyPower else 1f

        if (boltLevel > 0 && boltCooldown <= 0f) {
            val config = boltConfig()
            spawnProjectileFan(
                originX = playerX,
                originY = playerY,
                baseDirX = direction.first,
                baseDirY = direction.second,
                count = config.count,
                spreadDegrees = config.spread,
                speed = config.speed,
                ttl = config.ttl,
                damage = config.damage + furyDamageBonus,
                pierce = config.pierce,
                style = ShotStyle.BOLT,
                intensity = (1f + boltLevel * 0.10f + if (boltEvolved) 0.25f else 0f) * globalIntensityBoost
            )
            boltCooldown = config.cooldown / rateMultiplier
        }

        if (spreadLevel > 0 && spreadCooldown <= 0f) {
            val config = spreadConfig()
            spawnProjectileFan(
                originX = playerX,
                originY = playerY,
                baseDirX = direction.first,
                baseDirY = direction.second,
                count = config.count,
                spreadDegrees = config.spread,
                speed = config.speed,
                ttl = config.ttl,
                damage = config.damage + furyDamageBonus,
                pierce = config.pierce,
                style = ShotStyle.SPREAD,
                intensity = (1f + spreadLevel * 0.10f + if (spreadEvolved) 0.30f else 0f) * globalIntensityBoost
            )
            spreadCooldown = config.cooldown / rateMultiplier
        }

        if (prismLevel > 0 && prismCooldown <= 0f) {
            val config = prismConfig()
            prismRotation += if (prismEvolved) 36f else 24f
            spawnRadialProjectiles(
                originX = playerX,
                originY = playerY,
                count = config.count,
                startAngle = prismRotation,
                speed = config.speed,
                ttl = config.ttl,
                damage = config.damage + furyDamageBonus,
                pierce = config.pierce,
                style = ShotStyle.PRISM,
                intensity = (1f + prismLevel * 0.10f + if (prismEvolved) 0.35f else 0f) * globalIntensityBoost
            )
            prismCooldown = config.cooldown / rateMultiplier
            latestEvent = if (prismEvolved) "Spectrum ring fired." else latestEvent
        }

        if (cometLevel > 0 && cometCooldown <= 0f) {
            val config = cometConfig()
            val cometIntensity =
                (1f + cometLevel * 0.12f + if (cometEvolved) 0.4f else 0f) * globalIntensityBoost
            triggerCometStrike(
                centerX = aimTarget.first,
                centerY = aimTarget.second,
                impactDamage = config.impactDamage + furyDamageBonus,
                radius = config.radius,
                shardCount = config.shardCount,
                shardDamage = config.shardDamage + furyDamageBonus,
                intensity = cometIntensity
            )
            cometCooldown = config.cooldown / rateMultiplier
            latestEvent = if (cometEvolved) "Starfall detonated." else "Comet impact."
        }
    }

    private fun resolveAimDirection(): Pair<Float, Float> {
        if (manualAimActive) {
            return aimX to aimY
        }

        val nearest = nearestEnemyTo(playerX, playerY, radius = 20f)
        if (nearest != null) {
            val dx = nearest.x - playerX
            val dy = nearest.y - playerY
            val length = hypot(dx.toDouble(), dy.toDouble()).toFloat().coerceAtLeast(0.001f)
            return dx / length to dy / length
        }

        return aimX to aimY
    }

    private fun resolveAimTarget(dirX: Float, dirY: Float): Pair<Float, Float> {
        val nearest = nearestEnemyTo(playerX, playerY, radius = 20f)
        return if (nearest != null && !manualAimActive) {
            nearest.x to nearest.y
        } else {
            val distance = if (cometEvolved) 10f else 8f
            val targetX = (playerX + dirX * distance).coerceIn(1f, WORLD_WIDTH - 1f)
            val targetY = (playerY + dirY * distance).coerceIn(1f, WORLD_HEIGHT - 1f)
            targetX to targetY
        }
    }

    private fun spawnProjectileFan(
        originX: Float,
        originY: Float,
        baseDirX: Float,
        baseDirY: Float,
        count: Int,
        spreadDegrees: Float,
        speed: Float,
        ttl: Float,
        damage: Int,
        pierce: Int,
        style: ShotStyle,
        intensity: Float
    ) {
        val half = (count - 1) / 2f
        val step = if (count > 1) spreadDegrees / (count - 1) else 0f

        for (i in 0 until count) {
            val offset = (i - half) * step
            val rotated = rotate(baseDirX, baseDirY, offset)
            projectiles.add(
                Projectile(
                    x = originX,
                    y = originY,
                    vx = rotated.first * speed,
                    vy = rotated.second * speed,
                    ttl = ttl,
                    damage = scaledOutgoingDamage(damage + projectileDamageBonus),
                    remainingPierce = pierce,
                    style = style,
                    intensity = intensity
                )
            )
        }

        val flashDistance = (1f + count * 0.16f).coerceAtMost(3.2f)
        beamEffects.add(
            BeamFx(
                x1 = originX,
                y1 = originY,
                x2 = originX + baseDirX * flashDistance,
                y2 = originY + baseDirY * flashDistance,
                ttl = 0.08f + intensity * 0.02f,
                style = style,
                intensity = intensity
            )
        )
    }

    private fun spawnRadialProjectiles(
        originX: Float,
        originY: Float,
        count: Int,
        startAngle: Float,
        speed: Float,
        ttl: Float,
        damage: Int,
        pierce: Int,
        style: ShotStyle,
        intensity: Float
    ) {
        val step = 360f / count.toFloat()
        for (i in 0 until count) {
            val angle = startAngle + i * step
            val dir = directionFromAngle(angle)
            projectiles.add(
                Projectile(
                    x = originX,
                    y = originY,
                    vx = dir.first * speed,
                    vy = dir.second * speed,
                    ttl = ttl,
                    damage = scaledOutgoingDamage(damage + projectileDamageBonus),
                    remainingPierce = pierce,
                    style = style,
                    intensity = intensity
                )
            )
        }

        val crossLength = (1.6f + intensity * 0.35f).coerceAtMost(3.4f)
        beamEffects.add(
            BeamFx(
                x1 = originX - crossLength,
                y1 = originY,
                x2 = originX + crossLength,
                y2 = originY,
                ttl = 0.09f + intensity * 0.02f,
                style = style,
                intensity = intensity
            )
        )
        beamEffects.add(
            BeamFx(
                x1 = originX,
                y1 = originY - crossLength,
                x2 = originX,
                y2 = originY + crossLength,
                ttl = 0.09f + intensity * 0.02f,
                style = style,
                intensity = intensity
            )
        )
    }

    private fun triggerCometStrike(
        centerX: Float,
        centerY: Float,
        impactDamage: Int,
        radius: Float,
        shardCount: Int,
        shardDamage: Int,
        intensity: Float
    ) {
        beamEffects.add(
            BeamFx(
                centerX - radius,
                centerY,
                centerX + radius,
                centerY,
                0.16f + intensity * 0.03f,
                ShotStyle.NOVA,
                intensity
            )
        )
        beamEffects.add(
            BeamFx(
                centerX,
                centerY - radius,
                centerX,
                centerY + radius,
                0.16f + intensity * 0.03f,
                ShotStyle.NOVA,
                intensity
            )
        )

        var enemyIndex = enemies.lastIndex
        while (enemyIndex >= 0) {
            val enemy = enemies[enemyIndex]
            if (distance(centerX, centerY, enemy.x, enemy.y) <= radius + ENEMY_RADIUS) {
                var appliedDamage = scaledOutgoingDamage(impactDamage).toFloat()
                if (isCriticalHit()) {
                    appliedDamage *= criticalDamageMultiplier()
                }
                if (enemy.affix == EnemyAffix.ARMORED) {
                    appliedDamage *= 0.76f
                }
                if (enemy.kind == EnemyKind.JUGGERNAUT || enemy.kind == EnemyKind.GOLEM) {
                    appliedDamage *= 0.84f
                }
                if (enemy.isBoss) {
                    appliedDamage *= 0.80f
                }
                val finalDamage = appliedDamage.toInt().coerceAtLeast(1)
                enemy.hp -= finalDamage
                onPlayerDealtDamage(finalDamage)
                if (enemy.hp > 0 && maybeExecuteEnemy(enemy)) {
                    enemy.hp = 0
                }
                if (enemy.hp <= 0) {
                    killEnemy(enemyIndex)
                }
            }
            enemyIndex -= 1
        }

        spawnRadialProjectiles(
            originX = centerX,
            originY = centerY,
            count = shardCount,
            startAngle = random.nextFloat() * 360f,
            speed = if (cometEvolved) 12.8f else 11.4f,
            ttl = if (cometEvolved) 0.95f else 0.82f,
            damage = shardDamage,
            pierce = if (cometEvolved) 1 else 0,
            style = ShotStyle.NOVA,
            intensity = intensity
        )
    }

    private fun updateProjectiles(deltaTime: Float) {
        var projectileIndex = projectiles.lastIndex
        while (projectileIndex >= 0) {
            val projectile = projectiles[projectileIndex]
            projectile.x += projectile.vx * deltaTime
            projectile.y += projectile.vy * deltaTime
            projectile.ttl -= deltaTime

            var shouldRemove = projectile.ttl <= 0f ||
                projectile.x < 0f || projectile.x > WORLD_WIDTH ||
                projectile.y < 0f || projectile.y > WORLD_HEIGHT

            var enemyIndex = enemies.lastIndex
            while (enemyIndex >= 0 && !shouldRemove) {
                val enemy = enemies[enemyIndex]
                if (distance(projectile.x, projectile.y, enemy.x, enemy.y) <= PROJECTILE_RADIUS + ENEMY_RADIUS) {
                    var appliedDamage = projectile.damage.toFloat()
                    val wasCritical = isCriticalHit()
                    if (wasCritical) {
                        appliedDamage *= criticalDamageMultiplier()
                    }
                    if (enemy.kind == EnemyKind.SHIELDER || enemy.kind == EnemyKind.WRAITH) {
                        appliedDamage *= 0.72f
                    }
                    if (enemy.kind == EnemyKind.JUGGERNAUT || enemy.kind == EnemyKind.GOLEM) {
                        appliedDamage *= 0.84f
                    }
                    when (enemy.affix) {
                        EnemyAffix.ARMORED -> appliedDamage *= 0.68f
                        EnemyAffix.FAST,
                        EnemyAffix.REGENERATING,
                        EnemyAffix.SPLITTER,
                        EnemyAffix.VOLATILE,
                        null -> {}
                    }
                    if (enemy.isBoss) {
                        appliedDamage *= 0.80f
                    }

                    val finalDamage = appliedDamage.toInt().coerceAtLeast(1)
                    enemy.hp -= finalDamage
                    onPlayerDealtDamage(finalDamage)
                    if (enemy.hp > 0 && maybeExecuteEnemy(enemy)) {
                        enemy.hp = 0
                    }
                    if (enemy.hp <= 0) {
                        killEnemy(enemyIndex)
                        if (wasCritical && random.nextFloat() < 0.08f) {
                            latestEvent = "Critical takedown."
                        }
                    }

                    if (projectile.remainingPierce <= 0) {
                        shouldRemove = true
                    } else {
                        projectile.remainingPierce -= 1
                    }
                }
                enemyIndex -= 1
            }

            if (shouldRemove) {
                projectiles.removeAt(projectileIndex)
            }

            projectileIndex -= 1
        }
    }

    private fun updateAuraDamage() {
        if (auraLevel <= 0 || auraTickCooldown > 0f) {
            return
        }

        val radius = 1.6f + auraLevel * 0.35f + if (auraEvolved) 1.1f else 0f
        val damage = scaledOutgoingDamage(
            1 +
                auraLevel / 2 +
                (if (auraEvolved) 2 else 0) +
                projectileDamageBonus / 2 +
                (if (furyTimer > 0f) (1 + (furyPower - 1f).toInt()) else 0)
        )

        var hitAny = false
        var enemyIndex = enemies.lastIndex
        while (enemyIndex >= 0) {
            val enemy = enemies[enemyIndex]
            if (distance(playerX, playerY, enemy.x, enemy.y) <= radius + ENEMY_RADIUS) {
                var appliedDamage = damage.toFloat()
                val wasCritical = isCriticalHit()
                if (wasCritical) {
                    appliedDamage *= (1.18f + critDamageBonus * 0.64f)
                }
                if (enemy.kind == EnemyKind.JUGGERNAUT || enemy.kind == EnemyKind.GOLEM) {
                    appliedDamage *= 0.78f
                }
                if (enemy.affix == EnemyAffix.ARMORED) {
                    appliedDamage *= 0.75f
                }
                if (enemy.isBoss) {
                    appliedDamage *= 0.82f
                }
                val finalDamage = appliedDamage.toInt().coerceAtLeast(1)
                enemy.hp -= finalDamage
                onPlayerDealtDamage((finalDamage * 0.45f).toInt().coerceAtLeast(1))
                if (
                    enemy.hp > 0 &&
                    !enemy.isBoss &&
                    enemy.hp <= enemy.maxHp * (0.14f + luck * 0.006f) &&
                    random.nextFloat() < executeChance * 0.45f
                ) {
                    enemy.hp = 0
                }
                hitAny = true
                if (enemy.hp <= 0) {
                    killEnemy(enemyIndex)
                    if (wasCritical && random.nextFloat() < 0.08f) {
                        latestEvent = "Aura critical pulse shattered foes."
                    }
                }
            }
            enemyIndex -= 1
        }

        if (hitAny) {
            val auraIntensity = (1f + auraLevel * 0.08f + if (auraEvolved) 0.35f else 0f) *
                if (furyTimer > 0f) furyPower else 1f
            val burstLength = radius * 0.75f
            val axis = arrayOf(0f, 90f, 180f, 270f)
            for (angle in axis) {
                val dir = directionFromAngle(angle)
                beamEffects.add(
                    BeamFx(
                        x1 = playerX,
                        y1 = playerY,
                        x2 = playerX + dir.first * burstLength,
                        y2 = playerY + dir.second * burstLength,
                        ttl = 0.12f + auraIntensity * 0.02f,
                        style = ShotStyle.PRISM,
                        intensity = auraIntensity
                    )
                )
            }
            latestEvent = if (auraEvolved) "Inferno aura burns the swarm." else "Aura pulses."
        }

        val rateMultiplier = fireRateMultiplier * if (furyTimer > 0f) (1.55f + (furyPower - 1f) * 0.2f) else 1f
        auraTickCooldown = ((0.9f - auraLevel * 0.07f) / (rateMultiplier * runtimeFireRateMultiplier()))
            .coerceAtLeast(if (auraEvolved) 0.26f else 0.34f)
    }

    private fun enemyHazardModifiers(enemy: Enemy, deltaTime: Float): Pair<Float, Float> {
        if (mapHazardZones.isEmpty()) {
            return 1f to 1f
        }
        val activeHazards = hazardsAt(enemy.x, enemy.y, ENEMY_RADIUS * 0.55f)
        if (activeHazards.isEmpty()) {
            return 1f to 1f
        }

        var speedMultiplier = 1f
        var contactMultiplier = 1f
        for (hazard in activeHazards) {
            when (hazard.type) {
                HazardType.BLOOM_FIELD -> {
                    speedMultiplier *= 0.93f
                    if (enemy.kind == EnemyKind.LEECH || enemy.kind == EnemyKind.NECROMANCER) {
                        contactMultiplier *= 1.08f
                    } else {
                        contactMultiplier *= 0.95f
                    }
                }

                HazardType.SHARD_STORM -> {
                    speedMultiplier *= 0.90f
                    contactMultiplier *= 0.92f
                    if (random.nextFloat() < deltaTime * 0.34f) {
                        beamEffects.add(
                            BeamFx(
                                x1 = enemy.x,
                                y1 = enemy.y,
                                x2 = (enemy.x + random.nextFloat() * 1.6f - 0.8f).coerceIn(0.5f, WORLD_WIDTH - 0.5f),
                                y2 = (enemy.y + random.nextFloat() * 1.6f - 0.8f).coerceIn(0.5f, WORLD_HEIGHT - 0.5f),
                                ttl = 0.06f,
                                style = ShotStyle.PRISM,
                                intensity = 0.56f
                            )
                        )
                    }
                }

                HazardType.EMBER_VENT -> {
                    speedMultiplier *= 0.96f
                    contactMultiplier *= 1.13f
                    if (!enemy.isBoss && enemy.hp > 1 && random.nextFloat() < deltaTime * 1.8f) {
                        enemy.hp = (enemy.hp - 1).coerceAtLeast(1)
                    }
                }

                HazardType.FROST_PATCH -> {
                    speedMultiplier *= 0.74f
                    contactMultiplier *= 0.90f
                }

                HazardType.VOID_RIFT -> {
                    speedMultiplier *= 1.10f
                    contactMultiplier *= 1.12f
                }

                HazardType.TIDAL_STREAM -> {
                    speedMultiplier *= if (
                        enemy.kind == EnemyKind.RUNNER ||
                            enemy.kind == EnemyKind.SWARMER ||
                            enemy.kind == EnemyKind.BLINKER ||
                            enemy.kind == EnemyKind.STALKER
                    ) {
                        1.05f
                    } else {
                        0.88f
                    }
                    contactMultiplier *= 0.94f
                }

                HazardType.WIND_LANE -> {
                    speedMultiplier *= 1.18f
                    contactMultiplier *= 0.96f
                }

                HazardType.FORGE_CORE -> {
                    speedMultiplier *= 1.10f
                    contactMultiplier *= 1.22f
                    if (!enemy.isBoss && enemy.hp > 1 && random.nextFloat() < deltaTime * 2.1f) {
                        enemy.hp = (enemy.hp - 1).coerceAtLeast(1)
                    }
                }
            }
        }
        return speedMultiplier.coerceIn(0.62f, 1.45f) to contactMultiplier.coerceIn(0.72f, 1.40f)
    }

    private fun updateEnemies(deltaTime: Float) {
        var damageToPlayer = 0f
        val summoned = mutableListOf<Enemy>()
        rebuildEnemySpatialBuckets()
        val localDirective = combatDirective
        val directiveIntensity = combatDirectiveIntensity.coerceIn(1f, 1.6f)

        for (enemyIndex in enemies.indices) {
            val enemy = enemies[enemyIndex]
            val dx = playerX - enemy.x
            val dy = playerY - enemy.y
            val length = hypot(dx.toDouble(), dy.toDouble()).toFloat().coerceAtLeast(0.001f)
            enemy.lifetime += deltaTime

            var moveDirX = dx / length
            var moveDirY = dy / length
            var speedMultiplier = 1f
            if (selectedHero == HeroType.CHRONOMANCER && heroChronoPulseTimer > 0f) {
                speedMultiplier *= 0.82f
            }
            if (enemy.rerouteTimer > 0f) {
                enemy.rerouteTimer -= deltaTime
                moveDirX = moveDirX * 0.62f + enemy.rerouteDirX * 0.38f
                moveDirY = moveDirY * 0.62f + enemy.rerouteDirY * 0.38f
            }

            when (enemy.kind) {
                EnemyKind.GRUNT -> {
                    // Baseline chaser.
                }

                EnemyKind.RUNNER -> {
                    speedMultiplier = 1.14f
                }

                EnemyKind.TANK -> {
                    speedMultiplier = 0.78f
                }

                EnemyKind.STRAFER -> {
                    enemy.behaviorPhase += deltaTime * 3.3f
                    val lateral = sin(enemy.behaviorPhase.toDouble()).toFloat() * 0.66f
                    val perpX = -moveDirY
                    val perpY = moveDirX
                    moveDirX += perpX * lateral
                    moveDirY += perpY * lateral
                    val normalized = hypot(moveDirX.toDouble(), moveDirY.toDouble()).toFloat().coerceAtLeast(0.001f)
                    moveDirX /= normalized
                    moveDirY /= normalized
                    speedMultiplier = 1.02f
                }

                EnemyKind.BERSERKER -> {
                    val aggression = 1f - (length / 12f).coerceIn(0f, 1f)
                    speedMultiplier = 0.95f + aggression * 1.28f
                }

                EnemyKind.SHIELDER -> {
                    speedMultiplier = 0.86f
                }

                EnemyKind.BLINKER -> {
                    enemy.auxCooldown -= deltaTime
                    if (enemy.auxCooldown <= 0f && length > 4.4f) {
                        val angle = random.nextFloat() * 360f
                        val dir = directionFromAngle(angle)
                        val tx = (playerX + dir.first * 2.8f).coerceIn(1f, WORLD_WIDTH - 1f)
                        val ty = (playerY + dir.second * 2.8f).coerceIn(1f, WORLD_HEIGHT - 1f)
                        if (!collidesObstacle(tx, ty, ENEMY_RADIUS)) {
                            enemy.x = tx
                            enemy.y = ty
                        }
                        enemy.auxCooldown = 2.6f
                    }
                    speedMultiplier = 1.10f
                }

                EnemyKind.JUGGERNAUT -> {
                    speedMultiplier = 0.70f
                }

                EnemyKind.SUMMONER -> {
                    enemy.auxCooldown -= deltaTime
                    if (enemy.auxCooldown <= 0f && enemies.size + summoned.size < 70) {
                        val summonKind = if (wave >= 18 && random.nextFloat() < 0.45f) {
                            EnemyKind.SWARMER
                        } else {
                            EnemyKind.RUNNER
                        }
                        summoned.add(
                            Enemy(
                                x = (enemy.x + random.nextFloat() * 2f - 1f).coerceIn(1f, WORLD_WIDTH - 1f),
                                y = (enemy.y + random.nextFloat() * 2f - 1f).coerceIn(1f, WORLD_HEIGHT - 1f),
                                hp = ((1 + wave / 12) * selectedRunContract.enemyHpMultiplier * campaignEnemyHpMultiplier)
                                    .toInt()
                                    .coerceAtLeast(1),
                                maxHp = ((1 + wave / 12) * selectedRunContract.enemyHpMultiplier * campaignEnemyHpMultiplier)
                                    .toInt()
                                    .coerceAtLeast(1),
                                speed = (
                                    (if (summonKind == EnemyKind.SWARMER) 2.9f else 2.2f) +
                                        wave * 0.06f
                                    ).coerceAtMost(7.8f),
                                contactDamage = (
                                    (if (summonKind == EnemyKind.SWARMER) 5.3f else 6f) + wave * 0.28f
                                    ) * selectedRunContract.enemyDamageMultiplier * campaignEnemyDamageMultiplier,
                                gemValue = (1 + wave / 20).coerceAtLeast(1),
                                kind = summonKind,
                                affix = null,
                                isElite = false,
                                isBoss = false,
                                behaviorPhase = random.nextFloat() * 6.28318f
                            )
                        )
                        runDiscoveredEnemies.add(summonKind)
                        enemy.auxCooldown = 4.0f
                    }
                    speedMultiplier = 0.92f
                }

                EnemyKind.LANCER -> {
                    enemy.auxCooldown -= deltaTime
                    if (enemy.auxCooldown <= 0f && length > 3.5f) {
                        speedMultiplier = 2.25f
                        enemy.auxCooldown = 1.9f
                    } else {
                        speedMultiplier = 1.02f
                    }
                }

                EnemyKind.WRAITH -> {
                    enemy.behaviorPhase += deltaTime * 4.1f
                    val wobble = sin(enemy.behaviorPhase.toDouble()).toFloat() * 0.75f
                    moveDirX += -moveDirY * wobble
                    moveDirY += moveDirX * (wobble * 0.32f)
                    val normalized = hypot(moveDirX.toDouble(), moveDirY.toDouble()).toFloat().coerceAtLeast(0.001f)
                    moveDirX /= normalized
                    moveDirY /= normalized
                    speedMultiplier = 1.22f
                }

                EnemyKind.GOLEM -> {
                    speedMultiplier = 0.58f
                    if (enemy.lifetime > 8f && enemy.auxCooldown <= 0f) {
                        enemy.auxCooldown = 2.4f
                    }
                }

                EnemyKind.NECROMANCER -> {
                    enemy.auxCooldown -= deltaTime
                    if (enemy.auxCooldown <= 0f && enemies.size + summoned.size < 76) {
                        repeat(2) {
                            val summonType = if (random.nextFloat() < 0.5f) EnemyKind.RUNNER else EnemyKind.SWARMER
                            summoned.add(
                                Enemy(
                                    x = (enemy.x + random.nextFloat() * 2.4f - 1.2f).coerceIn(1f, WORLD_WIDTH - 1f),
                                    y = (enemy.y + random.nextFloat() * 2.4f - 1.2f).coerceIn(1f, WORLD_HEIGHT - 1f),
                                    hp = (1 + wave / 14).coerceAtLeast(1),
                                    maxHp = (1 + wave / 14).coerceAtLeast(1),
                                    speed = if (summonType == EnemyKind.SWARMER) 3.6f else 2.6f,
                                    contactDamage = (5.5f + wave * 0.24f) *
                                        selectedRunContract.enemyDamageMultiplier *
                                        campaignEnemyDamageMultiplier,
                                    gemValue = 1,
                                    kind = summonType,
                                    affix = null,
                                    isElite = false,
                                    isBoss = false,
                                    behaviorPhase = random.nextFloat() * 6.28318f
                                )
                            )
                            runDiscoveredEnemies.add(summonType)
                        }
                        enemy.auxCooldown = 4.8f
                    }
                    speedMultiplier = 0.86f
                }

                EnemyKind.ARTILLERIST -> {
                    enemy.auxCooldown -= deltaTime
                    if (length < 4.2f) {
                        moveDirX = -moveDirX
                        moveDirY = -moveDirY
                        speedMultiplier = 1.08f
                    } else if (length > 8.4f) {
                        speedMultiplier = 0.94f
                    } else {
                        speedMultiplier = 0.64f
                    }
                    if (enemy.auxCooldown <= 0f && length <= 9.6f) {
                        val rangedDamage = enemy.contactDamage * 0.58f
                        damageToPlayer = max(damageToPlayer, rangedDamage)
                        beamEffects.add(
                            BeamFx(
                                x1 = enemy.x,
                                y1 = enemy.y,
                                x2 = playerX,
                                y2 = playerY,
                                ttl = 0.16f,
                                style = ShotStyle.PRISM,
                                intensity = 0.88f
                            )
                        )
                        enemy.auxCooldown = (2.9f - wave.coerceAtMost(40) * 0.014f).coerceAtLeast(1.7f)
                    }
                }

                EnemyKind.LEECH -> {
                    enemy.auxCooldown -= deltaTime
                    val frenzy = 1f - (length / 8f).coerceIn(0f, 1f)
                    speedMultiplier = 1.02f + frenzy * 0.90f
                    if (length <= 1.8f && enemy.auxCooldown <= 0f) {
                        val heal = (1 + wave / 22).coerceAtLeast(1)
                        enemy.hp = (enemy.hp + heal).coerceAtMost(enemy.maxHp)
                        enemy.auxCooldown = 0.6f
                    }
                }

                EnemyKind.SAPPER -> {
                    enemy.auxCooldown -= deltaTime
                    speedMultiplier = if (length > 5.4f) 0.78f else 1.22f
                    if (enemy.auxCooldown <= 0f && length <= 3.2f) {
                        val pulse = enemy.contactDamage * 0.42f
                        damageToPlayer = max(damageToPlayer, pulse)
                        enemy.auxCooldown = 2.4f
                    }
                }

                EnemyKind.STALKER -> {
                    enemy.behaviorPhase += deltaTime * 4.8f
                    val orbit = cos(enemy.behaviorPhase.toDouble()).toFloat() * 0.42f
                    val perpX = -moveDirY
                    val perpY = moveDirX
                    moveDirX += perpX * orbit
                    moveDirY += perpY * orbit
                    val normalized = hypot(moveDirX.toDouble(), moveDirY.toDouble()).toFloat().coerceAtLeast(0.001f)
                    moveDirX /= normalized
                    moveDirY /= normalized
                    val probeX = enemy.x + moveDirX * 1.05f
                    val probeY = enemy.y + moveDirY * 1.05f
                    if (collidesObstacle(probeX, probeY, ENEMY_RADIUS + 0.12f)) {
                        val obstacle = mapObstacles.minByOrNull { distance(enemy.x, enemy.y, it.x, it.y) }
                        if (obstacle != null) {
                            val awayX = enemy.x - obstacle.x
                            val awayY = enemy.y - obstacle.y
                            val awayLen = hypot(awayX.toDouble(), awayY.toDouble()).toFloat().coerceAtLeast(0.001f)
                            val tangentX = -awayY / awayLen
                            val tangentY = awayX / awayLen
                            moveDirX = (moveDirX * 0.45f + tangentX * 0.55f)
                            moveDirY = (moveDirY * 0.45f + tangentY * 0.55f)
                            val renorm = hypot(moveDirX.toDouble(), moveDirY.toDouble()).toFloat().coerceAtLeast(0.001f)
                            moveDirX /= renorm
                            moveDirY /= renorm
                        }
                    }
                    speedMultiplier = if (length > 6.2f) 1.28f else 1.08f
                }

                EnemyKind.SIEGE_BEAST -> {
                    enemy.auxCooldown -= deltaTime
                    speedMultiplier = if (length > 5.8f) 0.84f else 1.04f
                    if (enemy.auxCooldown <= 0f && length <= 3.4f) {
                        val pulse = enemy.contactDamage * 0.48f
                        damageToPlayer = max(damageToPlayer, pulse)
                        enemy.auxCooldown = 2.2f
                        beamEffects.add(
                            BeamFx(
                                x1 = enemy.x,
                                y1 = enemy.y,
                                x2 = playerX,
                                y2 = playerY,
                                ttl = 0.12f,
                                style = ShotStyle.BOLT,
                                intensity = 1.05f
                            )
                        )
                    }
                    val obstacle = mapObstacles.minByOrNull { distance(enemy.x, enemy.y, it.x, it.y) }
                    if (obstacle != null) {
                        val nearObstacle = distance(enemy.x, enemy.y, obstacle.x, obstacle.y) <= obstacle.radius + 1.4f
                        if (nearObstacle) {
                            speedMultiplier *= 1.14f
                        }
                    }
                }

                EnemyKind.SWARMER -> {
                    speedMultiplier = 1.36f
                }
            }

            if (enemy.isStoryElite && enemy.phaseStage >= 3) {
                speedMultiplier *= signatureNemesisSpeedMultiplier()
                val signatureDamage = applySignatureNemesisAbility(
                    enemy = enemy,
                    deltaTime = deltaTime,
                    distanceToPlayer = length,
                    summoned = summoned
                )
                damageToPlayer = max(damageToPlayer, signatureDamage)
            }

            when (localDirective) {
                CombatDirective.PRESSURE -> {
                    speedMultiplier *= 1.01f * directiveIntensity
                }

                CombatDirective.FLANK -> {
                    if (enemy.kind in setOf(EnemyKind.RUNNER, EnemyKind.STALKER, EnemyKind.BLINKER, EnemyKind.STRAFER, EnemyKind.WRAITH)) {
                        val perpX = -moveDirY
                        val perpY = moveDirX
                        val flankSign = if ((enemyIndex + wave) % 2 == 0) 1f else -1f
                        moveDirX += perpX * 0.35f * flankSign
                        moveDirY += perpY * 0.35f * flankSign
                        speedMultiplier *= 1.08f * directiveIntensity
                    }
                }

                CombatDirective.SIEGE -> {
                    if (enemy.kind in setOf(EnemyKind.TANK, EnemyKind.JUGGERNAUT, EnemyKind.SIEGE_BEAST, EnemyKind.GOLEM, EnemyKind.SAPPER)) {
                        speedMultiplier *= 1.06f * directiveIntensity
                    } else {
                        speedMultiplier *= 0.95f
                    }
                }

                CombatDirective.HUNT -> {
                    if (enemy.kind in setOf(EnemyKind.STALKER, EnemyKind.LEECH, EnemyKind.ARTILLERIST, EnemyKind.BERSERKER, EnemyKind.LANCER)) {
                        speedMultiplier *= 1.10f * directiveIntensity
                    }
                }

                CombatDirective.SWARM -> {
                    if (enemy.kind in setOf(EnemyKind.SWARMER, EnemyKind.RUNNER, EnemyKind.SUMMONER, EnemyKind.LEECH)) {
                        speedMultiplier *= 1.14f * directiveIntensity
                    } else {
                        speedMultiplier *= 1.03f
                    }
                }
            }

            val nearbyIndices = nearbyEnemyIndices(enemy.x, enemy.y, radius = 1.8f)
            if (nearbyIndices.size > 1) {
                var separationX = 0f
                var separationY = 0f
                for (otherIndex in nearbyIndices) {
                    if (otherIndex == enemyIndex) {
                        continue
                    }
                    val other = enemies.getOrNull(otherIndex) ?: continue
                    val pushX = enemy.x - other.x
                    val pushY = enemy.y - other.y
                    val pushLen = hypot(pushX.toDouble(), pushY.toDouble()).toFloat().coerceAtLeast(0.001f)
                    val weight = (1.85f - pushLen).coerceAtLeast(0f) / 1.85f
                    if (weight > 0f) {
                        separationX += (pushX / pushLen) * weight
                        separationY += (pushY / pushLen) * weight
                    }
                }
                if (separationX != 0f || separationY != 0f) {
                    moveDirX += separationX * 0.42f
                    moveDirY += separationY * 0.42f
                }
            }
            val preNorm = hypot(moveDirX.toDouble(), moveDirY.toDouble()).toFloat().coerceAtLeast(0.001f)
            moveDirX /= preNorm
            moveDirY /= preNorm

            when (enemy.affix) {
                EnemyAffix.FAST -> speedMultiplier *= 1.20f
                EnemyAffix.ARMORED -> speedMultiplier *= 0.92f
                EnemyAffix.REGENERATING -> {
                    enemy.auxCooldown -= deltaTime
                    if (enemy.auxCooldown <= -1f && enemy.hp < enemy.maxHp) {
                        enemy.hp = (enemy.hp + 1 + wave / 30).coerceAtMost(enemy.maxHp)
                        enemy.auxCooldown = 0f
                    }
                }

                EnemyAffix.SPLITTER,
                EnemyAffix.VOLATILE,
                null -> {}
            }

            if (enemy.isBoss && enemy.bossArchetype != null) {
                val phaseShiftDamage = maybeTriggerBossPhaseShift(
                    enemy = enemy,
                    summoned = summoned
                )
                damageToPlayer = max(damageToPlayer, phaseShiftDamage)
                val archetypeDamage = applyBossArchetypeAbility(
                    enemy = enemy,
                    deltaTime = deltaTime,
                    distanceToPlayer = length,
                    summoned = summoned
                )
                damageToPlayer = max(damageToPlayer, archetypeDamage)
            }

            val hazardModifiers = enemyHazardModifiers(enemy, deltaTime)
            speedMultiplier *= hazardModifiers.first
            val hazardContactMultiplier = hazardModifiers.second
            speedMultiplier *= mapEventEnemySpeedMultiplier

            val ignoreObstacleCollision = enemy.kind == EnemyKind.WRAITH
            val previousX = enemy.x
            val previousY = enemy.y
            val stepDistance = enemy.speed * speedMultiplier * deltaTime
            val navigationDir = navigateEnemyDirection(
                enemy = enemy,
                desiredDirX = moveDirX,
                desiredDirY = moveDirY,
                stepDistance = stepDistance,
                ignoreObstacleCollision = ignoreObstacleCollision
            )
            moveDirX = navigationDir.first
            moveDirY = navigationDir.second
            val proposedX = (enemy.x + moveDirX * stepDistance).coerceIn(0.5f, WORLD_WIDTH - 0.5f)
            val proposedY = (enemy.y + moveDirY * stepDistance).coerceIn(0.5f, WORLD_HEIGHT - 0.5f)
            if (ignoreObstacleCollision || !collidesObstacle(proposedX, proposedY, ENEMY_RADIUS * 0.92f)) {
                enemy.x = proposedX
                enemy.y = proposedY
            } else {
                val xOnly = (enemy.x + moveDirX * stepDistance).coerceIn(0.5f, WORLD_WIDTH - 0.5f)
                if (!collidesObstacle(xOnly, enemy.y, ENEMY_RADIUS * 0.92f)) {
                    enemy.x = xOnly
                }
                val yOnly = (enemy.y + moveDirY * stepDistance).coerceIn(0.5f, WORLD_HEIGHT - 0.5f)
                if (!collidesObstacle(enemy.x, yOnly, ENEMY_RADIUS * 0.92f)) {
                    enemy.y = yOnly
                }
            }
            if (!ignoreObstacleCollision) {
                val movedDistance = distance(previousX, previousY, enemy.x, enemy.y)
                if (movedDistance < stepDistance * 0.18f && stepDistance > 0.02f) {
                    val obstacle = mapObstacles.minByOrNull { distance(enemy.x, enemy.y, it.x, it.y) }
                    if (obstacle != null) {
                        val awayX = enemy.x - obstacle.x
                        val awayY = enemy.y - obstacle.y
                        val awayLen = hypot(awayX.toDouble(), awayY.toDouble()).toFloat().coerceAtLeast(0.001f)
                        val tangentA = (-awayY / awayLen) to (awayX / awayLen)
                        val tangentB = (awayY / awayLen) to (-awayX / awayLen)
                        val preferred = if (random.nextBoolean()) tangentA else tangentB
                        val slideStep = stepDistance * 0.65f
                        val candidateX = (enemy.x + preferred.first * slideStep).coerceIn(0.5f, WORLD_WIDTH - 0.5f)
                        val candidateY = (enemy.y + preferred.second * slideStep).coerceIn(0.5f, WORLD_HEIGHT - 0.5f)
                        if (!collidesObstacle(candidateX, candidateY, ENEMY_RADIUS * 0.90f)) {
                            enemy.x = candidateX
                            enemy.y = candidateY
                            enemy.rerouteDirX = preferred.first
                            enemy.rerouteDirY = preferred.second
                            enemy.rerouteTimer = 0.55f
                        } else {
                            val fallbackX = (enemy.x - moveDirX * slideStep * 0.4f).coerceIn(0.5f, WORLD_WIDTH - 0.5f)
                            val fallbackY = (enemy.y - moveDirY * slideStep * 0.4f).coerceIn(0.5f, WORLD_HEIGHT - 0.5f)
                            if (!collidesObstacle(fallbackX, fallbackY, ENEMY_RADIUS * 0.90f)) {
                                enemy.x = fallbackX
                                enemy.y = fallbackY
                                enemy.rerouteDirX = -moveDirX
                                enemy.rerouteDirY = -moveDirY
                                enemy.rerouteTimer = 0.38f
                            }
                        }
                    }
                }
            }

            val postDistance = distance(enemy.x, enemy.y, playerX, playerY)
            val touching = postDistance <= PLAYER_RADIUS + ENEMY_RADIUS
            if (touching) {
                val scaledContactDamage = when (enemy.kind) {
                    EnemyKind.GRUNT -> enemy.contactDamage
                    EnemyKind.RUNNER -> enemy.contactDamage * 0.84f
                    EnemyKind.TANK -> enemy.contactDamage * 1.20f
                    EnemyKind.STRAFER -> enemy.contactDamage * 0.94f
                    EnemyKind.BERSERKER -> enemy.contactDamage * 1.28f
                    EnemyKind.SHIELDER -> enemy.contactDamage * 1.08f
                    EnemyKind.BLINKER -> enemy.contactDamage * 1.18f
                    EnemyKind.JUGGERNAUT -> enemy.contactDamage * 1.42f
                    EnemyKind.SUMMONER -> enemy.contactDamage * 1.03f
                    EnemyKind.LANCER -> enemy.contactDamage * 1.24f
                    EnemyKind.WRAITH -> enemy.contactDamage * 1.10f
                    EnemyKind.GOLEM -> enemy.contactDamage * 1.50f
                    EnemyKind.NECROMANCER -> enemy.contactDamage * 1.16f
                    EnemyKind.SWARMER -> enemy.contactDamage * 0.72f
                    EnemyKind.ARTILLERIST -> enemy.contactDamage * 1.04f
                    EnemyKind.LEECH -> enemy.contactDamage * 0.96f
                    EnemyKind.SAPPER -> enemy.contactDamage * 1.36f
                    EnemyKind.STALKER -> enemy.contactDamage * 1.18f
                    EnemyKind.SIEGE_BEAST -> enemy.contactDamage * 1.54f
                } * hazardContactMultiplier
                damageToPlayer = max(damageToPlayer, scaledContactDamage)
            }
        }

        if (summoned.isNotEmpty()) {
            enemies.addAll(summoned)
            for (minion in summoned) {
                runDiscoveredEnemies.add(minion.kind)
            }
            latestEvent = "Reinforcements have arrived."
        }

        if (damageToPlayer > 0f && contactDamageCooldown <= 0f) {
            val dodgeRoll = (dodgeChance + hazardDodgeBonus + mapEventDodgeBonus).coerceIn(0f, 0.6f)
            if (dodgeRoll > 0f && random.nextFloat() < dodgeRoll) {
                contactDamageCooldown = 0.18f
                latestEvent = "Evasive step avoided a hit."
                return
            }

            val armorReduction = armor.coerceIn(0f, 0.75f)
            val eventAdjustedDamage = damageToPlayer * mapEventEnemyDamageMultiplier
            val finalDamage = (eventAdjustedDamage * (1f - armorReduction)).coerceAtLeast(0.75f)
            playerHp = (playerHp - finalDamage).coerceAtLeast(0f)
            contactDamageCooldown = 0.28f - armorReduction * 0.08f

            if (playerHp <= 0f) {
                isGameOver = true
                latestEvent = "You were overwhelmed."
            }
        }
    }

    private fun applyDoctrineBossPhaseMutator(
        enemy: Enemy,
        phase: Int,
        summoned: MutableList<Enemy>
    ): Pair<Float, String> {
        val stage = waveEvolutionStage().coerceIn(1, 6)
        if (activeEvolutionDoctrine == EnemyEvolutionDoctrine.DORMANT || stage < 2) {
            return 0f to ""
        }
        return when (activeEvolutionDoctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> {
                val summonCount = (phase + if (enemy.isMajorBoss) 1 else 0).coerceAtMost(4)
                repeat(summonCount) {
                    val type = if (random.nextFloat() < 0.55f) EnemyKind.RUNNER else EnemyKind.STALKER
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
                val bonus = enemy.contactDamage * (0.07f + phase * 0.03f + stage * 0.015f)
                bonus to " Predator doctrine shifted to pursuit pattern."
            }

            EnemyEvolutionDoctrine.BULWARK_MATRIX -> {
                val heal = (enemy.maxHp * (0.025f + stage * 0.006f)).toInt().coerceAtLeast(1)
                enemy.hp = (enemy.hp + heal).coerceAtMost(enemy.maxHp)
                val summonCount = (if (enemy.isMajorBoss) phase else (phase - 1).coerceAtLeast(1)).coerceAtMost(3)
                repeat(summonCount) {
                    val type = if (random.nextFloat() < 0.55f) EnemyKind.SHIELDER else EnemyKind.TANK
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
                val bonus = enemy.contactDamage * (0.05f + phase * 0.02f + stage * 0.01f)
                bonus to " Bulwark doctrine fortified the boss line."
            }

            EnemyEvolutionDoctrine.NECRO_SWARM -> {
                val heal = (enemy.maxHp * (0.018f + stage * 0.007f)).toInt().coerceAtLeast(1)
                enemy.hp = (enemy.hp + heal).coerceAtMost(enemy.maxHp)
                val summonCount = (1 + phase + if (stage >= 5) 1 else 0).coerceAtMost(5)
                repeat(summonCount) {
                    val roll = random.nextFloat()
                    val type = when {
                        roll < 0.52f -> EnemyKind.SWARMER
                        roll < 0.82f -> EnemyKind.LEECH
                        else -> EnemyKind.WRAITH
                    }
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
                val bonus = enemy.contactDamage * (0.06f + phase * 0.025f + stage * 0.01f)
                bonus to " Necro doctrine triggered recursive swarm surge."
            }

            EnemyEvolutionDoctrine.SIEGE_BATTERY -> {
                val summonCount = (phase + if (stage >= 4) 1 else 0).coerceAtMost(4)
                repeat(summonCount) {
                    val type = if (random.nextFloat() < 0.58f) EnemyKind.SAPPER else EnemyKind.ARTILLERIST
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
                val bonus = enemy.contactDamage * (0.10f + phase * 0.04f + stage * 0.012f)
                bonus to " Siege doctrine primed bombardment reinforcements."
            }

            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> {
                if (random.nextBoolean()) {
                    val type = doctrineChampionKind()
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
                runDamageMultiplier = (runDamageMultiplier + 0.02f + phase * 0.005f).coerceAtMost(4.5f)
                runXpMultiplier = (runXpMultiplier + 0.02f + stage * 0.003f).coerceAtMost(6f)
                val bonus = enemy.contactDamage * (0.09f + phase * 0.035f + stage * 0.014f)
                bonus to " Paradox doctrine destabilized phase tempo."
            }

            EnemyEvolutionDoctrine.DORMANT -> 0f to ""
        }
    }

    private fun maybeTriggerBossPhaseShift(
        enemy: Enemy,
        summoned: MutableList<Enemy>
    ): Float {
        if (!enemy.isBoss || enemy.bossArchetype == null || enemy.maxHp <= 0) {
            return 0f
        }
        val thresholds = floatArrayOf(0.66f, 0.33f)
        if (enemy.phaseStage >= thresholds.size) {
            return 0f
        }
        val hpRatio = enemy.hp.toFloat() / enemy.maxHp.toFloat()
        if (hpRatio > thresholds[enemy.phaseStage]) {
            return 0f
        }

        enemy.phaseStage += 1
        runBossPhaseShifts += 1
        val phase = enemy.phaseStage
        val healRatio = if (enemy.isMajorBoss) {
            0.05f + phase * 0.018f
        } else {
            0.03f + phase * 0.013f
        }
        val healAmount = (enemy.maxHp * healRatio).toInt().coerceAtLeast(1)
        enemy.hp = (enemy.hp + healAmount).coerceAtMost(enemy.maxHp)
        enemy.auxCooldown = 0f
        var bonusDamage = 0f

        when (enemy.bossArchetype) {
            BossArchetype.GROVE_TITAN -> {
                val summonCount = if (enemy.isMajorBoss) 2 + phase else 1 + phase
                repeat(summonCount) {
                    val type = if (random.nextFloat() < 0.55f) EnemyKind.TANK else EnemyKind.SWARMER
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
            }

            BossArchetype.SHARD_SERPENT -> {
                bonusDamage = enemy.contactDamage * (0.22f + phase * 0.08f)
            }

            BossArchetype.ASH_BEHEMOTH -> {
                bonusDamage = enemy.contactDamage * (0.26f + phase * 0.10f)
            }

            BossArchetype.FROST_REGENT -> {
                frostSlowTimer = max(
                    frostSlowTimer,
                    if (enemy.isMajorBoss) 3.2f + phase else 2.2f + phase * 0.7f
                )
                bonusDamage = enemy.contactDamage * (0.16f + phase * 0.06f)
            }

            BossArchetype.VOID_PROPHET -> {
                val summonCount = if (enemy.isMajorBoss) 3 + phase else 2 + phase / 2
                repeat(summonCount) {
                    val type = if (random.nextFloat() < 0.62f) EnemyKind.SWARMER else EnemyKind.WRAITH
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
                bonusDamage = enemy.contactDamage * (0.14f + phase * 0.06f)
            }

            BossArchetype.TIDAL_MONARCH -> {
                playerHp = (playerHp + maxPlayerHp * 0.03f).coerceAtMost(maxPlayerHp)
                bonusDamage = enemy.contactDamage * (0.18f + phase * 0.07f)
            }

            BossArchetype.STORM_SOVEREIGN -> {
                frostSlowTimer = max(
                    frostSlowTimer,
                    if (enemy.isMajorBoss) 2.6f + phase * 0.9f else 1.8f + phase * 0.7f
                )
                repeat(if (enemy.isMajorBoss) 2 else 1) {
                    spawnSummonedMinion(enemy.x, enemy.y, EnemyKind.LEECH)?.also { summoned.add(it) }
                }
                bonusDamage = enemy.contactDamage * (0.20f + phase * 0.08f)
            }

            BossArchetype.ABYSSAL_FORGEMASTER -> {
                val summonCount = if (enemy.isMajorBoss) 2 + phase else 1 + phase / 2
                repeat(summonCount) {
                    val type = if (random.nextFloat() < 0.58f) EnemyKind.SWARMER else EnemyKind.SAPPER
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
                bonusDamage = enemy.contactDamage * (0.24f + phase * 0.09f)
            }

            null -> Unit
        }

        bonusDamage += applyBossVariantPhaseShift(enemy, phase, summoned)
        val doctrinePhase = applyDoctrineBossPhaseMutator(enemy, phase, summoned)
        bonusDamage += doctrinePhase.first

        val phaseName = if (phase == 1) "phase II" else "phase III"
        latestEvent = buildString {
            append("${bossName(enemy.bossArchetype, enemy.bossVariant)} entered $phaseName.")
            if (doctrinePhase.second.isNotEmpty()) {
                append(doctrinePhase.second)
            }
        }
        pushRunBanner("${bossName(enemy.bossArchetype, enemy.bossVariant)} $phaseName", duration = 2.8f)
        return bonusDamage
    }

    private fun applyBossArchetypeAbility(
        enemy: Enemy,
        deltaTime: Float,
        distanceToPlayer: Float,
        summoned: MutableList<Enemy>
    ): Float {
        enemy.auxCooldown -= deltaTime
        if (enemy.auxCooldown > 0f) {
            return 0f
        }

        val cooldown = if (enemy.isMajorBoss) 3.4f else 4.6f
        enemy.auxCooldown = cooldown

        val archetypeDamage = when (enemy.bossArchetype) {
            BossArchetype.GROVE_TITAN -> {
                if (summoned.size < 8) {
                    repeat(if (enemy.isMajorBoss) 3 else 2) {
                        val type = if (random.nextFloat() < 0.55f) EnemyKind.TANK else EnemyKind.SWARMER
                        spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                    }
                }
                if (distanceToPlayer < 2.8f) enemy.contactDamage * 0.34f else 0f
            }

            BossArchetype.SHARD_SERPENT -> {
                if (distanceToPlayer < 5.2f) enemy.contactDamage * 0.74f else enemy.contactDamage * 0.18f
            }

            BossArchetype.ASH_BEHEMOTH -> {
                if (distanceToPlayer < 3.2f) enemy.contactDamage * 0.92f else 0f
            }

            BossArchetype.FROST_REGENT -> {
                frostSlowTimer = max(frostSlowTimer, if (enemy.isMajorBoss) 3.8f else 2.6f)
                if (distanceToPlayer < 4.5f) enemy.contactDamage * 0.36f else 0f
            }

            BossArchetype.VOID_PROPHET -> {
                if (summoned.size < 10) {
                    repeat(if (enemy.isMajorBoss) 4 else 2) {
                        val type = if (random.nextFloat() < 0.62f) EnemyKind.SWARMER else EnemyKind.WRAITH
                        spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                    }
                }
                val angle = random.nextFloat() * 360f
                val dir = directionFromAngle(angle)
                val tx = (playerX + dir.first * 3.2f).coerceIn(1f, WORLD_WIDTH - 1f)
                val ty = (playerY + dir.second * 3.2f).coerceIn(1f, WORLD_HEIGHT - 1f)
                if (!collidesObstacle(tx, ty, ENEMY_RADIUS + 0.1f)) {
                    enemy.x = tx
                    enemy.y = ty
                }
                if (distanceToPlayer < 4f) enemy.contactDamage * 0.48f else 0f
            }

            BossArchetype.TIDAL_MONARCH -> {
                val healAmount = (enemy.maxHp * if (enemy.isMajorBoss) 0.08f else 0.05f).toInt().coerceAtLeast(1)
                enemy.hp = (enemy.hp + healAmount).coerceAtMost(enemy.maxHp)
                if (distanceToPlayer < 3.6f) enemy.contactDamage * 0.44f else 0f
            }

            BossArchetype.STORM_SOVEREIGN -> {
                frostSlowTimer = max(frostSlowTimer, if (enemy.isMajorBoss) 4.0f else 2.8f)
                if (summoned.size < 8) {
                    val type = if (random.nextFloat() < 0.55f) EnemyKind.LEECH else EnemyKind.BLINKER
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
                if (distanceToPlayer < 6.2f) enemy.contactDamage * 0.62f else enemy.contactDamage * 0.22f
            }

            BossArchetype.ABYSSAL_FORGEMASTER -> {
                if (summoned.size < 10) {
                    repeat(if (enemy.isMajorBoss) 3 else 2) {
                        val type = if (random.nextFloat() < 0.58f) EnemyKind.SAPPER else EnemyKind.SWARMER
                        spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                    }
                }
                if (distanceToPlayer < 4.0f) enemy.contactDamage * 0.82f else enemy.contactDamage * 0.26f
            }

            null -> 0f
        }
        return archetypeDamage + applyBossVariantAbility(enemy, distanceToPlayer, summoned)
    }

    private fun applyBossVariantPhaseShift(
        enemy: Enemy,
        phase: Int,
        summoned: MutableList<Enemy>
    ): Float {
        return when (enemy.bossVariant) {
            BossVariant.CRIMSON_REVENANT -> {
                val heal = (enemy.maxHp * (0.03f + phase * 0.01f)).toInt().coerceAtLeast(1)
                enemy.hp = (enemy.hp + heal).coerceAtMost(enemy.maxHp)
                enemy.contactDamage * (0.08f + phase * 0.04f)
            }

            BossVariant.IRON_WARDEN -> {
                repeat(phase) {
                    spawnSummonedMinion(enemy.x, enemy.y, EnemyKind.TANK)?.also { summoned.add(it) }
                }
                0f
            }

            BossVariant.STORM_WEAVER -> {
                frostSlowTimer = max(frostSlowTimer, 1.2f + phase * 0.55f)
                enemy.contactDamage * (0.10f + phase * 0.03f)
            }

            BossVariant.CHRONO_TYRANT -> {
                bonusThreatMultiplier = (bonusThreatMultiplier + 0.02f * phase).coerceAtMost(2.8f)
                enemy.contactDamage * (0.12f + phase * 0.04f)
            }

            BossVariant.BLIGHT_MATRIARCH -> {
                repeat(phase + 1) {
                    val type = if (random.nextFloat() < 0.6f) EnemyKind.LEECH else EnemyKind.SWARMER
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
                0f
            }

            BossVariant.DUSK_REAPER -> enemy.contactDamage * (0.14f + phase * 0.05f)

            BossVariant.TITAN_FORGE -> {
                repeat(phase) {
                    val type = if (random.nextFloat() < 0.55f) EnemyKind.SAPPER else EnemyKind.GOLEM
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
                enemy.contactDamage * (0.08f + phase * 0.04f)
            }

            BossVariant.VOID_ORACLE -> {
                val teleportDir = directionFromAngle(random.nextFloat() * 360f)
                val tx = (playerX + teleportDir.first * (2.2f + phase)).coerceIn(1f, WORLD_WIDTH - 1f)
                val ty = (playerY + teleportDir.second * (2.2f + phase)).coerceIn(1f, WORLD_HEIGHT - 1f)
                if (!collidesObstacle(tx, ty, ENEMY_RADIUS + 0.1f)) {
                    enemy.x = tx
                    enemy.y = ty
                }
                enemy.contactDamage * (0.10f + phase * 0.04f)
            }

            null -> 0f
        }
    }

    private fun applyBossVariantAbility(
        enemy: Enemy,
        distanceToPlayer: Float,
        summoned: MutableList<Enemy>
    ): Float {
        return when (enemy.bossVariant) {
            BossVariant.CRIMSON_REVENANT -> {
                val healAmount = (enemy.maxHp * if (enemy.isMajorBoss) 0.04f else 0.025f).toInt().coerceAtLeast(1)
                enemy.hp = (enemy.hp + healAmount).coerceAtMost(enemy.maxHp)
                if (distanceToPlayer < 3.8f) enemy.contactDamage * 0.34f else 0f
            }

            BossVariant.IRON_WARDEN -> {
                if (summoned.size < 10) {
                    spawnSummonedMinion(enemy.x, enemy.y, EnemyKind.TANK)?.also { summoned.add(it) }
                }
                if (distanceToPlayer < 3.2f) enemy.contactDamage * 0.28f else 0f
            }

            BossVariant.STORM_WEAVER -> {
                frostSlowTimer = max(frostSlowTimer, if (enemy.isMajorBoss) 2.6f else 1.8f)
                if (distanceToPlayer < 5.8f) enemy.contactDamage * 0.38f else enemy.contactDamage * 0.10f
            }

            BossVariant.CHRONO_TYRANT -> {
                val angle = random.nextFloat() * 360f
                val dir = directionFromAngle(angle)
                val tx = (playerX + dir.first * 2.1f).coerceIn(1f, WORLD_WIDTH - 1f)
                val ty = (playerY + dir.second * 2.1f).coerceIn(1f, WORLD_HEIGHT - 1f)
                if (!collidesObstacle(tx, ty, ENEMY_RADIUS + 0.1f)) {
                    enemy.x = tx
                    enemy.y = ty
                }
                if (distanceToPlayer < 3.4f) enemy.contactDamage * 0.42f else 0f
            }

            BossVariant.BLIGHT_MATRIARCH -> {
                if (summoned.size < 12) {
                    repeat(if (enemy.isMajorBoss) 2 else 1) {
                        val type = if (random.nextFloat() < 0.65f) EnemyKind.LEECH else EnemyKind.SWARMER
                        spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                    }
                }
                if (distanceToPlayer < 4.6f) enemy.contactDamage * 0.20f else 0f
            }

            BossVariant.DUSK_REAPER -> {
                val ratio = (playerHp / maxPlayerHp).coerceIn(0f, 1f)
                val executeBias = if (ratio < 0.36f) 0.26f else 0.10f
                if (distanceToPlayer < 4f) enemy.contactDamage * (0.22f + executeBias) else 0f
            }

            BossVariant.TITAN_FORGE -> {
                if (summoned.size < 10) {
                    val type = if (random.nextFloat() < 0.5f) EnemyKind.SAPPER else EnemyKind.GOLEM
                    spawnSummonedMinion(enemy.x, enemy.y, type)?.also { summoned.add(it) }
                }
                if (distanceToPlayer < 4.6f) enemy.contactDamage * 0.44f else enemy.contactDamage * 0.12f
            }

            BossVariant.VOID_ORACLE -> {
                val beam = if (distanceToPlayer < 5.2f) enemy.contactDamage * 0.34f else enemy.contactDamage * 0.08f
                if (random.nextFloat() < 0.56f) {
                    beamEffects.add(
                        BeamFx(
                            x1 = enemy.x,
                            y1 = enemy.y,
                            x2 = playerX,
                            y2 = playerY,
                            ttl = 0.14f,
                            style = ShotStyle.PRISM,
                            intensity = 0.96f
                        )
                    )
                }
                beam
            }

            null -> 0f
        }
    }

    private fun spawnSummonedMinion(originX: Float, originY: Float, type: EnemyKind): Enemy? {
        repeat(8) {
            val angle = random.nextFloat() * 360f
            val dir = directionFromAngle(angle)
            val radius = 1.8f + random.nextFloat() * 1.3f
            val x = (originX + dir.first * radius).coerceIn(1f, WORLD_WIDTH - 1f)
            val y = (originY + dir.second * radius).coerceIn(1f, WORLD_HEIGHT - 1f)
            if (collidesObstacle(x, y, ENEMY_RADIUS + 0.08f)) {
                return@repeat
            }
            if (distance(playerX, playerY, x, y) < 2f) {
                return@repeat
            }

            val hp = when (type) {
                EnemyKind.SWARMER -> (1 + wave / 16).coerceAtLeast(1)
                EnemyKind.WRAITH -> (2 + wave / 20).coerceAtLeast(1)
                EnemyKind.TANK -> (2 + wave / 14).coerceAtLeast(1)
                EnemyKind.LEECH -> (2 + wave / 18).coerceAtLeast(1)
                EnemyKind.SAPPER -> (2 + wave / 16).coerceAtLeast(1)
                EnemyKind.ARTILLERIST -> (2 + wave / 20).coerceAtLeast(1)
                else -> (1 + wave / 18).coerceAtLeast(1)
            }
            val speed = when (type) {
                EnemyKind.SWARMER -> 3.8f
                EnemyKind.WRAITH -> 3.1f
                EnemyKind.TANK -> 1.9f
                EnemyKind.LEECH -> 3.4f
                EnemyKind.SAPPER -> 2.4f
                EnemyKind.ARTILLERIST -> 2.3f
                else -> 2.5f
            }
            val damage = when (type) {
                EnemyKind.SWARMER -> 5.8f + wave * 0.22f
                EnemyKind.WRAITH -> 8.2f + wave * 0.28f
                EnemyKind.TANK -> 8.8f + wave * 0.30f
                EnemyKind.LEECH -> 7.4f + wave * 0.24f
                EnemyKind.SAPPER -> 9.8f + wave * 0.34f
                EnemyKind.ARTILLERIST -> 8.1f + wave * 0.26f
                else -> 6.0f + wave * 0.24f
            }
            return Enemy(
                x = x,
                y = y,
                hp = hp,
                maxHp = hp,
                speed = speed,
                contactDamage = damage * selectedRunContract.enemyDamageMultiplier * campaignEnemyDamageMultiplier,
                gemValue = 1,
                kind = type,
                affix = null,
                isElite = false,
                isBoss = false,
                behaviorPhase = random.nextFloat() * 6.28318f
            )
        }
        return null
    }

    private fun updateGems(deltaTime: Float) {
        var gemIndex = gems.lastIndex
        while (gemIndex >= 0) {
            val gem = gems[gemIndex]
            val dx = playerX - gem.x
            val dy = playerY - gem.y
            val distanceToPlayer = hypot(dx.toDouble(), dy.toDouble()).toFloat().coerceAtLeast(0.001f)

            val magnetRange = pickupRange + if (auraEvolved) 0.6f else 0f
            if (distanceToPlayer <= magnetRange + 2.2f) {
                val pullSpeed = 5.5f + magnetRange * 3.2f
                gem.x += dx / distanceToPlayer * pullSpeed * deltaTime
                gem.y += dy / distanceToPlayer * pullSpeed * deltaTime
            }

            val pickedUp = distanceToPlayer <= PLAYER_RADIUS + GEM_RADIUS
            if (pickedUp) {
                addXp(gem.value)
                gems.removeAt(gemIndex)
            }

            gemIndex -= 1
        }
    }

    private fun updateWorldPickups() {
        var pickupIndex = worldPickups.lastIndex
        while (pickupIndex >= 0) {
            val pickup = worldPickups[pickupIndex]
            val touched = distance(playerX, playerY, pickup.x, pickup.y) <= PLAYER_RADIUS + PICKUP_RADIUS
            if (touched) {
                applyWorldPickup(pickup.type, pickup.rarity)
                if (
                    pickup.fromRelicConvoy &&
                    relicConvoyClaimWindow > 0f &&
                    !relicConvoyClaimed
                ) {
                    relicConvoyClaimed = true
                    runRelicConvoysCaptured += 1
                    val bonus = awardRunCurrency(
                        base = 14 + wave + luck / 2,
                        multiplier = 1.12f,
                        allowComboBonus = true
                    )
                    runLoreFragments += if (random.nextFloat() < 0.42f) 1 else 0
                    latestEvent = "${latestEvent.trimEnd('.')} Convoy secured (+$bonus bonus coins)."
                    pushRunBanner("Relic Convoy Secured", duration = 2.3f)
                }
                registerObjectiveProgress(ObjectiveType.COLLECT_PICKUPS)
                worldPickups.removeAt(pickupIndex)
            }
            pickupIndex -= 1
        }
    }

    private fun updateSecretSpots() {
        for (spot in secretSpots) {
            if (spot.discovered) {
                continue
            }
            if (distance(playerX, playerY, spot.x, spot.y) <= PLAYER_RADIUS + 0.7f) {
                spot.discovered = true
                runSecretsFound += 1
                val fragments = when (selectedMapTheme) {
                    MapTheme.VOID_ARCHIVE,
                    MapTheme.ABYSS_FORGE -> 2
                    else -> 1
                }
                runLoreFragments += fragments
                val bounty = awardRunCurrency(28 + wave * 2 + luck)
                registerObjectiveProgress(ObjectiveType.FIND_SECRETS)
                val mapBonus = applyMapSecretBonus(spot)
                latestEvent = "Hidden cache uncovered. +$bounty coins and +$fragments lore fragment. $mapBonus"
            }
        }
    }

    private fun applyMapSecretBonus(spot: SecretSpot): String {
        return when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> {
                val healed = (maxPlayerHp * 0.10f).coerceAtLeast(14f)
                playerHp = (playerHp + healed).coerceAtMost(maxPlayerHp)
                spawnWorldPickupNear(spot.x, spot.y, PickupType.HEAL, PickupRarity.RARE)
                "Meadow blessing restored ${healed.toInt()} HP."
            }

            MapTheme.CRYSTAL_CAVE -> {
                val pulled = collectAllGemsForXp()
                val bonusXp = 8 + wave / 2
                addXp(bonusXp)
                runXpMultiplier = (runXpMultiplier + 0.05f).coerceAtMost(6f)
                "Crystal memory granted +${pulled + bonusXp} XP."
            }

            MapTheme.ASHEN_WASTELAND -> {
                triggerCometStrike(
                    centerX = spot.x,
                    centerY = spot.y,
                    impactDamage = (6 + wave / 3).coerceAtLeast(2),
                    radius = 2.7f,
                    shardCount = 5,
                    shardDamage = (3 + wave / 10).coerceAtLeast(1),
                    intensity = 1.05f
                )
                runDamageMultiplier = (runDamageMultiplier + 0.05f).coerceAtMost(4.5f)
                "Ash eruption scorched nearby enemies."
            }

            MapTheme.FROST_GARDEN -> {
                armor = (armor + 0.03f).coerceAtMost(0.75f)
                frostSlowTimer = 0f
                playerHp = (playerHp + maxPlayerHp * 0.08f).coerceAtMost(maxPlayerHp)
                "Frost ward hardened your defenses."
            }

            MapTheme.VOID_ARCHIVE -> {
                runStorySigils += 1
                luck = (luck + 1).coerceAtMost(40)
                spawnWorldPickupNear(spot.x, spot.y, PickupType.NOVA_RELIC, PickupRarity.RARE)
                "Archive cipher granted +1 story sigil."
            }

            MapTheme.SUNKEN_TEMPLE -> {
                furyTimer = max(furyTimer, 9.5f)
                furyPower = max(furyPower, 1.22f)
                lifeSteal = (lifeSteal + 0.012f).coerceAtMost(0.4f)
                spawnWorldPickupNear(spot.x, spot.y, PickupType.FURY, PickupRarity.RARE)
                "Temple tide awakened a fury surge."
            }

            MapTheme.SKY_CITADEL -> {
                moveSpeed += 0.24f
                dodgeChance = (dodgeChance + 0.03f).coerceAtMost(0.6f)
                spawnWorldPickupNear(spot.x, spot.y, PickupType.MAGNET, PickupRarity.RARE)
                "Citadel gust boosted mobility and evasiveness."
            }

            MapTheme.ABYSS_FORGE -> {
                runDamageMultiplier = (runDamageMultiplier + 0.08f).coerceAtMost(4.5f)
                armor = (armor + 0.02f).coerceAtMost(0.75f)
                spawnWorldPickupNear(spot.x, spot.y, PickupType.NOVA_RELIC, PickupRarity.RARE)
                "Forge cache primed your arsenal output."
            }
        }
    }

    private fun applyWorldPickup(type: PickupType, rarity: PickupRarity) {
        val rarityLabel = when (rarity) {
            PickupRarity.COMMON -> "Common"
            PickupRarity.RARE -> "Rare"
            PickupRarity.EPIC -> "Epic"
        }
        runDiscoveredPickups.add(type)
        val rewardMultiplier = pickupRewardMultiplier(rarity)
        val intensity = pickupIntensity(rarity)

        when (type) {
            PickupType.COIN -> {
                val base = 12 + random.nextInt(21)
                val amount = awardRunCurrency(base, rewardMultiplier)
                if (rarity == PickupRarity.EPIC) {
                    runCoinMultiplier = (runCoinMultiplier + 0.03f).coerceAtMost(6f)
                }
                latestEvent = "$rarityLabel cache +$amount coins."
            }

            PickupType.MAGNET -> {
                val totalXp = collectAllGemsForXp()
                val bonusXp = (totalXp.toFloat() * (rewardMultiplier - 1f)).toInt()
                if (bonusXp > 0) {
                    addXp(bonusXp)
                }
                if (rarity != PickupRarity.COMMON) {
                    runXpMultiplier = (runXpMultiplier + 0.02f * intensity).coerceAtMost(6f)
                }
                latestEvent = if (totalXp > 0) {
                    "$rarityLabel magnetized XP (+${totalXp + bonusXp})."
                } else {
                    "Relic magnet found no XP to pull."
                }
            }

            PickupType.HEAL -> {
                val heal = max(20f, maxPlayerHp * 0.24f) * rewardMultiplier
                playerHp = (playerHp + heal).coerceAtMost(maxPlayerHp)
                if (rarity == PickupRarity.EPIC) {
                    armor = (armor + 0.02f).coerceAtMost(0.75f)
                }
                latestEvent = "$rarityLabel recovery restored ${heal.toInt()} HP."
            }

            PickupType.NOVA_RELIC -> {
                triggerCometStrike(
                    centerX = playerX,
                    centerY = playerY,
                    impactDamage = ((8 + wave / 2) * rewardMultiplier).toInt().coerceAtLeast(1),
                    radius = 4.6f * (0.9f + rewardMultiplier * 0.45f),
                    shardCount = (8 + rewardMultiplier * 4f).toInt(),
                    shardDamage = ((3 + wave / 8) * (0.85f + rewardMultiplier * 0.45f)).toInt()
                        .coerceAtLeast(1),
                    intensity = intensity + 0.2f
                )
                latestEvent = "$rarityLabel nova relic detonated."
            }

            PickupType.FURY -> {
                val duration = 8f + rewardMultiplier * 5f + metaUpgrades.arsenalLevel * 0.45f
                furyTimer = max(furyTimer, duration)
                furyPower = max(furyPower, 1f + (intensity - 1f) * 0.55f + metaUpgrades.arsenalLevel * 0.05f)
                critChance = (critChance + 0.01f * intensity).coerceAtMost(0.75f)
                latestEvent = "$rarityLabel overdrive: weapons surging."
            }
        }
    }

    private fun dropMapMinibossLoot(enemy: Enemy): String {
        val lootTable = when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> listOf(PickupType.HEAL, PickupType.COIN, PickupType.MAGNET)
            MapTheme.CRYSTAL_CAVE -> listOf(PickupType.MAGNET, PickupType.NOVA_RELIC, PickupType.COIN)
            MapTheme.ASHEN_WASTELAND -> listOf(PickupType.FURY, PickupType.NOVA_RELIC, PickupType.COIN)
            MapTheme.FROST_GARDEN -> listOf(PickupType.HEAL, PickupType.MAGNET, PickupType.FURY)
            MapTheme.VOID_ARCHIVE -> listOf(PickupType.NOVA_RELIC, PickupType.MAGNET, PickupType.FURY)
            MapTheme.SUNKEN_TEMPLE -> listOf(PickupType.FURY, PickupType.HEAL, PickupType.COIN)
            MapTheme.SKY_CITADEL -> listOf(PickupType.MAGNET, PickupType.COIN, PickupType.FURY)
            MapTheme.ABYSS_FORGE -> listOf(PickupType.NOVA_RELIC, PickupType.FURY, PickupType.COIN)
        }
        var spawned = 0
        repeat(3) { index ->
            val type = lootTable[random.nextInt(lootTable.size)]
            val rarity = when {
                index == 0 -> PickupRarity.EPIC
                random.nextFloat() < 0.55f -> PickupRarity.RARE
                else -> PickupRarity.COMMON
            }
            if (spawnWorldPickupNear(enemy.x, enemy.y, type, rarity)) {
                spawned += 1
            }
        }
        val coins = awardRunCurrency(20 + wave * 2 + storyProgressTier * 8, multiplier = 1.35f)
        runLoreFragments += 2
        val sigils = if (random.nextFloat() < 0.72f) 1 else 0
        runStorySigils += sigils

        when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> {
                playerHp = (playerHp + maxPlayerHp * 0.14f).coerceAtMost(maxPlayerHp)
            }

            MapTheme.CRYSTAL_CAVE -> {
                runXpMultiplier = (runXpMultiplier + 0.10f).coerceAtMost(6f)
            }

            MapTheme.ASHEN_WASTELAND -> {
                runDamageMultiplier = (runDamageMultiplier + 0.10f).coerceAtMost(4.5f)
                furyTimer = max(furyTimer, 9f)
            }

            MapTheme.FROST_GARDEN -> {
                armor = (armor + 0.04f).coerceAtMost(0.75f)
            }

            MapTheme.VOID_ARCHIVE -> {
                luck = (luck + 2).coerceAtMost(40)
            }

            MapTheme.SUNKEN_TEMPLE -> {
                lifeSteal = (lifeSteal + 0.015f).coerceAtMost(0.4f)
            }

            MapTheme.SKY_CITADEL -> {
                dodgeChance = (dodgeChance + 0.03f).coerceAtMost(0.6f)
                runXpMultiplier = (runXpMultiplier + 0.07f).coerceAtMost(6f)
            }

            MapTheme.ABYSS_FORGE -> {
                runDamageMultiplier = (runDamageMultiplier + 0.12f).coerceAtMost(4.5f)
                armor = (armor + 0.03f).coerceAtMost(0.75f)
            }
        }

        val doctrineLootNote = applyDoctrineMinibossLootBonus(enemy)
        val sigilNote = if (sigils > 0) " +1 sigil." else ""
        return "$spawned relic drops, +$coins coins, +2 lore.$sigilNote$doctrineLootNote"
    }

    private fun applyDoctrineMinibossLootBonus(enemy: Enemy): String {
        val stage = waveEvolutionStage().coerceIn(1, 6)
        if (activeEvolutionDoctrine == EnemyEvolutionDoctrine.DORMANT || stage < 2) {
            return ""
        }
        return when (activeEvolutionDoctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> {
                moveSpeed += 0.08f + stage * 0.02f
                dodgeChance = (dodgeChance + 0.010f + stage * 0.003f).coerceAtMost(0.6f)
                val bonusCoins = awardRunCurrency(
                    6 + stage * 3 + if (enemy.phaseStage >= 3) 8 else 0,
                    multiplier = 1.10f
                )
                if (random.nextFloat() < 0.58f) {
                    val rarity = if (stage >= 4) PickupRarity.RARE else PickupRarity.COMMON
                    spawnWorldPickupNear(enemy.x, enemy.y, PickupType.FURY, rarity)
                }
                " Predator cache: +$bonusCoins coins and pursuit tempo."
            }

            EnemyEvolutionDoctrine.BULWARK_MATRIX -> {
                val heal = maxPlayerHp * (0.08f + stage * 0.01f)
                playerHp = (playerHp + heal).coerceAtMost(maxPlayerHp)
                armor = (armor + 0.015f + stage * 0.004f).coerceAtMost(0.75f)
                if (random.nextFloat() < 0.64f) {
                    val rarity = if (stage >= 4) PickupRarity.RARE else PickupRarity.COMMON
                    spawnWorldPickupNear(enemy.x, enemy.y, PickupType.HEAL, rarity)
                }
                " Bulwark cache: +${heal.toInt()} HP and armor reinforcement."
            }

            EnemyEvolutionDoctrine.NECRO_SWARM -> {
                runXpMultiplier = (runXpMultiplier + 0.04f + stage * 0.010f).coerceAtMost(6f)
                lifeSteal = (lifeSteal + 0.006f + stage * 0.002f).coerceAtMost(0.4f)
                runLoreFragments += 1
                val relic = if (random.nextFloat() < 0.54f) PickupType.MAGNET else PickupType.HEAL
                val rarity = if (stage >= 4) PickupRarity.RARE else PickupRarity.COMMON
                spawnWorldPickupNear(enemy.x, enemy.y, relic, rarity)
                " Necro cache: +1 lore and recursion sustain."
            }

            EnemyEvolutionDoctrine.SIEGE_BATTERY -> {
                runDamageMultiplier = (runDamageMultiplier + 0.05f + stage * 0.012f).coerceAtMost(4.5f)
                furyTimer = max(furyTimer, 6.2f + stage * 0.8f)
                val relic = if (random.nextFloat() < 0.60f) PickupType.NOVA_RELIC else PickupType.FURY
                val rarity = if (stage >= 4) PickupRarity.RARE else PickupRarity.COMMON
                spawnWorldPickupNear(enemy.x, enemy.y, relic, rarity)
                " Siege cache: overdrive munitions recovered."
            }

            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> {
                val bonusCoins = awardRunCurrency(10 + stage * 4 + random.nextInt(10), multiplier = 1.14f)
                runXpMultiplier = (runXpMultiplier + 0.04f + stage * 0.008f).coerceAtMost(6f)
                runCoinMultiplier = (runCoinMultiplier + 0.03f + stage * 0.006f).coerceAtMost(6f)
                if (random.nextFloat() < 0.46f) {
                    runStorySigils += 1
                }
                val relic = PickupType.values()[random.nextInt(PickupType.values().size)]
                val rarity = if (stage >= 4) PickupRarity.RARE else PickupRarity.COMMON
                spawnWorldPickupNear(enemy.x, enemy.y, relic, rarity)
                " Paradox cache: +$bonusCoins coins and hybrid amplification."
            }

            EnemyEvolutionDoctrine.DORMANT -> ""
        }
    }

    private fun doctrineBossLootTable(stage: Int): List<PickupType> {
        if (activeEvolutionDoctrine == EnemyEvolutionDoctrine.DORMANT || stage < 2) {
            return emptyList()
        }
        return when (activeEvolutionDoctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> listOf(PickupType.FURY, PickupType.COIN, PickupType.MAGNET)
            EnemyEvolutionDoctrine.BULWARK_MATRIX -> listOf(PickupType.HEAL, PickupType.COIN, PickupType.MAGNET)
            EnemyEvolutionDoctrine.NECRO_SWARM -> listOf(PickupType.MAGNET, PickupType.HEAL, PickupType.NOVA_RELIC)
            EnemyEvolutionDoctrine.SIEGE_BATTERY -> listOf(PickupType.NOVA_RELIC, PickupType.FURY, PickupType.COIN)
            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> listOf(
                PickupType.COIN,
                PickupType.MAGNET,
                PickupType.HEAL,
                PickupType.NOVA_RELIC,
                PickupType.FURY
            )

            EnemyEvolutionDoctrine.DORMANT -> emptyList()
        }
    }

    private fun applyDoctrineBossLootBonus(enemy: Enemy): String {
        val stage = waveEvolutionStage().coerceIn(1, 6)
        if (activeEvolutionDoctrine == EnemyEvolutionDoctrine.DORMANT || stage < 2) {
            return ""
        }
        val majorScalar = if (enemy.isMajorBoss) 1.45f else 1f
        return when (activeEvolutionDoctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> {
                moveSpeed += (0.08f + stage * 0.015f) * majorScalar
                dodgeChance = (dodgeChance + (0.010f + stage * 0.002f) * majorScalar).coerceAtMost(0.6f)
                val bonusCoins = awardRunCurrency(
                    ((12 + stage * 5) * majorScalar).toInt().coerceAtLeast(1),
                    multiplier = 1.14f
                )
                if (random.nextFloat() < 0.58f + stage * 0.03f) {
                    val rarity = if (enemy.isMajorBoss || stage >= 5) PickupRarity.EPIC else PickupRarity.RARE
                    spawnWorldPickupNear(enemy.x, enemy.y, PickupType.FURY, rarity)
                }
                " Predator cache: +$bonusCoins coins and pursuit overclock."
            }

            EnemyEvolutionDoctrine.BULWARK_MATRIX -> {
                val heal = maxPlayerHp * (0.10f + stage * 0.012f) * majorScalar
                playerHp = (playerHp + heal).coerceAtMost(maxPlayerHp)
                armor = (armor + (0.015f + stage * 0.003f) * majorScalar).coerceAtMost(0.75f)
                if (random.nextFloat() < 0.64f) {
                    val rarity = if (enemy.isMajorBoss || stage >= 5) PickupRarity.EPIC else PickupRarity.RARE
                    spawnWorldPickupNear(enemy.x, enemy.y, PickupType.HEAL, rarity)
                }
                " Bulwark cache: +${heal.toInt()} HP and fortress plating."
            }

            EnemyEvolutionDoctrine.NECRO_SWARM -> {
                runXpMultiplier = (runXpMultiplier + (0.05f + stage * 0.008f) * majorScalar).coerceAtMost(6f)
                lifeSteal = (lifeSteal + (0.008f + stage * 0.0015f) * majorScalar).coerceAtMost(0.4f)
                runLoreFragments += if (enemy.isMajorBoss) 2 else 1
                if (random.nextFloat() < 0.62f) {
                    val rarity = if (enemy.isMajorBoss || stage >= 5) PickupRarity.EPIC else PickupRarity.RARE
                    val type = if (random.nextFloat() < 0.60f) PickupType.MAGNET else PickupType.HEAL
                    spawnWorldPickupNear(enemy.x, enemy.y, type, rarity)
                }
                " Necro cache: lore and sustain recursion unlocked."
            }

            EnemyEvolutionDoctrine.SIEGE_BATTERY -> {
                runDamageMultiplier = (runDamageMultiplier + (0.06f + stage * 0.010f) * majorScalar).coerceAtMost(4.5f)
                furyTimer = max(furyTimer, 7.5f + stage * 1.0f * majorScalar)
                if (random.nextFloat() < 0.62f) {
                    val rarity = if (enemy.isMajorBoss || stage >= 5) PickupRarity.EPIC else PickupRarity.RARE
                    val type = if (random.nextFloat() < 0.58f) PickupType.NOVA_RELIC else PickupType.FURY
                    spawnWorldPickupNear(enemy.x, enemy.y, type, rarity)
                }
                " Siege cache: munitions and overdrive reserves recovered."
            }

            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> {
                val bonusCoins = awardRunCurrency(
                    ((16 + stage * 6) * majorScalar).toInt().coerceAtLeast(1),
                    multiplier = 1.20f
                )
                runCoinMultiplier = (runCoinMultiplier + (0.05f + stage * 0.007f) * majorScalar).coerceAtMost(6f)
                runXpMultiplier = (runXpMultiplier + (0.05f + stage * 0.007f) * majorScalar).coerceAtMost(6f)
                if (random.nextFloat() < 0.50f) {
                    runStorySigils += 1
                }
                val rarity = if (enemy.isMajorBoss || stage >= 5) PickupRarity.EPIC else PickupRarity.RARE
                val type = PickupType.values()[random.nextInt(PickupType.values().size)]
                spawnWorldPickupNear(enemy.x, enemy.y, type, rarity)
                " Paradox cache: +$bonusCoins coins and hybrid amplification."
            }

            EnemyEvolutionDoctrine.DORMANT -> ""
        }
    }

    private fun dropBossLoot(enemy: Enemy): String {
        val lootTable = when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> listOf(PickupType.COIN, PickupType.HEAL, PickupType.MAGNET)
            MapTheme.CRYSTAL_CAVE -> listOf(PickupType.MAGNET, PickupType.NOVA_RELIC, PickupType.COIN)
            MapTheme.ASHEN_WASTELAND -> listOf(PickupType.FURY, PickupType.NOVA_RELIC, PickupType.COIN)
            MapTheme.FROST_GARDEN -> listOf(PickupType.HEAL, PickupType.MAGNET, PickupType.COIN)
            MapTheme.VOID_ARCHIVE -> listOf(PickupType.NOVA_RELIC, PickupType.FURY, PickupType.MAGNET)
            MapTheme.SUNKEN_TEMPLE -> listOf(PickupType.HEAL, PickupType.FURY, PickupType.COIN)
            MapTheme.SKY_CITADEL -> listOf(PickupType.MAGNET, PickupType.FURY, PickupType.COIN)
            MapTheme.ABYSS_FORGE -> listOf(PickupType.NOVA_RELIC, PickupType.FURY, PickupType.HEAL)
        }
        val doctrineLoot = doctrineBossLootTable(waveEvolutionStage())
        val effectiveLootTable = if (doctrineLoot.isEmpty()) lootTable else lootTable + doctrineLoot + doctrineLoot
        val dropCount = if (enemy.isMajorBoss) 4 else 2
        var spawned = 0
        for (index in 0 until dropCount) {
            val type = effectiveLootTable[random.nextInt(effectiveLootTable.size)]
            val rarity = when {
                enemy.isMajorBoss && index == 0 -> PickupRarity.EPIC
                index == 0 -> PickupRarity.RARE
                random.nextFloat() < 0.35f -> PickupRarity.RARE
                else -> PickupRarity.COMMON
            }
            if (spawnWorldPickupNear(enemy.x, enemy.y, type, rarity)) {
                spawned += 1
            }
        }

        when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> {
                runCoinMultiplier = (runCoinMultiplier + 0.08f).coerceAtMost(6f)
            }

            MapTheme.CRYSTAL_CAVE -> {
                runXpMultiplier = (runXpMultiplier + 0.12f).coerceAtMost(6f)
                luck = (luck + 1).coerceAtMost(40)
            }

            MapTheme.ASHEN_WASTELAND -> {
                runDamageMultiplier = (runDamageMultiplier + 0.14f).coerceAtMost(4.5f)
                furyTimer = max(furyTimer, 7.5f)
            }

            MapTheme.FROST_GARDEN -> {
                armor = (armor + 0.05f).coerceAtMost(0.75f)
                playerHp = (playerHp + maxPlayerHp * 0.18f).coerceAtMost(maxPlayerHp)
            }

            MapTheme.VOID_ARCHIVE -> {
                luck = (luck + 2).coerceAtMost(40)
                runCoinMultiplier = (runCoinMultiplier + 0.12f).coerceAtMost(6f)
            }

            MapTheme.SUNKEN_TEMPLE -> {
                lifeSteal = (lifeSteal + 0.02f).coerceAtMost(0.4f)
                runXpMultiplier = (runXpMultiplier + 0.08f).coerceAtMost(6f)
            }

            MapTheme.SKY_CITADEL -> {
                dodgeChance = (dodgeChance + 0.05f).coerceAtMost(0.6f)
                moveSpeed += 0.18f
                runCoinMultiplier = (runCoinMultiplier + 0.10f).coerceAtMost(6f)
            }

            MapTheme.ABYSS_FORGE -> {
                runDamageMultiplier = (runDamageMultiplier + 0.16f).coerceAtMost(4.5f)
                armor = (armor + 0.05f).coerceAtMost(0.75f)
                furyTimer = max(furyTimer, 8.2f)
            }
        }

        when (enemy.bossVariant) {
            BossVariant.CRIMSON_REVENANT -> {
                lifeSteal = (lifeSteal + 0.015f).coerceAtMost(0.4f)
                runDamageMultiplier = (runDamageMultiplier + 0.06f).coerceAtMost(4.5f)
            }

            BossVariant.IRON_WARDEN -> {
                armor = (armor + 0.04f).coerceAtMost(0.75f)
                maxPlayerHp *= 1.03f
                playerHp = (playerHp + maxPlayerHp * 0.08f).coerceAtMost(maxPlayerHp)
            }

            BossVariant.STORM_WEAVER -> {
                fireRateMultiplier = (fireRateMultiplier + 0.07f).coerceAtMost(3.6f)
                dodgeChance = (dodgeChance + 0.03f).coerceAtMost(0.6f)
            }

            BossVariant.CHRONO_TYRANT -> {
                runXpMultiplier = (runXpMultiplier + 0.10f).coerceAtMost(6f)
                luck = (luck + 2).coerceAtMost(40)
            }

            BossVariant.BLIGHT_MATRIARCH -> {
                runCoinMultiplier = (runCoinMultiplier + 0.10f).coerceAtMost(6f)
                spawnWorldPickupNear(enemy.x, enemy.y, PickupType.HEAL, PickupRarity.RARE)
            }

            BossVariant.DUSK_REAPER -> {
                critChance = (critChance + 0.035f).coerceAtMost(0.75f)
                executeChance = (executeChance + 0.03f).coerceAtMost(0.45f)
            }

            BossVariant.TITAN_FORGE -> {
                runDamageMultiplier = (runDamageMultiplier + 0.08f).coerceAtMost(4.5f)
                spawnWorldPickupNear(enemy.x, enemy.y, PickupType.FURY, PickupRarity.RARE)
            }

            BossVariant.VOID_ORACLE -> {
                runCoinMultiplier = (runCoinMultiplier + 0.08f).coerceAtMost(6f)
                runXpMultiplier = (runXpMultiplier + 0.08f).coerceAtMost(6f)
                spawnWorldPickupNear(enemy.x, enemy.y, PickupType.NOVA_RELIC, PickupRarity.RARE)
            }

            null -> Unit
        }
        val doctrineLootNote = applyDoctrineBossLootBonus(enemy)

        return if (spawned > 0) {
            "$spawned relic drops scattered from ${bossName(enemy.bossArchetype, enemy.bossVariant)}.$doctrineLootNote"
        } else {
            "${bossName(enemy.bossArchetype, enemy.bossVariant)} left no relic drops.$doctrineLootNote"
        }
    }

    private fun spawnWorldPickupNear(
        x: Float,
        y: Float,
        type: PickupType,
        rarity: PickupRarity,
        fromRelicConvoy: Boolean = false
    ): Boolean {
        repeat(12) {
            val angle = random.nextFloat() * 360f
            val dir = directionFromAngle(angle)
            val radius = 0.8f + random.nextFloat() * 1.6f
            val px = (x + dir.first * radius).coerceIn(1f, WORLD_WIDTH - 1f)
            val py = (y + dir.second * radius).coerceIn(1f, WORLD_HEIGHT - 1f)
            val clearObstacles = !collidesObstacle(px, py, PICKUP_RADIUS + 0.12f)
            val clearPickups = worldPickups.none { distance(px, py, it.x, it.y) < 0.8f }
            if (clearObstacles && clearPickups) {
                worldPickups.add(WorldPickup(px, py, type, rarity, fromRelicConvoy = fromRelicConvoy))
                runDiscoveredPickups.add(type)
                return true
            }
        }
        return false
    }

    private fun collectAllGemsForXp(): Int {
        if (gems.isEmpty()) {
            return 0
        }

        var total = 0
        for (gem in gems) {
            total += gem.value
        }
        gems.clear()
        addXp(total)
        return total
    }

    private fun updateBeamEffects(deltaTime: Float) {
        var index = beamEffects.lastIndex
        while (index >= 0) {
            beamEffects[index].ttl -= deltaTime
            if (beamEffects[index].ttl <= 0f) {
                beamEffects.removeAt(index)
            }
            index -= 1
        }
    }

    private fun killEnemy(index: Int) {
        val enemy = enemies.removeAt(index)
        registerComboKill(enemy)
        val soulGain = when {
            enemy.isBoss && enemy.isMajorBoss -> 9
            enemy.isBoss -> 6
            enemy.isStoryElite -> 5
            enemy.isElite -> 3
            enemy.kind == EnemyKind.STALKER || enemy.kind == EnemyKind.SIEGE_BEAST -> 2
            else -> 1
        }
        addRevenantSoulCharge(soulGain)
        kills += 1
        runKillsByEnemy[enemy.kind] = (runKillsByEnemy[enemy.kind] ?: 0) + 1
        activeMapEvent?.type?.let { eventType ->
            runMapEventKillCounts[eventType] = (runMapEventKillCounts[eventType] ?: 0) + 1
            runMapEventBestWave[eventType] = max(runMapEventBestWave[eventType] ?: 0, wave)
        }
        registerObjectiveProgress(ObjectiveType.KILL_ENEMIES)

        if (enemy.gemValue >= 2) {
            awardRunCurrency(1, allowComboBonus = true)
        }
        if (enemy.isElite) {
            runEliteKills += 1
            registerObjectiveProgress(ObjectiveType.KILL_ELITES)
            awardRunCurrency(3 + wave / 6, allowComboBonus = true)
            if (random.nextFloat() < 0.18f) {
                runLoreFragments += 1
            }
        }
        if (enemy.isStoryElite) {
            runStoryEliteKills += 1
            val bounty = awardRunCurrency(
                10 + wave + storyProgressTier * 3,
                multiplier = 1.28f,
                allowComboBonus = true
            )
            runLoreFragments += 1
            val sigilBonus = if (random.nextFloat() < 0.38f) 1 else 0
            runStorySigils += sigilBonus
            if (random.nextFloat() < 0.60f) {
                val type = if (random.nextFloat() < 0.5f) PickupType.MAGNET else PickupType.FURY
                spawnWorldPickupNear(enemy.x, enemy.y, type, PickupRarity.RARE)
            }
            val isMapMiniboss = enemy.phaseStage >= 1
            val isSignatureNemesis = enemy.phaseStage >= 3
            if (isSignatureNemesis) {
                runSignatureNemesisKills += 1
            }
            latestEvent = if (sigilBonus > 0) {
                "Story elite neutralized. +$bounty coins, +1 lore, +1 sigil."
            } else {
                "Story elite neutralized. +$bounty coins, +1 lore."
            }
            if (isMapMiniboss) {
                val lootNote = dropMapMinibossLoot(enemy)
                if (isSignatureNemesis) {
                    latestEvent = "Signature Nemesis defeated: ${mapSignatureNemesisTitle()}. $lootNote"
                    pushRunBanner("Signature Nemesis Defeated", duration = 3.1f)
                } else {
                    latestEvent = "Map miniboss defeated. $lootNote"
                    pushRunBanner("Map Miniboss Defeated", duration = 2.6f)
                }
            }
        }
        if (enemy.isBoss) {
            runBossKills += 1
            registerObjectiveProgress(ObjectiveType.KILL_BOSSES)
            val baseBounty = if (enemy.isMajorBoss) 24 + wave * 3 else 16 + wave * 2
            val bounty = awardRunCurrency(
                baseBounty,
                multiplier = if (enemy.isMajorBoss) 1.5f else 1.3f,
                allowComboBonus = true
            )
            val fragmentBonus = when (selectedMapTheme) {
                MapTheme.VOID_ARCHIVE -> if (enemy.isMajorBoss) 3 else 2
                MapTheme.SUNKEN_TEMPLE -> if (enemy.isMajorBoss) 3 else 2
                MapTheme.ABYSS_FORGE -> if (enemy.isMajorBoss) 3 else 2
                MapTheme.SKY_CITADEL -> if (enemy.isMajorBoss) 2 else 2
                else -> if (enemy.isMajorBoss) 2 else 1
            }
            runLoreFragments += fragmentBonus
            val lootNote = dropBossLoot(enemy)
            latestEvent = "Boss defeated. +$bounty coins, +$fragmentBonus lore fragments. $lootNote"
        }

        val drops = if (enemy.gemValue >= 3 && random.nextFloat() < 0.35f) 2 else 1
        repeat(drops) {
            var dropX = (enemy.x + random.nextFloat() * 0.8f - 0.4f).coerceIn(0f, WORLD_WIDTH)
            var dropY = (enemy.y + random.nextFloat() * 0.8f - 0.4f).coerceIn(0f, WORLD_HEIGHT)
            if (collidesObstacle(dropX, dropY, GEM_RADIUS + 0.1f)) {
                val dir = directionFromAngle(random.nextFloat() * 360f)
                dropX = (enemy.x + dir.first * (ENEMY_RADIUS + 1.0f)).coerceIn(0f, WORLD_WIDTH)
                dropY = (enemy.y + dir.second * (ENEMY_RADIUS + 1.0f)).coerceIn(0f, WORLD_HEIGHT)
            }
            gems.add(
                Gem(
                    x = dropX,
                    y = dropY,
                    value = enemy.gemValue
                )
            )
        }

        if (enemy.kind == EnemyKind.SAPPER && !enemy.isBoss) {
            val blastRadius = if (enemy.isElite || enemy.isStoryElite) 3.4f else 2.6f
            if (distance(playerX, playerY, enemy.x, enemy.y) <= blastRadius) {
                val blastDamage = (6.5f + wave * 0.34f + if (enemy.isElite) 3.2f else 0f)
                    .coerceAtLeast(4f)
                playerHp = (playerHp - blastDamage).coerceAtLeast(0f)
                if (playerHp <= 0f) {
                    isGameOver = true
                    latestEvent = "A sapper detonation ended the run."
                } else {
                    latestEvent = "Sapper blast erupted nearby."
                }
            }
            if (enemies.size < 92 && random.nextFloat() < if (enemy.isElite) 0.56f else 0.34f) {
                val spawnCount = if (enemy.isElite) 2 else 1
                repeat(spawnCount) {
                    val angle = random.nextFloat() * 360f
                    val dir = directionFromAngle(angle)
                    val sx = (enemy.x + dir.first * 1.2f).coerceIn(1f, WORLD_WIDTH - 1f)
                    val sy = (enemy.y + dir.second * 1.2f).coerceIn(1f, WORLD_HEIGHT - 1f)
                    if (collidesObstacle(sx, sy, ENEMY_RADIUS + 0.08f)) {
                        return@repeat
                    }
                    enemies.add(
                        Enemy(
                            x = sx,
                            y = sy,
                            hp = (1 + wave / 18).coerceAtLeast(1),
                            maxHp = (1 + wave / 18).coerceAtLeast(1),
                            speed = 3.9f + wave * 0.11f,
                            contactDamage = (5.8f + wave * 0.23f) *
                                selectedRunContract.enemyDamageMultiplier *
                                campaignEnemyDamageMultiplier,
                            gemValue = 1,
                            kind = EnemyKind.SWARMER,
                            affix = null,
                            behaviorPhase = random.nextFloat() * 6.28318f
                        )
                    )
                    runDiscoveredEnemies.add(EnemyKind.SWARMER)
                }
            }
        }

        if (enemy.kind == EnemyKind.LEECH && random.nextFloat() < 0.24f) {
            spawnWorldPickupNear(enemy.x, enemy.y, PickupType.HEAL, PickupRarity.COMMON)
        }

        if (enemy.kind == EnemyKind.ARTILLERIST && random.nextFloat() < 0.20f) {
            spawnWorldPickupNear(enemy.x, enemy.y, PickupType.MAGNET, PickupRarity.COMMON)
        }

        if (enemy.kind == EnemyKind.STALKER && random.nextFloat() < 0.22f) {
            spawnWorldPickupNear(enemy.x, enemy.y, PickupType.FURY, PickupRarity.COMMON)
        }

        if (enemy.kind == EnemyKind.SIEGE_BEAST && random.nextFloat() < 0.26f) {
            spawnWorldPickupNear(enemy.x, enemy.y, PickupType.NOVA_RELIC, PickupRarity.RARE)
        }

        if (enemy.affix == EnemyAffix.SPLITTER && enemies.size < 90) {
            repeat(2) {
                val spawnX = (enemy.x + random.nextFloat() * 1.4f - 0.7f).coerceIn(1f, WORLD_WIDTH - 1f)
                val spawnY = (enemy.y + random.nextFloat() * 1.4f - 0.7f).coerceIn(1f, WORLD_HEIGHT - 1f)
                if (collidesObstacle(spawnX, spawnY, ENEMY_RADIUS)) {
                    return@repeat
                }
                enemies.add(
                    Enemy(
                        x = spawnX,
                        y = spawnY,
                        hp = (enemy.maxHp / 3).coerceAtLeast(1),
                        maxHp = (enemy.maxHp / 3).coerceAtLeast(1),
                        speed = (enemy.speed * 1.18f).coerceAtMost(8.8f),
                        contactDamage = enemy.contactDamage * 0.68f,
                        gemValue = (enemy.gemValue / 2).coerceAtLeast(1),
                        kind = EnemyKind.RUNNER,
                        affix = null,
                        isElite = false,
                        isBoss = false,
                        behaviorPhase = random.nextFloat() * 6.28318f
                    )
                )
                runDiscoveredEnemies.add(EnemyKind.RUNNER)
            }
        }

        applyDoctrineDeathResponse(enemy)

        if (enemy.affix == EnemyAffix.VOLATILE) {
            val blastRadius = if (enemy.isBoss) 3.6f else 2.2f
            if (distance(playerX, playerY, enemy.x, enemy.y) <= blastRadius) {
                playerHp = (playerHp - (8f + wave * 0.4f)).coerceAtLeast(0f)
                if (playerHp <= 0f) {
                    isGameOver = true
                    latestEvent = "A volatile explosion ended the run."
                }
            }
        }
    }

    private fun spawnDoctrineMinionNear(sourceX: Float, sourceY: Float, kind: EnemyKind, elitePulse: Boolean = false): Boolean {
        if (enemies.size >= 98) {
            return false
        }
        val spawnKind = enforceEnemyFamilyGate(kind)
        val evolutionStage = waveEvolutionStage()
        repeat(6) {
            val dir = directionFromAngle(random.nextFloat() * 360f)
            val radius = 0.9f + random.nextFloat() * 1.4f
            val sx = (sourceX + dir.first * radius).coerceIn(1f, WORLD_WIDTH - 1f)
            val sy = (sourceY + dir.second * radius).coerceIn(1f, WORLD_HEIGHT - 1f)
            if (distance(sx, sy, playerX, playerY) < 1.4f) {
                return@repeat
            }
            if (collidesObstacle(sx, sy, ENEMY_RADIUS + 0.06f)) {
                return@repeat
            }

            val hp = (1 + wave / 16 + evolutionStage / 2 + if (elitePulse) 1 else 0).coerceAtLeast(1)
            val speedBase = 3.1f + wave * 0.03f + evolutionStage * 0.05f
            val speed = when (spawnKind) {
                EnemyKind.SWARMER -> speedBase * 1.18f
                EnemyKind.RUNNER -> speedBase * 1.12f
                EnemyKind.BLINKER -> speedBase * 1.08f
                else -> speedBase
            }.coerceIn(1.2f, 8.9f)
            val damage = (4.2f + wave * 0.20f + evolutionStage * 0.45f) *
                selectedRunContract.enemyDamageMultiplier *
                campaignEnemyDamageMultiplier *
                if (elitePulse) 1.12f else 1f
            enemies.add(
                Enemy(
                    x = sx,
                    y = sy,
                    hp = hp,
                    maxHp = hp,
                    speed = speed,
                    contactDamage = damage.coerceAtLeast(1f),
                    gemValue = 1,
                    kind = spawnKind,
                    affix = if (elitePulse && random.nextFloat() < 0.18f) EnemyAffix.FAST else null,
                    behaviorPhase = random.nextFloat() * 6.28318f
                )
            )
            runDiscoveredEnemies.add(spawnKind)
            return true
        }
        return false
    }

    private fun applyDoctrineDeathResponse(enemy: Enemy) {
        if (activeEvolutionDoctrine == EnemyEvolutionDoctrine.DORMANT || wave < 8) {
            return
        }
        val stage = waveEvolutionStage().coerceIn(1, 6)
        when (activeEvolutionDoctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> {
                if (enemy.isBoss || !isPredatorDoctrineFamily(enemy.kind)) {
                    return
                }
                val spawnChance = (0.06f + stage * 0.015f).coerceAtMost(0.24f)
                if (random.nextFloat() < spawnChance) {
                    val kind = if (random.nextFloat() < 0.6f) EnemyKind.RUNNER else EnemyKind.STALKER
                    val spawned = spawnDoctrineMinionNear(
                        sourceX = enemy.x,
                        sourceY = enemy.y,
                        kind = kind,
                        elitePulse = enemy.isElite || enemy.isStoryElite
                    )
                    if (spawned && random.nextFloat() < 0.24f) {
                        latestEvent = "Predator doctrine called reinforcements."
                    }
                }
            }

            EnemyEvolutionDoctrine.BULWARK_MATRIX -> {
                if (!isBulwarkDoctrineFamily(enemy.kind)) {
                    return
                }
                val chance = (0.09f + stage * 0.014f).coerceAtMost(0.28f)
                if (random.nextFloat() < chance) {
                    val pickupType = if (random.nextFloat() < 0.62f) PickupType.COIN else PickupType.HEAL
                    val rarity = if (enemy.isElite || enemy.isStoryElite) PickupRarity.RARE else PickupRarity.COMMON
                    spawnWorldPickupNear(enemy.x, enemy.y, pickupType, rarity)
                }
            }

            EnemyEvolutionDoctrine.NECRO_SWARM -> {
                if (enemy.isBoss) {
                    return
                }
                val spawnChance = (0.10f + stage * 0.02f).coerceAtMost(0.32f)
                if (random.nextFloat() < spawnChance) {
                    val kind = if (random.nextFloat() < 0.68f) EnemyKind.SWARMER else EnemyKind.LEECH
                    spawnDoctrineMinionNear(
                        sourceX = enemy.x,
                        sourceY = enemy.y,
                        kind = kind,
                        elitePulse = enemy.isElite || enemy.isStoryElite
                    )
                }
            }

            EnemyEvolutionDoctrine.SIEGE_BATTERY -> {
                if (enemy.isBoss || !isSiegeDoctrineFamily(enemy.kind)) {
                    return
                }
                val detonationChance = (0.07f + stage * 0.015f).coerceAtMost(0.24f)
                if (random.nextFloat() < detonationChance) {
                    val blastRadius = (1.4f + stage * 0.18f).coerceAtMost(2.8f)
                    if (distance(playerX, playerY, enemy.x, enemy.y) <= blastRadius) {
                        val blastDamage = (3.2f + wave * 0.12f + stage).coerceAtLeast(2.8f)
                        playerHp = (playerHp - blastDamage).coerceAtLeast(0f)
                        if (playerHp <= 0f) {
                            isGameOver = true
                            latestEvent = "Siege doctrine detonation ended the run."
                        }
                    }
                }
            }

            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> {
                val chance = (0.11f + stage * 0.02f).coerceAtMost(0.36f)
                if (random.nextFloat() < chance) {
                    when (random.nextInt(3)) {
                        0 -> {
                            val rarity = if (enemy.isElite || enemy.isStoryElite) PickupRarity.RARE else PickupRarity.COMMON
                            spawnWorldPickupNear(enemy.x, enemy.y, PickupType.MAGNET, rarity)
                        }

                        1 -> {
                            val rarity = if (enemy.isElite || enemy.isStoryElite) PickupRarity.RARE else PickupRarity.COMMON
                            spawnWorldPickupNear(enemy.x, enemy.y, PickupType.COIN, rarity)
                        }

                        else -> {
                            addXp((enemy.gemValue + stage).coerceIn(1, 14), allowComboBonus = false)
                        }
                    }
                }
                if (!enemy.isBoss && enemy.isElite && random.nextFloat() < 0.14f) {
                    spawnDoctrineMinionNear(
                        sourceX = enemy.x,
                        sourceY = enemy.y,
                        kind = EnemyKind.BLINKER,
                        elitePulse = true
                    )
                }
            }

            EnemyEvolutionDoctrine.DORMANT -> Unit
        }
    }

    private fun addXp(amount: Int, allowComboBonus: Boolean = true) {
        if (amount <= 0) {
            return
        }

        val comboMultiplier = if (allowComboBonus) comboXpMultiplier() else 1f
        val scaledAmount = (
            amount.toFloat() *
                runXpMultiplier *
                hazardXpMultiplier *
                mapEventXpMultiplier *
                selectedRunContract.xpMultiplier *
                comboMultiplier *
                campaignXpMultiplier *
                (1f + luck * 0.01f)
            ).toInt().coerceAtLeast(1)
        xp += scaledAmount
        var leveledUp = false

        while (xp >= xpToNext) {
            xp -= xpToNext
            level += 1
            xpToNext = nextXpForLevel(level)
            pendingLevelUps += 1
            leveledUp = true
        }

        if (leveledUp) {
            val slotGain = refreshPassiveSlotCap()
            if (slotGain > 0) {
                pushRunBanner("Passive Slot +$slotGain", duration = 2.2f)
                latestEvent = "Level up ready. Passive slot unlocked ($passiveSlotsText)."
            } else {
                latestEvent = "Level up ready. Choose an upgrade."
            }
        }
    }

    private fun maybeOpenLevelUp() {
        if (pendingLevelUps > 0 && !isChoosingUpgrade) {
            isChoosingUpgrade = true
            buildUpgradeChoices()
        }
    }

    private fun buildUpgradeChoices() {
        val pool = buildUpgradePool().toMutableList()
        val picks = mutableListOf<UpgradeOption>()
        val draft = mutableListOf<UpgradeOption>()
        val drawCount = (3 + luck / 6).coerceIn(3, 6)

        while (draft.size < drawCount && pool.isNotEmpty()) {
            val option = pool.removeAt(random.nextInt(pool.size))
            draft.add(option)
        }

        draft.sortByDescending { upgradePriority(it.id) + random.nextInt(3) }
        for (option in draft) {
            if (picks.size >= 3) {
                break
            }
            picks.add(option)
        }

        while (picks.size < 3) {
            picks.add(UpgradeOption("hp_boost", "Vitality", "+30 max HP and heal 30."))
        }

        _levelUpChoices.clear()
        _levelUpChoices.addAll(picks)
    }

    private fun upgradePriority(id: String): Int {
        if (id.startsWith("passive_")) {
            return 8
        }
        return when (id) {
            "weapon_bolt",
            "weapon_spread",
            "weapon_aura",
            "weapon_prism",
            "weapon_comet" -> 10

            "contract_resolve",
            "battle_frenzy" -> 7

            "crit_chance",
            "crit_damage",
            "execute",
            "lifesteal" -> 6

            "coin_rate",
            "xp_rate",
            "luck" -> 5

            "lore_hunt",
            "map_attune" -> 5

            "armor",
            "dodge",
            "hp_boost" -> 4

            else -> 3
        }
    }

    private fun buildUpgradePool(): List<UpgradeOption> {
        val options = mutableListOf<UpgradeOption>()

        options.add(UpgradeOption("hp_boost", "Vitality", "+30 max HP and heal 30."))
        options.add(UpgradeOption("move_speed", "Quickstep", "+0.45 move speed."))
        options.add(UpgradeOption("fire_rate", "Rapid Casting", "+12% fire rate."))
        options.add(UpgradeOption("damage", "Arcane Force", "+1 projectile damage."))
        options.add(UpgradeOption("pickup", "Magnetism", "+0.9 pickup range."))
        options.add(UpgradeOption("coin_boost", "Prospector", "+25 instant run coins."))

        if (critChance < 0.45f) {
            options.add(UpgradeOption("crit_chance", "Precision", "+4% crit chance."))
        }
        if (critDamageBonus < 2.4f) {
            options.add(UpgradeOption("crit_damage", "Lethal Focus", "+35% crit damage."))
        }
        if (lifeSteal < 0.16f) {
            options.add(UpgradeOption("lifesteal", "Blood Harvest", "+1.2% lifesteal."))
        }
        if (armor < 0.55f) {
            options.add(UpgradeOption("armor", "Runic Guard", "+6% damage reduction."))
        }
        if (dodgeChance < 0.35f) {
            options.add(UpgradeOption("dodge", "Ghoststep", "+3% dodge chance."))
        }
        if (executeChance < 0.30f) {
            options.add(UpgradeOption("execute", "Executioner", "+4% execute chance on low-HP non-bosses."))
        }
        if (luck < 20) {
            options.add(UpgradeOption("luck", "Fortune Sigil", "+1 luck and better relic rarity."))
        }
        options.add(UpgradeOption("lore_hunt", "Relic Cartographer", "+1 lore fragment, +1 luck."))
        if (mapPickupMultiplier < 1.35f) {
            options.add(UpgradeOption("map_attune", "Map Attunement", "Relics spawn faster on this map."))
        }
        if (runCoinMultiplier < 3f) {
            options.add(UpgradeOption("coin_rate", "Greed Engine", "+16% run coin gain."))
        }
        if (runXpMultiplier < 2.5f) {
            options.add(UpgradeOption("xp_rate", "Scholar Tome", "+14% XP gain."))
        }
        options.add(UpgradeOption("battle_frenzy", "Battle Frenzy", "+18% damage, +8% threat scaling."))
        if (selectedRunContract != RunContract.STANDARD) {
            options.add(UpgradeOption("contract_resolve", "Contract Resolve", "+12% damage and +12% run coin gain."))
        }
        addPassiveUpgradeOptions(options)

        addWeaponUpgradeOption(
            options = options,
            id = "weapon_bolt",
            level = boltLevel,
            evolved = boltEvolved,
            unlockTitle = "Bolt",
            upgradeLabel = "Bolt",
            unlockDescription = "Core rapid-fire weapon.",
            upgradeDescription = "More bolts and stronger shots.",
            evolveDescription = "Become Arcane Bolt with heavy burst fire."
        )

        addWeaponUpgradeOption(
            options = options,
            id = "weapon_spread",
            level = spreadLevel,
            evolved = spreadEvolved,
            unlockTitle = "Spread Shot",
            upgradeLabel = "Spread",
            unlockDescription = "Fire fan-shaped volleys.",
            upgradeDescription = "More pellets and wider coverage.",
            evolveDescription = "Become Bladestorm spread."
        )

        addWeaponUpgradeOption(
            options = options,
            id = "weapon_aura",
            level = auraLevel,
            evolved = auraEvolved,
            unlockTitle = "Aura",
            upgradeLabel = "Aura",
            unlockDescription = "Periodic area damage around player.",
            upgradeDescription = "Increase aura radius and power.",
            evolveDescription = "Become Inferno Aura with stronger pulses."
        )

        addWeaponUpgradeOption(
            options = options,
            id = "weapon_prism",
            level = prismLevel,
            evolved = prismEvolved,
            unlockTitle = "Prism Ring",
            upgradeLabel = "Prism",
            unlockDescription = "Launch rotating radial shards.",
            upgradeDescription = "More shards and higher prism damage.",
            evolveDescription = "Evolve into Spectrum Ring."
        )

        addWeaponUpgradeOption(
            options = options,
            id = "weapon_comet",
            level = cometLevel,
            evolved = cometEvolved,
            unlockTitle = "Comet Strike",
            upgradeLabel = "Comet",
            unlockDescription = "Call down explosive meteor strikes.",
            upgradeDescription = "Bigger impacts and stronger shards.",
            evolveDescription = "Evolve into Starfall cataclysm."
        )

        return options
    }

    private fun addPassiveUpgradeOptions(options: MutableList<UpgradeOption>) {
        val candidates = mutableListOf<UpgradeOption>()
        for (passive in passiveCatalog()) {
            val level = passiveLevel(passive.id)
            if (level >= passive.maxLevel) {
                continue
            }
            val needsSlot = level <= 0
            if (needsSlot && equippedPassiveCount() >= passiveSlotCap) {
                continue
            }
            val title = if (level <= 0) {
                "Socket ${passive.title}"
            } else {
                "${passive.title} Lv${level + 1}"
            }
            val slotText = if (needsSlot) "Uses a relic slot." else "Upgrade existing relic."
            val description =
                "${passive.description} Tags ${passive.tags.joinToString("/") { it.name.lowercase() }}. $slotText"
            candidates.add(
                UpgradeOption(
                    id = "passive_${passive.id}",
                    title = title,
                    description = description
                )
            )
        }
        candidates.shuffle(random)
        options.addAll(candidates.take(4))
    }

    private fun addWeaponUpgradeOption(
        options: MutableList<UpgradeOption>,
        id: String,
        level: Int,
        evolved: Boolean,
        unlockTitle: String,
        upgradeLabel: String,
        unlockDescription: String,
        upgradeDescription: String,
        evolveDescription: String
    ) {
        val evolveRequirement = weaponEvolutionRequirement()
        if (level == 0) {
            options.add(UpgradeOption(id, "Unlock $unlockTitle", unlockDescription))
            return
        }

        if (level < evolveRequirement) {
            options.add(UpgradeOption(id, "$upgradeLabel Lv${level + 1}", upgradeDescription))
            return
        }

        if (!evolved) {
            options.add(UpgradeOption(id, "Evolve $upgradeLabel", evolveDescription))
            return
        }

        options.add(UpgradeOption(id, "$upgradeLabel Mastery", "+1 global projectile damage."))
    }

    private fun applyUpgrade(option: UpgradeOption) {
        when (option.id) {
            "hp_boost" -> {
                maxPlayerHp += 30f
                playerHp = (playerHp + 30f).coerceAtMost(maxPlayerHp)
                latestEvent = "Vitality increased."
            }

            "move_speed" -> {
                moveSpeed += 0.45f
                latestEvent = "Movement speed increased."
            }

            "fire_rate" -> {
                fireRateMultiplier = (fireRateMultiplier + 0.12f).coerceAtMost(3.5f)
                latestEvent = "Casting speed increased."
            }

            "damage" -> {
                projectileDamageBonus += 1
                latestEvent = "Projectiles hit harder."
            }

            "pickup" -> {
                pickupRange += 0.9f
                latestEvent = "Pickup range increased."
            }

            "coin_boost" -> {
                val payout = awardRunCurrency(25)
                latestEvent = "Prospector bonus: +$payout run coins."
            }

            "crit_chance" -> {
                critChance = (critChance + 0.04f).coerceAtMost(0.75f)
                latestEvent = "Precision increased to ${critChancePercent}% crit chance."
            }

            "crit_damage" -> {
                critDamageBonus = (critDamageBonus + 0.35f).coerceAtMost(3.5f)
                latestEvent = "Critical power increased."
            }

            "lifesteal" -> {
                lifeSteal = (lifeSteal + 0.012f).coerceAtMost(0.4f)
                latestEvent = "Blood harvest increased to ${lifeStealPercent}%."
            }

            "armor" -> {
                armor = (armor + 0.06f).coerceAtMost(0.75f)
                latestEvent = "Runic guard now mitigates ${armorPercent}% damage."
            }

            "dodge" -> {
                dodgeChance = (dodgeChance + 0.03f).coerceAtMost(0.6f)
                latestEvent = "Ghoststep chance ${dodgePercent}%."
            }

            "execute" -> {
                executeChance = (executeChance + 0.04f).coerceAtMost(0.45f)
                latestEvent = "Execution threshold improved."
            }

            "luck" -> {
                luck = (luck + 1).coerceAtMost(40)
                latestEvent = "Fortune sigil raised luck to $luck."
            }

            "lore_hunt" -> {
                runLoreFragments += 1
                luck = (luck + 1).coerceAtMost(40)
                latestEvent = "Relic trail uncovered. +1 lore fragment."
            }

            "map_attune" -> {
                mapPickupMultiplier = (mapPickupMultiplier + 0.08f).coerceAtMost(1.4f)
                pickupSpawnCooldown =
                    pickupSpawnCooldown /
                        (1.04f + mapPickupMultiplier * 0.03f).coerceAtLeast(1f)
                latestEvent = "${selectedMapTheme.title} resonates with relic energy."
            }

            "coin_rate" -> {
                runCoinMultiplier = (runCoinMultiplier + 0.16f).coerceAtMost(6f)
                latestEvent = "Greed engine boosted run economy."
            }

            "xp_rate" -> {
                runXpMultiplier = (runXpMultiplier + 0.14f).coerceAtMost(6f)
                latestEvent = "Scholar tome boosted XP gains."
            }

            "battle_frenzy" -> {
                runDamageMultiplier = (runDamageMultiplier + 0.18f).coerceAtMost(4.5f)
                bonusThreatMultiplier = (bonusThreatMultiplier + 0.08f).coerceAtMost(2.8f)
                latestEvent = "Battle frenzy engaged. Threat is rising."
            }

            "contract_resolve" -> {
                runDamageMultiplier = (runDamageMultiplier + 0.12f).coerceAtMost(4.5f)
                runCoinMultiplier = (runCoinMultiplier + 0.12f).coerceAtMost(6f)
                latestEvent = "Contract resolve amplified rewards."
            }

            "weapon_bolt" -> {
                upgradeWeapon(WeaponType.BOLT)
            }

            "weapon_spread" -> {
                upgradeWeapon(WeaponType.SPREAD)
            }

            "weapon_aura" -> {
                upgradeWeapon(WeaponType.AURA)
            }

            "weapon_prism" -> {
                upgradeWeapon(WeaponType.PRISM)
            }

            "weapon_comet" -> {
                upgradeWeapon(WeaponType.COMET)
            }

            else -> {
                if (option.id.startsWith("passive_")) {
                    val passiveId = option.id.removePrefix("passive_")
                    if (!applyPassiveUpgrade(passiveId)) {
                        latestEvent = "Passive upgrade failed."
                    }
                }
            }
        }
    }

    private fun upgradeWeapon(type: WeaponType) {
        when (type) {
            WeaponType.BOLT -> {
                when {
                    boltLevel < weaponEvolutionRequirement() -> {
                        boltLevel += 1
                        latestEvent = "Bolt upgraded to Lv$boltLevel."
                    }

                    !boltEvolved -> {
                        boltEvolved = true
                        runEvolvedWeapons.add(WeaponType.BOLT)
                        latestEvent = "Bolt evolved into Arcane Bolt!"
                    }

                    else -> {
                        projectileDamageBonus += 1
                        latestEvent = "Bolt mastery granted +1 damage."
                    }
                }
            }

            WeaponType.SPREAD -> {
                when {
                    spreadLevel == 0 -> {
                        spreadLevel = 1
                        latestEvent = "Spread Shot unlocked."
                    }

                    spreadLevel < weaponEvolutionRequirement() -> {
                        spreadLevel += 1
                        latestEvent = "Spread upgraded to Lv$spreadLevel."
                    }

                    !spreadEvolved -> {
                        spreadEvolved = true
                        runEvolvedWeapons.add(WeaponType.SPREAD)
                        latestEvent = "Spread evolved into Bladestorm!"
                    }

                    else -> {
                        projectileDamageBonus += 1
                        latestEvent = "Spread mastery granted +1 damage."
                    }
                }
            }

            WeaponType.AURA -> {
                when {
                    auraLevel == 0 -> {
                        auraLevel = 1
                        latestEvent = "Aura unlocked."
                    }

                    auraLevel < weaponEvolutionRequirement() -> {
                        auraLevel += 1
                        latestEvent = "Aura upgraded to Lv$auraLevel."
                    }

                    !auraEvolved -> {
                        auraEvolved = true
                        runEvolvedWeapons.add(WeaponType.AURA)
                        latestEvent = "Aura evolved into Inferno Aura!"
                    }

                    else -> {
                        projectileDamageBonus += 1
                        latestEvent = "Aura mastery granted +1 damage."
                    }
                }
            }

            WeaponType.PRISM -> {
                when {
                    prismLevel == 0 -> {
                        prismLevel = 1
                        latestEvent = "Prism Ring unlocked."
                    }

                    prismLevel < weaponEvolutionRequirement() -> {
                        prismLevel += 1
                        latestEvent = "Prism upgraded to Lv$prismLevel."
                    }

                    !prismEvolved -> {
                        prismEvolved = true
                        runEvolvedWeapons.add(WeaponType.PRISM)
                        latestEvent = "Prism evolved into Spectrum Ring!"
                    }

                    else -> {
                        projectileDamageBonus += 1
                        latestEvent = "Prism mastery granted +1 damage."
                    }
                }
            }

            WeaponType.COMET -> {
                when {
                    cometLevel == 0 -> {
                        cometLevel = 1
                        latestEvent = "Comet Strike unlocked."
                    }

                    cometLevel < weaponEvolutionRequirement() -> {
                        cometLevel += 1
                        latestEvent = "Comet upgraded to Lv$cometLevel."
                    }

                    !cometEvolved -> {
                        cometEvolved = true
                        runEvolvedWeapons.add(WeaponType.COMET)
                        latestEvent = "Comet evolved into Starfall!"
                    }

                    else -> {
                        projectileDamageBonus += 1
                        latestEvent = "Comet mastery granted +1 damage."
                    }
                }
            }
        }
        trackWeaponState(type)
    }

    private fun trackWeaponState(type: WeaponType) {
        val level = when (type) {
            WeaponType.BOLT -> boltLevel
            WeaponType.SPREAD -> spreadLevel
            WeaponType.AURA -> auraLevel
            WeaponType.PRISM -> prismLevel
            WeaponType.COMET -> cometLevel
        }
        val evolved = when (type) {
            WeaponType.BOLT -> boltEvolved
            WeaponType.SPREAD -> spreadEvolved
            WeaponType.AURA -> auraEvolved
            WeaponType.PRISM -> prismEvolved
            WeaponType.COMET -> cometEvolved
        }
        if (level > 0) {
            runDiscoveredWeapons.add(type)
        }
        if (evolved) {
            runEvolvedWeapons.add(type)
        }
    }

    private fun mapPrimaryEventType(): MapEventType {
        return when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> MapEventType.MEADOW_HARVEST
            MapTheme.CRYSTAL_CAVE -> MapEventType.CRYSTAL_RESONANCE
            MapTheme.ASHEN_WASTELAND -> MapEventType.ASHEN_OVERHEAT
            MapTheme.FROST_GARDEN -> MapEventType.FROST_WHITEOUT
            MapTheme.VOID_ARCHIVE -> MapEventType.VOID_CONVERGENCE
            MapTheme.SUNKEN_TEMPLE -> MapEventType.TIDAL_SURGE
            MapTheme.SKY_CITADEL -> MapEventType.SKY_GALE
            MapTheme.ABYSS_FORGE -> MapEventType.FORGE_MELTDOWN
        }
    }

    private fun mapEventKickoffText(type: MapEventType): String {
        return when (type) {
            MapEventType.MEADOW_HARVEST ->
                "Map Event: Meadow Harvest boosted coin and XP extraction."

            MapEventType.CRYSTAL_RESONANCE ->
                "Map Event: Crystal Resonance sharpened arcane output."

            MapEventType.ASHEN_OVERHEAT ->
                "Map Event: Ashen Overheat turned the zone into a damage race."

            MapEventType.FROST_WHITEOUT ->
                "Map Event: Frost Whiteout reduced enemy momentum."

            MapEventType.VOID_CONVERGENCE ->
                "Map Event: Void Convergence accelerated all combat loops."

            MapEventType.TIDAL_SURGE ->
                "Map Event: Tidal Surge empowered mobility and coin flow."

            MapEventType.SKY_GALE ->
                "Map Event: Sky Gale increased speed, dodges, and spawn pressure."

            MapEventType.FORGE_MELTDOWN ->
                "Map Event: Forge Meltdown ignited a high-risk overdrive cycle."
        }
    }

    private fun maybeTriggerMapEvent(): String {
        if (wave < 5 || wave % 5 != 0 || lastMapEventWave == wave) {
            return ""
        }
        val baselineChance = (
            0.42f +
                storyProgressTier * 0.02f +
                (selectedRunContract.threatMultiplier - 1f) * 0.25f +
                (wave / 40f) * 0.16f
            ).coerceIn(0.35f, 0.90f)
        val chance = if (activeMapEvent != null) {
            (baselineChance - 0.18f).coerceAtLeast(0.22f)
        } else {
            baselineChance
        }
        if (random.nextFloat() > chance) {
            return ""
        }

        lastMapEventWave = wave
        val mapType = mapPrimaryEventType()
        val wildcard = when (selectedMapTheme) {
            MapTheme.MEADOW_RUINS -> listOf(MapEventType.TIDAL_SURGE, MapEventType.FROST_WHITEOUT)
            MapTheme.CRYSTAL_CAVE -> listOf(MapEventType.VOID_CONVERGENCE, MapEventType.SKY_GALE)
            MapTheme.ASHEN_WASTELAND -> listOf(MapEventType.FORGE_MELTDOWN, MapEventType.VOID_CONVERGENCE)
            MapTheme.FROST_GARDEN -> listOf(MapEventType.MEADOW_HARVEST, MapEventType.CRYSTAL_RESONANCE)
            MapTheme.VOID_ARCHIVE -> listOf(MapEventType.CRYSTAL_RESONANCE, MapEventType.FORGE_MELTDOWN)
            MapTheme.SUNKEN_TEMPLE -> listOf(MapEventType.MEADOW_HARVEST, MapEventType.VOID_CONVERGENCE)
            MapTheme.SKY_CITADEL -> listOf(MapEventType.CRYSTAL_RESONANCE, MapEventType.TIDAL_SURGE)
            MapTheme.ABYSS_FORGE -> listOf(MapEventType.ASHEN_OVERHEAT, MapEventType.VOID_CONVERGENCE)
        }
        val selectedType = if (wave >= 20 && random.nextFloat() < 0.26f) {
            wildcard[random.nextInt(wildcard.size)]
        } else {
            mapType
        }
        val duration = (17f + random.nextFloat() * 6f + storyProgressTier * 0.35f).coerceIn(14f, 28f)
        activeMapEvent = ActiveMapEvent(selectedType, duration, duration)
        runDiscoveredMapEvents.add(selectedType)
        runMapEventBestWave[selectedType] = max(runMapEventBestWave[selectedType] ?: 0, wave)
        pushRunBanner("Map Event: ${mapEventName(selectedType)}", duration = 3.1f)

        when (selectedType) {
            MapEventType.MEADOW_HARVEST ->
                spawnWorldPickupNear(playerX, playerY, PickupType.COIN, PickupRarity.RARE)

            MapEventType.CRYSTAL_RESONANCE ->
                spawnWorldPickupNear(playerX, playerY, PickupType.MAGNET, PickupRarity.RARE)

            MapEventType.ASHEN_OVERHEAT ->
                spawnWorldPickupNear(playerX, playerY, PickupType.FURY, PickupRarity.RARE)

            MapEventType.FROST_WHITEOUT ->
                spawnWorldPickupNear(playerX, playerY, PickupType.HEAL, PickupRarity.RARE)

            MapEventType.VOID_CONVERGENCE ->
                spawnWorldPickupNear(playerX, playerY, PickupType.NOVA_RELIC, PickupRarity.RARE)

            MapEventType.TIDAL_SURGE ->
                spawnWorldPickupNear(playerX, playerY, PickupType.HEAL, PickupRarity.EPIC)

            MapEventType.SKY_GALE ->
                spawnWorldPickupNear(playerX, playerY, PickupType.MAGNET, PickupRarity.EPIC)

            MapEventType.FORGE_MELTDOWN ->
                spawnWorldPickupNear(playerX, playerY, PickupType.FURY, PickupRarity.EPIC)
        }

        return mapEventKickoffText(selectedType)
    }

    private fun triggerDoctrineAnomaly(stage: Int): String {
        if (activeEvolutionDoctrine == EnemyEvolutionDoctrine.DORMANT || stage < 2) {
            return ""
        }
        val chance = when (activeEvolutionDoctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> 0.30f
            EnemyEvolutionDoctrine.BULWARK_MATRIX -> 0.28f
            EnemyEvolutionDoctrine.NECRO_SWARM -> 0.32f
            EnemyEvolutionDoctrine.SIEGE_BATTERY -> 0.31f
            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> 0.34f
            EnemyEvolutionDoctrine.DORMANT -> 0f
        } + stage * 0.03f
        if (random.nextFloat() > chance.coerceAtMost(0.82f)) {
            return ""
        }

        return when (activeEvolutionDoctrine) {
            EnemyEvolutionDoctrine.PREDATOR_PACK -> {
                moveSpeed += 0.14f + stage * 0.02f
                dodgeChance = (dodgeChance + 0.016f + stage * 0.002f).coerceAtMost(0.6f)
                val spawnCount = if (stage >= 5) 2 else 1
                repeat(spawnCount) { spawnEnemy(kindOverride = EnemyKind.RUNNER) }
                spawnWorldPickupNear(playerX, playerY, PickupType.FURY, if (stage >= 5) PickupRarity.EPIC else PickupRarity.RARE)
                pushRunBanner("Doctrine Anomaly: Predator Surge", duration = 2.8f)
                "Anomaly: Predator surge overclocked pursuit vectors."
            }

            EnemyEvolutionDoctrine.BULWARK_MATRIX -> {
                val heal = maxPlayerHp * (0.14f + stage * 0.012f)
                playerHp = (playerHp + heal).coerceAtMost(maxPlayerHp)
                armor = (armor + 0.024f + stage * 0.003f).coerceAtMost(0.75f)
                if (random.nextFloat() < 0.45f) {
                    spawnEnemy(kindOverride = EnemyKind.JUGGERNAUT)
                }
                spawnWorldPickupNear(playerX, playerY, PickupType.HEAL, if (stage >= 5) PickupRarity.EPIC else PickupRarity.RARE)
                pushRunBanner("Doctrine Anomaly: Bulwark Pulse", duration = 2.8f)
                "Anomaly: Bulwark pulse reinforced your frontline."
            }

            EnemyEvolutionDoctrine.NECRO_SWARM -> {
                runXpMultiplier = (runXpMultiplier + 0.06f + stage * 0.010f).coerceAtMost(6f)
                lifeSteal = (lifeSteal + 0.008f + stage * 0.0015f).coerceAtMost(0.4f)
                runLoreFragments += 1
                spawnWorldPickupNear(playerX, playerY, PickupType.MAGNET, PickupRarity.RARE)
                if (random.nextFloat() < 0.62f) {
                    spawnEnemy(kindOverride = EnemyKind.SWARMER)
                }
                if (stage >= 5 && random.nextFloat() < 0.42f) {
                    spawnEnemy(kindOverride = EnemyKind.LEECH)
                }
                pushRunBanner("Doctrine Anomaly: Necro Bloom", duration = 2.8f)
                "Anomaly: Necro bloom fed recursive swarm pressure."
            }

            EnemyEvolutionDoctrine.SIEGE_BATTERY -> {
                runDamageMultiplier = (runDamageMultiplier + 0.08f + stage * 0.011f).coerceAtMost(4.5f)
                furyTimer = max(furyTimer, 7.0f + stage * 0.9f)
                spawnWorldPickupNear(playerX, playerY, PickupType.NOVA_RELIC, PickupRarity.RARE)
                if (random.nextFloat() < 0.64f) {
                    spawnEnemy(kindOverride = EnemyKind.SAPPER)
                }
                if (stage >= 4 && random.nextFloat() < 0.46f) {
                    spawnEnemy(kindOverride = EnemyKind.ARTILLERIST)
                }
                pushRunBanner("Doctrine Anomaly: Siege Volley", duration = 2.8f)
                "Anomaly: Siege doctrine ignited a munitions overheat cycle."
            }

            EnemyEvolutionDoctrine.PARADOX_SYNTHESIS -> {
                val payout = awardRunCurrency(24 + wave * 2 + stage * 8, multiplier = 1.14f)
                runCoinMultiplier = (runCoinMultiplier + 0.05f + stage * 0.007f).coerceAtMost(6f)
                runXpMultiplier = (runXpMultiplier + 0.05f + stage * 0.007f).coerceAtMost(6f)
                if (random.nextFloat() < 0.48f) {
                    runStorySigils += 1
                }
                val relic = PickupType.values()[random.nextInt(PickupType.values().size)]
                spawnWorldPickupNear(playerX, playerY, relic, if (stage >= 5) PickupRarity.EPIC else PickupRarity.RARE)
                if (!maybeSpawnStoryElite(force = true)) {
                    spawnEnemy(kindOverride = EnemyKind.BLINKER)
                    if (stage >= 5 && random.nextFloat() < 0.4f) {
                        spawnEnemy(kindOverride = EnemyKind.STALKER)
                    }
                }
                pushRunBanner("Doctrine Anomaly: Paradox Cascade", duration = 3.0f)
                "Anomaly: Paradox cascade extracted +$payout coins and warped elite pressure."
            }

            EnemyEvolutionDoctrine.DORMANT -> ""
        }
    }

    private fun triggerWaveAnomaly(): String {
        if (wave < 6 || wave % 6 != 0 || lastAnomalyWave == wave) {
            return ""
        }
        lastAnomalyWave = wave

        val doctrineAnomaly = triggerDoctrineAnomaly(waveEvolutionStage())
        if (doctrineAnomaly.isNotEmpty()) {
            return doctrineAnomaly
        }

        if (selectedMapTheme == MapTheme.SKY_CITADEL && random.nextFloat() < 0.36f) {
            moveSpeed += 0.20f
            dodgeChance = (dodgeChance + 0.025f).coerceAtMost(0.6f)
            spawnWorldPickupNear(playerX, playerY, PickupType.MAGNET, PickupRarity.RARE)
            return "Anomaly: Jetstream Corridor surged mobility through the citadel."
        }
        if (selectedMapTheme == MapTheme.ABYSS_FORGE && random.nextFloat() < 0.40f) {
            runDamageMultiplier = (runDamageMultiplier + 0.10f).coerceAtMost(4.5f)
            armor = (armor + 0.02f).coerceAtMost(0.75f)
            spawnWorldPickupNear(playerX, playerY, PickupType.NOVA_RELIC, PickupRarity.RARE)
            return "Anomaly: Forge Overheat amplified weapon output."
        }
        if (selectedHero == HeroType.CHRONOMANCER && random.nextFloat() < 0.32f) {
            heroChronoPulseTimer = (heroChronoPulseTimer + 2.1f).coerceAtMost(5.4f)
            runXpMultiplier = (runXpMultiplier + 0.07f).coerceAtMost(6f)
            return "Anomaly: Chrono Echo extended your pulse window."
        }
        if (selectedHero == HeroType.REVENANT && random.nextFloat() < 0.30f) {
            heroRevenantSoul = (heroRevenantSoul + 10).coerceAtMost(60)
            playerHp = (playerHp + maxPlayerHp * 0.08f).coerceAtMost(maxPlayerHp)
            return "Anomaly: Soulstorm flooded revenant reserves."
        }
        if (selectedHero == HeroType.ALCHEMIST && random.nextFloat() < 0.34f) {
            repeat(2) {
                val type = if (random.nextBoolean()) PickupType.MAGNET else PickupType.NOVA_RELIC
                spawnWorldPickupNear(playerX, playerY, type, PickupRarity.RARE)
            }
            return "Anomaly: Catalyst bloom spawned emergency relics."
        }
        when (storyPathMode) {
            StoryPathMode.WARDEN -> if (random.nextFloat() < 0.22f) {
                armor = (armor + 0.04f).coerceAtMost(0.75f)
                playerHp = (playerHp + maxPlayerHp * 0.15f).coerceAtMost(maxPlayerHp)
                if (random.nextFloat() < 0.45f) {
                    spawnEnemy(kindOverride = EnemyKind.SIEGE_BEAST)
                }
                return "Anomaly: Warden bulwark reinforced your line."
            }

            StoryPathMode.BROKER -> if (random.nextFloat() < 0.22f) {
                val payout = awardRunCurrency(34 + wave * 3 + storyPathPoints / 12, multiplier = 1.14f)
                runCoinMultiplier = (runCoinMultiplier + 0.09f).coerceAtMost(6f)
                return "Anomaly: Broker arbitrage extracted +$payout coins."
            }

            StoryPathMode.PARADOX -> if (random.nextFloat() < 0.24f) {
                runDamageMultiplier = (runDamageMultiplier + 0.10f).coerceAtMost(4.5f)
                runXpMultiplier = (runXpMultiplier + 0.08f).coerceAtMost(6f)
                if (random.nextFloat() < 0.55f) {
                    spawnEnemy(kindOverride = EnemyKind.STALKER)
                }
                return "Anomaly: Paradox splice accelerated elite recursion."
            }

            StoryPathMode.NONE -> Unit
        }

        return when (random.nextInt(5)) {
            0 -> {
                val payout = awardRunCurrency(24 + wave * 2, multiplier = 1.1f)
                runCoinMultiplier = (runCoinMultiplier + 0.07f).coerceAtMost(6f)
                "Anomaly: Golden Tempest spilled +$payout coins."
            }

            1 -> {
                runXpMultiplier = (runXpMultiplier + 0.10f).coerceAtMost(6f)
                spawnWorldPickupNear(playerX, playerY, PickupType.MAGNET, PickupRarity.RARE)
                "Anomaly: Scholar's Echo increased XP flow."
            }

            2 -> {
                runDamageMultiplier = (runDamageMultiplier + 0.12f).coerceAtMost(4.5f)
                bonusThreatMultiplier = (bonusThreatMultiplier + 0.05f).coerceAtMost(2.8f)
                "Anomaly: Blood Moon empowered both sides."
            }

            3 -> {
                playerHp = (playerHp + maxPlayerHp * 0.22f).coerceAtMost(maxPlayerHp)
                armor = (armor + 0.03f).coerceAtMost(0.75f)
                "Anomaly: Sanctuary Pulse restored your frontline."
            }

            4 -> {
                repeat(2) { spawnEnemy() }
                runLoreFragments += 1
                "Anomaly: Rift Breach released hunters (+1 lore)."
            }

            else -> {
                if (maybeSpawnStoryElite(force = true)) {
                    "Anomaly: Chronicle Rift deployed a story elite captain."
                } else {
                    val fallback = awardRunCurrency(20 + wave, multiplier = 1.08f)
                    "Anomaly: Chronicle surge redirected into +$fallback coins."
                }
            }
        }
    }

    private fun updateWave() {
        if (waveTimer > 0f) {
            return
        }

        wave += 1
        registerObjectiveProgress(ObjectiveType.REACH_WAVE, absoluteValue = wave)
        val waveDurationScale = (selectedRunContract.spawnMultiplier * activeRunTwist.spawnMultiplier).coerceIn(0.85f, 1.55f)
        waveTimer = (15f / waveDurationScale).coerceIn(9f, 17f)
        val waveHeal = (7f + armor * 12f).coerceAtLeast(4f)
        playerHp = (playerHp + waveHeal).coerceAtMost(maxPlayerHp)
        val bonus = awardRunCurrency(4 + wave + luck / 2)
        val scriptedStoryElite = wave >= 12 && wave % 7 == 0 && maybeSpawnStoryElite(force = true)
        val mapMinibossSpawned = maybeSpawnMapEliteMiniboss()
        val doctrineChampionSpawned = maybeSpawnDoctrineChampion()
        val mapEventNote = maybeTriggerMapEvent()
        val mutatorNote = triggerLegendaryMutatorsIfNeeded()
        var tierNote = ""
        var evolutionNote = ""
        var doctrineNote = ""
        val newThreatTier = waveThreatTier()
        if (newThreatTier > currentThreatTier) {
            currentThreatTier = newThreatTier
            val tierName = waveThreatTierName(newThreatTier)
            val tierHint = waveThreatTierHint(newThreatTier)
            tierNote = " Threat Tier $newThreatTier activated: $tierName. $tierHint"
            pushRunBanner("Threat Tier $newThreatTier: $tierName", duration = 2.2f)
        }
        val newEvolutionStage = waveEvolutionStage()
        if (newEvolutionStage > currentEvolutionStage) {
            currentEvolutionStage = newEvolutionStage
            runHighestEvolutionStage = max(runHighestEvolutionStage, currentEvolutionStage)
            val stageName = waveEvolutionStageName(newEvolutionStage)
            val stageHint = waveEvolutionStageHint(newEvolutionStage)
            evolutionNote = " Evolution Stage $newEvolutionStage activated: $stageName. $stageHint"
            pushRunBanner("Evolution $newEvolutionStage: $stageName", duration = 2.4f)
            doctrineNote = activateEvolutionDoctrine(newEvolutionStage, forceDifferent = true)
        } else if (newEvolutionStage > 0) {
            runHighestEvolutionStage = max(runHighestEvolutionStage, newEvolutionStage)
            val doctrineInterval = when {
                newEvolutionStage >= 5 -> 4
                newEvolutionStage >= 3 -> 6
                else -> 8
            }
            val shouldRefreshDoctrine = activeEvolutionDoctrine == EnemyEvolutionDoctrine.DORMANT ||
                (wave - lastEvolutionDoctrineWave >= doctrineInterval && wave % doctrineInterval == 0)
            if (shouldRefreshDoctrine) {
                doctrineNote = activateEvolutionDoctrine(newEvolutionStage, forceDifferent = true)
            }
        }
        if (wave % 8 == 0) {
            runLoreFragments += 1
        }
        val miniInterval = if (selectedRunContract.bossRush) 4 else 5
        val majorInterval = if (selectedRunContract.bossRush) 8 else 10
        val waveMessage = when {
            wave % majorInterval == 0 -> "Wave $wave reached. Major boss pressure rising. +$bonus coins."
            wave % miniInterval == 0 -> "Wave $wave reached. Mini-boss warning. +$bonus coins."
            else -> "Wave $wave surged. Bonus +$bonus run coins."
        }
        val anomalyNote = triggerWaveAnomaly()
        val baseMessage = if (wave % 4 == 0) {
            val hint = secretHintText()
            if (hint.isEmpty()) waveMessage else "$waveMessage $hint"
        } else {
            waveMessage
        }
        val eliteNote = buildString {
            if (scriptedStoryElite) {
                append(" Story elite signal detected.")
            }
            if (mapMinibossSpawned) {
                append(" Map miniboss deployed.")
            }
            if (doctrineChampionSpawned) {
                append(" Doctrine champion deployed.")
            }
        }
        latestEvent = if (anomalyNote.isEmpty()) {
            if (mapEventNote.isEmpty()) {
                "$baseMessage$eliteNote"
            } else {
                "$baseMessage $mapEventNote$eliteNote"
            }
        } else {
            if (mapEventNote.isEmpty()) {
                "$baseMessage $anomalyNote$eliteNote"
            } else {
                "$baseMessage $mapEventNote $anomalyNote$eliteNote"
            }
        }
        if (tierNote.isNotEmpty()) {
            latestEvent = "$latestEvent$tierNote"
        }
        if (mutatorNote.isNotEmpty()) {
            latestEvent = "$latestEvent $mutatorNote"
        }
        if (evolutionNote.isNotEmpty()) {
            latestEvent = "$latestEvent$evolutionNote"
        }
        if (doctrineNote.isNotEmpty()) {
            latestEvent = "$latestEvent$doctrineNote"
        }
        if (wave >= 10) {
            val directiveText = "Director: ${combatDirectiveLabel(combatDirective)}."
            latestEvent = "$latestEvent $directiveText"
        }
        if (weeklyMutatorLabel.isNotEmpty() && wave % 7 == 0) {
            latestEvent = "$latestEvent Weekly: $weeklyMutatorLabel."
        }
    }

    private fun nextXpForLevel(level: Int): Int {
        val curveBoost = if (level > 28) (level - 28) * 1.9f else 0f
        val value = 8f + level * 4.8f + level * level * 0.75f + curveBoost
        return value.toInt().coerceAtLeast(10)
    }

    private fun secretHintText(): String {
        val target = secretSpots
            .asSequence()
            .filter { !it.discovered }
            .minByOrNull { squaredDistance(playerX, playerY, it.x, it.y) } ?: return ""
        val dx = target.x - playerX
        val dy = target.y - playerY
        val horizontal = when {
            dx > 1.2f -> "east"
            dx < -1.2f -> "west"
            else -> ""
        }
        val vertical = when {
            dy > 1.2f -> "south"
            dy < -1.2f -> "north"
            else -> ""
        }
        val direction = when {
            horizontal.isNotEmpty() && vertical.isNotEmpty() -> "$vertical-$horizontal"
            horizontal.isNotEmpty() -> horizontal
            vertical.isNotEmpty() -> vertical
            else -> "nearby"
        }
        return "A hidden cache pulses to the $direction."
    }

    private fun scaledOutgoingDamage(base: Int): Int {
        if (base <= 0) {
            return 1
        }
        return (base.toFloat() * runDamageMultiplier * hazardDamageMultiplier * mapEventDamageMultiplier)
            .toInt()
            .coerceAtLeast(1)
    }

    private fun criticalDamageMultiplier(): Float {
        return 1.5f + critDamageBonus.coerceIn(0.35f, 3.5f)
    }

    private fun isCriticalHit(): Boolean {
        val chance = critChance.coerceIn(0f, 0.75f)
        return chance > 0f && random.nextFloat() < chance
    }

    private fun onPlayerDealtDamage(damage: Int) {
        if (damage <= 0 || lifeSteal <= 0f || playerHp <= 0f) {
            return
        }
        val heal = damage * lifeSteal.coerceIn(0f, 0.4f)
        if (heal > 0f) {
            playerHp = (playerHp + heal).coerceAtMost(maxPlayerHp)
        }
    }

    private fun maybeExecuteEnemy(enemy: Enemy): Boolean {
        if (enemy.isBoss) {
            return false
        }
        val chance = executeChance.coerceIn(0f, 0.45f)
        if (chance <= 0f) {
            return false
        }
        val threshold = (0.18f + luck * 0.008f).coerceAtMost(0.55f)
        return enemy.hp > 0 && enemy.hp <= enemy.maxHp * threshold && random.nextFloat() < chance
    }

    private fun rotate(x: Float, y: Float, degrees: Float): Pair<Float, Float> {
        if (abs(degrees) < 0.001f) {
            return x to y
        }

        val radians = Math.toRadians(degrees.toDouble())
        val cosV = cos(radians).toFloat()
        val sinV = sin(radians).toFloat()
        return (x * cosV - y * sinV) to (x * sinV + y * cosV)
    }

    private fun directionFromAngle(degrees: Float): Pair<Float, Float> {
        val radians = Math.toRadians(degrees.toDouble())
        return cos(radians).toFloat() to sin(radians).toFloat()
    }

    private fun distance(ax: Float, ay: Float, bx: Float, by: Float): Float {
        return hypot((ax - bx).toDouble(), (ay - by).toDouble()).toFloat()
    }

    private fun squaredDistance(ax: Float, ay: Float, bx: Float, by: Float): Float {
        val dx = ax - bx
        val dy = ay - by
        return dx * dx + dy * dy
    }

    private data class WeaponFireConfig(
        val cooldown: Float,
        val damage: Int,
        val count: Int,
        val spread: Float,
        val speed: Float,
        val ttl: Float,
        val pierce: Int
    )

    private data class CometConfig(
        val cooldown: Float,
        val impactDamage: Int,
        val radius: Float,
        val shardCount: Int,
        val shardDamage: Int
    )

    private fun boltConfig(): WeaponFireConfig {
        val base = when (boltLevel) {
            1 -> WeaponFireConfig(0.55f, 2, 1, 0f, 16.5f, 1.1f, 0)
            2 -> WeaponFireConfig(0.48f, 2, 2, 8f, 17.2f, 1.15f, 0)
            3 -> WeaponFireConfig(0.42f, 3, 2, 10f, 18f, 1.2f, 0)
            4 -> WeaponFireConfig(0.36f, 3, 3, 16f, 18.5f, 1.25f, 1)
            else -> WeaponFireConfig(0.32f, 4, 3, 18f, 19f, 1.3f, 1)
        }

        return if (boltEvolved) {
            base.copy(
                cooldown = base.cooldown * 0.72f,
                damage = base.damage + 2,
                count = base.count + 1,
                spread = (base.spread + 10f).coerceAtMost(40f),
                speed = base.speed + 2.4f,
                ttl = base.ttl + 0.2f,
                pierce = base.pierce + 1
            )
        } else {
            base
        }
    }

    private fun spreadConfig(): WeaponFireConfig {
        val base = when (spreadLevel) {
            1 -> WeaponFireConfig(1.25f, 1, 4, 34f, 13.5f, 0.9f, 0)
            2 -> WeaponFireConfig(1.10f, 1, 5, 38f, 14.2f, 0.95f, 0)
            3 -> WeaponFireConfig(0.98f, 2, 6, 42f, 14.8f, 1.0f, 0)
            4 -> WeaponFireConfig(0.88f, 2, 7, 46f, 15.2f, 1.05f, 1)
            else -> WeaponFireConfig(0.80f, 2, 8, 50f, 15.7f, 1.1f, 1)
        }

        return if (spreadEvolved) {
            base.copy(
                cooldown = base.cooldown * 0.7f,
                damage = base.damage + 2,
                count = base.count + 2,
                spread = (base.spread + 14f).coerceAtMost(80f),
                speed = base.speed + 1.6f,
                ttl = base.ttl + 0.25f,
                pierce = base.pierce + 1
            )
        } else {
            base
        }
    }

    private fun prismConfig(): WeaponFireConfig {
        val base = when (prismLevel) {
            1 -> WeaponFireConfig(1.20f, 2, 6, 0f, 11f, 1.20f, 0)
            2 -> WeaponFireConfig(1.05f, 2, 8, 0f, 11.8f, 1.25f, 0)
            3 -> WeaponFireConfig(0.92f, 3, 10, 0f, 12.6f, 1.30f, 1)
            4 -> WeaponFireConfig(0.82f, 3, 12, 0f, 13.3f, 1.40f, 1)
            else -> WeaponFireConfig(0.74f, 4, 14, 0f, 14f, 1.45f, 1)
        }

        return if (prismEvolved) {
            base.copy(
                cooldown = base.cooldown * 0.72f,
                damage = base.damage + 2,
                count = base.count + 4,
                speed = base.speed + 2f,
                ttl = base.ttl + 0.2f,
                pierce = base.pierce + 1
            )
        } else {
            base
        }
    }

    private fun cometConfig(): CometConfig {
        val base = when (cometLevel) {
            1 -> CometConfig(2.40f, 5, 2.4f, 6, 2)
            2 -> CometConfig(2.10f, 6, 2.7f, 7, 2)
            3 -> CometConfig(1.90f, 7, 3.0f, 8, 3)
            4 -> CometConfig(1.70f, 8, 3.4f, 9, 3)
            else -> CometConfig(1.50f, 10, 3.8f, 10, 4)
        }

        return if (cometEvolved) {
            base.copy(
                cooldown = base.cooldown * 0.72f,
                impactDamage = base.impactDamage + 4,
                radius = base.radius + 0.8f,
                shardCount = base.shardCount + 4,
                shardDamage = base.shardDamage + 2
            )
        } else {
            base
        }
    }
}
