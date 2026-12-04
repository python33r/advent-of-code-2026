// Day 2 solution

fun main() {
    val program = readProgram("day2/input.txt")
    println("Program length = ${program.length}")

    println("Part 1: distance = ${totalDistance(program)}")

    val newProgram = sortForMaxDistance(program)
    println("Part 2: distance = ${totalDistance(newProgram)}")
}
