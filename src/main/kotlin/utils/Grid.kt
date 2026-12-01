package utils

/** A 2D point; y grows downward, matching how puzzle grids are printed. */
data class Point(val x: Int, val y: Int) {
    operator fun plus(o: Point) = Point(x + o.x, y + o.y)
    operator fun minus(o: Point) = Point(x - o.x, y - o.y)
    fun neighbors4() = listOf(Point(x, y - 1), Point(x + 1, y), Point(x, y + 1), Point(x - 1, y))
    fun neighbors8() = (-1..1).flatMap { dy -> (-1..1).map { dx -> Point(x + dx, y + dy) } }.filter { it != this }
}

/** Parses a character grid into a map of point -> char. */
fun List<String>.toGrid(): Map<Point, Char> =
    flatMapIndexed { y, row -> row.mapIndexed { x, c -> Point(x, y) to c } }.toMap()
