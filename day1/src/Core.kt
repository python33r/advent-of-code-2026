// Day 1 solution

import kotlin.io.path.Path
import kotlin.io.path.forEachLine

fun loadData(filename: String) = buildList {
    Path(filename).forEachLine {
        add(it.toInt())
    }
}

fun frequencies(data: List<Int>) = data.groupingBy { it }.eachCount().toList()

fun multiplyIds(freq: List<Pair<Int,Int>>) = freq.fold(1) { acc, item -> acc * item.first }
