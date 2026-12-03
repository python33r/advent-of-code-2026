// Day 3 solution

import kotlin.io.path.Path
import kotlin.io.path.forEachLine

class ForestMap(val filename: String) {
    val cells = buildList {
        Path(filename).forEachLine { line ->
            require(line.isNotEmpty()) { "Empty line in map file" }
            add(line.toList())
        }
    }

    val height get() = cells.size
    val width get() = if (height > 0) cells[0].size else 0

    override fun toString() = buildString {
        for (row in cells) {
            append(row.joinToString(""))
            append("\n")
        }
    }

    operator fun get(index: Int) = cells[index]

    fun treeAt(row: Int, col: Int) = cells[row][col] == '#'
}
