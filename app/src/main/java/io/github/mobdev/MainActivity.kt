package io.github.mobdev

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import io.github.mobdev.presentation.CalculatorHorizontal
import io.github.mobdev.presentation.CalculatorVertical
import io.github.mobdev.presentation.CalculatorViewModel
import io.github.mobdev.ui.theme.CalculatorJetpackComposeTheme

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<CalculatorViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorJetpackComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val orientation = LocalConfiguration.current.orientation
                    val expression = viewModel.expression
                    val lastExpression = viewModel.lastExpression
                    val buttons = viewModel.buttons

                    if (orientation == Configuration.ORIENTATION_LANDSCAPE) {
                        CalculatorHorizontal(
                            expression = expression,
                            lastExpression = lastExpression,
                            buttons = buttons,
                            modifier = Modifier.padding(innerPadding),
                        )
                    } else {
                        CalculatorVertical(
                            expression = expression,
                            lastExpression = lastExpression,
                            buttons = buttons,
                            modifier = Modifier.padding(innerPadding),
                        )
                    }
                }
            }
        }
    }
}
