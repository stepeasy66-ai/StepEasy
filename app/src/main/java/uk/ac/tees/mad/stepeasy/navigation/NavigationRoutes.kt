package uk.ac.tees.mad.stepeasy.navigation

sealed class NavigationRoutes(val route : String ,) {
    object Home : NavigationRoutes( "StepEasy")
    object Splash : NavigationRoutes( "Splash")
    object Login : NavigationRoutes( "Login")
    object Signup : NavigationRoutes( "SignUp")
    object Setting : NavigationRoutes("Settings")
    object History : NavigationRoutes( "Weekly History")
}