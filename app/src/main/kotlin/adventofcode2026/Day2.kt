package adventofcode2026

object Day2 {
    
    const val SEQUENCE = "roygbv"
    
    fun part1(inputPath: String): List<Int> {
        val lines = Input.readFile(inputPath).lines()
        var distances = listOf<Int>()
        for (line in lines) {
            var chars = line.toCharArray()
            var currSequence = SEQUENCE[1]
            var currDistance = 0
            for (char in chars) {
                while (char != currSequence) {
                    currDistance++
                    currSequence = getNextSequenceChar(currSequence)
                }
                currDistance++
                currSequence = getNextSequenceChar(currSequence)
            }
            distances = distances + currDistance
        }
        return distances
    }
    
    fun part2(inputPath: String): List<Int> {
        val lines = Input.readFile(inputPath).lines()
        var distances = listOf<Int>()

        for (line in lines) {
            val queue = line.toMutableList()
            var distance = 0
            var currSequence = SEQUENCE[1]

            while (queue.isNotEmpty()) {
                var furthestIndex = 0
                var currFurthestDistance = 0

                for (i in queue.indices) {
                    var tempSequence = currSequence
                    var currDistance = 0

                    while (queue[i] != tempSequence) {
                        currDistance++
                        tempSequence = getNextSequenceChar(tempSequence)
                    }

                    currDistance++

                    if (currDistance > currFurthestDistance) {
                        currFurthestDistance = currDistance
                        furthestIndex = i
                    }
                }

                val selected = queue.removeAt(furthestIndex)
                currSequence = getNextSequenceChar(selected)
                distance += currFurthestDistance
            }

            distances = distances + distance
        }
        
        return distances
    }
    
    private fun getNextSequenceChar(currentChar: Char): Char {
        val index = SEQUENCE.indexOf(currentChar)
        return SEQUENCE[(index + 1) % SEQUENCE.length]
    }
        
}