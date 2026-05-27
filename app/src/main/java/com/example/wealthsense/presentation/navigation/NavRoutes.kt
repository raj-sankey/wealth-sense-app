package com.example.wealthsense.presentation.navigation

sealed class AuthRoutes(val route: String){
    object Login : AuthRoutes("login")
    object Register : AuthRoutes("register")
    object ForgotPassword : AuthRoutes("forgot_password")
}

sealed class AppRoutes(val route: String) {
    object Dashboard : AppRoutes("dashboard")
//    object Transactions : AppRoutes("transactions")
//    object Analytics : AppRoutes("analytics")
//    object Budget : AppRoutes("budget")
//    object Profile : AppRoutes("profile")
//    object AddExpense : AppRoutes("add_expense")
//    object EditExpense : AppRoutes("edit_expense/{expenseId}") {
//        fun createRoute(expenseId: Int) = "edit_expense/$expenseId"
//    }
}