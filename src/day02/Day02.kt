package day02

import check
import println
import readInput

fun main() {
    fun distanceToNext(currentDistance: Int, target: Char): Int {
        val wayPointOrder = "roygbv"
        var distance = 0

        do {
            distance++
        } while (wayPointOrder[(currentDistance + distance) % wayPointOrder.length] != target)

        return distance
    }

    fun calculateTotalDistance(instructions: String): Int {
        return instructions.fold(0) { acc, instruction -> acc + distanceToNext(acc, instruction) }
    }

    fun part1(input: List<String>): Int {
        return calculateTotalDistance(input.first())
    }

    fun part2(input: List<String>): Int {
        val wayPointSort = "rvbgyo"
        val instructions = input.first().toList().sortedBy { wayPointSort.indexOf(it) }.joinToString("")
        return calculateTotalDistance(instructions)
    }

    val testInput = readInput("day02/day02_test")
    check(part1(testInput), 16)
    check(part2(testInput), 32)

    val input = readInput("day02/day02")
    part1(input).println()
    part2(input).println()
}
