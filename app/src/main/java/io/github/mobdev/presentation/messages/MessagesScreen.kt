package io.github.mobdev.presentation.messages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.mobdev.R
import io.github.mobdev.presentation.general.ErrorDialog
import io.github.mobdev.presentation.theme.BluePrimary
import io.github.mobdev.presentation.theme.TextOnDark

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessagesScreen(
    viewModel: MessagesViewModel,
    onBack: () -> Unit,
    onOpenImage: (String) -> Unit,
) {
    val state by viewModel.uiState.collectAsState()

    val sendMessageText by viewModel.sendTextState.collectAsState()

    val listState = rememberLazyListState()

    LaunchedEffect(listState) {
        snapshotFlow {
            listState.firstVisibleItemIndex
        }.collect { index ->
            if (index <= 5) {
                viewModel.loadMoreMessages()
            }
        }
    }

    LaunchedEffect(state.shouldScrollToBottom) {
        if (state.shouldScrollToBottom && state.messages.isNotEmpty()) {
            listState.scrollToItem(
                state.messages.lastIndex
            )
            viewModel.onScrolledToBottom()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        TopAppBar(
            title = {
                Text(stringResource(R.string.chat))
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = BluePrimary,
                titleContentColor = TextOnDark,
                actionIconContentColor = TextOnDark,
            ),
            navigationIcon = {
                IconButton(
                    onClick = onBack,
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back),
                        tint = TextOnDark,
                    )
                }
            }
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                state.error != null -> ErrorDialog(
                    errorMessage = state.error.orEmpty(),
                )

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        state = listState,
                        reverseLayout = false,
                        contentPadding = PaddingValues(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        items(
                            items = state.messages,
                            key = { it.id },
                        ) { message ->
                            MessageItem(
                                message = message,
                                onImageClick = onOpenImage,
                            )
                        }
                    }
                }
            }
        }
        when (val textState = sendMessageText) {
            is SendMessageState.SendMessageError -> ErrorDialog(
                errorMessage = stringResource(textState.messageResId),
                onDismissRequest = viewModel::closeSendMessageError,
                onConfirm = viewModel::closeSendMessageError,
            )

            is SendMessageState.SendMessageText -> SendMessageField(
                text = textState.text,
                onMessageTextChange = viewModel::onMessageTextChange,
                onClick = viewModel::sendMessage,
            )
        }
    }
}
