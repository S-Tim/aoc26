package day01

import check
import println
import readInput

fun main() {
    fun parseInput(input: List<String>): List<Int> {
        val idCounts = input.map { it.toInt() }.groupingBy { it }.eachCount()
        return idCounts.entries.sortedBy { it.value }.map { it.key }
    }

    fun part1(input: List<String>): Int {
        return parseInput(input).reversed().take(3).reduce { i, acc -> i * acc }
    }

    fun part2(input: List<String>): Int {
        return parseInput(input).take(3).reduce { i, acc -> i * acc }
    }

    val testInput = readInput("day01/day01_test")
    check(part1(testInput), 186276)
    check(part2(testInput), 193050)

    val input = readInput("day01/day01")
    part1(input).println()
    part2(input).println()
}
