package io.github.mobdev.presentation

import io.github.mobdev.data.Contact

sealed interface UiState {

    data object NoPermission : UiState

    data object Loading : UiState

    data class Success(val contacts: List<Contact>) : UiState
}
