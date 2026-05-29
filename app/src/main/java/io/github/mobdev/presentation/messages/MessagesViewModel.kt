package io.github.mobdev.presentation.messages

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.mobdev.R
import io.github.mobdev.data.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MessagesViewModel @Inject constructor(
    private val repository: ChatRepository,
) : ViewModel() {

    private var currentChat: String? = null

    private var currentChannel: String? = null

    private var oldestMessageId: String? = null

    private val _uiState = MutableStateFlow(MessagesUiState())

    private val _sendTextState = MutableStateFlow<SendMessageState>(
        SendMessageState.SendMessageText("")
    )

    val sendTextState = _sendTextState.asStateFlow()

    val uiState = _uiState.asStateFlow()

    fun loadChat(chat: String) {
        if (currentChat != chat) {
            _sendTextState.value = SendMessageState.SendMessageText("")
        }
        currentChat = chat
        loadMessages(chat)
    }

    private fun loadMessages(channel: String) {
        currentChannel = channel

        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true)
            }

            runCatching { repository.getMessages(channel) }
                .onSuccess { messages ->
                    oldestMessageId = messages.lastOrNull()?.id

                    _uiState.update {
                        it.copy(
                            messages = messages.reversed(),
                            isLoading = false,
                            hasMore = messages.size >= 20,
                            shouldScrollToBottom = messages.isNotEmpty(),
                            error = null,
                        )
                    }
                }.onFailure { error ->
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            error = error.message ?: state.error,
                        )
                    }
                }
        }
    }

    fun loadMoreMessages() {
        if (_uiState.value.isLoadingMore) return
        if (_uiState.value.hasMore.not()) return

        val channel = currentChannel ?: return
        val lastId = oldestMessageId ?: return

        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoadingMore = true)
            }

            runCatching {
                repository.getMessages(
                    channel = channel,
                    lastKnownId = lastId,
                )
            }.onSuccess { newMessages ->
                oldestMessageId = newMessages.lastOrNull()?.id
                _uiState.update { state ->
                    state.copy(
                        messages = newMessages.reversed() + state.messages,
                        isLoadingMore = false,
                        hasMore = newMessages.size >= 20,
                        error = null,
                    )
                }
            }.onFailure {
                _uiState.update { state ->
                    state.copy(isLoadingMore = false)
                }
            }
        }
    }

    fun onMessageTextChange(text: String) {
        _sendTextState.value = SendMessageState.SendMessageText(text)
    }

    fun onScrolledToBottom() {
        _uiState.update {
            it.copy(
                shouldScrollToBottom = false
            )
        }
    }

    fun sendMessage() {
        val chat = currentChat ?: return
        val text = (sendTextState.value as? SendMessageState.SendMessageText)?.text ?: return

        if (text.isBlank()) return

        viewModelScope.launch {
            runCatching {
                repository.sendTextMessage(
                    channel = chat,
                    text = text,
                )
            }.onSuccess {
                _sendTextState.value = SendMessageState.SendMessageText("")

                _uiState.update {
                    it.copy(
                        shouldScrollToBottom = true,
                    )
                }
                loadChat(chat)
            }.onFailure {
                _sendTextState.value =
                    SendMessageState.SendMessageError(R.string.check_internet_connection)
            }
        }
    }

    fun closeSendMessageError() {
        _sendTextState.value = SendMessageState.SendMessageText("")
        _uiState.update {
            it.copy(shouldScrollToBottom = true)
        }
    }
}
