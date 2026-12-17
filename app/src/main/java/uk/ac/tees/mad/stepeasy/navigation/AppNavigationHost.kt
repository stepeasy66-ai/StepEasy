package uk.ac.tees.mad.stepeasy.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import uk.ac.tees.mad.stepeasy.ui.home.HomeScreen
import uk.ac.tees.mad.stepeasy.ui.signin.LoginScreen
import uk.ac.tees.mad.stepeasy.ui.weekly_history.HistoryScreen
import uk.ac.tees.mad.StepEasyApplication

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigationHost(
    navController: NavHostController
) {

    val currentRoute =
        navController.currentBackStackEntryAsState().value?.destination?.route

    val showBars = currentRoute in listOf(
        NavigationRoutes.Home.route,
        NavigationRoutes.History.route
    )

    val showBottomBar = currentRoute in listOf(
        NavigationRoutes.Home.route,
        NavigationRoutes.History.route ,
    )

    Scaffold(
        topBar = {
            if (showBars) {
                TopAppBar(
                    title = { Text(text = currentRoute?:"") } ,
                )
            }
        },
        bottomBar = {
            if (showBottomBar) {
                BottomBar(navController)
            }
        }
    ) { padding ->

        val startDestination = if (
            StepEasyApplication.appModule.preferenceManager.isUserLoggedIn()
        ) {
            NavigationRoutes.Home.route
        } else {
            NavigationRoutes.Login.route
        }

        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(padding)
        ) {

            composable(NavigationRoutes.Login.route) {
                LoginScreen(
                    navigateToHome = {
                        navController.navigate(NavigationRoutes.Home.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                )
            }

            composable(NavigationRoutes.Home.route) {
                HomeScreen(
                    onNavigateToLogin = {
                        navController.navigate(NavigationRoutes.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }

            composable(NavigationRoutes.History.route) {
                HistoryScreen()
            }

        }
    }
}

@Composable
fun BottomBar(navController: NavHostController) {

    val currentRoute =
        navController.currentBackStackEntryAsState().value?.destination?.route

    NavigationBar{

        NavigationBarItem(
            selected = currentRoute == NavigationRoutes.Home.route,
            onClick = {
                navController.navigate(NavigationRoutes.Home.route) {
                    popUpTo(NavigationRoutes.Home.route)
                    launchSingleTop = true
                }
            },
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") }
        )

        NavigationBarItem(
            selected = currentRoute == NavigationRoutes.History.route,
            onClick = {
                navController.navigate(NavigationRoutes.History.route) {
                    popUpTo(NavigationRoutes.Home.route)
                    launchSingleTop = true
                }
            },
            icon = { Icon(Icons.Default.List, contentDescription = "History") }
        )
    }
}