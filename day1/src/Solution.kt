// Day 1 solution

fun solvePart1(data: List<Int>, size: Int): Int {
    val mostFrequent = frequencies(data).sortedByDescending { it.second }.take(size)
    return multiplyIds(mostFrequent)
}

fun solvePart2(data: List<Int>, size: Int): Int {
    val leastFrequent = frequencies(data).sortedBy { it.second }.take(size)
    return multiplyIds(leastFrequent)
}
