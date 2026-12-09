package day06

import check
import println
import readInput

fun main() {
    fun parseInput(input: List<String>): Map<String, Set<String>> {
        val graph = mutableMapOf<String, MutableSet<String>>()
        input.forEach { connection ->
            val (source, targets) = connection.split("-")
            targets.split(",").forEach { target ->
                graph.getOrPut(source) { mutableSetOf() }.add(target)
                graph.getOrPut(target) { mutableSetOf() }.add(source)
            }
        }
        return graph
    }

    fun part1(input: List<String>): String {
        var graph = parseInput(input)

        while (graph.size > 1) {
            // remove all vertices on the edge
            val edgeVertices = graph.entries.filter { it.value.size < 4 }.map { it.key }
            graph = graph.filterKeys { it !in edgeVertices }
            graph = graph.entries.associate { it.key to it.value.filterNot { edgeVertices.contains(it) }.toSet() }
        }

        return graph.keys.first()
    }

    fun part2(input: List<String>): Int {
        return input.size
    }

    val testInput = readInput("day06/day06_test")
    check(part1(testInput), "6")
//    check(part2(testInput), 0)

    val input = readInput("day06/day06")
    part1(input).println()
//    part2(input).println()
}
