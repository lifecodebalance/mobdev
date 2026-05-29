package io.github.mobdev.presentation.messages

import io.github.mobdev.domain.model.Message

data class MessagesUiState(
    val isLoading: Boolean = false,
    val messages: List<Message> = emptyList(),
    val error: String? = null,
    val isLoadingMore: Boolean = false,
    val hasMore: Boolean = true,
    val shouldScrollToBottom: Boolean = false,
)
