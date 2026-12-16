package day10

import check
import plus
import println
import readInput
import java.util.PriorityQueue

fun main() {
    // up, down, left, right
    val directions = setOf(0 to -1, 0 to 1, -1 to 0, 1 to 0)

    fun List<String>.getNeighbors(position: Pair<Int, Int>): Set<Pair<Int, Int>> {
        return directions.map { it + position }
            .filter { !(this.getOrNull(it.second)?.getOrNull(it.first)?.equals('#') ?: true) }.toSet()
    }

    fun getAll(type: Char, map: List<String>): List<Pair<Int, Int>> {
        return buildList {
            for ((row, line) in map.withIndex()) {
                for ((col, cell) in line.withIndex()) {
                    if (cell == type) add(col to row)
                }
            }
        }
    }

    fun shortestPath(from: Pair<Int, Int>, to: Pair<Int, Int>, map: List<String>): Long {
        val open = ArrayDeque(listOf(from to 0L))
        val visited = mutableSetOf<Pair<Int, Int>>()

        while (open.isNotEmpty()) {
            val (current, steps) = open.removeFirst()
            if (current == to) return steps
            if (visited.contains(current)) continue
            visited.add(current)

            open.addAll(map.getNeighbors(current).map { it to steps + 1 })
        }

        return Long.MAX_VALUE
    }

    fun solveMap(map: List<String>): Long {
        val robots = getAll('@', map)
        val shelters = getAll('S', map)

        val pathsByRobot = buildMap {
            robots.forEach { robot ->
                put(robot, shelters.map { shelter -> shortestPath(robot, shelter, map) })
            }
        }

        // it seems like every robot is in a closed subset of the map and can only reach one shelter anyway
        return pathsByRobot.values.flatMap { robotResult -> robotResult.filter { it != Long.MAX_VALUE } }.sum()
    }

    fun part1(input: List<String>): Long {
        val maps = input.joinToString("\n").split("\n\n").map { it.split("\n") }
        return maps.map { solveMap(it) }.reduce { a, b -> a * b }
    }

    fun buildDistanceMap(shelters: List<Pair<Int, Int>>, map: List<String>): Map<Pair<Int, Int>, Int> {
        val distances = shelters.associateWith { 0 }.toMutableMap()
        val open = ArrayDeque(shelters)

        while (open.isNotEmpty()) {
            val current = open.removeFirst()
            val nextDistance = distances.getValue(current) + 1
            for (neighbor in map.getNeighbors(current)) {
                if (distances.putIfAbsent(neighbor, nextDistance) == null) {
                    open.addLast(neighbor)
                }
            }
        }

        return distances
    }

    fun shortestPath2(from: List<Pair<Int, Int>>, to: List<Pair<Int, Int>>, map: List<String>): Long {
        val open = PriorityQueue<Triple<List<Pair<Int, Int>>, Long, Int>>(
            compareBy { it.second + it.third }
        )
        open.add(Triple(from, 0L, Integer.MAX_VALUE))
        val visited = mutableSetOf<List<Pair<Int, Int>>>()
        val neighborMap =
            map.indices.flatMap { i -> map[0].indices.map { j -> j to i } }.associateWith { map.getNeighbors(it) }
        val distanceMap = buildDistanceMap(to, map)

        while (open.isNotEmpty()) {
            val (current, steps, heuristic) = open.remove()
            if (current == to) return steps
            if (visited.contains(current)) continue
            visited.add(current)

            directions.forEach { direction ->
                val newPosition = mutableListOf<Pair<Int, Int>>()
                current.forEach { robot ->
                    val neighbors = neighborMap[robot]!!
                    if (robot + direction in neighbors) newPosition.add(robot + direction) else newPosition.add(robot)
                }
                val heuristic = newPosition.maxOf { distanceMap[it]!! }
                open.add(Triple(newPosition, steps + 1, heuristic))
            }
        }

        println("No solution found")
        return 1
    }

    fun solveMap2(map: List<String>): Long {
        val robots = getAll('@', map)
        val shelters = getAll('S', map)
        return shortestPath2(robots, shelters, map)
    }

    fun part2(input: List<String>): Long {
        val maps = input.joinToString("\n").split("\n\n").map { it.split("\n") }
        val solutions = maps.map { solveMap2(it) }
        return solutions.reduce { a, b -> a * b }
    }

    val testInput = readInput("day10/day10_test")
    check(part1(testInput), 48384L)
    check(part2(testInput), 11424L)

    val input = readInput("day10/day10")
    part1(input).println()
    part2(input).println()
}
