// Day 1 solution

import kotlin.io.path.Path
import kotlin.io.path.forEachLine

fun loadData(filename: String) = buildList {
    Path(filename).forEachLine {
        add(it.toInt())
    }
}

fun frequencies(data: List<Int>) = data.groupingBy { it }.eachCount().toList()

fun product(freq: List<Pair<Int,Int>>) = freq.fold(1) { acc, item -> acc * item.first }

fun part1(data: List<Int>, size: Int): Int {
    val mostFrequent = frequencies(data).sortedByDescending { it.second }.take(size)
    return product(mostFrequent)
}

fun part2(data: List<Int>, size: Int): Int {
    val leastFrequent = frequencies(data).sortedBy { it.second }.take(size)
    return product(leastFrequent)
}

fun main() {
    val data = loadData("day1/input.txt")
    println(part1(data, 3))
    println(part2(data, 3))
}
