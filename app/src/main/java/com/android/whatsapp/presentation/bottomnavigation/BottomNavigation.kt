package com.android.whatsapp.presentation.bottomnavigation

import androidx.annotation.DrawableRes
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.android.whatsapp.R
import com.android.whatsapp.presentation.navigation.Routes

@Composable
fun BottomNavigation(
    navHostController: NavHostController,
    selectedItem: Int
) {

    val items = listOf(
        NavigationItem("Chats", R.drawable.chat_icon, R.drawable.outline_chat_24),
        NavigationItem("Updates", R.drawable.update_icon, R.drawable.update_icon),
        NavigationItem("Communities", R.drawable.baseline_groups_24, R.drawable.outline_groups_24),
        NavigationItem("Calls", R.drawable.telephone, R.drawable.outline_phone_24)
    )

    NavigationBar(
        containerColor = Color.White
    ) {

        items.forEachIndexed { index, item ->

            NavigationBarItem(
                selected = selectedItem == index,
                onClick = {

                    when (index) {
                        0 -> navHostController.navigate(Routes.HomeScreen)
                        1 -> navHostController.navigate(Routes.UpdateScreen)
                        2 -> navHostController.navigate(Routes.CommunitiesScreen)
                        3 -> navHostController.navigate(Routes.CallScreen)
                    }
                },
                label = {
                    Text(
                        text = item.name,
                        color = if (index == selectedItem) Color.Black else Color.DarkGray
                    )
                },
                icon = {

                    Icon(
                        painter = painterResource(
                            if (index == selectedItem) item.selectedIcon
                            else item.unSelectedIcon
                        ),
                        contentDescription = null
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = colorResource(R.color.mint_green)
                )
            )
        }
    }
}

data class NavigationItem(
    val name: String,
    @DrawableRes val selectedIcon: Int,
    @DrawableRes val unSelectedIcon: Int
)