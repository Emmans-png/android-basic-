package com.bradox.trial.ui.screens.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.bradox.trial.ui.screens.authentication.forgotpassword.ForgotScreen
import com.bradox.trial.ui.screens.authentication.login.LoginScreen
import com.bradox.trial.ui.screens.authentication.signup.SignupScreen
import com.bradox.trial.ui.screens.onboarding.onboardingScreen

@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = ROUTES.onboarding.name,
        modifier = modifier
    ) {
        composable(ROUTES.onboarding.name) {
            onboardingScreen(navController, modifier)
        }
        composable(ROUTES.login.name) {
            LoginScreen(
                navController = navController,
                onSignupClick = { navController.navigate(ROUTES.signup.name) },
                modifier = modifier
            )
        }
        composable(ROUTES.forgotpassword.name) {
            ForgotScreen(navController, modifier)
        }
        composable(ROUTES.signup.name) {
            SignupScreen(navController, modifier)
        }
    }
}
