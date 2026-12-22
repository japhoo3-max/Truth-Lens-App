package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.truthlens.TruthLensViewModel
import com.example.truthlens.ui.navigation.TruthLensApp
import com.example.truthlens.util.configureAppCheck
import com.example.ui.theme.TruthLensTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Configure App Check before any Compose UI or Firebase operation
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            val viewModel: TruthLensViewModel = viewModel()
            val themeMode by viewModel.themeMode.collectAsState()
            val isDark = when (themeMode) {
                "Dark" -> true
                "Light" -> false
                else -> isSystemInDarkTheme()
            }

            TruthLensTheme(darkTheme = isDark) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TruthLensApp(viewModel = viewModel)
                }
            }
        }
    }
}
