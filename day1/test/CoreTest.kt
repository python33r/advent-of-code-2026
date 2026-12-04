// Day 1 unit tests

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.collections.shouldContain
import io.kotest.matchers.shouldBe

@Suppress("unused")
class CoreTest : FreeSpec({

    val data = listOf(57, 57, 55, 57, 76, 57, 76)

    "Data can be read from file" {
        val fileData = loadData("test.txt")
        fileData.size shouldBe 21
        fileData[0] shouldBe 57
        fileData[20] shouldBe 76
    }

    "Frequencies computed correctly" {
        val freq = frequencies(data)
        freq.size shouldBe 3
        freq shouldContain Pair(55, 1)
        freq shouldContain Pair(57, 4)
        freq shouldContain Pair(76, 2)
    }

    "IDs multiplied correctly" {
        val freq = frequencies(data)
        multiplyIds(freq) shouldBe 238260
    }
})
