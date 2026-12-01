#!/usr/bin/env bash
# Usage: ./new-day.sh 5   -> creates Day05.kt and Day05Test.kt from the Day01 template shape
set -euo pipefail
n=$(printf "%02d" "$1")
src="src/main/kotlin/days/Day$n.kt"
test="src/test/kotlin/days/Day${n}Test.kt"
[[ -e $src ]] && { echo "$src already exists"; exit 1; }

cat > "$src" <<KT
package days

import Day
import utils.*

object Day$n : Day($((10#$n))) {
    override fun part1(input: List<String>): Any? {
        return null
    }

    override fun part2(input: List<String>): Any? {
        return null
    }
}
KT

cat > "$test" <<KT
package days

import kotlin.test.Test
import kotlin.test.assertEquals

class Day${n}Test {
    private val example = """
        paste the example input from the puzzle here
    """.trimIndent().lines()

    @Test
    fun part1() = assertEquals(null, Day$n.part1(example))

    @Test
    fun part2() = assertEquals(null, Day$n.part2(example))
}
KT
echo "Created $src and $test"
