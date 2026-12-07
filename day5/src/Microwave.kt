// Day 5 solution

class Microwave {
    companion object {
        val digitsRegex = Regex("""\[\d+]$""")
        val multiplyRegex = Regex("""\[\*\d+]""")
        val divideRegex = Regex("""\[/\d+]""")
        val replaceRegex = Regex("""\[\d+->\d+]""")
    }

    var display = "0"

    fun push(input: String) {
        when {
            input.matches(digitsRegex) -> appendDigits(input)
            input.matches(multiplyRegex) -> multiplyBy(input)
            input.matches(divideRegex) -> divideBy(input)
            input.matches(replaceRegex) -> replace(input)
            input == "[oct]" -> convertToOctal()
            input == "[bksp]" -> backspace()
            else -> throw IllegalArgumentException("Invalid input")
        }
    }

    fun clear() {
        display = "0"
    }

    private fun appendDigits(input: String) {
        val digits = input.substring(1, input.length - 1)
        when {
            display == "0" -> display = digits
            else -> display += digits
        }
    }

    private fun multiplyBy(input: String) {
        val digits = input.substring(2, input.length - 1)
        val result = display.toInt() * digits.toInt()
        display = result.toString()
    }

    private fun divideBy(input: String) {
        val digits = input.substring(2, input.length - 1)
        val result = display.toInt() / digits.toInt()
        display = result.toString()
    }

    private fun replace(input: String) {
        val oldDigits = input.drop(1).substringBefore("->")
        val newDigits = input.substringAfter("->").dropLast(1)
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
