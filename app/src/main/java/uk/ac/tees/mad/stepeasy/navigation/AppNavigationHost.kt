package uk.ac.tees.mad.stepeasy.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import uk.ac.tees.mad.stepeasy.ui.home.HomeScreen
import uk.ac.tees.mad.stepeasy.ui.setting.SettingScreen
import uk.ac.tees.mad.stepeasy.ui.signin.LoginScreen
import uk.ac.tees.mad.stepeasy.ui.signup.SignUpScreen
import uk.ac.tees.mad.stepeasy.ui.splash.SplashScreen

@Composable
fun AppNavigationHost(
    startDestination: String,
    navController: NavHostController,
    modifier: Modifier = Modifier
){

    NavHost(
        startDestination = startDestination,
        navController = navController,
        modifier = modifier
    ) {
        composable(route = NavigationRoutes.Splash.route) {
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

        composable(route = NavigationRoutes.Home.route) {
            HomeScreen(
                onNavigateToSettings = {
                    navController.navigate(NavigationRoutes.Setting.route)
                }
            )
        }

        composable(route = NavigationRoutes.Setting.route) {
            SettingScreen(
                onNavigateToLogin = {
                    navController.navigate(NavigationRoutes.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(route = NavigationRoutes.Login.route) {
            LoginScreen(
                navigateToHome = {
                    navController.navigate(NavigationRoutes.Home.route) {
                        popUpTo(NavigationRoutes.Login.route) { inclusive = true }
                    }
                },
                navigateToSignUp = {
                    navController.navigate(NavigationRoutes.Signup.route)
                }
            )
        }

        composable(route = NavigationRoutes.Signup.route) {
            SignUpScreen(
                navigateToHome = {
                    navController.navigate(NavigationRoutes.Home.route) {
                        popUpTo(NavigationRoutes.Signup.route) { inclusive = true }
                    }
                },
                navigateToSignIn = {
                    navController.navigate(NavigationRoutes.Login.route) {
                        popUpTo(NavigationRoutes.Signup.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
