// Day 3 solution

import kotlin.io.path.Path
import kotlin.io.path.forEachLine

class ForestMap(filename: String) {
    val cells = buildList {
        Path(filename).forEachLine {
            require(it.isNotEmpty()) { "Empty line in map file" }
            add(it.toList())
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
