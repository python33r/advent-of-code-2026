// Day 2 unit tests

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

@Suppress("unused")
class SortProgramTest : FreeSpec({
    "First example" {
        sortForMaxDistance("rybryb") shouldBe "rrbbyy"
    }

    "Second example" {
        sortForMaxDistance("vrvbvg") shouldBe "rvvvbg"
    }

    "Third example" {
        val program = sortForMaxDistance("groovyyoyo")
        totalDistance(program) shouldBe 55
    }

    "Fourth example" {
        val program = sortForMaxDistance("roygbvroygbvroygbv")
        totalDistance(program) shouldBe 103
    }
})
