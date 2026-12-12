package day11

import check
import println
import readInput

fun main() {
    fun executeInstruction(statement: String, acc: Long): Long {
        val instruction = statement.split(" if ")[0].drop(6)
        val condition = if ("if" in statement) statement.split(" if ")[1] else null

        if (condition != null) {
            val parts = condition.split(" ")
            val result = when (parts[1]) {
                "<" -> acc < parts[2].toLong()
                ">" -> acc > parts[2].toLong()
                else -> false
            }
            if (!result) return acc
        }

        val parts = instruction.split(" ")
        val newAcc = when (parts[1]) {
            "+" -> acc + parts[2].toLong()
            "-" -> parts[0].toLong() - acc
            else -> acc
        }
        return newAcc
    }

    fun runProgramm(initialState: Long, statements: List<String>): Long {
        return statements.fold(initialState) { acc, statement -> executeInstruction(statement, acc) }
    }

    fun part1(input: List<String>): Long {
        return runProgramm(2026L, input)
    }

    fun part2(input: List<String>): Int {
        /*
        Without conditions, I think there would be exactly one solution.
        To get that solution we run the program with acc = 0, then subtract the difference from 2026 from 0
        This gives -12248103. This also works in the actual program.
        The conditions now lead to other solutions in some way.
        The positive value 12248103 also works. Also, many halves of Integer.MAX_VALUE also work
         */

        var boundaries = mutableListOf(Integer.MIN_VALUE.toLong() - 1 to ">", Integer.MAX_VALUE.toLong() + 1 to "<")
        for (statement in input) {
            if (!statement.contains(" if ")) continue

            val (_, operator, value) = statement.split(" if ")[1].split(" ")
            boundaries.add(value.toLong() to operator)
        }
        boundaries = boundaries.distinct().sortedBy { it.first }.toMutableList()

        val statementsWithCondition =
            input.mapIndexed { index, statement -> index to statement }.filter { it.second.contains(" if ") }
        val fixedDifferences = statementsWithCondition.dropLast(1).mapIndexed { index, _ ->
            runProgramm(
                0,
                input.subList(statementsWithCondition[index].first, statementsWithCondition[index + 1].first)
            )
        }


        return 0
    }

    val testInput = readInput("day11/day11_test")
    check(part1(testInput), 3545L)
    check(part2(testInput), 40)

    val input = readInput("day11/day11")
    part1(input).println()
    part2(input).println()
}
