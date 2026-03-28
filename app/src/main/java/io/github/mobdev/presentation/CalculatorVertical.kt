package io.github.mobdev.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.mobdev.model.CalculatorButton
import io.github.mobdev.ui.theme.BackgroundColor
import io.github.mobdev.ui.theme.TextColor

@Composable
fun CalculatorVertical(
    expression: String,
    lastExpression: String,
    buttons: List<CalculatorButton>,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(32.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = lastExpression,
                color = TextColor,
                fontSize = 20.sp,
                modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 15.dp),
                overflow = TextOverflow.Clip,
                softWrap = false
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .padding(30.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                Text(
                    text = expression,
                    color = TextColor,
                    fontSize = 42.sp,
                    lineHeight = 42.sp,
                    maxLines = 3
                )
            }

            for (i in buttons.indices step 4) {
                ButtonsRow(
                    listOf(
                        buttons[i],
                        buttons[i + 1],
                        buttons[i + 2],
                        buttons[i + 3]
                    )
                )
            }
        }
    }
}
