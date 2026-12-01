package days

import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Test {
    private val example = """57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76""".trimIndent().lines()

    @Test
    fun part1() = assertEquals(186276, Day01.part1(example))

    @Test
    fun part2() = assertEquals(193050, Day01.part2(example))
}
