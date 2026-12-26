package com.hexalomix.flightly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.hexalomix.flightly.presentation.FlightHomeScreen
import com.hexalomix.flightly.ui.theme.FlightlyTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlightlyTheme {
                FlightHomeScreen()
            }
        }
    }
}

