// Day 4 solution

fun main() {
    val barcodes = loadBarcodes("day4/input.txt")
    println("${barcodes.size} barcodes loaded")
    println("Part 1: cost = ${totalCost(barcodes)}")
}
