// Day 3 unit tests

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

@Suppress("unused")
class ForestMapTest : FreeSpec({
    "Maps can be read from a file" {
        with(ForestMap("maps/1a.txt")) {
            width shouldBe 5
            height shouldBe 5
        }
        with(ForestMap("maps/2c.txt")) {
            width shouldBe 7
            height shouldBe 7
        }
    }

    "Trees can be located" {
        with(ForestMap("maps/1b.txt")) {
            treeAt(0, 0) shouldBe false
            treeAt(0, 1) shouldBe true
            treeAt(3, 3) shouldBe false
            treeAt(3, 4) shouldBe true
        }
    }
})
