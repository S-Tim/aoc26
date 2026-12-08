package day05

import check
import println
import readInput

fun main() {
    fun parseInput(input: String): List<String> {
        return input.split(" ").map { it.drop(1).dropLast(1) }
    }

    fun applyInstruction(currentValue: String, instruction: String): String {
        val result = when {
            instruction.length == 1 -> if (currentValue == "0") instruction else "$currentValue$instruction"
            instruction.startsWith("*") -> (currentValue.toLong() * instruction.drop(1).toLong()).toString()
            instruction.startsWith("/") -> (currentValue.toLong() / instruction.drop(1).toLong()).toString()
            instruction.contains("->") -> currentValue.replace(
                instruction.split("->").first(),
                instruction.split("->").last()
            )

            instruction == "oct" -> currentValue.toLong().toString(8)
            instruction == "bksp" -> if (currentValue.length == 1) "0" else currentValue.dropLast(1)
            else -> throw IllegalArgumentException("Invalid instruction $instruction")
        }

        return if (result.length <= 4) result else currentValue
    }

    fun part1(input: List<String>): Long {
        val instructions = parseInput(input.first())
        val open = ArrayDeque(listOf("0" to 0))
        val seen = mutableSetOf<String>()

        while (!open.isEmpty()) {
            val (current, depth) = open.removeFirst()
            if (current in seen) continue
            if (depth > 3) continue
            seen.add(current)

            instructions.forEach { open.add(applyInstruction(current, it) to depth + 1) }
        }

        return seen.sumOf { it.toLong() }
    }

    fun part2(input: List<String>): Long {
        val instructions = parseInput(input.first())
        val open = ArrayDeque(listOf("0"))
        val seen = mutableSetOf<String>()

        while (!open.isEmpty()) {
            val current = open.removeFirst()
            if (current in seen) continue
            seen.add(current)

            instructions.forEach { open.add(applyInstruction(current, it)) }
        }

        return seen.sumOf { it.toLong() }
    }

    val testInput = readInput("day05/day05_test")
    check(part1(testInput), 4268L)
    check(part2(testInput), 35332647L)

    val input = readInput("day05/day05")
    part1(input).println()
    part2(input).println()
}
