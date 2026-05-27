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

@Composable
fun RootNavGraph(
    authViewModel: AuthViewModel = hiltViewModel(),
){
    val navController = rememberNavController()
    val authState by authViewModel.authState.collectAsStateWithLifecycle()

    NavHost(
        navController= navController,
        startDestination = "auth_graph"
    ){
        // ── AUTH STACK ───────────────────────────────
        navigation(
            startDestination = AuthRoutes.Login.route,
            route = "auth_graph"
        ) {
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
                DashboardScreen()
            }
        }

    }
    // Stack switcher — reacts to auth state automatically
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
}
