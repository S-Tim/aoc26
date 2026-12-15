package day03

import check
import println
import readInput

fun main() {
    fun List<String>.isTree(row: Int, col: Int) = this.getOrNull(row)?.getOrNull(col) == '#'

    fun part1(input: List<String>): Int {
        val maxSquareSize = input[0].length

        var foundSquares = 0
        for (currentSquareSize in 1 until maxSquareSize) {
            for (i in 0 until (maxSquareSize - currentSquareSize)) {
                for (j in 0 until (maxSquareSize - currentSquareSize)) {
                    if (!input.isTree(i, j)) continue
                    if (!input.isTree(i, j + currentSquareSize)) continue
                    if (!input.isTree(i + currentSquareSize, j)) continue
                    if (!input.isTree(i + currentSquareSize, j + currentSquareSize)) continue

                    foundSquares++
                }
            }
        }

        return foundSquares
    }

    fun part2(input: List<String>): Int {
        val trees = buildList {
            for ((row, line) in input.withIndex()) {
                for ((col, cell) in line.withIndex()) {
                    if (cell == '#') add(row to col)
                }
            }
        }

        var foundSquares = 0
        for (i in trees.indices) {
            val (row, col) = trees[i]
            for (j in i + 1 until trees.size) {
                val (nextRow, nextCol) = trees[j]
                val dr = nextRow - row
                val dc = nextCol - col
                // Only bottom right diagonals are considered, so that squares are only tested once
                if (dc <= 0) continue
                if (input.isTree(row + dc, col - dr) && input.isTree(nextRow + dc, nextCol - dr)) {
                    foundSquares++
                }
            }
        }
        return foundSquares
    }

    val testInput = readInput("day03/day03_test")
    check(part1(testInput), 2)
    check(part2(testInput), 3)

    val input = readInput("day03/day03")
    part1(input).println()
    part2(input).println()
}
