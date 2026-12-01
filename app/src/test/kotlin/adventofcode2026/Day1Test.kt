package adventofcode2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day1Test {
    @Test
    fun `part 1 test input`() {
        val result = Day1.part1("../inputs/day01.txt")
        assertEquals(186276, result)
    }
    
    @Test
    fun `part 2 test input`() {
        val result = Day1.part2("../inputs/day01.txt")
        assertEquals(193050, result)
    }
}