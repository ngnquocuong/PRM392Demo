package com.example.prm392demo.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Introduction : Screen("introduction")
    object WelcomeApp : Screen("welcome_app")
    object TipCalculator : Screen("tip_calculator")
    object FlagQuiz : Screen("flag_quiz")
    object CannonGame : Screen("cannon_game")
    object DoodleApp : Screen("doodle_app")
    object AddressBook : Screen("address_book")
}
