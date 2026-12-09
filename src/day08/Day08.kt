package day08

import check
import println
import readInput
import kotlin.math.ceil
import kotlin.math.sqrt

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

    fun findOrigin(offset: Long, seed: String): Char {
        /*
        Calculate current iteration
        Ln = L0 + (n * (n+1)) / 2 = offset
        (n * (n+1)) / 2 = offset - L0
        n * (n+1) = 2(offset - L0)
        n^2 + n - 2(offset - L0) = 0
        -1/2 +- sqrt((1/2)^2 + 2(offset - L0))
        Only positive solution is needed
        -1/2 + sqrt(1/4 + 2(offset - L0))

        Accounting for 0 based index
        -1/2 + sqrt(1/4 + 2(offset + 1 - L0))

        Calculate previous position
        Ln-1 = L0 + (n-1)/2 * n = L0 + (n*(n-1)) / 2
        relative position in current iteration = x - previousLength
        previousPosition = n + (n - relativePosition) = 2n - relativePosition
        Accounting for 0 based index
        previousPosition = n - 1 + (n - relativePosition - 1) = 2n - relativePosition - 2
         */

        var currentPosition = offset - 1
        while (currentPosition >= seed.length) {
            val iteration = ceil(-0.5 + sqrt(0.25 + 2.0 * (currentPosition + 1 - seed.length))).toLong()
            val previousLength = seed.length + ((iteration * (iteration - 1)) / 2)
            val relativePosition = currentPosition - previousLength

            currentPosition = 2 * iteration - relativePosition - 2
        }

        return seed[currentPosition.toInt()]
    }

    fun part2(input: List<String>): String {
        val startOffset = 100000000000000L
        val (seed, start, length) = input.map { it.split(": ")[1] }

        return (start.toLong() until start.toLong() + length.toLong()).map { it + startOffset }
            .map { findOrigin(it, seed) }.joinToString("")
    }

    val testInput = readInput("day08/day08_test")
    check(part1(testInput), "dceacbed")
    check(part2(testInput), "edebcaac")

    val input = readInput("day08/day08")
    part1(input).println()
    part2(input).println()
}
