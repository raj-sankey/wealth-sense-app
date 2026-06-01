package com.example.wealthsense.presentation.navigation

sealed class AuthRoutes(val route: String){
    object OnBoarding : AuthRoutes("onboarding")
    object Login : AuthRoutes("login")
    object Register : AuthRoutes("register")
    object ForgotPassword : AuthRoutes("forgot_password")
}

sealed class AppRoutes(val route: String) {
    object Dashboard : AppRoutes("dashboard")
    object Transactions : AppRoutes("transactions")
    object Analytics : AppRoutes("analytics")
    object Profile : AppRoutes("profile")
    object Settings : AppRoutes("settings")
    object SoundSettings : AppRoutes("sound_settings")
    object NotificationSettings : AppRoutes("notification_settings")
}