// Day 5 solution

class Microwave {
    companion object {
        val digitsRegex = Regex("""^\d+$""")
        val multiplyRegex = Regex("""^\*\d+$""")
        val divideRegex = Regex("""^/\d+$""")
        val replaceRegex = Regex("""^\d+->\d+$""")
    }

    var display = "0"

    val value get() = display.toInt()

    fun clear() {
        display = "0"
    }

    fun push(buttons: List<String>) = buttons.forEach { push(it) }

    fun push(button: String) {
        when {
            button.matches(digitsRegex) -> appendDigits(button)
            button.matches(multiplyRegex) -> multiplyBy(button)
            button.matches(divideRegex) -> divideBy(button)
            button.matches(replaceRegex) -> replace(button)
            button == "oct" -> convertToOctal()
            button == "bksp" -> backspace()
            else -> throw IllegalArgumentException("Invalid button")
        }
    }

    private fun appendDigits(button: String) {
        when {
            display == "0" -> display = button
            else -> display += button
        }
    }

    private fun multiplyBy(button: String) {
        val digits = button.drop(1)
        val result = display.toInt() * digits.toInt()
        display = result.toString()
    }

    private fun divideBy(button: String) {
        val digits = button.drop(1)
        val result = display.toInt() / digits.toInt()
        display = result.toString()
    }

    private fun replace(button: String) {
        val oldDigits = button.substringBefore("->")
        val newDigits = button.substringAfter("->")
        display = display.replace(oldDigits, newDigits)
    }

    private fun convertToOctal() {
        display = display.toInt().toString(8)
    }

    private fun backspace() = when {
        display.length == 1 -> display = "0"
        else -> display = display.dropLast(1)
    }
}
