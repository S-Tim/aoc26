package day09

import check
import minus
import plus
import println
import readInput

fun main() {
    val shapes =
        mapOf(
            '|' to setOf(0 to -1, 0 to 1),
            '-' to setOf(-1 to 0, 1 to 0),
            'F' to setOf(0 to 1, 1 to 0),
            '7' to setOf(0 to 1, -1 to 0),
            'L' to setOf(0 to -1, 1 to 0),
            'J' to setOf(0 to -1, -1 to 0)
        )

    fun possibleNeighbors(board: List<String>, position: Pair<Int, Int>): Set<Pair<Int, Int>> {
        val directions = setOf(0 to -1, 1 to 0, 0 to 1, -1 to 0)
        val neighbors = mutableSetOf<Pair<Int, Int>>()

        for (direction in directions) {
            val current = position + direction
            board.getOrNull(current.second)?.getOrNull(current.first)?.let { currentTile ->
                if (currentTile == '.') neighbors.add(current)
                else shapes[currentTile]?.forEach { if (it + current == position) neighbors.add(current) }
            }
        }

        // If two connections are already fixed, ignore other unknown tile neighbors
        if (neighbors.map { board[it.second][it.first] }.filter { it in shapes.keys }.size == 2) {
            return neighbors.filter { board[it.second][it.first] in shapes }.toSet()
        }

        return neighbors
    }

    fun calculateScore(board: List<String>): Long {
        val timePerShape = mapOf('|' to 2L, '-' to 3L, 'F' to 5L, '7' to 7L, 'L' to 11L, 'J' to 13L)

        return board.mapIndexed { rowIndex, row ->
            row.mapIndexed { colIndex, value ->
                if (board[rowIndex][colIndex] !in listOf('.', '#')) {
                    val factor = 1 + rowIndex + (colIndex * 1000L)
                    timePerShape.getOrDefault(value, 0) * factor
                } else {
                    0
                }
            }.sum()
        }.sum()
    }

    fun part1(input: List<String>): Long {
        var changed = true
        val grid = input.toMutableList()
        while (changed) {
            changed = false
            grid.forEachIndexed { rowIndex, row ->
                row.forEachIndexed { colIndex, value ->
                    if (value == '.') {
                        val neighbors = possibleNeighbors(grid, colIndex to rowIndex)
                        if (neighbors.size == 2) {
                            changed = true
                            // select correct shape
                            val directions = neighbors.map { it - (colIndex to rowIndex) }.toSet()
                            val shape = shapes.entries.first { it.value == directions }.key
                            grid[rowIndex] = grid[rowIndex].replaceRange(colIndex, colIndex + 1, shape.toString())
                        }
                    }
                }
            }
        }
        return calculateScore(grid)
    }

    fun part2(input: List<String>): Int {
        return input.size
    }

    val testInput = readInput("day09/day09_test")
    check(part1(testInput), 290521)
//    check(part2(testInput), 0)

    val input = readInput("day09/day09")
    part1(input).println()
//    part2(input).println()
}
