package com.android.whatsapp.presentation.settingsscreen

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.android.whatsapp.R
import com.android.whatsapp.presentation.components.TopBar
import com.android.whatsapp.presentation.navigation.Routes
import com.android.whatsapp.presentation.viewmodels.PhoneAuthViewModel

@Composable
fun SettingsScreen(
    navHostController: NavHostController,
    phoneAuthViewModel: PhoneAuthViewModel
) {

    Scaffold(
        topBar = {
            TopBar(
                title = "Settings",
                showCamera = false
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(R.drawable.profile_placeholder),
                    contentDescription = null,
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column {

                    Text(
                        text = "Your Name",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Hey there! I am using WhatsApp.",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            HorizontalDivider()

            SettingsItem("Account")
            SettingsItem("Privacy")
            SettingsItem("Chats")
            SettingsItem("Notifications")
            SettingsItem("Storage and Data")
            SettingsItem("Help")

            Spacer(modifier = Modifier.height(20.dp))

            SettingsItem("Logout") {

                phoneAuthViewModel.signOut(
                    navHostController.context as Activity
                )

                navHostController.navigate(Routes.WelcomeScreen) {
                    popUpTo(0)
                }
            }
        }
    }
}

@Composable
fun SettingsItem(
    title: String,
    onClick: () -> Unit = {}
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = title,
            fontSize = 16.sp
        )
    }

    HorizontalDivider()
}