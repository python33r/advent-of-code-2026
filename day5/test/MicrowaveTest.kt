// Day 5 unit tests

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

@Suppress("unused")
class MicrowaveTest : FreeSpec({
    val microwave = Microwave()

    "Initial display is 0" {
        microwave.display shouldBe "0"
    }

    "Numeric input replaces 0 or is appended to display" {
        with(microwave) {
            push("1")
            display shouldBe "1"
            push("2")
            display shouldBe "12"
            push("34")
            display shouldBe "1234"
        }
    }

    "Multiplication does nothing if display doesn't hold a number" {
        with(microwave) {
            push("*2")
            display shouldBe "0"
        }
    }

    "Multiplication works correctly if display holds a number" {
        with(microwave) {
            display = "2"
            push("*0")
            display shouldBe "0"
            display = "2"
            push("*3")
            display shouldBe "6"
        }
    }

    "Division does nothing if display doesn't hold a number" {
        with(microwave) {
            push("/2")
            display shouldBe "0"
        }
    }

    "Division works correctly if display holds a number" {
        with(microwave) {
            display = "2"
            push("/2")
            display shouldBe "1"
            display = "6"
            push("/3")
            display shouldBe "2"
        }
    }

    "Replacement works correctly" {
        with(microwave) {
            push("0->8")
            display shouldBe "8"
            display = "101"
            push("1->8")
            display shouldBe "808"
        }
    }

    "oct leaves displays of 0 and 7 unchanged" {
        with(microwave) {
            push("oct")
            display shouldBe "0"
            display = "7"
            push("oct")
            display shouldBe "7"
        }
    }

    "oct changes 8 to 10" {
        with(microwave) {
            display = "8"
            push("oct")
            display shouldBe "10"
        }
    }

    "oct changes 123 to 173" {
        with(microwave) {
            display = "123"
            push("oct")
            display shouldBe "173"
        }
    }

    "bksp changes single-digit display to 0" {
        with(microwave) {
            display = "1"
            push("bksp")
            display shouldBe "0"
        }
    }

    "bksp removes last digit of multi-digit display" {
        with(microwave) {
            display = "123"
            push("bksp")
            display shouldBe "12"
        }
    }

    "Sequence example 1" {
        with(microwave) {
            buttonSequence(listOf("9", "oct", "bksp"))
            display shouldBe "1"
        }
    }

    "Sequence example 2" {
        with(microwave) {
            buttonSequence(listOf("9", "/2", "/2"))
            display shouldBe "2"
        }
    }

    "Sequence example 4" {
        with(microwave) {
            buttonSequence(listOf("9", "oct", "/2"))
            display shouldBe "5"
        }
    }

    "Sequence example 5" {
        with(microwave) {
            buttonSequence(listOf("9", "*9", "bksp"))
            display shouldBe "8"
        }
    }

    "Sequence example 13" {
        with(microwave) {
            buttonSequence(listOf("9", "*9", "1->9"))
            display shouldBe "89"
        }
    }

    "Sequence example 18" {
        with(microwave) {
            buttonSequence(listOf("9", "*9", "*9"))
            display shouldBe "729"
        }
    }
})
