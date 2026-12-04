// Day 2 unit tests

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

@Suppress("unused")
class DistanceTest : FreeSpec({
    "First example: waypoint distances" {
        distance('r', 'r') shouldBe 6
        distance('r', 'o') shouldBe 1
        distance('o', 'b') shouldBe 3
        distance('b', 'b') shouldBe 6
        distance('b', 'v') shouldBe 1
        distance('v', 'b') shouldBe 5
    }

    "First example: total distance" {
        totalDistance("obbvb") shouldBe 16
    }

    "Second example" {
        totalDistance("roygbv") shouldBe 11
    }

    "Third example" {
        totalDistance("vbgyor") shouldBe 30
    }

    "Fourth example" {
        totalDistance("vvvvvv") shouldBe 35
    }
})
