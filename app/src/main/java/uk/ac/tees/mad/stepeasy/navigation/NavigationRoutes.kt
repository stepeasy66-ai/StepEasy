package uk.ac.tees.mad.stepeasy.navigation

sealed class NavigationRoutes(val route : String ,) {
    object Home : NavigationRoutes( "StepEasy")
    object Login : NavigationRoutes( "Login")
    object History : NavigationRoutes( "Weekly History")
}