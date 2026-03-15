package com.android.whatsapp.presentation.bottomnavigation

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp,
    ) {

        items.forEachIndexed { index, item ->

            NavigationBarItem(
                modifier = Modifier.weight(1f),
                selected = selectedItem == index,

                onClick = {

                    val route = when (index) {
                        0 -> Routes.HomeScreen
                        1 -> Routes.UpdateScreen
                        2 -> Routes.CommunitiesScreen
                        else -> Routes.CallScreen
                    }

                    navHostController.navigate(route) {
                        popUpTo(navHostController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                },

                icon = {
                    Icon(
                        painter = painterResource(
                            if (selectedItem == index)
                                item.selectedIcon
                            else
                                item.unSelectedIcon
                        ),
                        contentDescription = item.name,
                        modifier = Modifier.size(22.dp),
                    )
                },

                label = {
                    Text(
                        text = item.name,
                        maxLines = 1,
                        softWrap = false,
                        color = if (selectedItem == index) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },

                alwaysShowLabel = true,

                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    indicatorColor = colorResource(R.color.mint_green).copy(alpha = 0.3f)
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