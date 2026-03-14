package com.android.whatsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.android.whatsapp.presentation.callscreen.CallScreen
import com.android.whatsapp.presentation.communitiesscreen.CommunitiesScreen
import com.android.whatsapp.presentation.homescreen.HomeScreen
import com.android.whatsapp.presentation.navigation.WhatsappNavigationSystem
import com.android.whatsapp.presentation.splashscreen.SplashScreen
import com.android.whatsapp.presentation.updatescreen.UpdateScreen
import com.android.whatsapp.presentation.userregistrationscreen.UserRegistrationScreen
import com.android.whatsapp.presentation.welcomescreen.WelcomeScreen
import com.android.whatsapp.ui.theme.WhatsAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WhatsAppTheme {
                WhatsappNavigationSystem()
                }
            }
        }
    }
