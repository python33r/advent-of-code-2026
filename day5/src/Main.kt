// Day 5 solution

import kotlin.io.path.Path
import kotlin.io.path.forEachLine

fun main() {
    val microwave = Microwave()
    Path("day5/test.txt").forEachLine {
        val input = it.split(" ")
        val expected = input[0].substringBefore(":")
        microwave.buttonSequence(input[1].trim())
        val result = microwave.display.toInt()
        println("Expected $expected, got $result")
        microwave.clear()
    }
}
