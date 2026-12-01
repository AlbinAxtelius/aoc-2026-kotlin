import utils.readInput

/**
 * Base class for each day's solution. Create an `object DayXX : Day(XX)` in the `days` package
 * and it is picked up automatically by [main].
 */
abstract class Day(val number: Int) {
    abstract fun part1(input: List<String>): Any?
    abstract fun part2(input: List<String>): Any?

    val input: List<String> by lazy { readInput(number) }
}
