package adventofcode2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day2Test {
    @Test
    fun `part 1 test input`() {
        val result = Day2.part1("../inputs/day02-part1.txt")
        assertEquals(listOf(11, 30, 35), result)
    }

    @Test
    fun `part 2 test input`() {
        val result = Day2.part2("../inputs/day02-part2.txt")
        assertEquals(listOf(33, 55, 103), result)
    }
}