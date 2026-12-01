package adventofcode2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class InputTest {
    @Test
    fun `splits lines and ignores a final newline`() {
        assertEquals(listOf("alpha", "beta"), Input.lines("alpha\nbeta\n"))
    }

    @Test
    fun `supports windows line endings`() {
        assertEquals(listOf("alpha", "beta"), Input.lines("alpha\r\nbeta\r\n"))
    }

    @Test
    fun `preserves blank lines within input`() {
        assertEquals(listOf("alpha", "", "beta"), Input.lines("alpha\n\nbeta"))
    }

    @Test
    fun `returns no lines for empty input`() {
        assertEquals(emptyList<String>(), Input.lines(""))
    }
}
