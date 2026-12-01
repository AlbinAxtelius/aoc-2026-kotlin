# Advent of Code 2026 — Kotlin

My solutions for [Advent of Code 2026](https://adventofcode.com/2026), written in Kotlin.

## Requirements

- A JDK to run Gradle (e.g. `brew install openjdk`). Gradle downloads the JDK 21 used for compiling by itself.
- `JAVA_HOME` pointing at it. With Homebrew, add this to `~/.zshrc`:

  ```bash
  export JAVA_HOME=$(brew --prefix openjdk)/libexec/openjdk.jdk/Contents/Home
  ```

No global Gradle or Kotlin install is needed; always use the included `./gradlew`.

## Daily workflow

1. **Create the day's files**

   ```bash
   ./new-day.sh 5
   ```

   This creates `src/main/kotlin/days/Day05.kt` and `src/test/kotlin/days/Day05Test.kt`.

2. **Add the example to the test.** Paste the example input from the puzzle into `example` in the test file, and replace the `null` in `assertEquals` with the expected answer.

3. **Solve part 1** in `Day05.part1`, and run the tests until they pass:

   ```bash
   ./gradlew test
   ```

   To run only one day's tests:

   ```bash
   ./gradlew test --tests 'days.Day05Test'
   ```

4. **Run it on your real input:**

   ```bash
   ./gradlew run
   ```

   Then repeat steps 2–4 for part 2.

## Running

| Command | What it does |
| --- | --- |
| `./gradlew run` | Runs the latest implemented day |
| `./gradlew run --args="3"` | Runs day 3 |
| `./gradlew run --args="all"` | Runs every implemented day |
| `./gradlew test` | Runs all tests against the puzzle examples |

Each part prints its answer and how long it took.

## Puzzle input

Inputs are read from `input/dayXX.txt` (e.g. `input/day05.txt`). Either:

- **Save it manually** from `https://adventofcode.com/2026/day/5/input`, or
- **Let it download automatically:** copy the `session` cookie from adventofcode.com (browser dev tools → Application/Storage → Cookies) into a file named `.aoc-session` in the project root, or set the `AOC_SESSION` environment variable. A missing input is then fetched on the first run.

Both `input/` and `.aoc-session` are git-ignored. AoC asks that puzzle inputs aren't shared publicly, and the cookie is a login token.

## Project layout

```
src/main/kotlin/
  Main.kt          Runner: finds DayXX objects and runs them with timing
  Day.kt           Base class every day extends
  utils/
    Input.kt       Reads input/dayXX.txt, downloads it if missing
    Parsing.kt     toInts(), ints(), splitOnBlank(), ...
    Grid.kt        Point and toGrid()
  days/DayXX.kt    One solution per day
src/test/kotlin/
  days/DayXXTest.kt  Tests against the puzzle examples
input/             Your puzzle inputs (git-ignored)
new-day.sh         Creates a new day from the template
```

A day is an `object` in the `days` package. The runner discovers it by name, so there is nothing to register:

```kotlin
package days

import Day
import utils.*

object Day05 : Day(5) {
    override fun part1(input: List<String>): Any? = input.sumOf { it.toInt() }
    override fun part2(input: List<String>): Any? = null
}
```

`input` is the file's lines, with trailing blank lines removed. Return anything; it is printed with `toString()`.

## Helpers in `utils/`

Helpers live in the `utils` package (`src/main/kotlin/utils/`), which new days import with `import utils.*`. Add your own reusable code there as you go, in an existing file or a new one with `package utils` at the top.

| Helper | Description |
| --- | --- |
| `String.ints()` / `String.longs()` | All numbers in a line, including negatives: `"x=3, y=-7".ints()` → `[3, -7]` |
| `List<String>.toInts()` / `toLongs()` | Parses every line as a number: `listOf("1", "-2").toInts()` → `[1, -2]` |
| `List<String>.splitOnBlank()` | Splits input into groups separated by blank lines |
| `List<String>.toGrid()` | Parses a character grid into `Map<Point, Char>` |
| `Point` | `x`/`y` with `+`, `-`, `neighbors4()` and `neighbors8()` (y grows downward) |

## Editor

- **IntelliJ IDEA:** open the folder; it imports the Gradle project automatically.
- **VS Code:** install the recommended extensions when prompted: JetBrains' Kotlin extension (`jetbrains.kotlin-server`), which provides completion and the debugger, and Gradle for Java. Run and debug are set up in `.vscode/`.

### Running and debugging in VS Code

Open the **Run and Debug** panel (`Cmd+Shift+D`), pick a configuration, then press `F5` to debug (breakpoints work) or `Ctrl+F5` to run without the debugger.

| Configuration | What it does |
| --- | --- |
| Run latest day | Runs the newest `DayXX` on your real input |
| Run day… | Asks for a day number (e.g. `05`) and runs that day |
| Run all days | Runs every implemented day |
| Debug day's tests… | Asks for a day, starts that day's tests in Gradle, and attaches the debugger, so you can step through your solution on the example input |

Program output appears in the integrated terminal.

The same actions are available as tasks via **Terminal → Run Task…**: *Run latest day* (also `Cmd+Shift+B`), *Run day…*, *Run all days*, *Test all days*, *Test day…* and *New day…*.

`.vscode/settings.json` points `JAVA_HOME` at Homebrew's JDK for VS Code's terminals, so tasks work even if your shell profile doesn't set it.
