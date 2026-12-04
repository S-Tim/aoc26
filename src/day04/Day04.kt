package day04

import check
import println
import readInput

fun main() {
    fun searchLength(barcode: String, length: Int): String? {
        val instructions = CharArray(length)
        for (instruction in instructions.indices) {
            // Get every color that this instruction would match
            val colorsAtPeriod =
                (instruction until barcode.length step length).map { barcode[it] }.filter { it != '?' }.toSet()

            // If there are multiple colors then this period length is not possible
            if (colorsAtPeriod.size > 1) return null

            // It could be that every matching position is a ? so we need to replace it with some color
            instructions[instruction] = colorsAtPeriod.firstOrNull() ?: 'r'
        }
        return instructions.concatToString()
    }

    fun search(barcode: String): String {
        for (length in 1 until barcode.length) {
            searchLength(barcode, length)?.let { return it }
        }

        // There is no possible period so the instructions are equal to the barcode
        return barcode
    }

    fun part1(input: List<String>): Int {
        val instructions = input.map { search(it) }
        return instructions.sumOf { it.length }
    }

    fun part2(input: List<String>): Int {
        val barcode = input.joinToString("")
        return search(barcode).length
    }

    val testInput = readInput("day04/day04_test")
    check(part1(testInput), 16)
    val testInput2 = readInput("day04/day04_test2")
    check(part2(testInput2), 16)

    val input = readInput("day04/day04")
    part1(input).println()
    part2(input).println()
}
