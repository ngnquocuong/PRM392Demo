package com.example.prm392demo.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.prm392demo.ui.screens.*

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(Screen.Introduction.route) {
            IntroductionScreen(navController = navController)
        }
        composable(Screen.WelcomeApp.route) {
            WelcomeAppScreen(navController = navController)
        }
        composable(Screen.TipCalculator.route) {
            TipCalculatorScreen(navController = navController)
        }
        composable(Screen.FlagQuiz.route) {
            FlagQuizScreen(navController = navController)
        }
        composable(Screen.CannonGame.route) {
            CannonGameScreen(navController = navController)
        }
        composable(Screen.DoodleApp.route) {
            DoodleAppScreen(navController = navController)
        }
        composable(Screen.AddressBook.route) {
            AddressBookScreen(navController = navController)
        }
    }
}
