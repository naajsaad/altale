package com.altale.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.altale.app.ui.AltaleApp
import com.altale.app.ui.theme.AltaleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val black = Color.Black.toArgb()
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(black),
            navigationBarStyle = SystemBarStyle.dark(black)
        )
        setContent {
            AltaleTheme {
                AltaleApp()
            }
        }
    }
}
