package day04

import check
import println
import readInput

fun main() {
    fun matchesBarcode(instructions: String, barcode: String): Boolean {
        if (instructions.isEmpty()) return false
        return barcode.indices.all { i -> barcode[i] == instructions[i % instructions.length] || barcode[i] == '?' }
    }

    fun search(barcode: String): String {
        var bestResult = "0".repeat(barcode.length + 1)

        fun searchForInstructions(barcode: String, currentInstructions: String): String {
            if (currentInstructions.length >= bestResult.length) return "failed"
            if (matchesBarcode(currentInstructions, barcode)) return currentInstructions
            val colors = setOf('r', 'o', 'y', 'g', 'b', 'v')

            val candidates =
                if (barcode[currentInstructions.length] != '?') setOf(barcode[currentInstructions.length]) else colors

            for (candidate in candidates) {
                val result = searchForInstructions(barcode, currentInstructions + candidate)
                if (result.length < bestResult.length && result != "failed") bestResult = result
            }
            return "failed"
        }

        searchForInstructions(barcode, "")

        return bestResult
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
//    check(part1(testInput), 16)
    check(part2(testInput), 16)

    val input = readInput("day04/day04")
    part1(input).println()
    part2(input).println()
}
