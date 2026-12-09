package uk.ac.tees.mad.stepeasy.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import uk.ac.tees.mad.stepeasy.ui.home.HomeScreen
import uk.ac.tees.mad.stepeasy.ui.setting.SettingScreen
import uk.ac.tees.mad.stepeasy.ui.signin.LoginScreen
import uk.ac.tees.mad.stepeasy.ui.signup.SignUpScreen
import uk.ac.tees.mad.stepeasy.ui.splash.SplashScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigationHost(
    navController: NavHostController
) {

    val currentRoute =
        navController.currentBackStackEntryAsState().value?.destination?.route

    val showBars = currentRoute in listOf(
        NavigationRoutes.Home.route,
        NavigationRoutes.History.route ,
        NavigationRoutes.Setting.route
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
                    navigationIcon = {
                        if(currentRoute == NavigationRoutes.Setting.route){
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                modifier = Modifier
                                    .padding(end = 16.dp)
                                    .clickable {
                                        navController.popBackStack()
                                    }
                            )
                        }
                    },
                    actions = {
                        if(currentRoute == NavigationRoutes.Home.route){
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Settings",
                                modifier = Modifier
                                    .padding(end = 16.dp)
                                    .clickable {
                                        navController.navigate(NavigationRoutes.Setting.route)
                                    }
                            )
                        }
                    }
                )
            }
        },
        bottomBar = {
            if (showBottomBar) {
                BottomBar(navController)
            }
        }
    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = NavigationRoutes.Splash.route,
            modifier = Modifier.padding(padding)
        ) {

            composable(NavigationRoutes.Splash.route) {
                SplashScreen(
                    onNavigateLogin = {
                        navController.navigate(NavigationRoutes.Login.route) {
                            popUpTo(NavigationRoutes.Splash.route) { inclusive = true }
                        }
                    },
                    onNavigateHome = {
                        navController.navigate(NavigationRoutes.Home.route) {
                            popUpTo(NavigationRoutes.Splash.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(NavigationRoutes.Login.route) {
                LoginScreen(
                    navigateToHome = {
                        navController.navigate(NavigationRoutes.Home.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                    navigateToSignUp = {
                        navController.navigate(NavigationRoutes.Signup.route)
                    }
                )
            }

            composable(NavigationRoutes.Signup.route) {
                SignUpScreen(
                    navigateToHome = {
                        navController.navigate(NavigationRoutes.Home.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                    navigateToSignIn = {
                        navController.popBackStack()
                    }
                )
            }

            composable(NavigationRoutes.Home.route) {
                HomeScreen()
            }

            composable(NavigationRoutes.History.route) {

            }

            composable(NavigationRoutes.Setting.route){
                SettingScreen(
                    onNavigateToLogin = {
                        navController.navigate(NavigationRoutes.Login.route){
                            popUpTo(0){
                                inclusive = true
                            }
                        }
                    }
                )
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