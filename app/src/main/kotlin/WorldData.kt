object WorldData {
    val locations = listOf(
        Location(
            "The Mire of Sorrow",
            Biome.SWAMP,
            "A dense, foggy marshland in the northwest, filled with treacherous bogs.",
            listOf("Iron Spine Mountains", "Azure Coast")
        ),
        Location(
            "Iron Spine Mountains",
            Biome.MOUNTAIN,
            "The Great Northern peaks, home to ancient citadels.",
            listOf("The Mire of Sorrow", "The Emerald Wilds", "Frostpeak Tundra")
        ),
        Location(
            "Azure Coast",
            Biome.COASTAL,
            "The western shores known for crystal clear waters and maritime trade.",
            listOf("The Mire of Sorrow", "The Emerald Wilds")
        ),
        Location(
            "The Emerald Wilds",
            Biome.FOREST,
            "The central heartland, a vast forest teeming with life.",
            listOf("Iron Spine Mountains", "Azure Coast", "Frostpeak Tundra", "Whispering Woods")
        ),
        Location(
            "Frostpeak Tundra",
            Biome.TUNDRA,
            "The frozen wastes of the southwest, where winter never ends.",
            listOf("The Emerald Wilds", "Southwatch", "Iron Spine Mountains")
        ),
        Location(
            "Southwatch",
            Biome.MOUNTAIN,
            "The southern mountain pass guarding the way to the frozen wastes.",
            listOf("Frostpeak Tundra")
        ),
        Location(
            "Lonestar Isle",
            Biome.COASTAL,
            "A solitary island in the far northeast.",
            listOf("Whispering Woods")
        ),
        Location(
            "Whispering Woods",
            Biome.FOREST,
            "The massive eastern forest, said to be enchanted.",
            listOf("The Emerald Wilds", "Lonestar Isle", "The Gilded Sands")
        ),
        Location(
            "The Gilded Sands",
            Biome.DESERT,
            "A vast, scorching desert in the southeast with rolling dunes.",
            listOf("Whispering Woods", "Serpent's Coast")
        ),
        Location(
            "Serpent's Coast",
            Biome.COASTAL,
            "The southeastern tip of the continent, bordering the desert.",
            listOf("The Gilded Sands")
        )
    )
}
