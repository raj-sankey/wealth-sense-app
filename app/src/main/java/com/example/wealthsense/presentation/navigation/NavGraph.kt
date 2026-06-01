package com.example.wealthsense.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.example.wealthsense.presentation.screens.auth.AuthState
import com.example.wealthsense.presentation.screens.auth.AuthViewModel
import com.example.wealthsense.presentation.screens.auth.LoginScreen
import com.example.wealthsense.presentation.screens.auth.RegisterScreen
import com.example.wealthsense.presentation.screens.auth.ForgotPasswordScreen
import com.example.wealthsense.presentation.screens.dashboard.DashboardScreen
import com.example.wealthsense.presentation.screens.transactions.TransactionsScreen
import com.example.wealthsense.presentation.screens.analytics.AnalyticsScreen
import com.example.wealthsense.presentation.screens.profile.ProfileScreen
import com.example.wealthsense.presentation.screens.settings.SettingsScreen
import com.example.wealthsense.presentation.screens.settings.SoundSettingsScreen
import com.example.wealthsense.presentation.screens.settings.NotificationSettingsScreen
import com.example.wealthsense.presentation.screens.onboarding.OnboardingScreen

import com.example.wealthsense.presentation.screens.settings.SettingsViewModel

@Composable
fun RootNavGraph(
    authViewModel: AuthViewModel = hiltViewModel(),
    settingsViewModel: SettingsViewModel = hiltViewModel()
){
    val navController = rememberNavController()
    val authState by authViewModel.authState.collectAsStateWithLifecycle()

    NavHost(
        navController= navController,
        startDestination = "app_graph" // Changed from "auth_graph"
    ){
        // ... (existing navigation code)
        // ── AUTH STACK ───────────────────────────────
        navigation(
            startDestination = AuthRoutes.OnBoarding.route,
            route = "auth_graph"
        ) {
            // ... (keep onboarding, login, register, forgotpassword as they are)
            composable(AuthRoutes.OnBoarding.route) {
                OnboardingScreen(
                    onFinish = {
                        navController.navigate(AuthRoutes.Login.route) {
                            popUpTo(AuthRoutes.OnBoarding.route) { inclusive = true }
                        }
                    }
                )
            }

            composable (AuthRoutes.Login.route) {
                LoginScreen(
                    onNavigateToRegister = {
                        navController.navigate(AuthRoutes.Register.route)
                    },
                    onNavigateToForgotPassword = {
                        navController.navigate(AuthRoutes.ForgotPassword.route)
                    }
                )
            }
            composable(AuthRoutes.Register.route) {
                RegisterScreen(
                    onNavigateToLogin = { navController.popBackStack() }
                )
            }
            composable(AuthRoutes.ForgotPassword.route) {
                ForgotPasswordScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }

        // ── APP STACK ────────────────────────────────
        navigation(
            startDestination = AppRoutes.Dashboard.route,
            route = "app_graph"
        ) {
            composable(AppRoutes.Dashboard.route) {
                DashboardScreen(navController)
            }
            composable(AppRoutes.Transactions.route) {
                TransactionsScreen(navController)
            }
            composable(AppRoutes.Analytics.route) {
                AnalyticsScreen(navController)
            }
            composable(AppRoutes.Profile.route) {
                ProfileScreen(navController)
            }
            composable(AppRoutes.Settings.route) {
                SettingsScreen(navController)
            }
            composable(AppRoutes.SoundSettings.route) {
                SoundSettingsScreen(navController, viewModel = settingsViewModel)
            }
            composable(AppRoutes.NotificationSettings.route) {
                NotificationSettingsScreen(navController)
            }
        }

    }
    // Stack switcher — reacts to auth state automatically (Disabled for now)
    /*
    LaunchedEffect (authState) {
        when (authState) {
            is AuthState.Authenticate -> {
                navController.navigate("app_graph") {
                    popUpTo(0) { inclusive = true }
                }
            }
            is AuthState.Unauthenticate -> {
                navController.navigate("auth_graph") {
                    popUpTo(0) { inclusive = true }
                }
            }
            is AuthState.Loading -> Unit
        }
    }
    */
}
