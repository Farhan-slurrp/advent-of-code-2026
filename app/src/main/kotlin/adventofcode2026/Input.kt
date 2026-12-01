package adventofcode2026

/** Helpers for turning input text into puzzle-friendly values. */
object Input {
    fun lines(text: String): List<String> {
        if (text.isEmpty()) return emptyList()
        return text.trimEnd('\n', '\r').split(Regex("\\r?\\n"))
    }
    
    fun readFile(path: String): String {
        return java.io.File(path).readText()
    }
}
