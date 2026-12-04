// Day 3 solution

import kotlin.math.min

fun ForestMap.countSquaresFrom(y: Int, x: Int): Int {
    var count = 0
    val maxSize = min(height - y, width - x)
    for (i in 1 until maxSize) {
        if (treeAt(y, x + i) && treeAt(y + i, x) && treeAt(y + i, x + i)) {
            count++
        }
    }
    return count
}

fun ForestMap.countSquares(): Int {
    var count = 0
    for (y in 0 until height - 1) {
        for (x in 0 until width - 1) {
            if (treeAt(y, x)) {
                count += countSquaresFrom(y, x)
            }
        }
    }
    return count
}

fun ForestMap.countRotatedSquares(): Int = 0
