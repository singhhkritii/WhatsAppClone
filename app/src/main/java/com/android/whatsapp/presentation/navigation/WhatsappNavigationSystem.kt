package com.android.whatsapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.android.whatsapp.presentation.callscreen.CallScreen
import com.android.whatsapp.presentation.communitiesscreen.CommunitiesScreen
import com.android.whatsapp.presentation.homescreen.HomeScreen
import com.android.whatsapp.presentation.settingsscreen.SettingsScreen
import com.android.whatsapp.presentation.splashscreen.SplashScreen
import com.android.whatsapp.presentation.updatescreen.UpdateScreen
import com.android.whatsapp.presentation.userregistrationscreen.UserRegistrationScreen
import com.android.whatsapp.presentation.viewmodels.BaseViewModel
import com.android.whatsapp.presentation.viewmodels.PhoneAuthViewModel
import com.android.whatsapp.presentation.welcomescreen.WelcomeScreen
import com.android.whatsapp.profile.UserProfileSetScreen

@Composable
fun WhatsappNavigationSystem(startDestination: Routes) {

    val navController = rememberNavController()

    NavHost(
        startDestination = Routes.SplashScreen,
        navController = navController
    ) {

        composable<Routes.SplashScreen> {
            SplashScreen(navController)
        }

        composable<Routes.WelcomeScreen> {
            WelcomeScreen(navController)
        }

        composable<Routes.UserRegistrationScreen> {

            val phoneAuthViewModel: PhoneAuthViewModel = hiltViewModel()

            UserRegistrationScreen(
                navController = navController,
                phoneAuthViewModel = phoneAuthViewModel
            )
        }

        composable<Routes.HomeScreen> {

            val baseViewModel: BaseViewModel = viewModel()

            HomeScreen(
                navHostController = navController,
                homeBaseViewModel = baseViewModel
            )
        }

        composable<Routes.CallScreen> {
            CallScreen(navController)
        }

        composable<Routes.CommunitiesScreen> {
            CommunitiesScreen(navController)
        }

        composable<Routes.UpdateScreen> {
            UpdateScreen(navController)
        }

        composable<Routes.UserProfileScreen> {

            val phoneAuthViewModel: PhoneAuthViewModel = hiltViewModel()

            UserProfileSetScreen(
                phoneAuthViewModel = phoneAuthViewModel,
                navHostController = navController
            )
        }

        composable<Routes.SettingsScreen> {

            val phoneAuthViewModel: PhoneAuthViewModel = hiltViewModel()

            SettingsScreen(
                navHostController = navController,
                phoneAuthViewModel = phoneAuthViewModel
            )
        }
    }
}