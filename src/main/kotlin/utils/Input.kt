package utils

import java.io.File
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

const val YEAR = 2026

/**
 * Reads `input/dayXX.txt`. If the file is missing and a session cookie is available
 * (env var `AOC_SESSION` or a `.aoc-session` file in the project root), it is downloaded first.
 */
fun readInput(day: Int): List<String> {
    val file = File("input/day%02d.txt".format(day))
    if (!file.exists()) downloadInput(day, file)
    return file.readLines().dropLastWhile { it.isBlank() }
}

private fun downloadInput(day: Int, target: File) {
    val session = System.getenv("AOC_SESSION")
        ?: File(".aoc-session").takeIf { it.exists() }?.readText()?.trim()
        ?: error("Missing ${target.path}. Save your input there, or put your AoC session cookie in .aoc-session to auto-download.")

    val request = HttpRequest.newBuilder(URI("https://adventofcode.com/$YEAR/day/$day/input"))
        .header("Cookie", "session=$session")
        .header("User-Agent", "aoc-2026-kotlin input fetcher")
        .build()
    val response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString())
    check(response.statusCode() == 200) { "Failed to download input for day $day: HTTP ${response.statusCode()}\n${response.body()}" }

    target.parentFile.mkdirs()
    target.writeText(response.body())
    println("Downloaded input for day $day to ${target.path}")
}
