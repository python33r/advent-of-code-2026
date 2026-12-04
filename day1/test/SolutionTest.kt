// Day 1 unit tests

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

@Suppress("unused")
class SolutionTest : FreeSpec({

    val data = loadData("test.txt")

    "Part 1 example" {
        solvePart1(data, 3) shouldBe 186276
    }

    "Part 2 example" {
        solvePart2(data, 3) shouldBe 193050
    }
})
