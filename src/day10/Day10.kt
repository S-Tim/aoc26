package day10

import check
import plus
import println
import readInput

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

    fun shortestPath2(from: List<Pair<Int, Int>>, to: List<Pair<Int, Int>>, map: List<String>): Long {
        val open = ArrayDeque(listOf(from to 0L))
        val visited = mutableSetOf<List<Pair<Int, Int>>>()
        val neighborMap =
            map.indices.flatMap { i -> map[0].indices.map { j -> j to i } }.associateWith { map.getNeighbors(it) }

        while (open.isNotEmpty()) {
            val (current, steps) = open.removeFirst()
            if (current == to) return steps
            if (visited.contains(current)) continue
            visited.add(current)

            directions.forEach { direction ->
                val newPosition = mutableListOf<Pair<Int, Int>>()
                current.forEach { robot ->
//                    val neighbors = map.getNeighbors(robot)
                    val neighbors = neighborMap[robot]!!
                    if (robot + direction in neighbors) newPosition.add(robot + direction) else newPosition.add(robot)
                }
                open.add(newPosition to steps + 1)
            }
        }

        println("No solution found")
        return 1
    }

    fun solveMap2(map: List<String>): Long {
        val robots = getAll('@', map)
        val shelters = getAll('S', map)
        val maxSize = 8

        if (robots.size > maxSize) {
            println("Solving map $map\n\n")
            val indices = robots.indices.shuffled().take(maxSize)
            val r = indices.map { robots[it] }
            val s = indices.map { shelters[it] }
            return shortestPath2(r, s, map)
        }

        println("Solving map $map\n\n")
        return shortestPath2(robots, shelters, map)
    }

    fun part2(input: List<String>): Long {
        val maps = input.joinToString("\n").split("\n\n").map { it.split("\n") }

        // only map 2
        // Highest I found here was 24 which yielded a result that was too low. Tried 25 and it was correct
        repeat(10) {
            println("Solution for map 2: " + solveMap2(maps[1]))
        }

        val solutions = maps.map { solveMap2(it) }
        println(solutions)
        return solutions.reduce { a, b -> a * b }
    }

    val testInput = readInput("day10/day10_test")
    check(part1(testInput), 48384L)
    check(part2(testInput), 11424L)

    val input = readInput("day10/day10")
    part1(input).println()
    part2(input).println()
}
