// Day 3 unit tests

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

@Suppress("unused")
class ForestMapTest : FreeSpec({
    val map1a = ForestMap("maps/1a.txt")
    val map1b = ForestMap("maps/1b.txt")
    val map2c = ForestMap("maps/2c.txt")

    "Maps have correct dimensions" {
        with(map1a) {
            width shouldBe 5
            height shouldBe 5
        }
        with(map2c) {
            width shouldBe 7
            height shouldBe 7
        }
    }

    "Cells can be accessed correctly" {
        map1a[0][0] shouldBe '#'
        map1a[0][1] shouldBe '.'
        map1a[4][3] shouldBe '.'
        map1a[4][4] shouldBe '#'
    }

    "Trees can be located" {
        with(map1b) {
            treeAt(0, 0) shouldBe false
            treeAt(0, 1) shouldBe true
            treeAt(3, 3) shouldBe false
            treeAt(3, 4) shouldBe true
        }
    }
})
