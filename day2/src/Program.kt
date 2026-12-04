// Day 2 solution

import kotlin.io.path.Path
import kotlin.io.path.readText

fun readProgram(filename: String) = Path(filename).readText().trimEnd()

fun sortForMaxDistance(program: String) = buildString {
    val steps = program.toMutableList()
    var current = 'r'
    while (steps.isNotEmpty()) {
        current = steps.maxBy { distance(current, it) }
        steps.remove(current)
        append(current)
    }
}
