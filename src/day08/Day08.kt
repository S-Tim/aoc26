package day08

import check
import println
import readInput

fun main() {
    fun generatePassword(seed: String, minLength: Long): String {
        var password = seed
        var iteration = 0
        while (password.length < minLength) {
            password += password.substring(iteration until iteration + iteration + 1).reversed()
            iteration++
        }
        return password
    }

    fun part1(input: List<String>): String {
        val (seed, start, length) = input.map { it.split(": ")[1] }
        val password = generatePassword(seed, start.toLong() + length.toLong())
        return password.substring(start.toInt() - 1, start.toInt() - 1 + length.toInt())
    }

    fun part2(input: List<String>): String {
        val startOffset = "100000000000000"
        return ""
    }

    val testInput = readInput("day08/day08_test")
    check(part1(testInput), "dceacbed")
//    check(part2(testInput), "edebcaac")

    val input = readInput("day08/day08")
    part1(input).println()
//    part2(input).println()
}
