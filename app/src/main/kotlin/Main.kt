fun main() {
    println("Welcome to the World of 2601_Mosley!")
    println("------------------------------------")
    println("Available Locations to Explore:")
    
    WorldData.locations.forEach { location ->
        println("- ${location.name} (${location.biome})")
        println("  Description: ${location.description}")
        println("  Connections: ${location.connections.joinToString(", ")}")
        println()
    }
}
