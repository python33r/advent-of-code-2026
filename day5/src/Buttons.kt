// Day 5 solution

import kotlin.io.path.Path
import kotlin.io.path.readText

const val MAX_SEQUENCE_LENGTH = 3

fun loadButtonChoices(filename: String): List<String> {
    val input = Path(filename).readText().trim()
    return input.split(" ").map { it.substring(1, it.length - 1) }
}

fun collectSequenceValues(choices: List<String>, buttons: List<String>, values: MutableSet<Int>) {
    if (buttons.size > MAX_SEQUENCE_LENGTH) {
        return
    }
    val microwave = Microwave()
    microwave.buttonSequence(buttons)
    //println("$buttons: ${microwave.value}")
    values.add(microwave.value)
    choices.forEach { choice ->
        collectSequenceValues(choices, buttons + choice, values)
    }
}
