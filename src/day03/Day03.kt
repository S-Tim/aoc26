package day03

import check
import println
import readInput

fun main() {
    fun part1(input: List<String>): Int {
        val maxSquareSize = input[0].length

        var foundSquares = 0
        for (currentSquareSize in 1 until maxSquareSize) {
            for (i in 0 until (maxSquareSize - currentSquareSize)) {
                for (j in 0 until (maxSquareSize - currentSquareSize)) {
                    if (input[i][j] != '#') continue
                    if (input[i][j + currentSquareSize] != '#') continue
                    if (input[i + currentSquareSize][j] != '#') continue
                    if (input[i + currentSquareSize][j + currentSquareSize] != '#') continue

                    foundSquares++
                }
            }
        }

        return foundSquares
    }

    fun part2(input: List<String>): Int {
        return input.size
    }

    val testInput = readInput("day03/day03_test")
    check(part1(testInput), 2)
//    check(part2(testInput), 0)

    val input = readInput("day03/day03")
    part1(input).println()
//    part2(input).println()
}
