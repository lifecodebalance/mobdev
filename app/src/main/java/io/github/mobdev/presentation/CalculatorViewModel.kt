package io.github.mobdev.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import io.github.mobdev.domain.CalculatorLogic.getCalculatedResult
import io.github.mobdev.model.CalculatorButton
import io.github.mobdev.ui.theme.AccentColor
import io.github.mobdev.ui.theme.BackgroundColor
import io.github.mobdev.utils.isOperation
import kotlin.compareTo
import kotlin.isFinite
import kotlin.isNaN

class CalculatorViewModel : ViewModel() {

    var expression by mutableStateOf("0")
        private set

    var lastExpression by mutableStateOf("")
        private set

    private var containsPoint = false
    private var isResultDisplayed = false

    private val maxLength = 20

    private val operations = mapOf(
        "+" to { addOperation("+") },
        "-" to { addOperation("-") },
        "⨯" to { addOperation("⨯") },
        "/" to { addOperation("/") },
        "C" to { clear() },
        "⌫" to { removeLastSymbol() }
    )

    private val operationButtons = operations.map {
        it.key to CalculatorButton(text = it.key) {
            it.value()
        }
    }.toMap()

    private val digitButtons = (0..9).map {
        CalculatorButton(text = it.toString()) {
            addDigit(it.toString())
        }
    }.toList()

    private val resultButton = CalculatorButton(
        text = "=",
        backgroundColor = AccentColor,
        onClick = ::showResult
    )

    private val pointButton = CalculatorButton(
        text = ".",
        onClick = ::addPoint
    )

    private val emptyButton = CalculatorButton(
        text = "",
        textColor = BackgroundColor,
        backgroundColor = BackgroundColor,
        onClick = { }
    )

    val buttons = listOf(
        operationButtons.getValue("C"),
        emptyButton,
        emptyButton,
        operationButtons.getValue("⌫"),
        digitButtons[7],
        digitButtons[8],
        digitButtons[9],
        operationButtons.getValue("⨯"),
        digitButtons[4],
        digitButtons[5],
        digitButtons[6],
        operationButtons.getValue("-"),
        digitButtons[1],
        digitButtons[2],
        digitButtons[3],
        operationButtons.getValue("+"),
        resultButton,
        digitButtons[0],
        pointButton,
        operationButtons.getValue("/"),
    )

    private fun getResult(): Double? {
        if (expression.isEmpty() || expression.last().isOperation()) return null
        return getCalculatedResult(expression)
    }

    private fun addDigit(digit: String) {
        if (isResultDisplayed) {
            expression = digit
            lastExpression = ""
            isResultDisplayed = false
            containsPoint = false
            return
        }
        if (expression.length >= maxLength) return
        if (!containsPoint && expression == "0") {
            expression = digit
        } else {
            expression += digit
        }
    }

    private fun addOperation(operation: String) {
        if (isResultDisplayed) {
            isResultDisplayed = false
        }
        if (expression.isEmpty()) return
        if (expression.last().isOperation()) {
            expression = expression.dropLast(1) + operation
        } else {
            if (expression.length >= maxLength) return
            expression += operation
        }
        containsPoint = false
    }

    private fun addPoint() {
        if (isResultDisplayed) {
            expression = "0."
            lastExpression = ""
            isResultDisplayed = false
            containsPoint = true
            return
        }
        if (expression.isEmpty()) {
            expression = "0."
            containsPoint = true
            return
        }
        if (expression.last().isOperation()) return
        if (!containsPoint && expression.length >= maxLength) {
            expression += "."
            containsPoint = true
        }
    }

    private fun removeLastSymbol() {
        if (isResultDisplayed) {
            clear()
            return
        }
        when (expression.length) {
            0 -> return
            1 -> clear()
            else -> {
                val last = expression.last()
                if (last == '.') containsPoint = false
                expression = expression.dropLast(1)
                if (expression.isEmpty()) expression = "0"
            }
        }
    }

    private fun showResult() {
        if (expression.isEmpty() || expression.last().isOperation()) return
        val result = getResult()
        if (result == null || result.isNaN() || !result.isFinite()) {
            expression = "Error"
            lastExpression = ""
            isResultDisplayed = true
            return
        }
        lastExpression = "$expression=${formatResult(result)}"
        expression = formatResult(result)
        isResultDisplayed = true
        containsPoint = expression.contains(".")
    }

    private fun formatResult(value: Double): String {
        return if (value == value.toLong().toDouble()) value.toLong().toString()
        else value.toString()
    }

    private fun clear() {
        expression = "0"
        lastExpression = ""
        containsPoint = false
        isResultDisplayed = false
    }
}
