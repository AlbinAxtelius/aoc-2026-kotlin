package days

import Day
import utils.*

object Day01 : Day(1) {
    override fun part1(input: List<String>): Any? {
        val result = input
            .toInts()
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key }
            .reduce { acc, x -> acc * x }

        return result
    }

    override fun part2(input: List<String>): Any? {
        val result = input
            .toInts()
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedBy { it.value }
            .take(3)
            .map { it.key }
            .reduce { acc, x -> acc * x }

        return result
    }
}
