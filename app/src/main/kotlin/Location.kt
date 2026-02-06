enum class Biome {
    TUNDRA, MOUNTAIN, FOREST, DESERT, COASTAL, SWAMP
}

data class Location(
    val name: String,
    val biome: Biome,
    val description: String,
    val connections: List<String> = emptyList() // Names of neighboring locations
)
