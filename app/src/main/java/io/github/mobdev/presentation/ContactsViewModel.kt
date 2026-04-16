package io.github.mobdev.presentation

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import io.github.mobdev.data.ContactsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ContactsViewModel(application: Application) : AndroidViewModel(application) {

    private val contactsRepository = ContactsRepository(application)

    private var isLoaded = false

    var state by mutableStateOf<UiState>(UiState.NoPermission)
        private set

    fun onPermissionGranted() {
        if (isLoaded.not()) {
            loadContacts()
        }
    }

    fun onPermissionDenied() {
        state = UiState.NoPermission
    }

    private fun loadContacts() {
        state = UiState.Loading

        viewModelScope.launch {
            val contacts = withContext(Dispatchers.IO) {
                contactsRepository.getContacts()
            }
            state = UiState.Success(contacts)
            isLoaded = true
        }
    }
}
