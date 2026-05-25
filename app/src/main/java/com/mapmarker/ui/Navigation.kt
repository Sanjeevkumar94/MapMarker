package com.mapmarker.ui

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.List
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.mapmarker.R

sealed class Screen(val route: String) {
    object Map : Screen("map")
    object MarkerList : Screen("marker_list")
    object Login : Screen("login")
}

data class BottomNavItem(
    val label: String,
    val route: String,
    @DrawableRes val selectedIcon: Int,
    @DrawableRes val unselectedIcon: Int
)

val bottomNavItems = listOf(
    BottomNavItem(
        label = "Map",
        route = Screen.Map.route,
        selectedIcon =  R.drawable.baseline_map_24,
        unselectedIcon = R.drawable.baseline_map_24
    ),
    BottomNavItem(
        label = "List",
        route = Screen.MarkerList.route,
        selectedIcon =  R.drawable.baseline_format_list_bulleted_24,
        unselectedIcon =  R.drawable.baseline_format_list_bulleted_24
    ),
    BottomNavItem(
        label = "Login",
        route = Screen.Login.route,
        selectedIcon =  R.drawable.baseline_login_24,
        unselectedIcon = R.drawable.baseline_login_24
    )
)
