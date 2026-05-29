package io.github.mobdev.presentation.messages

import androidx.annotation.StringRes

sealed interface SendMessageState {

    data class SendMessageText(val text: String = "") : SendMessageState

    data class SendMessageError(
        @StringRes
        val messageResId: Int,
    ) : SendMessageState
}
