package io.github.mobdev.domain

import io.github.mobdev.utils.round

object CalculatorLogic {

    fun getCalculatedResult(expression: String): Double? {
        return try {
            calculateResult(expression)
        } catch (e: Exception) {
            null
        }
    }

    private fun calculateResult(expression: String): Double {
        if (expression.isEmpty())
            return 0.0

        // Если число отрицательное, например -6, то оно превращается в 0-6
        val expressionChecked = if (expression[0] == '-') "0$expression" else expression
        val result = splitAndCalculate(expressionChecked)
        return result.round(6)
    }

    private fun splitAndCalculate(str: String, index: Int = 0, seq: String = "+-⨯/"): Double {

        if ((index == seq.length) || (!str.contains(Regex("[+⨯/-]"))))
            return str.toDouble()

        val elements = mutableListOf<Double>()
        str.split(seq[index]).forEach {
            elements.add(splitAndCalculate(it, index + 1))
        }

        when (seq[index]) {
            '+' -> return elements.reduce { a, b -> a + b }
            '-' -> return elements.reduce { a, b -> a - b }
            '⨯' -> return elements.reduce { a, b -> a * b }
            '/' -> {
                if (elements.contains(0.0) && (elements[0] != 0.0)) {
                    throw Exception("You can't divide by zero")
                }
                return elements.reduce { a, b -> a / b }
            }

            else -> throw Exception("Operations failed")
        }
    }
}
