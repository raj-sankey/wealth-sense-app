package com.example.wealthsense.presentation.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.ui.unit.dp
import com.example.wealthsense.presentation.common.theme.Neutral800
import com.example.wealthsense.presentation.common.theme.Primary500
import com.example.wealthsense.presentation.common.theme.Neutral200
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState

// In your navigation package (e.g., BottomBarScreen.kt)
sealed class BottomBarScreen(
    val route: String,
    val title: String,
    val icon: ImageVector
)
{
    object Home : BottomBarScreen(
        route = AppRoutes.Dashboard.route,
        title = "Home",
        icon = Icons.Default.Home
    )
    object Transactions : BottomBarScreen(
        route = AppRoutes.Transactions.route,
        title = "Transactions",
        icon = Icons.AutoMirrored.Filled.ReceiptLong
    )
    object Analytics : BottomBarScreen(
        route = AppRoutes.Analytics.route,
        title = "Analytics",
        icon = Icons.Default.BarChart
    )
    object Profile : BottomBarScreen(
        route = AppRoutes.Profile.route,
        title = "Profile",
        icon = Icons.Default.Person
    )
}


@Composable
fun BottomTabBar(
    navController: NavHostController,
) {
    val screens = listOf(
        BottomBarScreen.Home,
        BottomBarScreen.Transactions,
        BottomBarScreen.Analytics,
        BottomBarScreen.Profile,
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(
        containerColor = Neutral800,
        tonalElevation = 0.dp
    ) {
        screens.forEach { screen ->
            val selected = currentRoute == screen.route
            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = screen.title
                    )
                },
                label = {
                    Text(
                        text = screen.title,
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Neutral800,
                    selectedTextColor = Primary500,
                    unselectedIconColor = Neutral200,
                    unselectedTextColor = Neutral200,
                    indicatorColor = Primary500
                )
            )
        }
    }



}









