package day07

import check
import println
import readInput

fun main() {
    fun getInstructionFor(id: String, locations: List<String>): String {
        if (locations.none { it.startsWith("$id ") }) println("$id not found")
        return locations.first { it.startsWith("$id ") }
    }

    fun getCoordinates(id: String, locations: List<String>): Pair<Long, Long> {
        val location = getInstructionFor(id, locations)

        val atPattern = """([A-Z]+) is at (\d+),(\d+)""".toRegex()
        val relativePattern = """([A-Z]+) is ([-+]\d+),([-+]\d+) from ([A-Z]+)""".toRegex()
        val betweenPattern = """([A-Z]+) is between ([A-Z]+) and ([A-Z]+)""".toRegex()

        if (atPattern.matches(location)) {
            val coordinates = atPattern.matchEntire(location)!!.groupValues.drop(2).map { it.toLong() }
            return coordinates.first() to coordinates.last()
        }
        if (relativePattern.matches(location)) {
            val relative = relativePattern.matchEntire(location)!!.groupValues
            val offset = relative[2].toLong() to relative[3].toLong()
            val reference = getCoordinates(relative[4], locations)
            return reference.first + offset.first to reference.second + offset.second
        }
        if (betweenPattern.matches(location)) {
            val between = betweenPattern.matchEntire(location)!!.groupValues
            val ref1 = getCoordinates(between[2], locations)
            val ref2 = getCoordinates(between[3], locations)
            val diff = ref1.first - ref2.first to ref1.second - ref2.second
            return ref1.first - diff.first / 2 to ref1.second - diff.second / 2
        }

        throw IllegalArgumentException("Unknown location: $location")
    }

    fun part1(input: List<String>): Pair<Long, Long> {
        return getCoordinates("SHOVEL", input)
    }

    fun part2(input: List<String>): Pair<Long, Long> {
        return getCoordinates("X", input)
    }

    val testInput = readInput("day07/day07_test")
    check(part1(testInput), 10185L to 13797L)
//    check(part2(testInput), 0)

    val input = readInput("day07/day07")
    part1(input).println()
    part2(input).println()
}
