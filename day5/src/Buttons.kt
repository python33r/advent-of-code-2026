// Day 5 solution

import kotlin.io.path.Path
import kotlin.io.path.readText

fun loadButtonChoices(filename: String): List<String> {
    val input = Path(filename).readText().trim()
    return input.split(" ")
}
