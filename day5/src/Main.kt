// Day 5 solution

fun main() {
    val choices = loadButtonChoices("day5/input.txt")
    println("Choices: $choices")
    val buttons = listOf<String>()
    val values = mutableSetOf<Int>()
    collectSequenceValues(choices, buttons, values)
    println("Part 1: ${values.size} distinct values found")
    println("Part 1: Sum = ${values.sum()}")
}
