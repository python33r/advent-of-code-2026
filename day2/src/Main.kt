// Day 2 solution

import kotlin.io.path.Path
import kotlin.io.path.readText

val distanceMatrix = mapOf(
    'r' to mapOf('r' to 6, 'o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5),
    'o' to mapOf('r' to 5, 'o' to 6, 'y' to 1, 'g' to 2, 'b' to 3, 'v' to 4),
    'y' to mapOf('r' to 4, 'o' to 5, 'y' to 6, 'g' to 1, 'b' to 2, 'v' to 3),
    'g' to mapOf('r' to 3, 'o' to 4, 'y' to 5, 'g' to 6, 'b' to 1, 'v' to 2),
    'b' to mapOf('r' to 2, 'o' to 3, 'y' to 4, 'g' to 5, 'b' to 6, 'v' to 1),
    'v' to mapOf('r' to 1, 'o' to 2, 'y' to 3, 'g' to 4, 'b' to 5, 'v' to 6),
)

fun distance(start: Char, next: Char) = distanceMatrix.get(start)?.get(next) ?: 0

fun totalDistance(program: String) = "r$program".windowed(2).sumOf {
    distance(it[0], it[1])
}

fun readProgram(filename: String) = Path(filename).readText().trimEnd()

fun sortForMaxDistance(program: String): String {
    val steps = program.toMutableList()
    var current = 'r'
    val output = mutableListOf<Char>()
    while (steps.isNotEmpty()) {
        steps.sortByDescending { distance(current, it) }
        current = steps.removeFirst()
        output.add(current)
    }
    return output.joinToString("")
}

fun main() {
    val program = readProgram("day2/input.txt")
    println("Program length = ${program.length}")

    println("Part 1: distance = ${totalDistance(program)}")

    val newProgram = sortForMaxDistance(program)
    println("Part 2: distance = ${totalDistance(newProgram)}")
}
