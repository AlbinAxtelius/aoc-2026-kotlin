package utils

/** Splits input into groups separated by blank lines. */
fun List<String>.splitOnBlank(): List<List<String>> =
    fold(mutableListOf(mutableListOf<String>())) { acc, line ->
        if (line.isBlank()) acc.add(mutableListOf()) else acc.last().add(line)
        acc
    }.filter { it.isNotEmpty() }

/** All integers (including negatives) found in a string. */
fun String.ints(): List<Int> = Regex("-?\\d+").findAll(this).map { it.value.toInt() }.toList()

/** All longs (including negatives) found in a string. */
fun String.longs(): List<Long> = Regex("-?\\d+").findAll(this).map { it.value.toLong() }.toList()

/** Parses each line as an Int, e.g. `listOf("1", "-2")` -> `[1, -2]`. */
fun List<String>.toInts(): List<Int> = map { it.trim().toInt() }

/** Parses each line as a Long. */
fun List<String>.toLongs(): List<Long> = map { it.trim().toLong() }
