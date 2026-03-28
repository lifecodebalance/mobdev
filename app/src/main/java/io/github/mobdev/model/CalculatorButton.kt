package io.github.mobdev.model

import androidx.compose.ui.graphics.Color
import io.github.mobdev.ui.theme.ButtonColor
import io.github.mobdev.ui.theme.TextColor

data class CalculatorButton(
    val text: String,
    val textColor: Color = TextColor,
    val backgroundColor: Color = ButtonColor,
    val onClick: () -> Unit,
)
