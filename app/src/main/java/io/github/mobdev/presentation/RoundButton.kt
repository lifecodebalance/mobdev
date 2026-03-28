package io.github.mobdev.presentation

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable
fun RoundButton(
    text: String,
    textColor: Color,
    backgroundColor: Color,
    onClick: () -> Unit,
) {
    val enabled = text.isNotEmpty()

    Button(
        modifier = Modifier.clip(RoundedCornerShape(3)),
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor),
        onClick = onClick,
        enabled = enabled,
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = 32.sp
        )
    }
}
