package com.android.whatsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.android.whatsapp.presentation.navigation.WhatsappNavigationSystem
import com.android.whatsapp.presentation.navigation.Routes
import com.android.whatsapp.ui.theme.WhatsAppTheme
import com.android.whatsapp.utils.SessionManager
import dagger.hilt.android.AndroidEntryPoint
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            WhatsAppTheme {
                WhatsappNavigationSystem(Routes.SplashScreen)
            }
        }
    }
}