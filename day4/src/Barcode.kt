// Day 4 solution

import kotlin.io.path.Path
import kotlin.io.path.readLines

fun loadBarcodes(filename: String) = Path(filename).readLines()

fun programSizeFor(barcode: String): Int {
    return 0
}

fun totalCost(barcodes: List<String>) = barcodes.sumOf { programSizeFor(it) }
