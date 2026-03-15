    package com.android.whatsapp.presentation.communitiesscreen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.android.whatsapp.R
import com.android.whatsapp.presentation.bottomnavigation.BottomNavigation
import com.android.whatsapp.presentation.components.TopBar

@Composable
fun CommunitiesScreen(navHostController: NavHostController) {

    val samplecommunities = listOf(
        Communities(image = R.drawable.img, name = "Tech Enthusiasts", members = "256 members"),
        Communities(image = R.drawable.meta, name = "Metaverse", members = "123 members"),
        Communities(image = R.drawable.img, name = "Photography", members = "456 members")
    )

    Scaffold(
        topBar = {
            TopBar(title = "Communities", showCamera = false)
        },
        bottomBar = {
            BottomNavigation(
                navHostController = navHostController,
                selectedItem = 2
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {

            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(id = R.color.light_green)
                )
            ) {
                Text(
                    text = "Start a new Community",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Your Communities",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(samplecommunities) {
                    CommunityItemDesign(communities = it)
                }
            }
        }
    }
}