package com.example.domain

enum class RotationMode {
    NONE,
    HALF_TURN,      // 0 or 180 degrees
    QUARTER_TURN    // 0, 90, 180, or 270 degrees
}

/**
 * 50 completely unique cartoon art subjects (strictly zero animals, birds, fish, or humans).
 * Every single level from 1 to 50 maps 1-to-1 to its own distinct ArtSource.
 */
enum class ArtSource {
    // 1–5: Generated master cartoon illustrations
    CARTOON_PARIS,
    CARTOON_CABIN,
    CARTOON_CASTLE,
    CARTOON_LIGHTHOUSE,
    CARTOON_WINDMILL,

    // 6–20: Scenes A
    ROCKET_LAUNCH,
    BALLOON_MEADOW,
    CANDY_CUPCAKE_HOUSE,
    MAGIC_TREEHOUSE,
    CORAL_BUBBLE_REEF,
    OBSERVATORY_DOME,
    TORII_BRIDGE,
    DESERT_PYRAMIDS,
    TRAIN_VIADUCT,
    FLOATING_SKY_ISLAND,
    TROPICAL_WATERFALL,
    ARCTIC_IGLOO_AURORA,
    SAILBOAT_HARBOR,
    MUSHROOM_VILLAGE,
    NEON_SKYLINE,

    // 21–35: Scenes B
    AUTUMN_PAGODA,
    CRYSTAL_CAVE,
    ICE_CREAM_PARLOR,
    VOLCANO_PEAK,
    CARNIVAL_FERRIS,
    YELLOW_SUBMARINE,
    MOUNTAIN_CABLE_CAR,
    BOTANICAL_DOME,
    BAMBOO_LANTERNS,
    WINTER_SNOWGLOBE,
    WATERWHEEL_MILL,
    TEAPOT_COTTAGE,
    TREASURE_CHEST,
    SUNFLOWER_BARN,
    STAINED_GLASS_ROSE,

    // 36–50: Scenes C
    MIDNIGHT_CLOCKTOWER,
    CAMPFIRE_TENT,
    LANTERN_LAKE,
    CACTUS_CANYON,
    HONEY_JAR_CABIN,
    SAKURA_GAZEBO,
    RETRO_DINER,
    PIRATE_GALLEON,
    BOOKSTACK_TOWER,
    SOLARPUNK_GARDENS,
    ORIGAMI_VALLEY,
    CONCERT_STAGE,
    STARLIGHT_BRIDGE,
    ALPINE_CHALET,
    FIREWORKS_FINALE
}

data class ChapterSpec(
    val number: Int,
    val title: String,
    val subtitle: String,
    val levelRange: IntRange,
    val heroArt: ArtSource
)

data class LevelSpec(
    val id: Int,
    val chapter: Int,
    val title: String,
    val rows: Int,
    val cols: Int,
    val rotationMode: RotationMode,
    val faintGrid: Boolean,
    val artSource: ArtSource,
    val targetSecondsForThreeStars: Int
) {
    val pieceCount: Int get() = rows * cols
    val gridLabel: String get() = "${cols}×${rows}"
    val difficultyLabel: String
        get() = when (chapter) {
            1 -> "Easy"
            2 -> "Warmup"
            3 -> "Tricky"
            4 -> "Hard"
            else -> "Extreme"
        }
}

object StarCalculator {
    fun calculateStars(
        elapsedSeconds: Int,
        hintsUsed: Int,
        targetSeconds: Int
    ): Int {
        return when {
            hintsUsed == 0 && elapsedSeconds <= targetSeconds -> 3
            hintsUsed <= 2 && elapsedSeconds <= (targetSeconds * 2.1f).toInt() -> 2
            else -> 1
        }
    }
}
