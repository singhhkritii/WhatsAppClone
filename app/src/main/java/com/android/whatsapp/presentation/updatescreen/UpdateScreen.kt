package com.android.whatsapp.presentation.updatescreen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.android.whatsapp.R
import com.android.whatsapp.presentation.bottomnavigation.BottomNavigation
import com.android.whatsapp.presentation.components.TopBar

@Composable
fun UpdateScreen(navHostController: NavHostController) {

    val sampleStatus = listOf(
        StatusData(R.drawable.disha_patani, "Disha Patani", "10 min ago"),
        StatusData(R.drawable.boy3, "Amitabh Bacchan", "2 min ago"),
        StatusData(R.drawable.carryminati, "Carry Minati", "2 min ago")
    )

    val sampleChannels = listOf(
        Channel(R.drawable.rajkummar_rao, "Rajkumar Rao", "Latest Updates"),
        Channel(R.drawable.img, "Food Lovers", "New recipes"),
        Channel(R.drawable.meta, "Meta", "Meta updates")
    )

    Scaffold(

        topBar = {
            TopBar(
                title = "Updates",
                showCamera = true
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = { },
                containerColor = colorResource(R.color.light_green),
                modifier = Modifier.size(65.dp),
                contentColor = MaterialTheme.colorScheme.surface
            ) {

                Icon(
                    painter = painterResource(R.drawable.baseline_photo_camera_24),
                    contentDescription = null
                )
            }
        },

        bottomBar = {
            BottomNavigation(
                navHostController = navHostController,
                selectedItem = 1
            )
        }

    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(top = 4.dp)
        ) {

            item {
                Text(
                    text = "Status",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }

            item { MyStatus() }

            items(sampleStatus) {
                StatusItem(statusData = it)
            }

            item {
                HorizontalDivider(
                    modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                )
            }

            item {
                Text(
                    text = "Channels",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }

            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    Text("Stay updated on topics that matter to you.")
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }

            items(sampleChannels) {
                ChannelItemDesign(channels = it)
            }
        }
    }
}