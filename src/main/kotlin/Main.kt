import kotlin.time.measureTimedValue

/**
 * Usage:
 *   ./gradlew run              -> runs the latest implemented day
 *   ./gradlew run --args="3"   -> runs day 3
 *   ./gradlew run --args="all" -> runs every implemented day
 */
fun main(args: Array<String>) {
    val days = (1..25).mapNotNull(::loadDay)
    if (days.isEmpty()) return println("No days implemented yet. Add src/main/kotlin/days/Day01.kt")

    val selected = when (val arg = args.firstOrNull()) {
        null -> listOf(days.last())
        "all" -> days
        else -> listOf(days.find { it.number == arg.toInt() } ?: error("Day $arg is not implemented"))
    }
    selected.forEach(::runDay)
}

private fun loadDay(n: Int): Day? = runCatching {
    Class.forName("days.Day%02d".format(n)).getField("INSTANCE").get(null) as? Day
}.getOrNull()

private fun runDay(day: Day) {
    println("=== Day ${day.number} ===")
    val input = day.input
    listOf(day::part1, day::part2).forEachIndexed { i, part ->
        val (result, time) = measureTimedValue { part(input) }
        println("Part ${i + 1}: $result  ($time)")
    }
}
