package com.example.showcaseapplication.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.showcaseapplication.GreetingViewModel
import com.example.showcaseapplication.ui.GreetingScreen
import com.example.showcaseapplication.ui.SecondaryScreen
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.showcaseapplication.SecondaryViewModel


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController,
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = NavigationItem.First.route
    ) {
        composable(NavigationItem.First.route) {
            val greetingViewModel: GreetingViewModel = hiltViewModel()
            GreetingScreen(navController, greetingViewModel)
        }
        composable(
            NavigationItem.Second.route
        ) {
            val secondaryViewModel: SecondaryViewModel = hiltViewModel()
            SecondaryScreen(secondaryViewModel)
        }

    }
}