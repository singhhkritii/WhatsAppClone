package com.android.whatsapp.presentation.callscreen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.android.whatsapp.R
import com.android.whatsapp.presentation.bottomnavigation.BottomNavigation
import com.android.whatsapp.presentation.components.TopBar

@Composable
fun CallScreen(navHostController: NavHostController) {

    val sampleCalls = listOf(
        Call(R.drawable.bhuvan_bam, "Bhuvan Bam", "Yesterday, 8:30 PM", true),
        Call(R.drawable.akshay_kumar, "Akshay Kumar", "Nov, 8:42 AM", false),
        Call(R.drawable.disha_patani, "Disha Patani", "Yesterday, 8:30 PM", false),
        Call(R.drawable.kartik_aaryan, "Kartik Aaryan", "Nov, 8:42 AM", true)
    )

    Scaffold(

        topBar = {
            TopBar(
                title = "Calls",
                showCamera = false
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
                    painter = painterResource(id = R.drawable.add_call),
                    contentDescription = null
                )
            }
        },

        bottomBar = {
            BottomNavigation(
                navHostController = navHostController,
                selectedItem = 3
            )
        }

    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {

            item {

                FavouriteSection()

                Spacer(modifier = Modifier.height(8.dp))

                StartCallButton()

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Recent Calls",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(start = 16.dp)
                )
            }

            items(sampleCalls) { call ->
                CallItem(call)
            }
        }
    }
}