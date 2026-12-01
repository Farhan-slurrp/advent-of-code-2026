package adventofcode2026

object Day1 {
    fun part1(inputPath: String): Int {
        val ids = Input.readFile(inputPath).lines().map(String::toInt)
        val idMap = mutableMapOf<Int, Int>()
        for (id in ids) {
            idMap[id] = idMap.getOrDefault(id, 0) + 1
        }
        
        return idMap.entries.sortedByDescending { it.value }.take(3).map { it.key }.reduce { acc, i -> acc * i }
    }

    fun part2(inputPath: String): Int {
        val ids = Input.readFile(inputPath).lines().map(String::toInt)
        val idMap = mutableMapOf<Int, Int>()
        for (id in ids) {
            idMap[id] = idMap.getOrDefault(id, 0) + 1
        }
        
        return idMap.entries.sortedBy { it.value }.take(3).map { it.key }.reduce { acc, i -> acc * i }
    }
}