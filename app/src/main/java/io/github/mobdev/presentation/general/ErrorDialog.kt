package io.github.mobdev.presentation.general

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.mobdev.R

@Composable
fun ErrorDialog(
    errorMessage: String,
    onDismissRequest: () -> Unit = {},
    onConfirm: () -> Unit = {},
) {
    AlertDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = {
            TextButton(
                onClick = onConfirm
            ) {
                Text(stringResource(R.string.ok))
            }
        },
        title = {
            Text(stringResource(R.string.error))
        },
        text = {
            Text(errorMessage)
        }
    )
}
