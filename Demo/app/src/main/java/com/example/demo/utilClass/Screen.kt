package com.example.demo.utilClass

/**
 * Class to declare all screens
 */
sealed class Screen(val route: String) {
    object SplashScreen : Screen(ScreenName.SPLASH.name)
    object LoginScreen : Screen(ScreenName.LOGIN.name)
    object DetailsScreen : Screen(ScreenName.DETAILS.name)
    object PlantScreen : Screen(ScreenName.PLANT.name)
    object FlowDemoScreen : Screen(ScreenName.FlowDemo.name)

}

enum class ScreenName {
    SPLASH,
    LOGIN,
    DETAILS,
    PLANT,
    FlowDemo
}