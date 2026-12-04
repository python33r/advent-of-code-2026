// Day 4 unit tests

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

@Suppress("unused")
class BarcodeTest : FreeSpec({
    val barcodes = listOf("rgbrgbrgbr", "?rv", "o??v???y", "??bg?v??", "??b?????", "???")

    "First example" {
        programSizeFor(barcodes[0]) shouldBe 3
    }

    "Second example" {
        programSizeFor(barcodes[1]) shouldBe 2
    }

    "Third example" {
        programSizeFor(barcodes[2]) shouldBe 5
    }

    "Fourth example" {
        programSizeFor(barcodes[3]) shouldBe 4
    }

    "Fifth example" {
        programSizeFor(barcodes[4]) shouldBe 1
    }

    "Sixth example" {
        programSizeFor(barcodes[5]) shouldBe 1
    }

    "Total cost" {
        totalCost(barcodes) shouldBe 16
    }
})
