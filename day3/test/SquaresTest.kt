// Day 3 unit tests

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

@Suppress("unused")
class SquaresTest : FreeSpec({
    "Maps with one square counted correctly" {
        ForestMap("maps/1a.txt").countSquares() shouldBe 1
        ForestMap("maps/1c.txt").countSquares() shouldBe 1
        ForestMap("maps/1d.txt").countSquares() shouldBe 1
    }

    "Maps with two squares counted correctly" {
        ForestMap("maps/2a.txt").countSquares() shouldBe 2
        ForestMap("maps/2b.txt").countSquares() shouldBe 2
        ForestMap("maps/2c.txt").countSquares() shouldBe 2
    }

    "Map with five squares counted correctly" {
        ForestMap("maps/5.txt").countSquares() shouldBe 5
    }

    "Map with thirty squares counted correctly" {
        ForestMap("maps/30.txt").countSquares() shouldBe 30
    }

    "!Maps with one rotated square counted correctly" {
        ForestMap("maps/r1a.txt").countRotatedSquares() shouldBe 1
        ForestMap("maps/r1b.txt").countRotatedSquares() shouldBe 1
        ForestMap("maps/r1c.txt").countRotatedSquares() shouldBe 1
    }

    "!Maps with six rotated squares counted correctly" {
        ForestMap("maps/r6a.txt").countRotatedSquares() shouldBe 6
        ForestMap("maps/r6b.txt").countRotatedSquares() shouldBe 6
    }

    "!Map with five rotated squares counted correctly" {
        ForestMap("maps/r5.txt").countRotatedSquares() shouldBe 5
    }

    "!Map with 196 rotated squares counted correctly" {
        ForestMap("maps/r196.txt").countRotatedSquares() shouldBe 196
    }
})
