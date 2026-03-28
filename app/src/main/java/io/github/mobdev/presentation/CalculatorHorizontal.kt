package io.github.mobdev.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.mobdev.ui.theme.BackgroundColor
import io.github.mobdev.ui.theme.TextColor

@Composable
fun CalculatorHorizontal(
    expression: String,
    lastExpression: String,
    buttons: List<io.github.mobdev.model.CalculatorButton>,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(12.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(0.35f)
                .fillMaxHeight()
                .padding(end = 12.dp),
            verticalArrangement = Arrangement.Center
        ) {
            ButtonsRow(
                listOf(buttons[0], buttons[3])
            )

            Text(
                text = lastExpression,
                color = TextColor,
                fontSize = 14.sp,
                modifier = Modifier.padding(bottom = 4.dp),
                overflow = TextOverflow.Clip,
                softWrap = false,
                maxLines = 1
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.CenterEnd
            ) {
                Text(
                    text = expression,
                    color = TextColor,
                    fontSize = 28.sp,
                    lineHeight = 32.sp,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Box(
            modifier = Modifier
                .weight(0.65f)
                .fillMaxHeight()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                for (i in 4 until buttons.count() step 4) {
                    ButtonsRow(
                        listOf(
                            buttons[i],
                            buttons[i + 1],
                            buttons[i + 2],
                            buttons[i + 3],
                        ),
                    )
                }
            }
        }
    }
}