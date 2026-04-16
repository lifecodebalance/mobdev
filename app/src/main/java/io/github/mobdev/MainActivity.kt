package io.github.mobdev

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import io.github.mobdev.presentation.ContactsScreen
import io.github.mobdev.presentation.ContactsViewModel

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<ContactsViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val context = LocalContext.current

            val launcher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.RequestPermission()
            ) { isGranted ->
                handlePermissionGranted(isGranted)
            }

            LaunchedEffect(Unit) {
                val isGranted = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.READ_CONTACTS
                ) == PackageManager.PERMISSION_GRANTED

                handlePermissionGranted(isGranted)
            }

            ContactsScreen(
                state = viewModel.state,
                onRequestPermission = {
                    launcher.launch(Manifest.permission.READ_CONTACTS)
                }
            )
        }
    }

    private fun handlePermissionGranted(isGranted: Boolean) {
        if (isGranted) {
            viewModel.onPermissionGranted()
        } else {
            viewModel.onPermissionDenied()
        }
    }

}
