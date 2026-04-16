package io.github.mobdev.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.mobdev.R

@Composable
fun ContactsScreen(
    state: UiState,
    onRequestPermission: () -> Unit,
) {
    Scaffold(modifier = Modifier.systemBarsPadding()) { padding ->

        when (state) {
            UiState.NoPermission -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        modifier = Modifier.padding(padding),
                        fontSize = 20.sp,
                        text = stringResource(R.string.no_permission)
                    )

                    Button(onClick = onRequestPermission) {
                        Text(
                            fontSize = 18.sp,
                            text = stringResource(R.string.grant_permission)
                        )
                    }
                }
            }

            UiState.Loading -> {
                Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Success -> {
                if (state.contacts.isEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            fontSize = 20.sp,
                            text = stringResource(R.string.no_contacts_found)
                        )
                    }
                } else {
                    LazyColumn(modifier = Modifier.padding(padding)) {
                        item {
                            Text(
                                modifier = Modifier.padding(20.dp),
                                fontSize = 30.sp,
                                text = stringResource(R.string.contacts_list)
                            )
                        }
                        repeat(10) {
                            items(state.contacts) { contact ->
                                ContactItem(contact)
                            }
                        }
                    }
                }
            }
        }
    }
}
