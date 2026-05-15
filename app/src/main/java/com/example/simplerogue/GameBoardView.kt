package com.example.simplerogue

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.os.SystemClock
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

class GameBoardView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {
    companion object {
        private const val SHEET_TILE_SIZE = 16
        private const val ISO_X_SCALE = 0.90f
        private const val ISO_Y_SCALE = 0.46f
        private const val ISO_HEIGHT_SCALE = 0.68f
        private const val ISO_CAMERA_Y = 0.34f
        private const val MIN_CAMERA_ZOOM = 0.72f
        private const val MAX_CAMERA_ZOOM = 1.42f
        private const val CAMERA_ZOOM_STEP = 0.14f
    }

    private fun scaledSp(value: Float): Float {
        return resources.displayMetrics.density * resources.configuration.fontScale * value
    }

    private data class StickState(
        var pointerId: Int = -1,
        var active: Boolean = false,
        var originX: Float = 0f,
        var originY: Float = 0f,
        var currentX: Float = 0f,
        var currentY: Float = 0f
    )

    private enum class ModelShape {
        HERO,
        HUMANOID,
        FAST,
        BRUTE,
        SHIELD,
        CASTER,
        GHOST,
        CRAWLER,
        LANCER,
        ARTILLERY,
        SAPPER
    }

    private data class ModelPalette(
        val base: Int,
        val shade: Int,
        val highlight: Int,
        val accent: Int,
        val glow: Int
    )

    enum class ControlScheme {
        STRICT_SPLIT,
        FLEXIBLE_DUAL
    }

    enum class FxDetail {
        LOW,
        MEDIUM,
        HIGH
    }

    enum class CameraMode {
        CLASSIC,
        ISOMETRIC,
        TACTICAL,
        CINEMATIC
    }

    enum class HudMode {
        DETAILED,
        COMPACT,
        MINIMAL,
        CLEAN
    }

    private var game: RogueGame? = null
    private var onMoveInput: ((Float, Float) -> Unit)? = null
    private var onAimInput: ((Float, Float) -> Unit)? = null

    private var inputEnabled = true
    private var controlScheme = ControlScheme.STRICT_SPLIT
    private var manualAimEnabled = true
    private var fxDetail = FxDetail.MEDIUM
    private var cameraMode = CameraMode.ISOMETRIC
    private var cameraZoom = 1f
    private var hudMode = HudMode.COMPACT
    private var showControlGuides = false
    private var showAimHint = true
    private var showDamageOverlay = true

    private val moveStick = StickState()
    private val aimStick = StickState()
    private val zoomOutButtonRect = RectF()
    private val zoomInButtonRect = RectF()
    private val cameraModeButtonRect = RectF()
    private val hudModeButtonRect = RectF()

    private var lastAimX = 1f
    private var lastAimY = 0f
    private var lastMoveX = 0f
    private var lastMoveY = 0f

    private val drawRect = RectF()
    private val tilePath = Path()
    private val borderPath = Path()
    private val prismPath = Path()
    private val bitmapPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        isFilterBitmap = false
        isDither = false
    }

    private val worldBorderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = Color.parseColor("#8895A3B5")
        strokeWidth = 3f
    }

    private val mapTilePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val mapAccentPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 2f
    }

    private val skyHazePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val obstacleFillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val obstacleSidePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val obstacleTopPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val obstacleStrokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 2f
    }

    private val hazardFillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val hazardStrokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 2f
    }

    private val gameOverPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = 0x88000000.toInt()
    }

    private val gameOverTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        textAlign = Paint.Align.CENTER
        textSize = 48f
    }

    private val stickOuterPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#66D7DEE8")
        style = Paint.Style.STROKE
        strokeWidth = 5f
    }

    private val stickInnerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#AAC7D6E8")
        style = Paint.Style.FILL
    }

    private val aimLinePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#A0FFE66D")
        style = Paint.Style.STROKE
        strokeWidth = 3f
    }

    private val controlZonePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val controlZoneDividerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 2f
        color = Color.parseColor("#66A9B4C4")
    }

    private val controlLabelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#AADCE5F5")
        textAlign = Paint.Align.CENTER
        textSize = resources.displayMetrics.density * 11f
    }

    private val projectileGlowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val entityShadowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#6A000000")
    }

    private val entityMotionShadowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#42000000")
    }

    private val entityMotionTrailPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        color = Color.parseColor("#5AF5D57A")
    }

    private val modelAccentPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }

    private val modelGlowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val lowHpVignettePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#AA7B1111")
    }

    private val beamPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
    }

    private val furyRingPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = Color.parseColor("#B8FF7A3A")
        strokeWidth = 4f
    }

    private val furyCorePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#55FF9B5A")
    }

    private val pickupAuraPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
    }

    private val pickupGlowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val enemyRingPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 3f
    }

    private val threatTelegraphPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
    }

    private val threatFillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val heroAuraRingPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 3.5f
    }

    private val heroAuraFillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val comboAuraRingPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 3f
    }

    private val comboAuraFillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val atmosphereDustPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        alpha = 76
    }

    private val bannerCardPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#CC101722")
    }

    private val bannerStrokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = Color.parseColor("#E6FFD166")
        strokeWidth = resources.displayMetrics.density * 1.5f
    }

    private val bannerTitlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FFF2D38A")
        textAlign = Paint.Align.LEFT
        textSize = scaledSp(14f)
        isFakeBoldText = true
    }

    private val bannerBodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FFE8EEF7")
        textAlign = Paint.Align.LEFT
        textSize = scaledSp(12f)
    }

    private val hudPanelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#D20B1118")
    }

    private val hudStrokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = Color.parseColor("#AA8FA9C7")
        strokeWidth = resources.displayMetrics.density * 1.2f
    }

    private val hudTitlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FFF7D987")
        textAlign = Paint.Align.LEFT
        textSize = scaledSp(12f)
        isFakeBoldText = true
    }

    private val hudTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FFF2F6FA")
        textAlign = Paint.Align.LEFT
        textSize = scaledSp(11f)
    }

    private val hudMutedPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#C8B8C6D6")
        textAlign = Paint.Align.LEFT
        textSize = scaledSp(10f)
    }

    private val hudBarBgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#80212B35")
    }

    private val hudHpPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#FF5BE38A")
    }

    private val hudXpPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#FF6BC6FF")
    }

    private val hudCoinPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#FFFFD166")
    }

    private val hudComboPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#FFFF8F66")
    }

    private val viewportButtonPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#D00D141D")
    }

    private val viewportButtonStrokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = Color.parseColor("#B8FFD166")
        strokeWidth = resources.displayMetrics.density * 1.2f
    }

    private val viewportButtonTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FFF7F2D8")
        textAlign = Paint.Align.CENTER
        textSize = scaledSp(12f)
        isFakeBoldText = true
    }

    private val spriteSheet: Bitmap? = decodeSpriteSheet()
    private val floorSheetSprite: Bitmap? = extractSheetTile(0, 0)
    private val playerSheetSprite: Bitmap? = extractSheetTile(1, 0)
    private val enemySheetSprite: Bitmap? = extractSheetTile(2, 0)
    private val eliteEnemySheetSprite: Bitmap? = extractSheetTile(3, 0)
    private val boltSheetSprite: Bitmap? = extractSheetTile(0, 1)
    private val spreadSheetSprite: Bitmap? = extractSheetTile(1, 1)
    private val prismSheetSprite: Bitmap? = extractSheetTile(2, 1)
    private val novaSheetSprite: Bitmap? = extractSheetTile(3, 1)
    private val gemSheetSprite: Bitmap? = extractSheetTile(0, 2)
    private val coinPickupSheetSprite: Bitmap? = extractSheetTile(1, 2)
    private val magnetPickupSheetSprite: Bitmap? = extractSheetTile(2, 2)
    private val healPickupSheetSprite: Bitmap? = extractSheetTile(3, 2)
    private val novaPickupSheetSprite: Bitmap? = extractSheetTile(0, 3)
    private val furyPickupSheetSprite: Bitmap? = extractSheetTile(1, 3)

    private val floorSprite = createSprite(
        rows = arrayOf(
            "abbaabba",
            "baabbaab",
            "abbaabba",
            "baabbaab",
            "abbaabba",
            "baabbaab",
            "abbaabba",
            "baabbaab"
        ),
        palette = mapOf(
            'a' to Color.parseColor("#1A1F28"),
            'b' to Color.parseColor("#1F2630"),
            '.' to Color.TRANSPARENT
        )
    )

    private val playerSprite = createSprite(
        rows = arrayOf(
            "..gg..",
            ".gllg.",
            "gllllg",
            "gllllg",
            ".gllg.",
            "..gg.."
        ),
        palette = mapOf(
            'g' to Color.parseColor("#54F78D"),
            'l' to Color.parseColor("#B4FFD0"),
            '.' to Color.TRANSPARENT
        )
    )

    private val enemySprite = createSprite(
        rows = arrayOf(
            ".rrrr.",
            "rrddrr",
            "rddddr",
            "rddddr",
            "rrddrr",
            ".rrrr."
        ),
        palette = mapOf(
            'r' to Color.parseColor("#F25F5C"),
            'd' to Color.parseColor("#B62A2A"),
            '.' to Color.TRANSPARENT
        )
    )

    private val eliteEnemySprite = createSprite(
        rows = arrayOf(
            ".mmmm.",
            "mmrrmm",
            "mrrrrm",
            "mrrrrm",
            "mmrrmm",
            ".mmmm."
        ),
        palette = mapOf(
            'm' to Color.parseColor("#7A1E1E"),
            'r' to Color.parseColor("#F96D6D"),
            '.' to Color.TRANSPARENT
        )
    )

    private val runnerEnemySprite = createSprite(
        rows = arrayOf(
            "..bb..",
            ".bcyb.",
            "bcyycb",
            "bcyycb",
            ".bcyb.",
            "..bb.."
        ),
        palette = mapOf(
            'b' to Color.parseColor("#4D96FF"),
            'c' to Color.parseColor("#8BD5FF"),
            'y' to Color.parseColor("#D9F2FF"),
            '.' to Color.TRANSPARENT
        )
    )

    private val tankEnemySprite = createSprite(
        rows = arrayOf(
            ".pppp.",
            "pprrpp",
            "prrrrp",
            "prrrrp",
            "pprrpp",
            ".pppp."
        ),
        palette = mapOf(
            'p' to Color.parseColor("#7A4BFF"),
            'r' to Color.parseColor("#E09CFF"),
            '.' to Color.TRANSPARENT
        )
    )

    private val straferEnemySprite = createSprite(
        rows = arrayOf(
            "..oo..",
            ".oyyo.",
            "oyyyyo",
            "oyyyyo",
            ".oyyo.",
            "..oo.."
        ),
        palette = mapOf(
            'o' to Color.parseColor("#F49D37"),
            'y' to Color.parseColor("#FFE7B8"),
            '.' to Color.TRANSPARENT
        )
    )

    private val berserkerEnemySprite = createSprite(
        rows = arrayOf(
            "..ww..",
            ".wrrw.",
            "wrrrrw",
            "wrrrrw",
            ".wrrw.",
            "..ww.."
        ),
        palette = mapOf(
            'w' to Color.parseColor("#FFF7E6"),
            'r' to Color.parseColor("#FF6B6B"),
            '.' to Color.TRANSPARENT
        )
    )

    private val shielderEnemySprite = createSprite(
        rows = arrayOf(
            "..ss..",
            ".sccs.",
            "sccccs",
            "sccccs",
            ".sccs.",
            "..ss.."
        ),
        palette = mapOf(
            's' to Color.parseColor("#4FD3C4"),
            'c' to Color.parseColor("#B5FFF6"),
            '.' to Color.TRANSPARENT
        )
    )

    private val blinkerEnemySprite = createSprite(
        rows = arrayOf(
            "..ii..",
            ".iwwi.",
            "iwyywi",
            "iwyywi",
            ".iwwi.",
            "..ii.."
        ),
        palette = mapOf(
            'i' to Color.parseColor("#7FA8FF"),
            'w' to Color.parseColor("#EAF1FF"),
            'y' to Color.parseColor("#FFD6FF"),
            '.' to Color.TRANSPARENT
        )
    )

    private val juggernautEnemySprite = createSprite(
        rows = arrayOf(
            ".jjjj.",
            "jjrrjj",
            "jrrrrj",
            "jrrrrj",
            "jjrrjj",
            ".jjjj."
        ),
        palette = mapOf(
            'j' to Color.parseColor("#5B2C2C"),
            'r' to Color.parseColor("#FF9B9B"),
            '.' to Color.TRANSPARENT
        )
    )

    private val summonerEnemySprite = createSprite(
        rows = arrayOf(
            "..mm..",
            ".mppm.",
            "mppppm",
            "mppppm",
            ".mppm.",
            "..mm.."
        ),
        palette = mapOf(
            'm' to Color.parseColor("#7C4DFF"),
            'p' to Color.parseColor("#D9C3FF"),
            '.' to Color.TRANSPARENT
        )
    )

    private val lancerEnemySprite = createSprite(
        rows = arrayOf(
            "..ll..",
            ".lccl.",
            "lcyycl",
            "lcyycl",
            ".lccl.",
            "..ll.."
        ),
        palette = mapOf(
            'l' to Color.parseColor("#FF8A65"),
            'c' to Color.parseColor("#FFE0B2"),
            'y' to Color.parseColor("#FFF4E3"),
            '.' to Color.TRANSPARENT
        )
    )

    private val wraithEnemySprite = createSprite(
        rows = arrayOf(
            "..ww..",
            ".wppw.",
            "wpccpw",
            "wpccpw",
            ".wppw.",
            "..ww.."
        ),
        palette = mapOf(
            'w' to Color.parseColor("#7E57C2"),
            'p' to Color.parseColor("#C8B6FF"),
            'c' to Color.parseColor("#ECE4FF"),
            '.' to Color.TRANSPARENT
        )
    )

    private val golemEnemySprite = createSprite(
        rows = arrayOf(
            ".gggg.",
            "ggttgg",
            "gttttg",
            "gttttg",
            "ggttgg",
            ".gggg."
        ),
        palette = mapOf(
            'g' to Color.parseColor("#6D4C41"),
            't' to Color.parseColor("#BCAAA4"),
            '.' to Color.TRANSPARENT
        )
    )

    private val necromancerEnemySprite = createSprite(
        rows = arrayOf(
            "..nn..",
            ".nrrn.",
            "nrmmrn",
            "nrmmrn",
            ".nrrn.",
            "..nn.."
        ),
        palette = mapOf(
            'n' to Color.parseColor("#4A148C"),
            'r' to Color.parseColor("#CE93D8"),
            'm' to Color.parseColor("#F3E5F5"),
            '.' to Color.TRANSPARENT
        )
    )

    private val swarmerEnemySprite = createSprite(
        rows = arrayOf(
            "..ss..",
            ".swws.",
            "swccws",
            "swccws",
            ".swws.",
            "..ss.."
        ),
        palette = mapOf(
            's' to Color.parseColor("#26A69A"),
            'w' to Color.parseColor("#A7FFEB"),
            'c' to Color.parseColor("#E0FFF8"),
            '.' to Color.TRANSPARENT
        )
    )

    private val artilleristEnemySprite = createSprite(
        rows = arrayOf(
            "..aa..",
            ".azza.",
            "azyyza",
            "azyyza",
            ".azza.",
            "..aa.."
        ),
        palette = mapOf(
            'a' to Color.parseColor("#7C6CFF"),
            'z' to Color.parseColor("#C5BBFF"),
            'y' to Color.parseColor("#F6F3FF"),
            '.' to Color.TRANSPARENT
        )
    )

    private val leechEnemySprite = createSprite(
        rows = arrayOf(
            "..ll..",
            ".lrrl.",
            "lryyrl",
            "lryyrl",
            ".lrrl.",
            "..ll.."
        ),
        palette = mapOf(
            'l' to Color.parseColor("#C9184A"),
            'r' to Color.parseColor("#FF4D6D"),
            'y' to Color.parseColor("#FFD6E0"),
            '.' to Color.TRANSPARENT
        )
    )

    private val sapperEnemySprite = createSprite(
        rows = arrayOf(
            "..ss..",
            ".soos.",
            "sorros",
            "sorros",
            ".soos.",
            "..ss.."
        ),
        palette = mapOf(
            's' to Color.parseColor("#5C4033"),
            'o' to Color.parseColor("#FFB347"),
            'r' to Color.parseColor("#FFE3A1"),
            '.' to Color.TRANSPARENT
        )
    )

    private val projectileSprite = createSprite(
        rows = arrayOf(
            "..yy..",
            ".yyyy.",
            "yyyyyy",
            ".yyyy.",
            "..yy.."
        ),
        palette = mapOf(
            'y' to Color.parseColor("#FFE66D"),
            '.' to Color.TRANSPARENT
        )
    )

    private val spreadProjectileSprite = createSprite(
        rows = arrayOf(
            ".oo.",
            "oooo",
            "oooo",
            ".oo."
        ),
        palette = mapOf(
            'o' to Color.parseColor("#FFB347"),
            '.' to Color.TRANSPARENT
        )
    )

    private val prismProjectileSprite = createSprite(
        rows = arrayOf(
            "..cc..",
            ".cyyc.",
            "cyyyyc",
            ".cyyc.",
            "..cc.."
        ),
        palette = mapOf(
            'c' to Color.parseColor("#00C2FF"),
            'y' to Color.parseColor("#7BFFB1"),
            '.' to Color.TRANSPARENT
        )
    )

    private val novaProjectileSprite = createSprite(
        rows = arrayOf(
            "..rr..",
            ".roor.",
            "roooor",
            ".roor.",
            "..rr.."
        ),
        palette = mapOf(
            'r' to Color.parseColor("#FF5E57"),
            'o' to Color.parseColor("#FFD166"),
            '.' to Color.TRANSPARENT
        )
    )

    private val gemSprite = createSprite(
        rows = arrayOf(
            "..cc..",
            ".cxxc.",
            "cxxxxc",
            ".cxxc.",
            "..cc.."
        ),
        palette = mapOf(
            'c' to Color.parseColor("#49C6FF"),
            'x' to Color.parseColor("#A5E5FF"),
            '.' to Color.TRANSPARENT
        )
    )

    private val coinPickupSprite = createSprite(
        rows = arrayOf(
            ".yyyy.",
            "yxxxxy",
            "yxxxxy",
            "yxxxxy",
            ".yyyy."
        ),
        palette = mapOf(
            'y' to Color.parseColor("#F4C542"),
            'x' to Color.parseColor("#FFE08A"),
            '.' to Color.TRANSPARENT
        )
    )

    private val magnetPickupSprite = createSprite(
        rows = arrayOf(
            "r....b",
            "rr..bb",
            "rxxxxb",
            "rxxxxb",
            ".xxxx.",
            "..xx.."
        ),
        palette = mapOf(
            'r' to Color.parseColor("#FF6B6B"),
            'b' to Color.parseColor("#4D96FF"),
            'x' to Color.parseColor("#DDF3FF"),
            '.' to Color.TRANSPARENT
        )
    )

    private val healPickupSprite = createSprite(
        rows = arrayOf(
            "..gg..",
            "..gg..",
            "gggggg",
            "gggggg",
            "..gg..",
            "..gg.."
        ),
        palette = mapOf(
            'g' to Color.parseColor("#56E39F"),
            '.' to Color.TRANSPARENT
        )
    )

    private val novaRelicPickupSprite = createSprite(
        rows = arrayOf(
            "..oo..",
            ".oyyo.",
            "oywwyo",
            "oywwyo",
            ".oyyo.",
            "..oo.."
        ),
        palette = mapOf(
            'o' to Color.parseColor("#FF8A5B"),
            'y' to Color.parseColor("#FFD166"),
            'w' to Color.parseColor("#FFF1C1"),
            '.' to Color.TRANSPARENT
        )
    )

    private val furyPickupSprite = createSprite(
        rows = arrayOf(
            "..ff..",
            ".foof.",
            "foooof",
            ".foof.",
            "..ff.."
        ),
        palette = mapOf(
            'f' to Color.parseColor("#FF5D3A"),
            'o' to Color.parseColor("#FFB55A"),
            '.' to Color.TRANSPARENT
        )
    )

    private val heroModelSpriteMap: Map<RogueGame.HeroType, Bitmap> by lazy {
        mapOf(
            RogueGame.HeroType.VANGUARD to createHeroModel(Color.parseColor("#54F78D"), Color.parseColor("#1B5E43"), Color.parseColor("#C8FFD8"), Color.parseColor("#FFD166")),
            RogueGame.HeroType.RANGER to createHeroModel(Color.parseColor("#6BCB77"), Color.parseColor("#264D35"), Color.parseColor("#DAF7A6"), Color.parseColor("#FFB347")),
            RogueGame.HeroType.ARCANIST to createHeroModel(Color.parseColor("#6BCBFF"), Color.parseColor("#263859"), Color.parseColor("#DDF5FF"), Color.parseColor("#C38BFF")),
            RogueGame.HeroType.WARDEN to createHeroModel(Color.parseColor("#7DA66F"), Color.parseColor("#344936"), Color.parseColor("#E6F7D2"), Color.parseColor("#A6E3A1")),
            RogueGame.HeroType.SHADOW to createHeroModel(Color.parseColor("#9A7CFF"), Color.parseColor("#221A35"), Color.parseColor("#E6DCFF"), Color.parseColor("#FF7AB6")),
            RogueGame.HeroType.TEMPEST to createHeroModel(Color.parseColor("#74D7FF"), Color.parseColor("#1E4054"), Color.parseColor("#E6F8FF"), Color.parseColor("#FFE66D")),
            RogueGame.HeroType.PALADIN to createHeroModel(Color.parseColor("#F2D38A"), Color.parseColor("#5B4428"), Color.parseColor("#FFF3C4"), Color.parseColor("#7BFFB1")),
            RogueGame.HeroType.ASSASSIN to createHeroModel(Color.parseColor("#FF8A65"), Color.parseColor("#3B1E1D"), Color.parseColor("#FFE0B2"), Color.parseColor("#D57BFF")),
            RogueGame.HeroType.DRUID to createHeroModel(Color.parseColor("#8BD36B"), Color.parseColor("#2F4E2B"), Color.parseColor("#E3FFD2"), Color.parseColor("#6BD6C2")),
            RogueGame.HeroType.ENGINEER to createHeroModel(Color.parseColor("#FFB347"), Color.parseColor("#54402A"), Color.parseColor("#FFE7B8"), Color.parseColor("#66CCFF")),
            RogueGame.HeroType.CELESTIAL to createHeroModel(Color.parseColor("#F7F0A8"), Color.parseColor("#3D3D63"), Color.parseColor("#FFFFFF"), Color.parseColor("#8FCBFF")),
            RogueGame.HeroType.SENTINEL to createHeroModel(Color.parseColor("#A5B8C8"), Color.parseColor("#33414C"), Color.parseColor("#E8F1FA"), Color.parseColor("#FFD166")),
            RogueGame.HeroType.CHRONOMANCER to createHeroModel(Color.parseColor("#8AD9FF"), Color.parseColor("#27334F"), Color.parseColor("#E6F8FF"), Color.parseColor("#C38BFF")),
            RogueGame.HeroType.REVENANT to createHeroModel(Color.parseColor("#FF8F9E"), Color.parseColor("#46242F"), Color.parseColor("#FFD6DE"), Color.parseColor("#B9FF73")),
            RogueGame.HeroType.ALCHEMIST to createHeroModel(Color.parseColor("#9AEF9F"), Color.parseColor("#324F39"), Color.parseColor("#E2FFE5"), Color.parseColor("#FFD166"))
        )
    }

    private val enemyBaseSpriteMap: Map<RogueGame.EnemyKind, Bitmap> by lazy {
        mapOf(
            RogueGame.EnemyKind.GRUNT to createEnemyModel(ModelShape.HUMANOID, ModelPalette(Color.parseColor("#E8505B"), Color.parseColor("#7D1F2B"), Color.parseColor("#FF9DA5"), Color.parseColor("#34202A"), Color.parseColor("#FFD166"))),
            RogueGame.EnemyKind.RUNNER to createEnemyModel(ModelShape.FAST, ModelPalette(Color.parseColor("#4D96FF"), Color.parseColor("#1E3A63"), Color.parseColor("#A6D8FF"), Color.parseColor("#D9F2FF"), Color.parseColor("#66CCFF"))),
            RogueGame.EnemyKind.TANK to createEnemyModel(ModelShape.BRUTE, ModelPalette(Color.parseColor("#7A4BFF"), Color.parseColor("#2E2359"), Color.parseColor("#C7B8FF"), Color.parseColor("#4B2E8A"), Color.parseColor("#E09CFF"))),
            RogueGame.EnemyKind.STRAFER to createEnemyModel(ModelShape.FAST, ModelPalette(Color.parseColor("#F49D37"), Color.parseColor("#6C3D18"), Color.parseColor("#FFE7B8"), Color.parseColor("#9A4F19"), Color.parseColor("#FFD166"))),
            RogueGame.EnemyKind.BERSERKER to createEnemyModel(ModelShape.HUMANOID, ModelPalette(Color.parseColor("#FF5E57"), Color.parseColor("#641F22"), Color.parseColor("#FFC2BD"), Color.parseColor("#FFF7E6"), Color.parseColor("#FFB347"))),
            RogueGame.EnemyKind.SHIELDER to createEnemyModel(ModelShape.SHIELD, ModelPalette(Color.parseColor("#4FD3C4"), Color.parseColor("#1C514C"), Color.parseColor("#B5FFF6"), Color.parseColor("#2D8178"), Color.parseColor("#7BFFB1"))),
            RogueGame.EnemyKind.BLINKER to createEnemyModel(ModelShape.GHOST, ModelPalette(Color.parseColor("#7FA8FF"), Color.parseColor("#26375F"), Color.parseColor("#EAF1FF"), Color.parseColor("#FFD6FF"), Color.parseColor("#C38BFF"))),
            RogueGame.EnemyKind.JUGGERNAUT to createEnemyModel(ModelShape.BRUTE, ModelPalette(Color.parseColor("#8E3D3D"), Color.parseColor("#3A1717"), Color.parseColor("#FFB1A8"), Color.parseColor("#5B2C2C"), Color.parseColor("#FF8F66"))),
            RogueGame.EnemyKind.SUMMONER to createEnemyModel(ModelShape.CASTER, ModelPalette(Color.parseColor("#7C4DFF"), Color.parseColor("#271B52"), Color.parseColor("#D9C3FF"), Color.parseColor("#4826A8"), Color.parseColor("#F3E5F5"))),
            RogueGame.EnemyKind.LANCER to createEnemyModel(ModelShape.LANCER, ModelPalette(Color.parseColor("#FF8A65"), Color.parseColor("#5E2B20"), Color.parseColor("#FFE0B2"), Color.parseColor("#C95437"), Color.parseColor("#FFF4E3"))),
            RogueGame.EnemyKind.WRAITH to createEnemyModel(ModelShape.GHOST, ModelPalette(Color.parseColor("#7E57C2"), Color.parseColor("#2D1D4A"), Color.parseColor("#ECE4FF"), Color.parseColor("#C8B6FF"), Color.parseColor("#D57BFF"))),
            RogueGame.EnemyKind.GOLEM to createEnemyModel(ModelShape.BRUTE, ModelPalette(Color.parseColor("#8D6E63"), Color.parseColor("#3E2B24"), Color.parseColor("#D7CCC8"), Color.parseColor("#6D4C41"), Color.parseColor("#BCAAA4"))),
            RogueGame.EnemyKind.NECROMANCER to createEnemyModel(ModelShape.CASTER, ModelPalette(Color.parseColor("#8E44AD"), Color.parseColor("#2B103B"), Color.parseColor("#F3E5F5"), Color.parseColor("#4A148C"), Color.parseColor("#B9FF73"))),
            RogueGame.EnemyKind.SWARMER to createEnemyModel(ModelShape.CRAWLER, ModelPalette(Color.parseColor("#26A69A"), Color.parseColor("#164A45"), Color.parseColor("#A7FFEB"), Color.parseColor("#0E6F65"), Color.parseColor("#E0FFF8"))),
            RogueGame.EnemyKind.ARTILLERIST to createEnemyModel(ModelShape.ARTILLERY, ModelPalette(Color.parseColor("#7C6CFF"), Color.parseColor("#2A2460"), Color.parseColor("#C5BBFF"), Color.parseColor("#5040B8"), Color.parseColor("#F6F3FF"))),
            RogueGame.EnemyKind.LEECH to createEnemyModel(ModelShape.CRAWLER, ModelPalette(Color.parseColor("#C9184A"), Color.parseColor("#591326"), Color.parseColor("#FFD6E0"), Color.parseColor("#FF4D6D"), Color.parseColor("#FF9BB0"))),
            RogueGame.EnemyKind.SAPPER to createEnemyModel(ModelShape.SAPPER, ModelPalette(Color.parseColor("#8A6047"), Color.parseColor("#3A2419"), Color.parseColor("#FFE3A1"), Color.parseColor("#FFB347"), Color.parseColor("#FFF1C1"))),
            RogueGame.EnemyKind.STALKER to createEnemyModel(ModelShape.GHOST, ModelPalette(Color.parseColor("#5068A8"), Color.parseColor("#19243F"), Color.parseColor("#D8E4FF"), Color.parseColor("#8EA3FF"), Color.parseColor("#FF7AB6"))),
            RogueGame.EnemyKind.SIEGE_BEAST to createEnemyModel(ModelShape.BRUTE, ModelPalette(Color.parseColor("#B05A3A"), Color.parseColor("#3E2018"), Color.parseColor("#FFD0B8"), Color.parseColor("#7A3222"), Color.parseColor("#FFB347")))
        )
    }

    private val storyEliteEnemyVariantMap: Map<RogueGame.EnemyKind, Bitmap> by lazy {
        enemyBaseSpriteMap.mapValues { (_, base) ->
            createSpriteVariant(
                base = base,
                tintColor = Color.parseColor("#FFC966"),
                tintStrength = 0.34f,
                edgeColor = Color.parseColor("#FFF6C2")
            )
        }
    }

    private val bossPhaseEnemyVariantMap: Map<RogueGame.EnemyKind, List<Bitmap>> by lazy {
        enemyBaseSpriteMap.mapValues { (_, base) ->
            listOf(
                createSpriteVariant(
                    base = base,
                    tintColor = Color.parseColor("#77D4FF"),
                    tintStrength = 0.26f,
                    edgeColor = Color.parseColor("#DDF5FF")
                ),
                createSpriteVariant(
                    base = base,
                    tintColor = Color.parseColor("#FF8B7A"),
                    tintStrength = 0.36f,
                    edgeColor = Color.parseColor("#FFE8B4")
                )
            )
        }
    }

    private val heroAccentColorMap: Map<RogueGame.HeroType, Int> by lazy {
        mapOf(
            RogueGame.HeroType.VANGUARD to Color.parseColor("#FFD166"),
            RogueGame.HeroType.RANGER to Color.parseColor("#FFB347"),
            RogueGame.HeroType.ARCANIST to Color.parseColor("#C38BFF"),
            RogueGame.HeroType.WARDEN to Color.parseColor("#A6E3A1"),
            RogueGame.HeroType.SHADOW to Color.parseColor("#FF7AB6"),
            RogueGame.HeroType.TEMPEST to Color.parseColor("#FFE66D"),
            RogueGame.HeroType.PALADIN to Color.parseColor("#7BFFB1"),
            RogueGame.HeroType.ASSASSIN to Color.parseColor("#D57BFF"),
            RogueGame.HeroType.DRUID to Color.parseColor("#6BD6C2"),
            RogueGame.HeroType.ENGINEER to Color.parseColor("#66CCFF"),
            RogueGame.HeroType.CELESTIAL to Color.parseColor("#8FCBFF"),
            RogueGame.HeroType.SENTINEL to Color.parseColor("#FFD166"),
            RogueGame.HeroType.CHRONOMANCER to Color.parseColor("#C38BFF"),
            RogueGame.HeroType.REVENANT to Color.parseColor("#B9FF73"),
            RogueGame.HeroType.ALCHEMIST to Color.parseColor("#FFD166")
        )
    }

    private val enemyAccentColorMap: Map<RogueGame.EnemyKind, Int> by lazy {
        mapOf(
            RogueGame.EnemyKind.GRUNT to Color.parseColor("#FFD166"),
            RogueGame.EnemyKind.RUNNER to Color.parseColor("#66CCFF"),
            RogueGame.EnemyKind.TANK to Color.parseColor("#E09CFF"),
            RogueGame.EnemyKind.STRAFER to Color.parseColor("#FFD166"),
            RogueGame.EnemyKind.BERSERKER to Color.parseColor("#FFB347"),
            RogueGame.EnemyKind.SHIELDER to Color.parseColor("#7BFFB1"),
            RogueGame.EnemyKind.BLINKER to Color.parseColor("#C38BFF"),
            RogueGame.EnemyKind.JUGGERNAUT to Color.parseColor("#FF8F66"),
            RogueGame.EnemyKind.SUMMONER to Color.parseColor("#F3E5F5"),
            RogueGame.EnemyKind.LANCER to Color.parseColor("#FFF4E3"),
            RogueGame.EnemyKind.WRAITH to Color.parseColor("#D57BFF"),
            RogueGame.EnemyKind.GOLEM to Color.parseColor("#BCAAA4"),
            RogueGame.EnemyKind.NECROMANCER to Color.parseColor("#B9FF73"),
            RogueGame.EnemyKind.SWARMER to Color.parseColor("#E0FFF8"),
            RogueGame.EnemyKind.ARTILLERIST to Color.parseColor("#F6F3FF"),
            RogueGame.EnemyKind.LEECH to Color.parseColor("#FF9BB0"),
            RogueGame.EnemyKind.SAPPER to Color.parseColor("#FFF1C1"),
            RogueGame.EnemyKind.STALKER to Color.parseColor("#FF7AB6"),
            RogueGame.EnemyKind.SIEGE_BEAST to Color.parseColor("#FFB347")
        )
    }

    fun bind(game: RogueGame) {
        this.game = game
        invalidate()
    }

    fun setInputCallbacks(onMove: (Float, Float) -> Unit, onAim: (Float, Float) -> Unit) {
        onMoveInput = onMove
        onAimInput = onAim
    }

    fun setInputEnabled(enabled: Boolean) {
        if (inputEnabled == enabled) {
            return
        }

        inputEnabled = enabled
        if (!enabled) {
            clearSticks()
            onMoveInput?.invoke(0f, 0f)
            onAimInput?.invoke(0f, 0f)
        }
    }

    fun setControlScheme(scheme: ControlScheme) {
        if (controlScheme == scheme) {
            return
        }
        controlScheme = scheme
        clearSticks()
        emitStickValues()
        invalidate()
    }

    fun setManualAimEnabled(enabled: Boolean) {
        if (manualAimEnabled == enabled) {
            return
        }
        manualAimEnabled = enabled
        if (!manualAimEnabled) {
            deactivateStick(aimStick)
        }
        emitStickValues()
        invalidate()
    }

    fun setCameraMode(mode: CameraMode) {
        if (cameraMode == mode) {
            return
        }
        cameraMode = mode
        invalidate()
    }

    fun setCameraZoom(zoom: Float) {
        val clamped = zoom.coerceIn(MIN_CAMERA_ZOOM, MAX_CAMERA_ZOOM)
        if (cameraZoom == clamped) {
            return
        }
        cameraZoom = clamped
        invalidate()
    }

    fun setHudMode(mode: HudMode) {
        if (hudMode == mode) {
            return
        }
        hudMode = mode
        invalidate()
    }

    fun setVisualSettings(
        showControlGuides: Boolean,
        showAimHint: Boolean,
        showDamageOverlay: Boolean,
        fxDetail: FxDetail
    ) {
        this.showControlGuides = showControlGuides
        this.showAimHint = showAimHint
        this.showDamageOverlay = showDamageOverlay
        this.fxDetail = fxDetail
        invalidate()
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (!inputEnabled) {
            return false
        }

        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN,
            MotionEvent.ACTION_POINTER_DOWN -> {
                val index = event.actionIndex
                if (handleViewportControlTap(event.getX(index), event.getY(index))) {
                    performClick()
                    invalidate()
                    return true
                }
                handlePointerDown(
                    pointerId = event.getPointerId(index),
                    touchX = event.getX(index),
                    touchY = event.getY(index)
                )
            }

            MotionEvent.ACTION_MOVE -> {
                for (i in 0 until event.pointerCount) {
                    val pointerId = event.getPointerId(i)
                    val x = event.getX(i)
                    val y = event.getY(i)

                    if (moveStick.active && pointerId == moveStick.pointerId) {
                        moveStick.currentX = x
                        moveStick.currentY = y
                    }

                    if (aimStick.active && pointerId == aimStick.pointerId) {
                        aimStick.currentX = x
                        aimStick.currentY = y
                    }
                }

                emitStickValues()
            }

            MotionEvent.ACTION_UP,
            MotionEvent.ACTION_POINTER_UP -> {
                val index = event.actionIndex
                handlePointerUp(event.getPointerId(index))
            }

            MotionEvent.ACTION_CANCEL -> {
                clearSticks()
                emitStickValues()
            }
        }

        invalidate()
        return true
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val state = game ?: return

        val unitsVisible = 22f
        val scale =
            min(width.toFloat() / unitsVisible, height.toFloat() / unitsVisible) *
                cameraZoom *
                cameraModeScaleMultiplier()
        val cameraX = state.playerX
        val cameraY = state.playerY

        drawBackground(canvas, state, scale, cameraX, cameraY)
        drawMapHazards(canvas, state, scale, cameraX, cameraY)
        drawMapObstacles(canvas, state, scale, cameraX, cameraY)
        if (hudMode != HudMode.CLEAN) {
            drawControlZones(canvas)
        }

        for (pickup in state.worldPickups) {
            val bobPhase =
                ((SystemClock.uptimeMillis() + (pickup.x * 63f + pickup.y * 37f).toLong()) % 1200L) /
                    1200f
            val bobOffset = sin(bobPhase * 6.28318f) * 0.10f
            val drawY = pickup.y + bobOffset
            drawPickupAura(
                canvas,
                pickup.rarity,
                pickup.x,
                drawY,
                scale,
                cameraX,
                cameraY,
                isRelicConvoyDrop = pickup.fromRelicConvoy
            )
            drawEntity(
                canvas = canvas,
                sprite = pickupSpriteFor(pickup.type),
                x = pickup.x,
                y = drawY,
                radius = RogueGame.PICKUP_RADIUS,
                heightOffsetWorld = 0.30f,
                scale = scale,
                cameraX = cameraX,
                cameraY = cameraY,
                motionAmount = 0.22f,
                phaseSeed = pickup.x * 31f + pickup.y * 17f
            )
        }

        for (gem in state.gems) {
            drawEntity(
                canvas = canvas,
                sprite = gemSheetSprite ?: gemSprite,
                x = gem.x,
                y = gem.y,
                radius = RogueGame.GEM_RADIUS,
                heightOffsetWorld = 0.18f,
                scale = scale,
                cameraX = cameraX,
                cameraY = cameraY,
                motionAmount = 0.16f,
                phaseSeed = gem.x * 29f + gem.y * 13f
            )
        }

        for (projectile in state.projectiles) {
            if (fxDetail != FxDetail.LOW) {
                drawProjectileGlow(canvas, projectile, scale, cameraX, cameraY)
            }
            drawEntity(
                canvas = canvas,
                sprite = projectileSpriteFor(projectile.style),
                x = projectile.x,
                y = projectile.y,
                radius = projectileRadiusFor(projectile.style, projectile.intensity),
                heightOffsetWorld = 0.40f + projectile.intensity.coerceAtLeast(0.7f) * 0.05f,
                scale = scale,
                cameraX = cameraX,
                cameraY = cameraY,
                motionX = projectile.vx,
                motionY = projectile.vy,
                motionAmount = 0.95f,
                phaseSeed = projectile.x * 11f + projectile.y * 19f,
                drawMotionTrail = fxDetail != FxDetail.LOW
            )
        }

        for (enemy in state.enemies) {
            drawEnemyAura(canvas, enemy, scale, cameraX, cameraY)
            val enemyMove = enemyMotionVector(enemy, state)
            drawEntity(
                canvas = canvas,
                sprite = enemySpriteFor(enemy),
                x = enemy.x,
                y = enemy.y,
                radius = RogueGame.ENEMY_RADIUS,
                heightOffsetWorld = when {
                    enemy.isBoss -> 0.28f
                    enemy.isElite || enemy.isStoryElite -> 0.22f
                    else -> 0.14f
                },
                scale = scale,
                cameraX = cameraX,
                cameraY = cameraY,
                motionX = enemyMove.first,
                motionY = enemyMove.second,
                motionAmount = enemyMotionAmount(enemy),
                phaseSeed = enemy.x * 17f + enemy.y * 23f + enemy.kind.ordinal * 41f,
                drawMotionTrail = enemy.kind == RogueGame.EnemyKind.RUNNER ||
                    enemy.kind == RogueGame.EnemyKind.WRAITH ||
                    enemy.kind == RogueGame.EnemyKind.STALKER ||
                    enemy.kind == RogueGame.EnemyKind.BLINKER,
                sizeMultiplier = when {
                    enemy.isBoss -> 1.42f
                    enemy.isElite || enemy.isStoryElite -> 1.24f
                    else -> enemyModelSizeMultiplier(enemy.kind)
                },
                accentColor = enemyAccentColor(enemy),
                drawModelAccents = true
            )
        }

        drawEnemyThreatTelegraphs(canvas, state, scale, cameraX, cameraY)
        drawBeamEffects(canvas, state, scale, cameraX, cameraY)
        if (hudMode != HudMode.CLEAN) {
            drawRunBanner(canvas, state)
        }

        drawEntity(
            canvas = canvas,
            sprite = heroSpriteFor(state.activeHero),
            x = state.playerX,
            y = state.playerY,
            radius = RogueGame.PLAYER_RADIUS,
            heightOffsetWorld = 0.20f,
            scale = scale,
            cameraX = cameraX,
            cameraY = cameraY,
            motionX = lastMoveX,
            motionY = lastMoveY,
            motionAmount = hypot(lastMoveX.toDouble(), lastMoveY.toDouble()).toFloat().coerceIn(0f, 1f),
            phaseSeed = state.activeHero.ordinal * 53f,
            drawMotionTrail = fxDetail == FxDetail.HIGH && (lastMoveX != 0f || lastMoveY != 0f),
            sizeMultiplier = 1.22f,
            accentColor = heroAccentColor(state.activeHero),
            drawModelAccents = true
        )
        drawHeroSignatureAura(canvas, state, scale, cameraX, cameraY)
        drawComboAura(canvas, state, scale, cameraX, cameraY)

        if (state.isFuryActive) {
            drawFuryAura(
                canvas = canvas,
                playerX = state.playerX,
                playerY = state.playerY,
                scale = scale,
                cameraX = cameraX,
                cameraY = cameraY,
                strength = state.furyVisualStrength
            )
        }

        if (manualAimEnabled && showAimHint && hudMode != HudMode.CLEAN) {
            drawAimHint(canvas, scale, state.playerX, state.playerY, cameraX, cameraY)
        }
        if (hudMode != HudMode.CLEAN) {
            drawStickOverlay(canvas)
        }
        if (hudMode != HudMode.CLEAN) {
            drawLowHealthOverlay(canvas, state)
        }
        drawCombatHud(canvas, state)
        drawViewportControls(canvas)

        if (state.isGameOver) {
            canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), gameOverPaint)
            canvas.drawText("GAME OVER", width / 2f, height / 2f, gameOverTextPaint)
        }
    }

    private fun drawAimHint(
        canvas: Canvas,
        scale: Float,
        playerX: Float,
        playerY: Float,
        cameraX: Float,
        cameraY: Float
    ) {
        val startX = worldToScreenX(playerX, playerY, cameraX, cameraY, scale)
        val startY = worldToScreenYWithHeight(playerX, playerY, 0.34f, cameraX, cameraY, scale)
        val endX = startX + lastAimX * scale * 1.8f
        val endY = startY + lastAimY * scale * 1.8f
        canvas.drawLine(startX, startY, endX, endY, aimLinePaint)
    }

    private fun drawRunBanner(canvas: Canvas, state: RogueGame) {
        val text = state.activeRunBannerText
        if (text.isEmpty()) {
            return
        }

        val density = resources.displayMetrics.density
        val margin = 12f * density
        val cardHeight = 58f * density
        val top = margin + combatHudReservedHeight(density) + 8f * density
        val left = margin
        val right = width.toFloat() - margin
        val bottom = top + cardHeight
        val cardRect = RectF(left, top, right, bottom)
        canvas.drawRoundRect(cardRect, 14f * density, 14f * density, bannerCardPaint)
        canvas.drawRoundRect(cardRect, 14f * density, 14f * density, bannerStrokePaint)

        val parts = text.split(":", limit = 2)
        val title = if (parts.size > 1) parts[0].trim() else "Alert"
        val body = if (parts.size > 1) parts[1].trim() else text.trim()
        val titleY = top + 22f * density
        val bodyY = top + 42f * density
        canvas.drawText(title, left + 12f * density, titleY, bannerTitlePaint)
        canvas.drawText(body, left + 12f * density, bodyY, bannerBodyPaint)
    }

    private fun combatHudReservedHeight(density: Float): Float {
        val compactScreen = height < 560f * density || width < 380f * density
        return when (hudMode) {
            HudMode.CLEAN -> 0f
            HudMode.MINIMAL -> 42f * density
            HudMode.COMPACT -> if (compactScreen) 70f * density else 82f * density
            HudMode.DETAILED -> if (compactScreen) 108f * density else 136f * density
        }
    }

    private fun drawCombatHud(canvas: Canvas, state: RogueGame) {
        when (hudMode) {
            HudMode.CLEAN -> return
            HudMode.MINIMAL -> {
                drawMinimalCombatHud(canvas, state)
                return
            }
            HudMode.COMPACT -> {
                drawCompactCombatHud(canvas, state)
                return
            }
            HudMode.DETAILED -> Unit
        }

        val density = resources.displayMetrics.density
        val margin = 10f * density
        val compact = height < 560f * density || width < 380f * density
        val panelWidth = min(width.toFloat() - margin * 2f, if (compact) 272f * density else 328f * density)
        if (panelWidth <= 170f * density) {
            return
        }

        val panelHeight = combatHudReservedHeight(density)
        val left = margin
        val top = margin
        val right = left + panelWidth
        val bottom = top + panelHeight
        drawRect.set(left, top, right, bottom)
        val corner = 8f * density
        canvas.drawRoundRect(drawRect, corner, corner, hudPanelPaint)
        canvas.drawRoundRect(drawRect, corner, corner, hudStrokePaint)

        val pad = 9f * density
        val contentLeft = left + pad
        val contentRight = right - pad
        val contentWidth = contentRight - contentLeft
        var y = top + 17f * density
        val header = "${state.activeHero.name.lowercase().replaceFirstChar { it.uppercase() }} | ${state.activeMapTheme.title}"
        canvas.drawText(ellipsizeForPaint(header, hudTitlePaint, contentWidth), contentLeft, y, hudTitlePaint)

        y += 15f * density
        val seconds = state.elapsedSeconds.toInt()
        val minutesText = "%d:%02d".format(seconds / 60, seconds % 60)
        val runLine = "Wave ${state.wave} | Lv ${state.level} | $minutesText | ${state.kills} kills"
        canvas.drawText(ellipsizeForPaint(runLine, hudTextPaint, contentWidth), contentLeft, y, hudTextPaint)

        y += 7f * density
        val barHeight = 8f * density
        drawHudBar(
            canvas = canvas,
            left = contentLeft,
            top = y,
            right = contentRight,
            height = barHeight,
            fraction = state.playerHp / state.maxPlayerHp,
            fillPaint = hudHpPaint
        )
        y += 14f * density
        val hpLine = "HP ${state.playerHp.toInt().coerceAtLeast(0)}/${state.maxPlayerHp.toInt()}"
        val xpLine = "XP ${state.xp}/${state.xpToNext}"
        canvas.drawText(hpLine, contentLeft, y, hudMutedPaint)
        canvas.drawText(xpLine, contentLeft + contentWidth * 0.48f, y, hudMutedPaint)

        y += 5f * density
        drawHudBar(
            canvas = canvas,
            left = contentLeft,
            top = y,
            right = contentRight,
            height = barHeight,
            fraction = state.xp.toFloat() / state.xpToNext.toFloat().coerceAtLeast(1f),
            fillPaint = hudXpPaint
        )

        y += 17f * density
        val comboText = if (state.comboStreakValue > 0) {
            "Combo ${state.comboStreakValue} x${state.comboTierValue}"
        } else {
            "Combo idle"
        }
        val economyText = "Coins ${state.runCurrency}"
        drawHudPill(canvas, contentLeft, y - 11f * density, contentWidth * 0.47f, economyText, hudCoinPaint)
        drawHudPill(canvas, contentLeft + contentWidth * 0.51f, y - 11f * density, contentWidth * 0.49f, comboText, hudComboPaint)

        y += 18f * density
        val objectiveLine = state.runObjectiveSummary
        canvas.drawText(ellipsizeForPaint(objectiveLine, hudMutedPaint, contentWidth), contentLeft, y, hudMutedPaint)

        if (!compact) {
            y += 15f * density
            val twist = state.activeRunTwistSummary
            val event = state.activeMapEventSummary
            val lowerLine = if (event == "No map event") twist else "$event | $twist"
            canvas.drawText(ellipsizeForPaint(lowerLine, hudMutedPaint, contentWidth), contentLeft, y, hudMutedPaint)
        }
    }

    private fun drawCompactCombatHud(canvas: Canvas, state: RogueGame) {
        val density = resources.displayMetrics.density
        val margin = 9f * density
        val panelWidth = min(width.toFloat() - margin * 2f, 300f * density)
        if (panelWidth <= 168f * density) {
            return
        }

        val panelHeight = combatHudReservedHeight(density)
        val left = margin
        val top = margin
        val right = left + panelWidth
        val bottom = top + panelHeight
        drawRect.set(left, top, right, bottom)
        val corner = 9f * density
        canvas.drawRoundRect(drawRect, corner, corner, hudPanelPaint)
        canvas.drawRoundRect(drawRect, corner, corner, hudStrokePaint)

        val pad = 8f * density
        val contentLeft = left + pad
        val contentRight = right - pad
        val contentWidth = contentRight - contentLeft
        val seconds = state.elapsedSeconds.toInt()
        val minutesText = "%d:%02d".format(seconds / 60, seconds % 60)
        val heroName = state.activeHero.name.lowercase().replaceFirstChar { it.uppercase() }
        val header = "$heroName | Wave ${state.wave} | Lv ${state.level} | $minutesText"
        canvas.drawText(
            ellipsizeForPaint(header, hudTitlePaint, contentWidth),
            contentLeft,
            top + 16f * density,
            hudTitlePaint
        )

        val barHeight = 7f * density
        val barTop = top + 24f * density
        drawHudBar(
            canvas = canvas,
            left = contentLeft,
            top = barTop,
            right = contentRight,
            height = barHeight,
            fraction = state.playerHp / state.maxPlayerHp,
            fillPaint = hudHpPaint
        )
        drawHudBar(
            canvas = canvas,
            left = contentLeft,
            top = barTop + 11f * density,
            right = contentRight,
            height = barHeight,
            fraction = state.xp.toFloat() / state.xpToNext.toFloat().coerceAtLeast(1f),
            fillPaint = hudXpPaint
        )

        val comboText = if (state.comboStreakValue > 0) "C${state.comboStreakValue} x${state.comboTierValue}" else "C idle"
        val lower = "HP ${state.playerHp.toInt().coerceAtLeast(0)}/${state.maxPlayerHp.toInt()} | XP ${state.xp}/${state.xpToNext} | ${state.runCurrency}c | $comboText"
        canvas.drawText(
            ellipsizeForPaint(lower, hudMutedPaint, contentWidth),
            contentLeft,
            bottom - 9f * density,
            hudMutedPaint
        )
    }

    private fun drawMinimalCombatHud(canvas: Canvas, state: RogueGame) {
        val density = resources.displayMetrics.density
        val margin = 8f * density
        val maxRight = width.toFloat() - 62f * density
        val panelWidth = min(maxRight - margin, 240f * density)
        if (panelWidth <= 132f * density) {
            return
        }

        val left = margin
        val top = margin
        val right = left + panelWidth
        val bottom = top + combatHudReservedHeight(density)
        drawRect.set(left, top, right, bottom)
        canvas.drawRoundRect(drawRect, 8f * density, 8f * density, hudPanelPaint)

        val contentLeft = left + 7f * density
        val contentRight = right - 7f * density
        val mid = contentLeft + (contentRight - contentLeft) * 0.46f
        drawHudBar(
            canvas = canvas,
            left = contentLeft,
            top = top + 8f * density,
            right = mid,
            height = 8f * density,
            fraction = state.playerHp / state.maxPlayerHp,
            fillPaint = hudHpPaint
        )
        drawHudBar(
            canvas = canvas,
            left = mid + 7f * density,
            top = top + 8f * density,
            right = contentRight,
            height = 8f * density,
            fraction = state.xp.toFloat() / state.xpToNext.toFloat().coerceAtLeast(1f),
            fillPaint = hudXpPaint
        )
        val text = "W${state.wave}  L${state.level}  ${state.runCurrency}c"
        canvas.drawText(
            ellipsizeForPaint(text, hudMutedPaint, contentRight - contentLeft),
            contentLeft,
            bottom - 8f * density,
            hudMutedPaint
        )
    }

    private fun drawHudBar(
        canvas: Canvas,
        left: Float,
        top: Float,
        right: Float,
        height: Float,
        fraction: Float,
        fillPaint: Paint
    ) {
        val bottom = top + height
        val corner = height / 2f
        drawRect.set(left, top, right, bottom)
        canvas.drawRoundRect(drawRect, corner, corner, hudBarBgPaint)
        val fillRight = left + (right - left) * fraction.coerceIn(0f, 1f)
        if (fillRight > left) {
            drawRect.set(left, top, fillRight, bottom)
            canvas.drawRoundRect(drawRect, corner, corner, fillPaint)
        }
    }

    private fun drawHudPill(
        canvas: Canvas,
        left: Float,
        top: Float,
        width: Float,
        text: String,
        fillPaint: Paint
    ) {
        val density = resources.displayMetrics.density
        val height = 18f * density
        drawRect.set(left, top, left + width, top + height)
        fillPaint.alpha = 52
        canvas.drawRoundRect(drawRect, 7f * density, 7f * density, fillPaint)
        fillPaint.alpha = 255
        canvas.drawText(ellipsizeForPaint(text, hudMutedPaint, width - 10f * density), left + 5f * density, top + 13f * density, hudMutedPaint)
    }

    private fun ellipsizeForPaint(text: String, paint: Paint, maxWidth: Float): String {
        if (paint.measureText(text) <= maxWidth) {
            return text
        }
        val suffix = "..."
        var end = text.length
        while (end > 0 && paint.measureText(text.substring(0, end) + suffix) > maxWidth) {
            end -= 1
        }
        return if (end <= 0) suffix else text.substring(0, end).trimEnd() + suffix
    }

    private fun drawViewportControls(canvas: Canvas) {
        val density = resources.displayMetrics.density
        val margin = 10f * density
        val buttonSize = 42f * density
        val gap = 7f * density
        val right = width.toFloat() - margin
        val topStart = if (hudMode == HudMode.CLEAN) margin else 72f * density
        var top = topStart

        if (hudMode == HudMode.CLEAN) {
            zoomInButtonRect.setEmpty()
            zoomOutButtonRect.setEmpty()
            cameraModeButtonRect.setEmpty()
            hudModeButtonRect.set(right - buttonSize, top, right, top + buttonSize)
            drawViewportButton(canvas, hudModeButtonRect, "UI")
            return
        }

        zoomInButtonRect.set(right - buttonSize, top, right, top + buttonSize)
        top += buttonSize + gap
        zoomOutButtonRect.set(right - buttonSize, top, right, top + buttonSize)
        top += buttonSize + gap
        cameraModeButtonRect.set(right - buttonSize * 1.75f, top, right, top + buttonSize)
        top += buttonSize + gap
        hudModeButtonRect.set(right - buttonSize * 1.75f, top, right, top + buttonSize)

        drawViewportButton(canvas, zoomInButtonRect, "+")
        drawViewportButton(canvas, zoomOutButtonRect, "-")
        drawViewportButton(canvas, cameraModeButtonRect, cameraModeShortLabel())
        drawViewportButton(canvas, hudModeButtonRect, hudModeShortLabel())
    }

    private fun drawViewportButton(canvas: Canvas, rect: RectF, label: String) {
        val density = resources.displayMetrics.density
        canvas.drawRoundRect(rect, 7f * density, 7f * density, viewportButtonPaint)
        canvas.drawRoundRect(rect, 7f * density, 7f * density, viewportButtonStrokePaint)
        val textY = rect.centerY() - (viewportButtonTextPaint.descent() + viewportButtonTextPaint.ascent()) / 2f
        canvas.drawText(label, rect.centerX(), textY, viewportButtonTextPaint)
    }

    private fun handleViewportControlTap(touchX: Float, touchY: Float): Boolean {
        return when {
            hudModeButtonRect.contains(touchX, touchY) -> {
                cycleHudMode()
                true
            }
            hudMode == HudMode.CLEAN -> false
            zoomInButtonRect.contains(touchX, touchY) -> {
                setCameraZoom(cameraZoom + CAMERA_ZOOM_STEP)
                true
            }
            zoomOutButtonRect.contains(touchX, touchY) -> {
                setCameraZoom(cameraZoom - CAMERA_ZOOM_STEP)
                true
            }
            cameraModeButtonRect.contains(touchX, touchY) -> {
                cycleCameraMode()
                true
            }
            else -> false
        }
    }

    private fun cycleHudMode() {
        hudMode = when (hudMode) {
            HudMode.COMPACT -> HudMode.MINIMAL
            HudMode.MINIMAL -> HudMode.CLEAN
            HudMode.CLEAN -> HudMode.DETAILED
            HudMode.DETAILED -> HudMode.COMPACT
        }
    }

    private fun cycleCameraMode() {
        cameraMode = when (cameraMode) {
            CameraMode.CLASSIC -> CameraMode.ISOMETRIC
            CameraMode.ISOMETRIC -> CameraMode.TACTICAL
            CameraMode.TACTICAL -> CameraMode.CINEMATIC
            CameraMode.CINEMATIC -> CameraMode.CLASSIC
        }
    }

    private fun cameraModeShortLabel(): String {
        return when (cameraMode) {
            CameraMode.CLASSIC -> "TOP"
            CameraMode.ISOMETRIC -> "ISO"
            CameraMode.TACTICAL -> "WIDE"
            CameraMode.CINEMATIC -> "CINE"
        }
    }

    private fun hudModeShortLabel(): String {
        return when (hudMode) {
            HudMode.DETAILED -> "HUD+"
            HudMode.COMPACT -> "HUD"
            HudMode.MINIMAL -> "MIN"
            HudMode.CLEAN -> "UI"
        }
    }

    private fun drawFuryAura(
        canvas: Canvas,
        playerX: Float,
        playerY: Float,
        scale: Float,
        cameraX: Float,
        cameraY: Float,
        strength: Float
    ) {
        if (fxDetail == FxDetail.LOW) {
            return
        }
        val pulse = ((SystemClock.uptimeMillis() % 900L) / 900f)
        val amplified = (strength - 1f).coerceAtLeast(0f) * fxIntensityMultiplier()
        val x = worldToScreenX(playerX, playerY, cameraX, cameraY, scale)
        val y = worldToScreenYWithHeight(playerX, playerY, 0.18f, cameraX, cameraY, scale)
        furyCorePaint.alpha = (70 + amplified * 90f).toInt().coerceIn(40, 200)
        furyRingPaint.alpha = (140 + amplified * 80f).toInt().coerceIn(100, 255)
        furyRingPaint.strokeWidth = scale * (0.10f + amplified * 0.05f)
        canvas.drawCircle(x, y, scale * (0.58f + amplified * 0.08f), furyCorePaint)
        canvas.drawCircle(x, y, scale * (0.90f + pulse * 0.10f + amplified * 0.12f), furyRingPaint)
    }

    private fun drawHeroSignatureAura(
        canvas: Canvas,
        state: RogueGame,
        scale: Float,
        cameraX: Float,
        cameraY: Float
    ) {
        val hero = state.activeHero
        if (hero != RogueGame.HeroType.CHRONOMANCER &&
            hero != RogueGame.HeroType.REVENANT &&
            hero != RogueGame.HeroType.ALCHEMIST
        ) {
            return
        }

        val gauge = state.heroResourceGauge.coerceIn(0f, 1f)
        val centerX = worldToScreenX(state.playerX, state.playerY, cameraX, cameraY, scale)
        val centerY = worldToScreenYWithHeight(state.playerX, state.playerY, 0.20f, cameraX, cameraY, scale)
        val pulse = ((SystemClock.uptimeMillis() % 1200L) / 1200f)

        val ringColor = when (hero) {
            RogueGame.HeroType.CHRONOMANCER -> Color.parseColor("#8AD9FF")
            RogueGame.HeroType.REVENANT -> Color.parseColor("#FF8F9E")
            RogueGame.HeroType.ALCHEMIST -> Color.parseColor("#9AEF9F")
            else -> Color.parseColor("#FFFFFF")
        }
        val fillColor = when (hero) {
            RogueGame.HeroType.CHRONOMANCER -> Color.parseColor("#4AA5D6")
            RogueGame.HeroType.REVENANT -> Color.parseColor("#B94252")
            RogueGame.HeroType.ALCHEMIST -> Color.parseColor("#4C9F58")
            else -> Color.parseColor("#FFFFFF")
        }

        heroAuraFillPaint.color = fillColor
        heroAuraFillPaint.alpha = (26 + gauge * 70f).toInt().coerceIn(14, 140)
        heroAuraRingPaint.color = ringColor
        heroAuraRingPaint.alpha = (120 + gauge * 110f).toInt().coerceIn(80, 245)
        heroAuraRingPaint.strokeWidth = scale * (0.08f + gauge * 0.05f)

        val baseRadius = scale * (0.56f + gauge * 0.10f)
        val pulseRadius = scale * (0.80f + pulse * 0.12f + gauge * 0.14f)
        canvas.drawCircle(centerX, centerY, baseRadius, heroAuraFillPaint)
        canvas.drawCircle(centerX, centerY, pulseRadius, heroAuraRingPaint)
    }

    private fun drawPickupAura(
        canvas: Canvas,
        rarity: RogueGame.PickupRarity,
        pickupX: Float,
        pickupY: Float,
        scale: Float,
        cameraX: Float,
        cameraY: Float,
        isRelicConvoyDrop: Boolean
    ) {
        val pulse = ((SystemClock.uptimeMillis() % 1000L) / 1000f)
        val centerX = worldToScreenX(pickupX, pickupY, cameraX, cameraY, scale)
        val centerY = worldToScreenYWithHeight(pickupX, pickupY, 0.30f, cameraX, cameraY, scale)
        val intensity = pickupRarityIntensity(rarity) * fxIntensityMultiplier()
        val baseColor = if (isRelicConvoyDrop) Color.parseColor("#FFD166") else pickupRarityColor(rarity)

        pickupGlowPaint.color = baseColor
        pickupGlowPaint.alpha = (32 + intensity * 34f).toInt().coerceIn(18, 120)
        pickupAuraPaint.color = baseColor
        pickupAuraPaint.alpha = (130 + intensity * 55f).toInt().coerceIn(100, 240)
        pickupAuraPaint.strokeWidth = scale * (0.06f + intensity * 0.03f)

        val innerRadius = scale * (0.42f + intensity * 0.08f)
        val convoyBoost = if (isRelicConvoyDrop) 0.10f else 0f
        val outerRadius = scale * (0.62f + pulse * (0.12f + convoyBoost) + intensity * 0.12f + convoyBoost)
        canvas.drawCircle(centerX, centerY, innerRadius, pickupGlowPaint)
        canvas.drawCircle(centerX, centerY, outerRadius, pickupAuraPaint)
    }

    private fun drawComboAura(
        canvas: Canvas,
        state: RogueGame,
        scale: Float,
        cameraX: Float,
        cameraY: Float
    ) {
        val tier = state.comboTierValue
        if (tier <= 0) {
            return
        }
        val centerX = worldToScreenX(state.playerX, state.playerY, cameraX, cameraY, scale)
        val centerY = worldToScreenYWithHeight(state.playerX, state.playerY, 0.16f, cameraX, cameraY, scale)
        val pulse = ((SystemClock.uptimeMillis() % 900L) / 900f)
        val windowPulse = state.comboWindowPercent / 100f
        val tierBoost = tier.coerceIn(1, 5).toFloat()

        val ringColor = when (tier) {
            1 -> Color.parseColor("#FFD166")
            2 -> Color.parseColor("#FF9F1C")
            3 -> Color.parseColor("#FF7A66")
            else -> Color.parseColor("#FFE66D")
        }
        val fillColor = when (tier) {
            1 -> Color.parseColor("#AA7A5217")
            2 -> Color.parseColor("#AA7D3D16")
            3 -> Color.parseColor("#AA7C1F1F")
            else -> Color.parseColor("#AA8A6A1F")
        }
        comboAuraFillPaint.color = fillColor
        comboAuraFillPaint.alpha = (20 + windowPulse * 70f + tierBoost * 12f).toInt().coerceIn(14, 150)
        comboAuraRingPaint.color = ringColor
        comboAuraRingPaint.alpha = (110 + windowPulse * 110f + tierBoost * 16f).toInt().coerceIn(90, 255)
        comboAuraRingPaint.strokeWidth = scale * (0.06f + tierBoost * 0.02f)

        val inner = scale * (0.54f + tierBoost * 0.05f + windowPulse * 0.05f)
        val outer = scale * (0.82f + tierBoost * 0.08f + pulse * 0.12f)
        canvas.drawCircle(centerX, centerY, inner, comboAuraFillPaint)
        canvas.drawCircle(centerX, centerY, outer, comboAuraRingPaint)
    }

    private fun drawEnemyAura(
        canvas: Canvas,
        enemy: RogueGame.Enemy,
        scale: Float,
        cameraX: Float,
        cameraY: Float
    ) {
        val affixColor = enemyAffixColor(enemy.affix)
        val bossColor = bossArchetypeColor(enemy.bossArchetype)
        val variantColor = bossVariantColor(enemy.bossVariant)
        if (affixColor == null && bossColor == null && variantColor == null && !enemy.isElite && !enemy.isBoss && !enemy.isStoryElite) {
            return
        }

        val centerX = worldToScreenX(enemy.x, enemy.y, cameraX, cameraY, scale)
        val centerY = worldToScreenYWithHeight(enemy.x, enemy.y, 0.12f, cameraX, cameraY, scale)
        val phaseBoost = enemy.phaseStage.coerceAtLeast(0)
        val resolvedBossColor = when {
            variantColor != null && bossColor != null -> blendColor(bossColor, variantColor, 0.55f)
            variantColor != null -> variantColor
            else -> bossColor
        }
        enemyRingPaint.color = when {
            enemy.isStoryElite -> Color.parseColor("#FFE38C")
            else -> resolvedBossColor ?: affixColor ?: Color.parseColor("#B1FFD166")
        }
        enemyRingPaint.alpha = when {
            enemy.isBoss -> 255
            enemy.isStoryElite -> 245
            enemy.isElite -> 220
            else -> 180
        }
        enemyRingPaint.strokeWidth =
            scale * (if (enemy.isBoss) 0.16f else 0.10f) *
            (0.8f + fxIntensityMultiplier() * 0.2f) *
            (1f + phaseBoost * 0.16f)
        val radius = scale * (if (enemy.isBoss) 0.74f else if (enemy.isElite) 0.64f else 0.54f) +
            scale * phaseBoost * 0.05f
        canvas.drawCircle(centerX, centerY, radius, enemyRingPaint)
        if (enemy.isBoss && variantColor != null && fxDetail != FxDetail.LOW) {
            val pulse = (SystemClock.uptimeMillis() % 900L) / 900f
            enemyRingPaint.color = variantColor
            enemyRingPaint.alpha = (120 + pulse * 110f).toInt().coerceIn(90, 230)
            enemyRingPaint.strokeWidth = scale * (0.06f + pulse * 0.08f)
            canvas.drawCircle(centerX, centerY, radius + scale * (0.10f + pulse * 0.14f), enemyRingPaint)
        }
        if (phaseBoost > 0 && fxDetail != FxDetail.LOW) {
            enemyRingPaint.alpha = (110 + phaseBoost * 40).coerceAtMost(230)
            enemyRingPaint.strokeWidth = scale * (0.08f + phaseBoost * 0.04f)
            canvas.drawCircle(centerX, centerY, radius + scale * 0.18f, enemyRingPaint)
        }
    }

    private fun drawEnemyThreatTelegraphs(
        canvas: Canvas,
        state: RogueGame,
        scale: Float,
        cameraX: Float,
        cameraY: Float
    ) {
        if (fxDetail == FxDetail.LOW) {
            return
        }
        val playerScreenX = worldToScreenX(state.playerX, state.playerY, cameraX, cameraY, scale)
        val playerScreenY = worldToScreenYWithHeight(state.playerX, state.playerY, 0.12f, cameraX, cameraY, scale)
        var rendered = 0
        for (enemy in state.enemies) {
            if (!enemy.isBoss && !enemy.isStoryElite && !enemy.isElite) {
                continue
            }
            val dx = state.playerX - enemy.x
            val dy = state.playerY - enemy.y
            val distanceToPlayer = hypot(dx.toDouble(), dy.toDouble()).toFloat()
            val triggerDistance = when {
                enemy.isBoss -> 18f
                enemy.isStoryElite -> 13f
                else -> 10f
            }
            if (distanceToPlayer > triggerDistance) {
                continue
            }

            val proximity = (1f - distanceToPlayer / triggerDistance).coerceIn(0f, 1f)
            val baseColor =
                bossVariantColor(enemy.bossVariant) ?:
                bossArchetypeColor(enemy.bossArchetype) ?:
                enemyAffixColor(enemy.affix) ?:
                Color.parseColor("#FFD166")
            val enemyScreenX = worldToScreenX(enemy.x, enemy.y, cameraX, cameraY, scale)
            val enemyScreenY = worldToScreenYWithHeight(enemy.x, enemy.y, 0.10f, cameraX, cameraY, scale)
            val pulse = (((SystemClock.uptimeMillis() + (enemy.lifetime * 240f).toLong()) % 780L) / 780f)

            threatTelegraphPaint.color = baseColor
            threatTelegraphPaint.alpha = (65 + proximity * 130f + pulse * 46f).toInt().coerceIn(0, 245)
            threatTelegraphPaint.strokeWidth =
                scale * (0.03f + proximity * if (enemy.isBoss) 0.18f else 0.11f)
            canvas.drawLine(enemyScreenX, enemyScreenY, playerScreenX, playerScreenY, threatTelegraphPaint)

            val telegraphRadius =
                scale * (0.30f + proximity * 0.28f + pulse * 0.12f) *
                    (if (enemy.isBoss) 2.3f else if (enemy.isStoryElite) 1.9f else 1.5f)
            threatTelegraphPaint.alpha = (70 + proximity * 115f).toInt().coerceIn(0, 230)
            canvas.drawCircle(playerScreenX, playerScreenY, telegraphRadius, threatTelegraphPaint)

            if (enemy.isBoss && fxDetail == FxDetail.HIGH) {
                threatFillPaint.color = baseColor
                threatFillPaint.alpha = (12 + proximity * 34f).toInt().coerceIn(0, 70)
                canvas.drawCircle(playerScreenX, playerScreenY, telegraphRadius * 0.58f, threatFillPaint)
            }
            rendered += 1
            if (rendered >= 14) {
                break
            }
        }
    }

    private fun drawBeamEffects(
        canvas: Canvas,
        state: RogueGame,
        scale: Float,
        cameraX: Float,
        cameraY: Float
    ) {
        for (effect in state.beamEffects) {
            val strength = (effect.ttl / 0.18f).coerceIn(0f, 1f)
            val intensity = effect.intensity.coerceAtLeast(0.7f) * fxIntensityMultiplier()
            beamPaint.color = beamColorFor(effect.style)
            beamPaint.alpha = (70 + strength * 145f + intensity * 28f).toInt().coerceIn(0, 255)
            beamPaint.strokeWidth = scale * when (effect.style) {
                RogueGame.ShotStyle.BOLT -> 0.11f + intensity * 0.03f
                RogueGame.ShotStyle.SPREAD -> 0.09f + intensity * 0.025f
                RogueGame.ShotStyle.PRISM -> 0.15f + intensity * 0.05f
                RogueGame.ShotStyle.NOVA -> 0.20f + intensity * 0.07f
            }

            canvas.drawLine(
                worldToScreenX(effect.x1, effect.y1, cameraX, cameraY, scale),
                worldToScreenYWithHeight(effect.x1, effect.y1, 0.28f, cameraX, cameraY, scale),
                worldToScreenX(effect.x2, effect.y2, cameraX, cameraY, scale),
                worldToScreenYWithHeight(effect.x2, effect.y2, 0.28f, cameraX, cameraY, scale),
                beamPaint
            )
        }
    }

    private fun drawProjectileGlow(
        canvas: Canvas,
        projectile: RogueGame.Projectile,
        scale: Float,
        cameraX: Float,
        cameraY: Float
    ) {
        val glowColor = beamColorFor(projectile.style)
        val intensity = projectile.intensity.coerceAtLeast(0.7f) * fxIntensityMultiplier()
        val radius = projectileRadiusFor(projectile.style, intensity) * scale * (1.8f + intensity * 0.25f)
        projectileGlowPaint.color = glowColor
        projectileGlowPaint.alpha = (40 + intensity * 60f).toInt().coerceIn(20, 185)
        val elevatedY = worldToScreenYWithHeight(
            projectile.x,
            projectile.y,
            0.42f + intensity * 0.06f,
            cameraX,
            cameraY,
            scale
        )
        canvas.drawCircle(
            worldToScreenX(projectile.x, projectile.y, cameraX, cameraY, scale),
            elevatedY,
            radius,
            projectileGlowPaint
        )
    }

    private fun drawControlZones(canvas: Canvas) {
        if (!inputEnabled || !showControlGuides) {
            return
        }
        when (controlScheme) {
            ControlScheme.STRICT_SPLIT -> {
                val radius = min(width, height) * 0.15f
                val bottomY = height * 0.84f
                controlZonePaint.color = Color.parseColor("#2836BFA0")
                canvas.drawCircle(width * 0.23f, bottomY, radius, controlZonePaint)
                controlLabelPaint.alpha = 180
                canvas.drawText("MOVE", width * 0.23f, bottomY + radius + controlLabelPaint.textSize, controlLabelPaint)
                if (manualAimEnabled) {
                    controlZonePaint.color = Color.parseColor("#283C5ABF")
                    canvas.drawCircle(width * 0.77f, bottomY, radius, controlZonePaint)
                    canvas.drawText(
                        "AIM",
                        width * 0.77f,
                        bottomY + radius + controlLabelPaint.textSize,
                        controlLabelPaint
                    )
                    canvas.drawLine(width / 2f, 0f, width / 2f, height.toFloat(), controlZoneDividerPaint)
                }
            }

            ControlScheme.FLEXIBLE_DUAL -> {
                controlZonePaint.color = Color.parseColor("#1A8DA2B8")
                val bandHeight = max(42f, height * 0.08f)
                canvas.drawRect(0f, height - bandHeight, width.toFloat(), height.toFloat(), controlZonePaint)
                controlLabelPaint.alpha = 160
                canvas.drawText(
                    if (manualAimEnabled) "FLEX: FIRST TOUCH MOVE, SECOND AIM" else "FLEX: AUTO AIM ENABLED",
                    width / 2f,
                    height - bandHeight * 0.35f,
                    controlLabelPaint
                )
            }
        }
    }

    private fun drawLowHealthOverlay(canvas: Canvas, state: RogueGame) {
        if (!showDamageOverlay || fxDetail == FxDetail.LOW) {
            return
        }
        if (state.maxPlayerHp <= 0f) {
            return
        }
        val hpFraction = (state.playerHp / state.maxPlayerHp).coerceIn(0f, 1f)
        if (hpFraction > 0.36f) {
            return
        }
        val danger = (0.36f - hpFraction) / 0.36f
        val pulse = ((SystemClock.uptimeMillis() % 820L) / 820f)
        val pulseBoost = 0.72f + sin(pulse * 6.28318f) * 0.28f
        lowHpVignettePaint.alpha = (36 + danger * 110f * pulseBoost).toInt().coerceIn(0, 190)
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), lowHpVignettePaint)
    }

    private fun fxIntensityMultiplier(): Float {
        return when (fxDetail) {
            FxDetail.LOW -> 0.72f
            FxDetail.MEDIUM -> 1f
            FxDetail.HIGH -> 1.28f
        }
    }

    private fun drawStickOverlay(canvas: Canvas) {
        if (!inputEnabled) {
            return
        }

        drawStick(canvas, moveStick)
        if (manualAimEnabled) {
            drawStick(canvas, aimStick)
        }
    }

    private fun drawStick(canvas: Canvas, stick: StickState) {
        if (!stick.active) {
            return
        }

        val radius = stickInputRadius()
        val knobRadius = radius * 0.38f
        val dx = stick.currentX - stick.originX
        val dy = stick.currentY - stick.originY
        val length = hypot(dx.toDouble(), dy.toDouble()).toFloat().coerceAtLeast(0.001f)
        val limited = min(length, radius)
        val knobX = stick.originX + dx / length * limited
        val knobY = stick.originY + dy / length * limited

        canvas.drawCircle(stick.originX, stick.originY, radius, stickOuterPaint)
        canvas.drawCircle(knobX, knobY, knobRadius, stickInnerPaint)
    }

    private fun drawBackground(
        canvas: Canvas,
        state: RogueGame,
        scale: Float,
        cameraX: Float,
        cameraY: Float
    ) {
        val colors = mapFloorColors(state.activeMapTheme)
        if (cameraMode == CameraMode.CLASSIC) {
            val halfWorldWidth = width / (2f * scale)
            val halfWorldHeight = height / (2f * scale)

            val minTileX = floor(cameraX - halfWorldWidth).toInt() - 1
            val maxTileX = floor(cameraX + halfWorldWidth).toInt() + 1
            val minTileY = floor(cameraY - halfWorldHeight).toInt() - 1
            val maxTileY = floor(cameraY + halfWorldHeight).toInt() + 1

            canvas.drawColor(colors.first)
            for (tileX in minTileX..maxTileX) {
                for (tileY in minTileY..maxTileY) {
                    val left = worldToScreenX(tileX.toFloat(), tileY.toFloat(), cameraX, cameraY, scale)
                    val top = worldToScreenY(tileX.toFloat(), tileY.toFloat(), cameraX, cameraY, scale)
                    val right = left + scale
                    val bottom = top + scale
                    drawRect.set(left, top, right, bottom)
                    mapTilePaint.color = if ((tileX + tileY) % 2 == 0) colors.first else colors.second
                    canvas.drawRect(drawRect, mapTilePaint)
                }
            }

            val worldLeft = worldToScreenX(0f, 0f, cameraX, cameraY, scale)
            val worldTop = worldToScreenY(0f, 0f, cameraX, cameraY, scale)
            val worldRight = worldToScreenX(RogueGame.WORLD_WIDTH, RogueGame.WORLD_HEIGHT, cameraX, cameraY, scale)
            val worldBottom = worldToScreenY(RogueGame.WORLD_WIDTH, RogueGame.WORLD_HEIGHT, cameraX, cameraY, scale)
            drawMapAccents(canvas, state.activeMapTheme, scale, cameraX, cameraY, minTileX, maxTileX, minTileY, maxTileY)
            drawAtmosphereLayer(canvas, state, scale, cameraX, cameraY)
            worldBorderPaint.color = mapBorderColor(state.activeMapTheme)
            worldBorderPaint.strokeWidth = 3f
            canvas.drawRect(worldLeft, worldTop, worldRight, worldBottom, worldBorderPaint)
            return
        }

        val bounds = estimateVisibleIsoBounds(cameraX, cameraY, scale)

        canvas.drawColor(blendColor(colors.first, Color.BLACK, 0.48f))
        skyHazePaint.color = mapAccentColor(state.activeMapTheme)
        skyHazePaint.alpha = when (fxDetail) {
            FxDetail.LOW -> 26
            FxDetail.MEDIUM -> 38
            FxDetail.HIGH -> 56
        }
        canvas.drawRect(0f, 0f, width.toFloat(), height * 0.48f, skyHazePaint)

        val tileStroke = blendColor(mapAccentColor(state.activeMapTheme), Color.WHITE, 0.35f)
        for (tileY in bounds.minTileY..bounds.maxTileY) {
            for (tileX in bounds.minTileX..bounds.maxTileX) {
                val x0 = worldToScreenX(tileX.toFloat(), tileY.toFloat(), cameraX, cameraY, scale)
                val y0 = worldToScreenY(tileX.toFloat(), tileY.toFloat(), cameraX, cameraY, scale)
                val x1 = worldToScreenX(tileX + 1f, tileY.toFloat(), cameraX, cameraY, scale)
                val y1 = worldToScreenY(tileX + 1f, tileY.toFloat(), cameraX, cameraY, scale)
                val x2 = worldToScreenX(tileX + 1f, tileY + 1f, cameraX, cameraY, scale)
                val y2 = worldToScreenY(tileX + 1f, tileY + 1f, cameraX, cameraY, scale)
                val x3 = worldToScreenX(tileX.toFloat(), tileY + 1f, cameraX, cameraY, scale)
                val y3 = worldToScreenY(tileX.toFloat(), tileY + 1f, cameraX, cameraY, scale)

                tilePath.reset()
                tilePath.moveTo(x0, y0)
                tilePath.lineTo(x1, y1)
                tilePath.lineTo(x2, y2)
                tilePath.lineTo(x3, y3)
                tilePath.close()

                mapTilePaint.color = if ((tileX + tileY) % 2 == 0) colors.first else colors.second
                mapTilePaint.alpha = 236
                canvas.drawPath(tilePath, mapTilePaint)
                if (fxDetail != FxDetail.LOW && (tileX + tileY) % 4 == 0) {
                    mapAccentPaint.color = tileStroke
                    mapAccentPaint.alpha = if (fxDetail == FxDetail.HIGH) 52 else 36
                    mapAccentPaint.strokeWidth = scale * 0.016f
                    canvas.drawPath(tilePath, mapAccentPaint)
                }
            }
        }

        drawMapAccents(
            canvas,
            state.activeMapTheme,
            scale,
            cameraX,
            cameraY,
            bounds.minTileX,
            bounds.maxTileX,
            bounds.minTileY,
            bounds.maxTileY
        )
        drawAtmosphereLayer(canvas, state, scale, cameraX, cameraY)

        val w = RogueGame.WORLD_WIDTH
        val h = RogueGame.WORLD_HEIGHT
        borderPath.reset()
        borderPath.moveTo(worldToScreenX(0f, 0f, cameraX, cameraY, scale), worldToScreenY(0f, 0f, cameraX, cameraY, scale))
        borderPath.lineTo(worldToScreenX(w, 0f, cameraX, cameraY, scale), worldToScreenY(w, 0f, cameraX, cameraY, scale))
        borderPath.lineTo(worldToScreenX(w, h, cameraX, cameraY, scale), worldToScreenY(w, h, cameraX, cameraY, scale))
        borderPath.lineTo(worldToScreenX(0f, h, cameraX, cameraY, scale), worldToScreenY(0f, h, cameraX, cameraY, scale))
        borderPath.close()
        worldBorderPaint.color = mapBorderColor(state.activeMapTheme)
        worldBorderPaint.strokeWidth = scale * 0.05f
        canvas.drawPath(borderPath, worldBorderPaint)
    }

    private data class IsoBounds(
        val minTileX: Int,
        val maxTileX: Int,
        val minTileY: Int,
        val maxTileY: Int
    )

    private fun estimateVisibleIsoBounds(cameraX: Float, cameraY: Float, scale: Float): IsoBounds {
        val margin = scale * 3.8f
        val points = listOf(
            screenToWorld(-margin, -margin, cameraX, cameraY, scale),
            screenToWorld(width + margin, -margin, cameraX, cameraY, scale),
            screenToWorld(width + margin, height + margin, cameraX, cameraY, scale),
            screenToWorld(-margin, height + margin, cameraX, cameraY, scale)
        )

        val minX = floor(points.minOf { it.first }).toInt() - 1
        val maxX = floor(points.maxOf { it.first }).toInt() + 2
        val minY = floor(points.minOf { it.second }).toInt() - 1
        val maxY = floor(points.maxOf { it.second }).toInt() + 2
        return IsoBounds(minX, maxX, minY, maxY)
    }

    private fun screenToWorld(
        screenX: Float,
        screenY: Float,
        cameraX: Float,
        cameraY: Float,
        scale: Float
    ): Pair<Float, Float> {
        val centeredX = (screenX - width / 2f) / (scale * ISO_X_SCALE)
        val centeredY = (screenY - height * ISO_CAMERA_Y) / (scale * ISO_Y_SCALE)
        val dx = (centeredX + centeredY) * 0.5f
        val dy = (centeredY - centeredX) * 0.5f
        return (cameraX + dx) to (cameraY + dy)
    }

    private fun drawAtmosphereLayer(
        canvas: Canvas,
        state: RogueGame,
        scale: Float,
        cameraX: Float,
        cameraY: Float
    ) {
        val particleCount = when (fxDetail) {
            FxDetail.LOW -> 10
            FxDetail.MEDIUM -> 18
            FxDetail.HIGH -> 26
        }
        val now = state.elapsedSeconds
        val themeColor = mapAccentColor(state.activeMapTheme)
        val waveFactor = (state.wave / 120f).coerceIn(0f, 1f)
        val alphaBase = (26 + waveFactor * 42f).toInt().coerceIn(18, 110)
        atmosphereDustPaint.color = themeColor
        atmosphereDustPaint.alpha = alphaBase

        for (i in 0 until particleCount) {
            val seedA = (i * 97 + state.wave * 11 + state.activeMapTheme.ordinal * 53)
            val seedB = (i * 67 + state.wave * 7 + state.activeMapTheme.ordinal * 79)
            val worldX = ((seedA % 1000) / 1000f) * RogueGame.WORLD_WIDTH + sin(now * (0.16f + i * 0.004f)) * 1.2f
            val worldY = ((seedB % 1000) / 1000f) * RogueGame.WORLD_HEIGHT + cos(now * (0.12f + i * 0.003f)) * 1.1f
            val x = worldToScreenX(worldX, worldY, cameraX, cameraY, scale)
            val y = worldToScreenYWithHeight(worldX, worldY, 0.05f + (i % 4) * 0.01f, cameraX, cameraY, scale)
            if (x < -24f || y < -24f || x > width + 24f || y > height + 24f) {
                continue
            }
            val radius = scale * (0.03f + (i % 4) * 0.012f + waveFactor * 0.012f)
            canvas.drawCircle(x, y, radius, atmosphereDustPaint)
        }
    }

    private fun drawMapAccents(
        canvas: Canvas,
        theme: RogueGame.MapTheme,
        scale: Float,
        cameraX: Float,
        cameraY: Float,
        minTileX: Int,
        maxTileX: Int,
        minTileY: Int,
        maxTileY: Int
    ) {
        mapAccentPaint.color = mapAccentColor(theme)
        mapAccentPaint.alpha = when (fxDetail) {
            FxDetail.LOW -> 32
            FxDetail.MEDIUM -> 52
            FxDetail.HIGH -> 76
        }
        mapAccentPaint.strokeWidth = scale * if (fxDetail == FxDetail.HIGH) 0.024f else 0.018f

        when (theme) {
            RogueGame.MapTheme.MEADOW_RUINS,
            RogueGame.MapTheme.FROST_GARDEN,
            RogueGame.MapTheme.SUNKEN_TEMPLE,
            RogueGame.MapTheme.SKY_CITADEL -> {
                for (tileX in minTileX..maxTileX step 4) {
                    canvas.drawLine(
                        worldToScreenX(tileX.toFloat(), minTileY.toFloat(), cameraX, cameraY, scale),
                        worldToScreenY(tileX.toFloat(), minTileY.toFloat(), cameraX, cameraY, scale),
                        worldToScreenX(tileX.toFloat(), maxTileY.toFloat(), cameraX, cameraY, scale),
                        worldToScreenY(tileX.toFloat(), maxTileY.toFloat(), cameraX, cameraY, scale),
                        mapAccentPaint
                    )
                }
            }

            RogueGame.MapTheme.CRYSTAL_CAVE,
            RogueGame.MapTheme.ASHEN_WASTELAND,
            RogueGame.MapTheme.VOID_ARCHIVE,
            RogueGame.MapTheme.ABYSS_FORGE -> {
                for (tileY in minTileY..maxTileY step 4) {
                    canvas.drawLine(
                        worldToScreenX(minTileX.toFloat(), tileY.toFloat(), cameraX, cameraY, scale),
                        worldToScreenY(minTileX.toFloat(), tileY.toFloat(), cameraX, cameraY, scale),
                        worldToScreenX(maxTileX.toFloat(), tileY.toFloat(), cameraX, cameraY, scale),
                        worldToScreenY(maxTileX.toFloat(), tileY.toFloat(), cameraX, cameraY, scale),
                        mapAccentPaint
                    )
                }
            }
        }
    }

    private fun drawMapHazards(
        canvas: Canvas,
        state: RogueGame,
        scale: Float,
        cameraX: Float,
        cameraY: Float
    ) {
        if (state.mapHazards.isEmpty()) {
            return
        }

        val now = SystemClock.uptimeMillis()
        val detailBoost = when (fxDetail) {
            FxDetail.LOW -> 0.78f
            FxDetail.MEDIUM -> 1f
            FxDetail.HIGH -> 1.22f
        }

        if (cameraMode == CameraMode.CLASSIC) {
            for ((index, hazard) in state.mapHazards.withIndex()) {
                val centerX = worldToScreenX(hazard.x, hazard.y, cameraX, cameraY, scale)
                val centerY = worldToScreenY(hazard.x, hazard.y, cameraX, cameraY, scale)
                val radiusPx = hazard.radius * scale
                val pulseSeed = (hazard.x * 29f + hazard.y * 17f).toLong()
                val pulseTime = ((now + pulseSeed + index * 113L) % 1400L) / 1400f
                val pulse = 0.84f + sin(pulseTime * 6.28318f) * 0.16f

                hazardFillPaint.color = hazardFillColor(hazard.type)
                hazardFillPaint.alpha = (34f + detailBoost * 24f + pulse * 20f).toInt().coerceIn(18, 115)
                canvas.drawCircle(centerX, centerY, radiusPx, hazardFillPaint)

                hazardStrokePaint.color = hazardStrokeColor(hazard.type)
                hazardStrokePaint.alpha = (120f + detailBoost * 60f + pulse * 45f).toInt().coerceIn(80, 245)
                hazardStrokePaint.strokeWidth = scale * (0.06f + detailBoost * 0.03f)
                canvas.drawCircle(centerX, centerY, radiusPx * (0.90f + pulse * 0.08f), hazardStrokePaint)

                if (fxDetail != FxDetail.LOW) {
                    hazardStrokePaint.alpha = (70f + detailBoost * 36f + pulse * 24f).toInt().coerceIn(45, 170)
                    hazardStrokePaint.strokeWidth = scale * (0.035f + detailBoost * 0.018f)
                    canvas.drawCircle(centerX, centerY, radiusPx * (0.56f + pulse * 0.10f), hazardStrokePaint)
                }
            }
            return
        }

        for ((index, hazard) in state.mapHazards.withIndex()) {
            val centerX = worldToScreenX(hazard.x, hazard.y, cameraX, cameraY, scale)
            val centerY = worldToScreenY(hazard.x, hazard.y, cameraX, cameraY, scale)
            val radiusX = hazard.radius * scale * ISO_X_SCALE
            val radiusY = hazard.radius * scale * ISO_Y_SCALE
            val pulseSeed = (hazard.x * 29f + hazard.y * 17f).toLong()
            val pulseTime = ((now + pulseSeed + index * 113L) % 1400L) / 1400f
            val pulse = 0.84f + sin(pulseTime * 6.28318f) * 0.16f

            hazardFillPaint.color = hazardFillColor(hazard.type)
            hazardFillPaint.alpha = (34f + detailBoost * 24f + pulse * 20f).toInt().coerceIn(18, 115)
            drawRect.set(centerX - radiusX, centerY - radiusY, centerX + radiusX, centerY + radiusY)
            canvas.drawOval(drawRect, hazardFillPaint)

            hazardStrokePaint.color = hazardStrokeColor(hazard.type)
            hazardStrokePaint.alpha = (120f + detailBoost * 60f + pulse * 45f).toInt().coerceIn(80, 245)
            hazardStrokePaint.strokeWidth = scale * (0.06f + detailBoost * 0.03f)
            drawRect.set(
                centerX - radiusX * (0.90f + pulse * 0.08f),
                centerY - radiusY * (0.90f + pulse * 0.08f),
                centerX + radiusX * (0.90f + pulse * 0.08f),
                centerY + radiusY * (0.90f + pulse * 0.08f)
            )
            canvas.drawOval(drawRect, hazardStrokePaint)

            if (fxDetail != FxDetail.LOW) {
                hazardStrokePaint.alpha = (70f + detailBoost * 36f + pulse * 24f).toInt().coerceIn(45, 170)
                hazardStrokePaint.strokeWidth = scale * (0.035f + detailBoost * 0.018f)
                drawRect.set(
                    centerX - radiusX * (0.56f + pulse * 0.10f),
                    centerY - radiusY * (0.56f + pulse * 0.10f),
                    centerX + radiusX * (0.56f + pulse * 0.10f),
                    centerY + radiusY * (0.56f + pulse * 0.10f)
                )
                canvas.drawOval(drawRect, hazardStrokePaint)
            }
        }
    }

    private fun drawMapObstacles(
        canvas: Canvas,
        state: RogueGame,
        scale: Float,
        cameraX: Float,
        cameraY: Float
    ) {
        if (cameraMode == CameraMode.CLASSIC) {
            for (obstacle in state.mapObstacles) {
                val centerX = worldToScreenX(obstacle.x, obstacle.y, cameraX, cameraY, scale)
                val centerY = worldToScreenY(obstacle.x, obstacle.y, cameraX, cameraY, scale)
                val radiusPx = obstacle.radius * scale
                obstacleFillPaint.color = obstacleColor(obstacle.kind)
                obstacleFillPaint.alpha = if (fxDetail == FxDetail.HIGH) 220 else 200
                obstacleStrokePaint.color = obstacleStrokeColor(obstacle.kind)
                obstacleStrokePaint.alpha = 225
                obstacleStrokePaint.strokeWidth = if (fxDetail == FxDetail.LOW) 1.6f else 2.6f

                when (obstacle.kind) {
                    RogueGame.ObstacleKind.ROCK,
                    RogueGame.ObstacleKind.CRYSTAL,
                    RogueGame.ObstacleKind.LAVA_VENT -> {
                        canvas.drawCircle(centerX, centerY, radiusPx, obstacleFillPaint)
                        canvas.drawCircle(centerX, centerY, radiusPx, obstacleStrokePaint)
                    }

                    RogueGame.ObstacleKind.FROST_TREE,
                    RogueGame.ObstacleKind.OBELISK,
                    RogueGame.ObstacleKind.RUIN_PILLAR -> {
                        val box = radiusPx * 0.9f
                        drawRect.set(centerX - box, centerY - box, centerX + box, centerY + box)
                        canvas.drawRect(drawRect, obstacleFillPaint)
                        canvas.drawRect(drawRect, obstacleStrokePaint)
                    }
                }
            }
            return
        }

        for (obstacle in state.mapObstacles) {
            val centerX = worldToScreenX(obstacle.x, obstacle.y, cameraX, cameraY, scale)
            val centerY = worldToScreenY(obstacle.x, obstacle.y, cameraX, cameraY, scale)
            val radiusX = obstacle.radius * scale * ISO_X_SCALE
            val radiusY = obstacle.radius * scale * ISO_Y_SCALE
            val heightUnits = when (obstacle.kind) {
                RogueGame.ObstacleKind.ROCK -> obstacle.radius * 1.00f
                RogueGame.ObstacleKind.CRYSTAL -> obstacle.radius * 1.55f
                RogueGame.ObstacleKind.LAVA_VENT -> obstacle.radius * 0.82f
                RogueGame.ObstacleKind.FROST_TREE -> obstacle.radius * 1.45f
                RogueGame.ObstacleKind.OBELISK -> obstacle.radius * 1.68f
                RogueGame.ObstacleKind.RUIN_PILLAR -> obstacle.radius * 1.34f
            }
            val useDiamondCap = obstacle.kind == RogueGame.ObstacleKind.OBELISK ||
                obstacle.kind == RogueGame.ObstacleKind.RUIN_PILLAR ||
                obstacle.kind == RogueGame.ObstacleKind.FROST_TREE
            drawIsoObstaclePrism(
                canvas = canvas,
                centerX = centerX,
                baseY = centerY,
                radiusX = radiusX,
                radiusY = radiusY,
                heightPx = heightToScreenPixels(heightUnits, scale),
                baseColor = obstacleColor(obstacle.kind),
                strokeColor = obstacleStrokeColor(obstacle.kind),
                diamondCap = useDiamondCap
            )
        }
    }

    private fun drawIsoObstaclePrism(
        canvas: Canvas,
        centerX: Float,
        baseY: Float,
        radiusX: Float,
        radiusY: Float,
        heightPx: Float,
        baseColor: Int,
        strokeColor: Int,
        diamondCap: Boolean
    ) {
        val topY = baseY - heightPx
        val shadowAlpha = if (fxDetail == FxDetail.HIGH) 120 else 92
        entityShadowPaint.alpha = shadowAlpha
        drawRect.set(
            centerX - radiusX * 1.05f,
            baseY - radiusY * 0.44f,
            centerX + radiusX * 1.05f,
            baseY + radiusY * 0.72f
        )
        canvas.drawOval(drawRect, entityShadowPaint)

        obstacleSidePaint.color = blendColor(baseColor, Color.BLACK, if (fxDetail == FxDetail.HIGH) 0.44f else 0.50f)
        obstacleSidePaint.alpha = if (fxDetail == FxDetail.HIGH) 226 else 206
        obstacleTopPaint.color = blendColor(baseColor, Color.WHITE, 0.24f)
        obstacleTopPaint.alpha = 236
        obstacleStrokePaint.color = strokeColor
        obstacleStrokePaint.alpha = 228
        obstacleStrokePaint.strokeWidth = if (fxDetail == FxDetail.LOW) 1.4f else 2.2f

        if (diamondCap) {
            prismPath.reset()
            prismPath.moveTo(centerX - radiusX, baseY)
            prismPath.lineTo(centerX, baseY + radiusY)
            prismPath.lineTo(centerX, topY + radiusY)
            prismPath.lineTo(centerX - radiusX, topY)
            prismPath.close()
            canvas.drawPath(prismPath, obstacleSidePaint)

            prismPath.reset()
            prismPath.moveTo(centerX + radiusX, baseY)
            prismPath.lineTo(centerX, baseY + radiusY)
            prismPath.lineTo(centerX, topY + radiusY)
            prismPath.lineTo(centerX + radiusX, topY)
            prismPath.close()
            canvas.drawPath(prismPath, obstacleSidePaint)

            prismPath.reset()
            prismPath.moveTo(centerX, topY - radiusY)
            prismPath.lineTo(centerX + radiusX, topY)
            prismPath.lineTo(centerX, topY + radiusY)
            prismPath.lineTo(centerX - radiusX, topY)
            prismPath.close()
            canvas.drawPath(prismPath, obstacleTopPaint)
            canvas.drawPath(prismPath, obstacleStrokePaint)
        } else {
            drawRect.set(centerX - radiusX, topY, centerX + radiusX, baseY)
            canvas.drawRect(drawRect, obstacleSidePaint)

            drawRect.set(centerX - radiusX, topY - radiusY, centerX + radiusX, topY + radiusY)
            canvas.drawOval(drawRect, obstacleTopPaint)
            canvas.drawOval(drawRect, obstacleStrokePaint)
        }
    }

    private fun drawEntity(
        canvas: Canvas,
        sprite: Bitmap,
        x: Float,
        y: Float,
        radius: Float,
        heightOffsetWorld: Float = 0f,
        scale: Float,
        cameraX: Float,
        cameraY: Float,
        motionX: Float = 0f,
        motionY: Float = 0f,
        motionAmount: Float = 0f,
        phaseSeed: Float = 0f,
        drawMotionTrail: Boolean = false,
        sizeMultiplier: Float = 1f,
        accentColor: Int = Color.TRANSPARENT,
        drawModelAccents: Boolean = false
    ) {
        val motion = normalizedMotion(motionX, motionY)
        val motionMagnitude = motionAmount.coerceIn(0f, 1f)
        val phase = entityAnimationPhase(phaseSeed)
        val bob = sin(phase) * 0.06f * motionMagnitude
        val squash = 1f + sin(phase + 1.5708f) * 0.055f * motionMagnitude
        val effectiveRadius = radius * sizeMultiplier.coerceIn(0.72f, 1.75f)

        if (cameraMode == CameraMode.CLASSIC) {
            val centerX = worldToScreenX(x, y, cameraX, cameraY, scale)
            val centerY = worldToScreenY(x, y, cameraX, cameraY, scale)
            val halfSize = effectiveRadius * scale
            val motionScreenX = motion.first
            val motionScreenY = motion.second
            drawDirectionalShadow(
                canvas = canvas,
                centerX = centerX,
                centerY = centerY + halfSize * 0.58f,
                radiusX = halfSize * (0.86f + motionMagnitude * 0.15f),
                radiusY = halfSize * (0.34f + motionMagnitude * 0.08f),
                motionScreenX = motionScreenX,
                motionScreenY = motionScreenY,
                motionAmount = motionMagnitude
            )
            if (drawMotionTrail) {
                drawEntityMotionTrail(canvas, centerX, centerY, halfSize, motionScreenX, motionScreenY, motionMagnitude)
            }
            val animatedHalfWidth = halfSize * (1f + (squash - 1f) * 0.35f)
            val animatedHalfHeight = halfSize * (1f - (squash - 1f) * 0.65f)
            drawRect.set(
                centerX - animatedHalfWidth,
                centerY - animatedHalfHeight + bob * scale,
                centerX + animatedHalfWidth,
                centerY + animatedHalfHeight + bob * scale
            )
            drawAnimatedBitmap(canvas, sprite, drawRect, motionScreenX, motionMagnitude)
            if (drawModelAccents && accentColor != Color.TRANSPARENT && fxDetail != FxDetail.LOW) {
                drawModelAnimationAccents(
                    canvas = canvas,
                    target = drawRect,
                    motionScreenX = motionScreenX,
                    motionScreenY = motionScreenY,
                    motionAmount = motionMagnitude,
                    phase = phase,
                    accentColor = accentColor,
                    sizeScale = halfSize
                )
            }
            return
        }

        val groundX = worldToScreenX(x, y, cameraX, cameraY, scale)
        val groundY = worldToScreenY(x, y, cameraX, cameraY, scale)
        val elevationPx = heightToScreenPixels(heightOffsetWorld, scale)
        val motionScreen = worldMotionToScreen(motion.first, motion.second, scale)
        val motionScreenMagnitude = hypot(motionScreen.first.toDouble(), motionScreen.second.toDouble())
            .toFloat()
            .coerceAtLeast(0.001f)
        val motionScreenX = motionScreen.first / motionScreenMagnitude
        val motionScreenY = motionScreen.second / motionScreenMagnitude

        val shadowShrink = (1f - heightOffsetWorld * 0.24f).coerceIn(0.52f, 1f)
        val shadowRadiusX = effectiveRadius * scale * cameraIsoXScale() * (0.88f + motionMagnitude * 0.18f) * shadowShrink
        val shadowRadiusY = effectiveRadius * scale * cameraIsoYScale() * (0.82f + motionMagnitude * 0.10f) * shadowShrink
        drawDirectionalShadow(
            canvas = canvas,
            centerX = groundX,
            centerY = groundY,
            radiusX = shadowRadiusX,
            radiusY = shadowRadiusY * 0.55f,
            motionScreenX = motionScreenX,
            motionScreenY = motionScreenY,
            motionAmount = motionMagnitude,
            alphaScale = shadowShrink
        )
        if (drawMotionTrail) {
            drawEntityMotionTrail(canvas, groundX, groundY - elevationPx, effectiveRadius * scale, motionScreenX, motionScreenY, motionMagnitude)
        }

        val halfWidth = effectiveRadius * scale * (0.86f + heightOffsetWorld * 0.05f) * (1f + (squash - 1f) * 0.30f)
        val bodyHeight = effectiveRadius * scale * (1.80f + heightOffsetWorld * 0.26f) * (1f - (squash - 1f) * 0.52f)
        val spriteBottom = groundY - elevationPx - bob * scale
        val leanOffset = motionScreenX * effectiveRadius * scale * 0.12f * motionMagnitude
        drawRect.set(groundX - halfWidth + leanOffset, spriteBottom - bodyHeight, groundX + halfWidth + leanOffset, spriteBottom)
        drawAnimatedBitmap(canvas, sprite, drawRect, motionScreenX, motionMagnitude)
        if (drawModelAccents && accentColor != Color.TRANSPARENT && fxDetail != FxDetail.LOW) {
            drawModelAnimationAccents(
                canvas = canvas,
                target = drawRect,
                motionScreenX = motionScreenX,
                motionScreenY = motionScreenY,
                motionAmount = motionMagnitude,
                phase = phase,
                accentColor = accentColor,
                sizeScale = effectiveRadius * scale
            )
        }
    }

    private fun drawModelAnimationAccents(
        canvas: Canvas,
        target: RectF,
        motionScreenX: Float,
        motionScreenY: Float,
        motionAmount: Float,
        phase: Float,
        accentColor: Int,
        sizeScale: Float
    ) {
        val stride = sin(phase).coerceIn(-1f, 1f)
        val moving = motionAmount.coerceIn(0f, 1f)
        val facing = if (motionScreenX < -0.08f) -1f else 1f
        val widthScale = target.width()
        val heightScale = target.height()
        val centerX = target.centerX()
        val centerY = target.centerY()
        val chestY = target.top + heightScale * 0.44f
        val glowRadius = (sizeScale * (0.10f + moving * 0.03f)).coerceAtLeast(2f)

        modelGlowPaint.color = accentColor
        modelGlowPaint.alpha = (50 + moving * 44f).toInt().coerceIn(38, 118)
        canvas.drawCircle(centerX + facing * widthScale * 0.09f, chestY, glowRadius, modelGlowPaint)

        modelAccentPaint.color = accentColor
        modelAccentPaint.alpha = (110 + moving * 84f).toInt().coerceIn(90, 220)
        modelAccentPaint.strokeWidth = (sizeScale * 0.085f).coerceIn(2f, 6.5f)

        val armBaseX = centerX + facing * widthScale * 0.28f
        val armBaseY = target.top + heightScale * 0.45f + stride * sizeScale * 0.04f
        val armTipX = armBaseX + facing * widthScale * (0.24f + moving * 0.08f)
        val armTipY = armBaseY - heightScale * (0.18f + moving * 0.05f) + motionScreenY * sizeScale * 0.05f
        canvas.drawLine(armBaseX, armBaseY, armTipX, armTipY, modelAccentPaint)

        modelAccentPaint.alpha = (78 + moving * 58f).toInt().coerceIn(58, 160)
        modelAccentPaint.strokeWidth = (sizeScale * 0.055f).coerceIn(1.5f, 4.5f)
        val footY = target.bottom - heightScale * 0.10f
        val footSpread = widthScale * 0.18f
        val stepReach = widthScale * 0.10f * (0.35f + moving)
        canvas.drawLine(
            centerX - footSpread,
            footY,
            centerX - footSpread + stride * stepReach,
            footY + heightScale * 0.07f,
            modelAccentPaint
        )
        canvas.drawLine(
            centerX + footSpread,
            footY,
            centerX + footSpread - stride * stepReach,
            footY + heightScale * 0.07f,
            modelAccentPaint
        )

        if (fxDetail == FxDetail.HIGH) {
            modelAccentPaint.alpha = (38 + moving * 48f).toInt().coerceIn(28, 102)
            modelAccentPaint.strokeWidth = (sizeScale * 0.035f).coerceIn(1f, 3f)
            val wake = sizeScale * (0.30f + moving * 0.24f)
            canvas.drawLine(
                centerX - motionScreenX * wake,
                centerY - motionScreenY * wake,
                centerX - motionScreenX * sizeScale * 0.08f,
                centerY - motionScreenY * sizeScale * 0.08f,
                modelAccentPaint
            )
        }
    }

    private fun drawDirectionalShadow(
        canvas: Canvas,
        centerX: Float,
        centerY: Float,
        radiusX: Float,
        radiusY: Float,
        motionScreenX: Float,
        motionScreenY: Float,
        motionAmount: Float,
        alphaScale: Float = 1f
    ) {
        val offsetX = -motionScreenX * radiusX * 0.22f * motionAmount
        val offsetY = -motionScreenY * radiusY * 0.28f * motionAmount
        val stretchedX = radiusX * (1f + motionAmount * 0.26f)
        val stretchedY = radiusY * (1f - motionAmount * 0.08f).coerceAtLeast(0.55f)
        val angle = Math.toDegrees(atan2(motionScreenY.toDouble(), motionScreenX.toDouble())).toFloat()

        entityMotionShadowPaint.alpha = (42f * alphaScale * (0.55f + motionAmount * 0.45f)).toInt().coerceIn(14, 72)
        entityShadowPaint.alpha = (78f * alphaScale).toInt().coerceIn(24, 104)

        canvas.save()
        canvas.rotate(angle, centerX + offsetX, centerY + offsetY)
        drawRect.set(
            centerX + offsetX - stretchedX,
            centerY + offsetY - stretchedY,
            centerX + offsetX + stretchedX,
            centerY + offsetY + stretchedY
        )
        canvas.drawOval(drawRect, entityShadowPaint)
        if (motionAmount > 0.16f) {
            drawRect.inset(-radiusX * 0.18f * motionAmount, radiusY * 0.12f)
            canvas.drawOval(drawRect, entityMotionShadowPaint)
        }
        canvas.restore()
    }

    private fun drawEntityMotionTrail(
        canvas: Canvas,
        centerX: Float,
        centerY: Float,
        size: Float,
        motionScreenX: Float,
        motionScreenY: Float,
        motionAmount: Float
    ) {
        if (motionAmount <= 0.08f) {
            return
        }
        entityMotionTrailPaint.alpha = (44f + motionAmount * 72f).toInt().coerceIn(36, 130)
        entityMotionTrailPaint.strokeWidth = (size * 0.10f).coerceAtLeast(2f)
        val tail = size * (0.9f + motionAmount * 0.75f)
        canvas.drawLine(
            centerX - motionScreenX * tail,
            centerY - motionScreenY * tail,
            centerX - motionScreenX * size * 0.18f,
            centerY - motionScreenY * size * 0.18f,
            entityMotionTrailPaint
        )
    }

    private fun drawAnimatedBitmap(
        canvas: Canvas,
        sprite: Bitmap,
        target: RectF,
        motionScreenX: Float,
        motionAmount: Float
    ) {
        val lean = motionScreenX.coerceIn(-1f, 1f) * 0.075f * motionAmount.coerceIn(0f, 1f)
        val flip = motionScreenX < -0.10f
        canvas.save()
        canvas.translate(target.centerX(), target.centerY())
        if (flip) {
            canvas.scale(-1f, 1f)
        }
        if (lean != 0f) {
            canvas.skew(lean, 0f)
        }
        canvas.translate(-target.centerX(), -target.centerY())
        canvas.drawBitmap(sprite, null, target, bitmapPaint)
        canvas.restore()
    }

    private fun normalizedMotion(x: Float, y: Float): Pair<Float, Float> {
        val length = hypot(x.toDouble(), y.toDouble()).toFloat()
        if (length < 0.001f) {
            return 0f to 0f
        }
        return x / length to y / length
    }

    private fun worldMotionToScreen(motionX: Float, motionY: Float, scale: Float): Pair<Float, Float> {
        if (motionX == 0f && motionY == 0f) {
            return 0f to 0f
        }
        return if (cameraMode == CameraMode.CLASSIC) {
            motionX * scale to motionY * scale
        } else {
            (motionX - motionY) * scale * cameraIsoXScale() to
                (motionX + motionY) * scale * cameraIsoYScale()
        }
    }

    private fun entityAnimationPhase(seed: Float): Float {
        val time = (SystemClock.uptimeMillis() % 1200L).toFloat() / 1200f
        return time * 6.28318f * 2.4f + seed * 0.017f
    }

    private fun enemyMotionVector(enemy: RogueGame.Enemy, state: RogueGame): Pair<Float, Float> {
        val toPlayerX = state.playerX - enemy.x
        val toPlayerY = state.playerY - enemy.y
        val base = normalizedMotion(toPlayerX, toPlayerY)
        return when (enemy.kind) {
            RogueGame.EnemyKind.STRAFER -> rotateVector(base.first, base.second, 28f)
            RogueGame.EnemyKind.LANCER -> rotateVector(base.first, base.second, -12f)
            RogueGame.EnemyKind.ARTILLERIST,
            RogueGame.EnemyKind.SUMMONER,
            RogueGame.EnemyKind.NECROMANCER -> rotateVector(base.first, base.second, 180f)
            else -> base
        }
    }

    private fun enemyMotionAmount(enemy: RogueGame.Enemy): Float {
        val speedFactor = (enemy.speed / 7.5f).coerceIn(0.18f, 1f)
        val rankFactor = when {
            enemy.isBoss -> 0.36f
            enemy.isElite || enemy.isStoryElite -> 0.72f
            else -> 1f
        }
        val kindFactor = when (enemy.kind) {
            RogueGame.EnemyKind.RUNNER,
            RogueGame.EnemyKind.SWARMER,
            RogueGame.EnemyKind.WRAITH,
            RogueGame.EnemyKind.STALKER,
            RogueGame.EnemyKind.BLINKER -> 1.10f
            RogueGame.EnemyKind.TANK,
            RogueGame.EnemyKind.JUGGERNAUT,
            RogueGame.EnemyKind.GOLEM,
            RogueGame.EnemyKind.SIEGE_BEAST -> 0.72f
            else -> 0.92f
        }
        return (speedFactor * rankFactor * kindFactor).coerceIn(0.12f, 1f)
    }

    private fun rotateVector(x: Float, y: Float, degrees: Float): Pair<Float, Float> {
        if (x == 0f && y == 0f) {
            return 0f to 0f
        }
        val radians = Math.toRadians(degrees.toDouble())
        val cosV = cos(radians).toFloat()
        val sinV = sin(radians).toFloat()
        return (x * cosV - y * sinV) to (x * sinV + y * cosV)
    }

    private fun worldToScreenX(
        worldX: Float,
        worldY: Float,
        cameraX: Float,
        cameraY: Float,
        scale: Float
    ): Float {
        if (cameraMode == CameraMode.CLASSIC) {
            return (worldX - cameraX) * scale + width / 2f
        }
        val dx = worldX - cameraX
        val dy = worldY - cameraY
        return (dx - dy) * scale * cameraIsoXScale() + width / 2f
    }

    private fun worldToScreenY(
        worldX: Float,
        worldY: Float,
        cameraX: Float,
        cameraY: Float,
        scale: Float
    ): Float {
        if (cameraMode == CameraMode.CLASSIC) {
            return (worldY - cameraY) * scale + height / 2f
        }
        val dx = worldX - cameraX
        val dy = worldY - cameraY
        return (dx + dy) * scale * cameraIsoYScale() + height * cameraAnchorY()
    }

    private fun heightToScreenPixels(worldHeight: Float, scale: Float): Float {
        if (cameraMode == CameraMode.CLASSIC) {
            return 0f
        }
        return worldHeight * scale * cameraHeightScale()
    }

    private fun worldToScreenYWithHeight(
        worldX: Float,
        worldY: Float,
        worldHeight: Float,
        cameraX: Float,
        cameraY: Float,
        scale: Float
    ): Float {
        return worldToScreenY(worldX, worldY, cameraX, cameraY, scale) - heightToScreenPixels(worldHeight, scale)
    }

    private fun cameraModeScaleMultiplier(): Float {
        return when (cameraMode) {
            CameraMode.CLASSIC -> 1.0f
            CameraMode.ISOMETRIC -> 1.0f
            CameraMode.TACTICAL -> 0.86f
            CameraMode.CINEMATIC -> 1.14f
        }
    }

    private fun cameraIsoXScale(): Float {
        return when (cameraMode) {
            CameraMode.TACTICAL -> 0.82f
            CameraMode.CINEMATIC -> 1.02f
            else -> ISO_X_SCALE
        }
    }

    private fun cameraIsoYScale(): Float {
        return when (cameraMode) {
            CameraMode.TACTICAL -> 0.36f
            CameraMode.CINEMATIC -> 0.56f
            else -> ISO_Y_SCALE
        }
    }

    private fun cameraHeightScale(): Float {
        return when (cameraMode) {
            CameraMode.TACTICAL -> 0.44f
            CameraMode.CINEMATIC -> 0.92f
            else -> ISO_HEIGHT_SCALE
        }
    }

    private fun cameraAnchorY(): Float {
        return when (cameraMode) {
            CameraMode.TACTICAL -> 0.42f
            CameraMode.CINEMATIC -> 0.47f
            else -> ISO_CAMERA_Y
        }
    }

    private fun stickInputRadius(): Float {
        val density = resources.displayMetrics.density
        val byDensity = 70f * density
        val byScreen = min(width, height) * 0.18f
        return max(56f * density, min(byDensity, byScreen))
    }

    private fun handlePointerDown(pointerId: Int, touchX: Float, touchY: Float) {
        when (controlScheme) {
            ControlScheme.STRICT_SPLIT -> {
                val leftHalf = touchX < width / 2f
                if (leftHalf) {
                    if (!moveStick.active) {
                        activateStick(moveStick, pointerId, touchX, touchY)
                    }
                } else if (manualAimEnabled && !aimStick.active) {
                    activateStick(aimStick, pointerId, touchX, touchY)
                }
            }

            ControlScheme.FLEXIBLE_DUAL -> {
                when {
                    !moveStick.active -> activateStick(moveStick, pointerId, touchX, touchY)
                    manualAimEnabled && !aimStick.active -> activateStick(aimStick, pointerId, touchX, touchY)
                }
            }
        }

        emitStickValues()
    }

    private fun handlePointerUp(pointerId: Int) {
        if (moveStick.active && moveStick.pointerId == pointerId) {
            deactivateStick(moveStick)
        }

        if (aimStick.active && aimStick.pointerId == pointerId) {
            deactivateStick(aimStick)
        }

        emitStickValues()
    }

    private fun activateStick(stick: StickState, pointerId: Int, x: Float, y: Float) {
        stick.pointerId = pointerId
        stick.active = true
        stick.originX = x
        stick.originY = y
        stick.currentX = x
        stick.currentY = y
    }

    private fun deactivateStick(stick: StickState) {
        stick.pointerId = -1
        stick.active = false
    }

    private fun clearSticks() {
        deactivateStick(moveStick)
        deactivateStick(aimStick)
    }

    private fun emitStickValues() {
        val move = normalizedStickVector(moveStick)
        lastMoveX = move.first
        lastMoveY = move.second
        onMoveInput?.invoke(move.first, move.second)

        if (!manualAimEnabled) {
            onAimInput?.invoke(0f, 0f)
            return
        }

        val aim = normalizedStickVector(aimStick)
        if (aimStick.active && (aim.first != 0f || aim.second != 0f)) {
            lastAimX = aim.first
            lastAimY = aim.second
        }
        onAimInput?.invoke(aim.first, aim.second)
    }

    private fun normalizedStickVector(stick: StickState): Pair<Float, Float> {
        if (!stick.active) {
            return 0f to 0f
        }

        val radius = stickInputRadius()
        val dx = stick.currentX - stick.originX
        val dy = stick.currentY - stick.originY
        val length = hypot(dx.toDouble(), dy.toDouble()).toFloat().coerceAtLeast(0.001f)

        val deadZone = radius * 0.14f
        if (length < deadZone) {
            return 0f to 0f
        }

        val magnitude = min(1f, length / radius)
        return (dx / length * magnitude) to (dy / length * magnitude)
    }

    private fun decodeSpriteSheet(): Bitmap? {
        return try {
            val decoded = BitmapFactory.decodeResource(
                resources,
                R.drawable.spritesheet,
                BitmapFactory.Options().apply { inScaled = false }
            )
            if (decoded != null && hasVisiblePixels(decoded)) decoded else null
        } catch (_: Exception) {
            null
        }
    }

    private fun extractSheetTile(column: Int, row: Int): Bitmap? {
        val sheet = spriteSheet ?: return null
        val x = column * SHEET_TILE_SIZE
        val y = row * SHEET_TILE_SIZE
        if (x < 0 || y < 0) {
            return null
        }
        if (x + SHEET_TILE_SIZE > sheet.width || y + SHEET_TILE_SIZE > sheet.height) {
            return null
        }
        val tile = Bitmap.createBitmap(sheet, x, y, SHEET_TILE_SIZE, SHEET_TILE_SIZE)
        return if (hasVisiblePixels(tile)) tile else null
    }

    private fun hasVisiblePixels(bitmap: Bitmap): Boolean {
        val width = bitmap.width
        val height = bitmap.height
        if (width <= 0 || height <= 0) {
            return false
        }

        for (y in 0 until height) {
            for (x in 0 until width) {
                if (bitmap.getPixel(x, y).ushr(24) != 0) {
                    return true
                }
            }
        }

        return false
    }

    private fun createHeroModel(primary: Int, shade: Int, highlight: Int, accent: Int): Bitmap {
        val palette = ModelPalette(primary, shade, highlight, accent, accent)
        val bitmap = Bitmap.createBitmap(32, 42, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        val rect = RectF()
        val path = Path()

        fun fill(color: Int, alpha: Int = 255) {
            paint.style = Paint.Style.FILL
            paint.color = color
            paint.alpha = alpha
        }

        fun stroke(color: Int, width: Float, alpha: Int = 255) {
            paint.style = Paint.Style.STROKE
            paint.strokeCap = Paint.Cap.ROUND
            paint.strokeJoin = Paint.Join.ROUND
            paint.strokeWidth = width
            paint.color = color
            paint.alpha = alpha
        }

        fill(blendColor(palette.shade, Color.BLACK, 0.25f), 180)
        rect.set(8f, 33f, 24f, 38f)
        canvas.drawOval(rect, paint)

        fill(blendColor(palette.shade, Color.BLACK, 0.20f))
        path.reset()
        path.moveTo(16f, 10f)
        path.lineTo(7f, 34f)
        path.lineTo(25f, 34f)
        path.close()
        canvas.drawPath(path, paint)

        fill(palette.shade)
        rect.set(10f, 14f, 22f, 29f)
        canvas.drawRoundRect(rect, 4f, 4f, paint)
        fill(palette.base)
        rect.set(12f, 12f, 20f, 28f)
        canvas.drawRoundRect(rect, 4f, 4f, paint)

        fill(palette.highlight)
        rect.set(12f, 6f, 20f, 14f)
        canvas.drawOval(rect, paint)
        stroke(blendColor(palette.highlight, Color.WHITE, 0.30f), 1.1f, 220)
        canvas.drawLine(13f, 9f, 19f, 8f, paint)
        fill(blendColor(palette.accent, Color.WHITE, 0.22f), 210)
        rect.set(9f, 13f, 13f, 17f)
        canvas.drawRoundRect(rect, 1.5f, 1.5f, paint)
        rect.set(19f, 13f, 23f, 17f)
        canvas.drawRoundRect(rect, 1.5f, 1.5f, paint)
        fill(palette.accent)
        rect.set(9f, 13f, 14f, 19f)
        canvas.drawRoundRect(rect, 2f, 2f, paint)
        rect.set(18f, 13f, 23f, 19f)
        canvas.drawRoundRect(rect, 2f, 2f, paint)
        stroke(blendColor(palette.accent, Color.WHITE, 0.18f), 1.2f, 230)
        canvas.drawLine(13f, 16f, 20f, 27f, paint)
        stroke(blendColor(palette.shade, Color.BLACK, 0.28f), 1.1f, 210)
        canvas.drawLine(12f, 20f, 20f, 20f, paint)

        stroke(palette.accent, 2.2f)
        canvas.drawLine(22f, 16f, 28f, 8f, paint)
        fill(palette.glow, 210)
        rect.set(26f, 5f, 31f, 10f)
        canvas.drawOval(rect, paint)

        fill(blendColor(palette.shade, Color.BLACK, 0.18f))
        rect.set(10f, 28f, 14f, 36f)
        canvas.drawRoundRect(rect, 2f, 2f, paint)
        rect.set(18f, 28f, 22f, 36f)
        canvas.drawRoundRect(rect, 2f, 2f, paint)

        fill(palette.glow, 190)
        rect.set(14f, 17f, 18f, 21f)
        canvas.drawOval(rect, paint)
        stroke(palette.highlight, 1.2f, 210)
        canvas.drawLine(12f, 23f, 20f, 23f, paint)
        stroke(palette.accent, 1f, 190)
        canvas.drawLine(14f, 30f, 12f, 35f, paint)
        canvas.drawLine(18f, 30f, 20f, 35f, paint)

        stroke(blendColor(palette.highlight, Color.WHITE, 0.18f), 1f, 185)
        canvas.drawLine(12f, 16f, 22f, 16f, paint)
        canvas.drawLine(11f, 20f, 23f, 20f, paint)
        fill(palette.glow, 150)
        rect.set(15f, 22f, 19f, 26f)
        canvas.drawOval(rect, paint)
        stroke(palette.accent, 1f, 170)
        canvas.drawLine(14f, 28f, 20f, 28f, paint)

        paint.alpha = 255
        return bitmap
    }

    private fun createEnemyModel(shape: ModelShape, palette: ModelPalette): Bitmap {
        val bitmap = Bitmap.createBitmap(34, 42, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        val rect = RectF()
        val path = Path()

        fun fill(color: Int, alpha: Int = 255) {
            paint.style = Paint.Style.FILL
            paint.color = color
            paint.alpha = alpha
        }

        fun stroke(color: Int, width: Float, alpha: Int = 255) {
            paint.style = Paint.Style.STROKE
            paint.strokeCap = Paint.Cap.ROUND
            paint.strokeJoin = Paint.Join.ROUND
            paint.strokeWidth = width
            paint.color = color
            paint.alpha = alpha
        }

        fun drawEyes(y: Float = 13f, spread: Float = 4f) {
            fill(palette.glow)
            rect.set(17f - spread - 1.2f, y, 17f - spread + 1.2f, y + 2.4f)
            canvas.drawOval(rect, paint)
            rect.set(17f + spread - 1.2f, y, 17f + spread + 1.2f, y + 2.4f)
            canvas.drawOval(rect, paint)
        }

        fill(blendColor(palette.shade, Color.BLACK, 0.30f), 150)
        rect.set(7f, 34f, 27f, 39f)
        canvas.drawOval(rect, paint)

        when (shape) {
            ModelShape.HERO,
            ModelShape.HUMANOID -> {
                fill(palette.shade)
                rect.set(9f, 15f, 25f, 31f)
                canvas.drawRoundRect(rect, 5f, 5f, paint)
                fill(palette.base)
                rect.set(11f, 13f, 23f, 29f)
                canvas.drawRoundRect(rect, 4f, 4f, paint)
                fill(palette.highlight)
                rect.set(12f, 6f, 22f, 15f)
                canvas.drawOval(rect, paint)
                stroke(palette.accent, 2f)
                canvas.drawLine(8f, 17f, 4f, 25f, paint)
                canvas.drawLine(26f, 17f, 30f, 25f, paint)
                fill(palette.shade)
                rect.set(10f, 29f, 14f, 37f)
                canvas.drawRoundRect(rect, 2f, 2f, paint)
                rect.set(20f, 29f, 24f, 37f)
                canvas.drawRoundRect(rect, 2f, 2f, paint)
                drawEyes()
            }

            ModelShape.FAST -> {
                fill(palette.shade)
                path.reset()
                path.moveTo(17f, 8f)
                path.lineTo(8f, 25f)
                path.lineTo(14f, 34f)
                path.lineTo(26f, 18f)
                path.close()
                canvas.drawPath(path, paint)
                fill(palette.base)
                rect.set(11f, 11f, 23f, 27f)
                canvas.drawRoundRect(rect, 6f, 6f, paint)
                stroke(palette.accent, 2.2f)
                canvas.drawLine(9f, 22f, 3f, 31f, paint)
                canvas.drawLine(24f, 16f, 31f, 9f, paint)
                fill(palette.highlight)
                rect.set(13f, 7f, 21f, 14f)
                canvas.drawOval(rect, paint)
                drawEyes(12f, 3f)
            }

            ModelShape.BRUTE -> {
                fill(palette.shade)
                rect.set(6f, 15f, 28f, 32f)
                canvas.drawRoundRect(rect, 5f, 5f, paint)
                fill(palette.base)
                rect.set(9f, 11f, 25f, 30f)
                canvas.drawRoundRect(rect, 6f, 6f, paint)
                fill(palette.highlight)
                rect.set(12f, 6f, 22f, 15f)
                canvas.drawOval(rect, paint)
                fill(palette.accent)
                rect.set(5f, 18f, 11f, 27f)
                canvas.drawRoundRect(rect, 2f, 2f, paint)
                rect.set(23f, 18f, 29f, 27f)
                canvas.drawRoundRect(rect, 2f, 2f, paint)
                stroke(palette.shade, 3f)
                canvas.drawLine(11f, 31f, 8f, 38f, paint)
                canvas.drawLine(23f, 31f, 26f, 38f, paint)
                drawEyes()
            }

            ModelShape.SHIELD -> {
                fill(palette.shade)
                rect.set(13f, 11f, 25f, 31f)
                canvas.drawRoundRect(rect, 5f, 5f, paint)
                fill(palette.base)
                rect.set(5f, 12f, 18f, 32f)
                canvas.drawRoundRect(rect, 7f, 7f, paint)
                fill(palette.highlight, 190)
                rect.set(8f, 15f, 15f, 28f)
                canvas.drawRoundRect(rect, 5f, 5f, paint)
                fill(palette.highlight)
                rect.set(16f, 6f, 24f, 14f)
                canvas.drawOval(rect, paint)
                drawEyes(12f, 3f)
            }

            ModelShape.CASTER -> {
                fill(palette.shade)
                path.reset()
                path.moveTo(17f, 7f)
                path.lineTo(7f, 35f)
                path.lineTo(27f, 35f)
                path.close()
                canvas.drawPath(path, paint)
                fill(palette.base)
                path.reset()
                path.moveTo(17f, 10f)
                path.lineTo(10f, 32f)
                path.lineTo(24f, 32f)
                path.close()
                canvas.drawPath(path, paint)
                fill(palette.highlight)
                rect.set(12f, 5f, 22f, 14f)
                canvas.drawOval(rect, paint)
                stroke(palette.accent, 2f)
                canvas.drawLine(26f, 11f, 30f, 32f, paint)
                fill(palette.glow, 225)
                rect.set(27f, 6f, 33f, 12f)
                canvas.drawOval(rect, paint)
                drawEyes(12f, 3f)
            }

            ModelShape.GHOST -> {
                fill(palette.shade, 190)
                path.reset()
                path.moveTo(17f, 6f)
                path.cubicTo(7f, 10f, 8f, 26f, 11f, 36f)
                path.lineTo(16f, 32f)
                path.lineTo(21f, 37f)
                path.cubicTo(27f, 25f, 27f, 10f, 17f, 6f)
                path.close()
                canvas.drawPath(path, paint)
                fill(palette.base, 210)
                rect.set(10f, 9f, 24f, 28f)
                canvas.drawOval(rect, paint)
                fill(palette.highlight, 130)
                rect.set(13f, 18f, 21f, 32f)
                canvas.drawOval(rect, paint)
                drawEyes(14f, 4f)
            }

            ModelShape.CRAWLER -> {
                fill(palette.shade)
                rect.set(7f, 19f, 27f, 32f)
                canvas.drawOval(rect, paint)
                fill(palette.base)
                rect.set(10f, 14f, 24f, 29f)
                canvas.drawOval(rect, paint)
                fill(palette.highlight)
                rect.set(13f, 10f, 21f, 17f)
                canvas.drawOval(rect, paint)
                stroke(palette.accent, 1.8f)
                for (i in 0 until 3) {
                    val y = 21f + i * 4f
                    canvas.drawLine(10f, y, 3f, y + 2f, paint)
                    canvas.drawLine(24f, y, 31f, y + 2f, paint)
                }
                drawEyes(15f, 3f)
            }

            ModelShape.LANCER -> {
                fill(palette.shade)
                rect.set(11f, 13f, 22f, 31f)
                canvas.drawRoundRect(rect, 5f, 5f, paint)
                fill(palette.base)
                rect.set(13f, 10f, 21f, 27f)
                canvas.drawRoundRect(rect, 4f, 4f, paint)
                stroke(palette.accent, 2.2f)
                canvas.drawLine(24f, 7f, 31f, 34f, paint)
                fill(palette.highlight)
                path.reset()
                path.moveTo(23f, 5f)
                path.lineTo(29f, 7f)
                path.lineTo(24f, 11f)
                path.close()
                canvas.drawPath(path, paint)
                rect.set(13f, 5f, 21f, 13f)
                canvas.drawOval(rect, paint)
                drawEyes(11f, 3f)
            }

            ModelShape.ARTILLERY -> {
                fill(palette.shade)
                rect.set(7f, 18f, 27f, 33f)
                canvas.drawRoundRect(rect, 4f, 4f, paint)
                fill(palette.base)
                rect.set(10f, 13f, 24f, 27f)
                canvas.drawRoundRect(rect, 5f, 5f, paint)
                stroke(palette.accent, 3f)
                canvas.drawLine(22f, 14f, 32f, 8f, paint)
                fill(palette.highlight)
                rect.set(12f, 7f, 22f, 15f)
                canvas.drawOval(rect, paint)
                fill(palette.glow)
                rect.set(29f, 5f, 33f, 9f)
                canvas.drawOval(rect, paint)
                drawEyes(13f, 3f)
            }

            ModelShape.SAPPER -> {
                fill(palette.shade)
                rect.set(9f, 14f, 25f, 31f)
                canvas.drawRoundRect(rect, 5f, 5f, paint)
                fill(palette.base)
                rect.set(12f, 10f, 22f, 28f)
                canvas.drawRoundRect(rect, 4f, 4f, paint)
                fill(palette.accent)
                rect.set(6f, 19f, 13f, 29f)
                canvas.drawOval(rect, paint)
                rect.set(21f, 19f, 28f, 29f)
                canvas.drawOval(rect, paint)
                stroke(palette.glow, 1.6f)
                canvas.drawLine(24f, 18f, 30f, 12f, paint)
                fill(palette.glow)
                rect.set(29f, 10f, 33f, 14f)
                canvas.drawOval(rect, paint)
                fill(palette.highlight)
                rect.set(13f, 5f, 21f, 13f)
                canvas.drawOval(rect, paint)
                drawEyes(11f, 3f)
            }
        }

        paint.alpha = 255
        return bitmap
    }

    private fun createSprite(rows: Array<String>, palette: Map<Char, Int>): Bitmap {
        val height = rows.size
        val width = rows.maxOfOrNull { it.length } ?: 1
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)

        for (y in rows.indices) {
            val row = rows[y]
            for (x in 0 until width) {
                val key = if (x < row.length) row[x] else '.'
                bitmap.setPixel(x, y, palette[key] ?: Color.TRANSPARENT)
            }
        }

        return bitmap
    }

    private fun createSpriteVariant(
        base: Bitmap,
        tintColor: Int,
        tintStrength: Float,
        edgeColor: Int? = null
    ): Bitmap {
        val clampedStrength = tintStrength.coerceIn(0f, 1f)
        val output = Bitmap.createBitmap(base.width, base.height, Bitmap.Config.ARGB_8888)
        for (y in 0 until base.height) {
            for (x in 0 until base.width) {
                val pixel = base.getPixel(x, y)
                val alpha = pixel ushr 24
                if (alpha == 0) {
                    output.setPixel(x, y, Color.TRANSPARENT)
                    continue
                }

                var red = mixChannel(Color.red(pixel), Color.red(tintColor), clampedStrength)
                var green = mixChannel(Color.green(pixel), Color.green(tintColor), clampedStrength)
                var blue = mixChannel(Color.blue(pixel), Color.blue(tintColor), clampedStrength)
                if (edgeColor != null && isEdgePixel(base, x, y)) {
                    red = mixChannel(red, Color.red(edgeColor), 0.42f)
                    green = mixChannel(green, Color.green(edgeColor), 0.42f)
                    blue = mixChannel(blue, Color.blue(edgeColor), 0.42f)
                }
                output.setPixel(x, y, Color.argb(alpha, red, green, blue))
            }
        }
        return output
    }

    private fun mixChannel(from: Int, to: Int, amount: Float): Int {
        return (from + (to - from) * amount).toInt().coerceIn(0, 255)
    }

    private fun blendColor(colorA: Int, colorB: Int, amount: Float): Int {
        val clamped = amount.coerceIn(0f, 1f)
        return Color.argb(
            255,
            mixChannel(Color.red(colorA), Color.red(colorB), clamped),
            mixChannel(Color.green(colorA), Color.green(colorB), clamped),
            mixChannel(Color.blue(colorA), Color.blue(colorB), clamped)
        )
    }

    private fun isEdgePixel(bitmap: Bitmap, x: Int, y: Int): Boolean {
        val width = bitmap.width
        val height = bitmap.height
        val neighbors = arrayOf(
            x - 1 to y,
            x + 1 to y,
            x to y - 1,
            x to y + 1
        )
        for ((nx, ny) in neighbors) {
            if (nx !in 0 until width || ny !in 0 until height) {
                return true
            }
            val alpha = bitmap.getPixel(nx, ny) ushr 24
            if (alpha == 0) {
                return true
            }
        }
        return false
    }

    private fun mapFloorColors(theme: RogueGame.MapTheme): Pair<Int, Int> {
        return when (theme) {
            RogueGame.MapTheme.MEADOW_RUINS ->
                Color.parseColor("#1E2D24") to Color.parseColor("#24352A")
            RogueGame.MapTheme.CRYSTAL_CAVE ->
                Color.parseColor("#1A2534") to Color.parseColor("#213047")
            RogueGame.MapTheme.ASHEN_WASTELAND ->
                Color.parseColor("#2C1E1A") to Color.parseColor("#3A2720")
            RogueGame.MapTheme.FROST_GARDEN ->
                Color.parseColor("#1C2A33") to Color.parseColor("#243845")
            RogueGame.MapTheme.VOID_ARCHIVE ->
                Color.parseColor("#201A2C") to Color.parseColor("#2B2340")
            RogueGame.MapTheme.SUNKEN_TEMPLE ->
                Color.parseColor("#1B2B2B") to Color.parseColor("#233838")
            RogueGame.MapTheme.SKY_CITADEL ->
                Color.parseColor("#1A2736") to Color.parseColor("#22384E")
            RogueGame.MapTheme.ABYSS_FORGE ->
                Color.parseColor("#2F1B18") to Color.parseColor("#3E2420")
        }
    }

    private fun mapAccentColor(theme: RogueGame.MapTheme): Int {
        return when (theme) {
            RogueGame.MapTheme.MEADOW_RUINS -> Color.parseColor("#6EA77A")
            RogueGame.MapTheme.CRYSTAL_CAVE -> Color.parseColor("#6BCBFF")
            RogueGame.MapTheme.ASHEN_WASTELAND -> Color.parseColor("#FF8A65")
            RogueGame.MapTheme.FROST_GARDEN -> Color.parseColor("#A5D8FF")
            RogueGame.MapTheme.VOID_ARCHIVE -> Color.parseColor("#C38BFF")
            RogueGame.MapTheme.SUNKEN_TEMPLE -> Color.parseColor("#6BD6C2")
            RogueGame.MapTheme.SKY_CITADEL -> Color.parseColor("#8FCBFF")
            RogueGame.MapTheme.ABYSS_FORGE -> Color.parseColor("#FF9B73")
        }
    }

    private fun mapBorderColor(theme: RogueGame.MapTheme): Int {
        return when (theme) {
            RogueGame.MapTheme.MEADOW_RUINS -> Color.parseColor("#88A6C39D")
            RogueGame.MapTheme.CRYSTAL_CAVE -> Color.parseColor("#8898C9E6")
            RogueGame.MapTheme.ASHEN_WASTELAND -> Color.parseColor("#88CE8A73")
            RogueGame.MapTheme.FROST_GARDEN -> Color.parseColor("#88C4D8E8")
            RogueGame.MapTheme.VOID_ARCHIVE -> Color.parseColor("#88B29AD9")
            RogueGame.MapTheme.SUNKEN_TEMPLE -> Color.parseColor("#8896CFC1")
            RogueGame.MapTheme.SKY_CITADEL -> Color.parseColor("#88A4C8E6")
            RogueGame.MapTheme.ABYSS_FORGE -> Color.parseColor("#88D19A8A")
        }
    }

    private fun obstacleColor(kind: RogueGame.ObstacleKind): Int {
        return when (kind) {
            RogueGame.ObstacleKind.ROCK -> Color.parseColor("#7A6A61")
            RogueGame.ObstacleKind.CRYSTAL -> Color.parseColor("#66CCFF")
            RogueGame.ObstacleKind.LAVA_VENT -> Color.parseColor("#D96B43")
            RogueGame.ObstacleKind.FROST_TREE -> Color.parseColor("#78AFCF")
            RogueGame.ObstacleKind.OBELISK -> Color.parseColor("#8A63C7")
            RogueGame.ObstacleKind.RUIN_PILLAR -> Color.parseColor("#9A8874")
        }
    }

    private fun obstacleStrokeColor(kind: RogueGame.ObstacleKind): Int {
        return when (kind) {
            RogueGame.ObstacleKind.ROCK -> Color.parseColor("#D6C5B8")
            RogueGame.ObstacleKind.CRYSTAL -> Color.parseColor("#DDF5FF")
            RogueGame.ObstacleKind.LAVA_VENT -> Color.parseColor("#FFCAA9")
            RogueGame.ObstacleKind.FROST_TREE -> Color.parseColor("#E8F6FF")
            RogueGame.ObstacleKind.OBELISK -> Color.parseColor("#E8D8FF")
            RogueGame.ObstacleKind.RUIN_PILLAR -> Color.parseColor("#F2E2C6")
        }
    }

    private fun hazardFillColor(type: RogueGame.HazardType): Int {
        return when (type) {
            RogueGame.HazardType.BLOOM_FIELD -> Color.parseColor("#3EAF76")
            RogueGame.HazardType.SHARD_STORM -> Color.parseColor("#3BA8E0")
            RogueGame.HazardType.EMBER_VENT -> Color.parseColor("#D46A3A")
            RogueGame.HazardType.FROST_PATCH -> Color.parseColor("#68A9D8")
            RogueGame.HazardType.VOID_RIFT -> Color.parseColor("#8A5DCC")
            RogueGame.HazardType.TIDAL_STREAM -> Color.parseColor("#2E9FA0")
            RogueGame.HazardType.WIND_LANE -> Color.parseColor("#7CB6E8")
            RogueGame.HazardType.FORGE_CORE -> Color.parseColor("#D56C4B")
        }
    }

    private fun hazardStrokeColor(type: RogueGame.HazardType): Int {
        return when (type) {
            RogueGame.HazardType.BLOOM_FIELD -> Color.parseColor("#D5FFDF")
            RogueGame.HazardType.SHARD_STORM -> Color.parseColor("#D8F2FF")
            RogueGame.HazardType.EMBER_VENT -> Color.parseColor("#FFD9C2")
            RogueGame.HazardType.FROST_PATCH -> Color.parseColor("#E8F6FF")
            RogueGame.HazardType.VOID_RIFT -> Color.parseColor("#E7D5FF")
            RogueGame.HazardType.TIDAL_STREAM -> Color.parseColor("#CFFCF4")
            RogueGame.HazardType.WIND_LANE -> Color.parseColor("#E6F4FF")
            RogueGame.HazardType.FORGE_CORE -> Color.parseColor("#FFE5D8")
        }
    }

    private fun heroSpriteFor(hero: RogueGame.HeroType): Bitmap {
        return heroModelSpriteMap[hero] ?: playerSheetSprite ?: playerSprite
    }

    private fun enemySpriteFor(enemy: RogueGame.Enemy): Bitmap {
        val baseSprite = enemyBaseSpriteMap[enemy.kind] ?: enemySheetSprite ?: enemySprite
        if (enemy.isBoss && enemy.phaseStage > 0) {
            val phaseIndex = (enemy.phaseStage - 1).coerceIn(0, 1)
            val variant = bossPhaseEnemyVariantMap[enemy.kind]?.getOrNull(phaseIndex)
            if (variant != null) {
                return variant
            }
        }
        if (enemy.isStoryElite) {
            val variant = storyEliteEnemyVariantMap[enemy.kind]
            if (variant != null) {
                return variant
            }
        }
        return baseSprite
    }

    private fun heroAccentColor(hero: RogueGame.HeroType): Int {
        return heroAccentColorMap[hero] ?: Color.parseColor("#FFD166")
    }

    private fun enemyAccentColor(enemy: RogueGame.Enemy): Int {
        val base = enemyAccentColorMap[enemy.kind] ?: Color.parseColor("#FFD166")
        return when {
            enemy.isBoss && enemy.phaseStage >= 2 -> blendColor(base, Color.WHITE, 0.36f)
            enemy.isBoss -> blendColor(base, Color.parseColor("#FF8B7A"), 0.28f)
            enemy.isStoryElite -> blendColor(base, Color.parseColor("#FFF6C2"), 0.32f)
            enemy.isElite -> blendColor(base, Color.WHITE, 0.18f)
            else -> base
        }
    }

    private fun enemyModelSizeMultiplier(kind: RogueGame.EnemyKind): Float {
        return when (kind) {
            RogueGame.EnemyKind.SWARMER -> 0.98f
            RogueGame.EnemyKind.RUNNER,
            RogueGame.EnemyKind.STRAFER,
            RogueGame.EnemyKind.BLINKER,
            RogueGame.EnemyKind.STALKER -> 1.08f
            RogueGame.EnemyKind.GRUNT,
            RogueGame.EnemyKind.BERSERKER,
            RogueGame.EnemyKind.SUMMONER,
            RogueGame.EnemyKind.LANCER,
            RogueGame.EnemyKind.WRAITH,
            RogueGame.EnemyKind.NECROMANCER,
            RogueGame.EnemyKind.LEECH,
            RogueGame.EnemyKind.SAPPER -> 1.14f
            RogueGame.EnemyKind.SHIELDER,
            RogueGame.EnemyKind.TANK,
            RogueGame.EnemyKind.ARTILLERIST -> 1.22f
            RogueGame.EnemyKind.JUGGERNAUT,
            RogueGame.EnemyKind.GOLEM -> 1.30f
            RogueGame.EnemyKind.SIEGE_BEAST -> 1.36f
        }
    }

    private fun projectileSpriteFor(style: RogueGame.ShotStyle): Bitmap {
        return when (style) {
            RogueGame.ShotStyle.BOLT -> boltSheetSprite ?: projectileSprite
            RogueGame.ShotStyle.SPREAD -> spreadSheetSprite ?: spreadProjectileSprite
            RogueGame.ShotStyle.PRISM -> prismSheetSprite ?: prismProjectileSprite
            RogueGame.ShotStyle.NOVA -> novaSheetSprite ?: novaProjectileSprite
        }
    }

    private fun projectileRadiusFor(style: RogueGame.ShotStyle, intensity: Float): Float {
        val base = when (style) {
            RogueGame.ShotStyle.BOLT -> RogueGame.PROJECTILE_RADIUS
            RogueGame.ShotStyle.SPREAD -> RogueGame.PROJECTILE_RADIUS * 0.95f
            RogueGame.ShotStyle.PRISM -> RogueGame.PROJECTILE_RADIUS * 1.10f
            RogueGame.ShotStyle.NOVA -> RogueGame.PROJECTILE_RADIUS * 1.25f
        }
        val bonus = (intensity - 1f).coerceAtLeast(0f) * 0.10f
        return base * (1f + bonus)
    }

    private fun pickupSpriteFor(type: RogueGame.PickupType): Bitmap {
        return when (type) {
            RogueGame.PickupType.COIN -> coinPickupSheetSprite ?: coinPickupSprite
            RogueGame.PickupType.MAGNET -> magnetPickupSheetSprite ?: magnetPickupSprite
            RogueGame.PickupType.HEAL -> healPickupSheetSprite ?: healPickupSprite
            RogueGame.PickupType.NOVA_RELIC -> novaPickupSheetSprite ?: novaRelicPickupSprite
            RogueGame.PickupType.FURY -> furyPickupSheetSprite ?: furyPickupSprite
        }
    }

    private fun pickupRarityColor(rarity: RogueGame.PickupRarity): Int {
        return when (rarity) {
            RogueGame.PickupRarity.COMMON -> Color.parseColor("#66D4E1F5")
            RogueGame.PickupRarity.RARE -> Color.parseColor("#4CC9F0")
            RogueGame.PickupRarity.EPIC -> Color.parseColor("#D57BFF")
        }
    }

    private fun pickupRarityIntensity(rarity: RogueGame.PickupRarity): Float {
        return when (rarity) {
            RogueGame.PickupRarity.COMMON -> 1f
            RogueGame.PickupRarity.RARE -> 1.45f
            RogueGame.PickupRarity.EPIC -> 2.0f
        }
    }

    private fun enemyAffixColor(affix: RogueGame.EnemyAffix?): Int? {
        return when (affix) {
            RogueGame.EnemyAffix.FAST -> Color.parseColor("#7FD1FF")
            RogueGame.EnemyAffix.ARMORED -> Color.parseColor("#B6FF7F")
            RogueGame.EnemyAffix.REGENERATING -> Color.parseColor("#6DFFA2")
            RogueGame.EnemyAffix.SPLITTER -> Color.parseColor("#FFD166")
            RogueGame.EnemyAffix.VOLATILE -> Color.parseColor("#FF8E72")
            null -> null
        }
    }

    private fun bossArchetypeColor(archetype: RogueGame.BossArchetype?): Int? {
        return when (archetype) {
            RogueGame.BossArchetype.GROVE_TITAN -> Color.parseColor("#8BCF7A")
            RogueGame.BossArchetype.SHARD_SERPENT -> Color.parseColor("#72D5FF")
            RogueGame.BossArchetype.ASH_BEHEMOTH -> Color.parseColor("#FF9363")
            RogueGame.BossArchetype.FROST_REGENT -> Color.parseColor("#A7D9FF")
            RogueGame.BossArchetype.VOID_PROPHET -> Color.parseColor("#C49CFF")
            RogueGame.BossArchetype.TIDAL_MONARCH -> Color.parseColor("#72E6D2")
            RogueGame.BossArchetype.STORM_SOVEREIGN -> Color.parseColor("#8CD6FF")
            RogueGame.BossArchetype.ABYSSAL_FORGEMASTER -> Color.parseColor("#FF9D7A")
            null -> null
        }
    }

    private fun bossVariantColor(variant: RogueGame.BossVariant?): Int? {
        return when (variant) {
            RogueGame.BossVariant.CRIMSON_REVENANT -> Color.parseColor("#FF6D5A")
            RogueGame.BossVariant.IRON_WARDEN -> Color.parseColor("#BFD8E6")
            RogueGame.BossVariant.STORM_WEAVER -> Color.parseColor("#6AD8FF")
            RogueGame.BossVariant.CHRONO_TYRANT -> Color.parseColor("#B286FF")
            RogueGame.BossVariant.BLIGHT_MATRIARCH -> Color.parseColor("#6FE6A0")
            RogueGame.BossVariant.DUSK_REAPER -> Color.parseColor("#F3A2FF")
            RogueGame.BossVariant.TITAN_FORGE -> Color.parseColor("#FFAA5F")
            RogueGame.BossVariant.VOID_ORACLE -> Color.parseColor("#C39BFF")
            null -> null
        }
    }

    private fun beamColorFor(style: RogueGame.ShotStyle): Int {
        return when (style) {
            RogueGame.ShotStyle.BOLT -> Color.parseColor("#FFE66D")
            RogueGame.ShotStyle.SPREAD -> Color.parseColor("#FFAA54")
            RogueGame.ShotStyle.PRISM -> Color.parseColor("#54F7D3")
            RogueGame.ShotStyle.NOVA -> Color.parseColor("#FF6F61")
        }
    }
}
