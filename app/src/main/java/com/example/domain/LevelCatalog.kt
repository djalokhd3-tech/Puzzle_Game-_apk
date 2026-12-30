package com.example.domain

object LevelCatalog {

    val chapters: List<ChapterSpec> = listOf(
        ChapterSpec(
            number = 1,
            title = "Sunny Start",
            subtitle = "Easy 2×2 to 3×3 • No rotation",
            levelRange = 1..10,
            heroArt = ArtSource.CARTOON_PARIS
        ),
        ChapterSpec(
            number = 2,
            title = "Storybook Town",
            subtitle = "3×4 to 4×4 • Half turns at Lv.16",
            levelRange = 11..20,
            heroArt = ArtSource.OBSERVATORY_DOME
        ),
        ChapterSpec(
            number = 3,
            title = "Cozy Wonder",
            subtitle = "4×5 to 5×5 • Full 90° rotation",
            levelRange = 21..30,
            heroArt = ArtSource.AUTUMN_PAGODA
        ),
        ChapterSpec(
            number = 4,
            title = "Vibrant Challenge",
            subtitle = "5×6 to 6×6 • Rotating puzzles",
            levelRange = 31..40,
            heroArt = ArtSource.WATERWHEEL_MILL
        ),
        ChapterSpec(
            number = 5,
            title = "Extreme Cartoon",
            subtitle = "6×7 to 8×8 • Rotated & faint grid",
            levelRange = 41..50,
            heroArt = ArtSource.FIREWORKS_FINALE
        )
    )

    val levels: List<LevelSpec> = listOf(
        // ---------------- CHAPTER 1: SUNNY START (1–10, EASY) ----------------
        LevelSpec(1, 1, "Cartoon Paris", 2, 2, RotationMode.NONE, false, ArtSource.CARTOON_PARIS, 45),
        LevelSpec(2, 1, "Cozy Snow Cabin", 2, 2, RotationMode.NONE, false, ArtSource.CARTOON_CABIN, 45),
        LevelSpec(3, 1, "Fairy Castle", 2, 2, RotationMode.NONE, false, ArtSource.CARTOON_CASTLE, 50),
        LevelSpec(4, 1, "Sunny Lighthouse", 2, 2, RotationMode.NONE, false, ArtSource.CARTOON_LIGHTHOUSE, 50),
        LevelSpec(5, 1, "Tulip Windmill", 2, 3, RotationMode.NONE, false, ArtSource.CARTOON_WINDMILL, 65),
        LevelSpec(6, 1, "Rocket Launch", 2, 3, RotationMode.NONE, false, ArtSource.ROCKET_LAUNCH, 70),
        LevelSpec(7, 1, "Balloon Meadow", 2, 3, RotationMode.NONE, false, ArtSource.BALLOON_MEADOW, 75),
        LevelSpec(8, 1, "Candy Cupcake", 3, 3, RotationMode.NONE, false, ArtSource.CANDY_CUPCAKE_HOUSE, 90),
        LevelSpec(9, 1, "Magic Treehouse", 3, 3, RotationMode.NONE, false, ArtSource.MAGIC_TREEHOUSE, 95),
        LevelSpec(10, 1, "Coral Reef", 3, 3, RotationMode.NONE, false, ArtSource.CORAL_BUBBLE_REEF, 100),

        // ---------------- CHAPTER 2: STORYBOOK TOWN (11–20, WARMUP) ----------------
        LevelSpec(11, 2, "Star Observatory", 3, 4, RotationMode.NONE, false, ArtSource.OBSERVATORY_DOME, 130),
        LevelSpec(12, 2, "Torii Gate Bridge", 3, 4, RotationMode.NONE, false, ArtSource.TORII_BRIDGE, 135),
        LevelSpec(13, 2, "Pyramid Oasis", 3, 4, RotationMode.NONE, false, ArtSource.DESERT_PYRAMIDS, 140),
        LevelSpec(14, 2, "Express Viaduct", 3, 4, RotationMode.NONE, false, ArtSource.TRAIN_VIADUCT, 145),
        LevelSpec(15, 2, "Sky Island", 4, 4, RotationMode.NONE, false, ArtSource.FLOATING_SKY_ISLAND, 175),
        LevelSpec(16, 2, "Lagoon Falls", 4, 4, RotationMode.HALF_TURN, false, ArtSource.TROPICAL_WATERFALL, 210),
        LevelSpec(17, 2, "Aurora Igloo", 4, 4, RotationMode.HALF_TURN, false, ArtSource.ARCTIC_IGLOO_AURORA, 220),
        LevelSpec(18, 2, "Sailboat Harbor", 4, 4, RotationMode.HALF_TURN, false, ArtSource.SAILBOAT_HARBOR, 225),
        LevelSpec(19, 2, "Toadstool Village", 4, 4, RotationMode.HALF_TURN, false, ArtSource.MUSHROOM_VILLAGE, 230),
        LevelSpec(20, 2, "Neon Skyline", 4, 4, RotationMode.HALF_TURN, false, ArtSource.NEON_SKYLINE, 240),

        // ---------------- CHAPTER 3: COZY WONDER (21–30, TRICKY) ----------------
        LevelSpec(21, 3, "Autumn Pagoda", 4, 5, RotationMode.QUARTER_TURN, false, ArtSource.AUTUMN_PAGODA, 310),
        LevelSpec(22, 3, "Crystal Geode", 4, 5, RotationMode.QUARTER_TURN, false, ArtSource.CRYSTAL_CAVE, 320),
        LevelSpec(23, 3, "Ice Cream Shop", 4, 5, RotationMode.QUARTER_TURN, false, ArtSource.ICE_CREAM_PARLOR, 325),
        LevelSpec(24, 3, "Volcano Peak", 4, 5, RotationMode.QUARTER_TURN, false, ArtSource.VOLCANO_PEAK, 330),
        LevelSpec(25, 3, "Ferris Carnival", 5, 5, RotationMode.QUARTER_TURN, false, ArtSource.CARNIVAL_FERRIS, 390),
        LevelSpec(26, 3, "Yellow Submarine", 5, 5, RotationMode.QUARTER_TURN, false, ArtSource.YELLOW_SUBMARINE, 400),
        LevelSpec(27, 3, "Alpine Gondola", 5, 5, RotationMode.QUARTER_TURN, false, ArtSource.MOUNTAIN_CABLE_CAR, 410),
        LevelSpec(28, 3, "Glass Greenhouse", 5, 5, RotationMode.QUARTER_TURN, false, ArtSource.BOTANICAL_DOME, 415),
        LevelSpec(29, 3, "Bamboo Lanterns", 5, 5, RotationMode.QUARTER_TURN, false, ArtSource.BAMBOO_LANTERNS, 420),
        LevelSpec(30, 3, "Winter Snowglobe", 5, 5, RotationMode.QUARTER_TURN, false, ArtSource.WINTER_SNOWGLOBE, 435),

        // ---------------- CHAPTER 4: VIBRANT CHALLENGE (31–40, HARD) ----------------
        LevelSpec(31, 4, "Waterwheel Mill", 5, 6, RotationMode.QUARTER_TURN, false, ArtSource.WATERWHEEL_MILL, 500),
        LevelSpec(32, 4, "Teapot Cottage", 5, 6, RotationMode.QUARTER_TURN, false, ArtSource.TEAPOT_COTTAGE, 510),
        LevelSpec(33, 4, "Gem Treasure", 5, 6, RotationMode.QUARTER_TURN, false, ArtSource.TREASURE_CHEST, 520),
        LevelSpec(34, 4, "Sunflower Barn", 5, 6, RotationMode.QUARTER_TURN, false, ArtSource.SUNFLOWER_BARN, 525),
        LevelSpec(35, 4, "Rose Window", 6, 6, RotationMode.QUARTER_TURN, false, ArtSource.STAINED_GLASS_ROSE, 590),
        LevelSpec(36, 4, "Clocktower Dusk", 6, 6, RotationMode.QUARTER_TURN, false, ArtSource.MIDNIGHT_CLOCKTOWER, 600),
        LevelSpec(37, 4, "Starry Campfire", 6, 6, RotationMode.QUARTER_TURN, false, ArtSource.CAMPFIRE_TENT, 610),
        LevelSpec(38, 4, "Floating Lanterns", 6, 6, RotationMode.QUARTER_TURN, false, ArtSource.LANTERN_LAKE, 620),
        LevelSpec(39, 4, "Cactus Canyon", 6, 6, RotationMode.QUARTER_TURN, false, ArtSource.CACTUS_CANYON, 640),
        LevelSpec(40, 4, "Honey Jar Cabin", 6, 6, RotationMode.QUARTER_TURN, false, ArtSource.HONEY_JAR_CABIN, 650),

        // ---------------- CHAPTER 5: EXTREME CARTOON (41–50, EXTREME) ----------------
        LevelSpec(41, 5, "Sakura Gazebo", 6, 7, RotationMode.QUARTER_TURN, true, ArtSource.SAKURA_GAZEBO, 740),
        LevelSpec(42, 5, "Sunset Diner", 6, 7, RotationMode.QUARTER_TURN, true, ArtSource.RETRO_DINER, 760),
        LevelSpec(43, 5, "Pirate Galleon", 6, 7, RotationMode.QUARTER_TURN, true, ArtSource.PIRATE_GALLEON, 780),
        LevelSpec(44, 5, "Storybook Tower", 7, 7, RotationMode.QUARTER_TURN, true, ArtSource.BOOKSTACK_TOWER, 850),
        LevelSpec(45, 5, "Solar Gardens", 7, 7, RotationMode.QUARTER_TURN, true, ArtSource.SOLARPUNK_GARDENS, 880),
        LevelSpec(46, 5, "Origami Valley", 7, 7, RotationMode.QUARTER_TURN, true, ArtSource.ORIGAMI_VALLEY, 900),
        LevelSpec(47, 5, "Melody Stage", 7, 8, RotationMode.QUARTER_TURN, true, ArtSource.CONCERT_STAGE, 980),
        LevelSpec(48, 5, "Starlight Bridge", 7, 8, RotationMode.QUARTER_TURN, true, ArtSource.STARLIGHT_BRIDGE, 1020),
        LevelSpec(49, 5, "Alpine Chalet", 8, 8, RotationMode.QUARTER_TURN, true, ArtSource.ALPINE_CHALET, 1140),
        LevelSpec(50, 5, "Grand Fireworks", 8, 8, RotationMode.QUARTER_TURN, true, ArtSource.FIREWORKS_FINALE, 1200)
    )

    fun getLevel(id: Int): LevelSpec = levels.firstOrNull { it.id == id } ?: levels.first()
}
