package com.bcit.assignmentconradc.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.bcit.assignmentconradc.routes.Screen

@Composable
fun MHNavBar(navController: NavController){

    data class NavItem(val icon: ImageVector, val route:String)

    val navItems = listOf(
        NavItem(Icons.Rounded.Home, Screen.MainPage.route),
        NavItem(Icons.Rounded.Info, Screen.About.route)
    )

    NavigationBar(containerColor = Color(red = 142, green = 118, blue = 77)) {

        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        navItems.forEach {
            NavigationBarItem(
                selected = currentRoute == it.route,
                onClick = { navController.navigate(it.route) },
                icon = {
                    Icon(
                        it.icon,
                        contentDescription = null
                    )
                })
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MHTopNavBar(navController: NavController){
    TopAppBar(
        title = { Text("Monster Hunter World") },
//        colors = colors,
        actions = {
            IconButton(onClick = {
                navController.navigate(Screen.MainPage.route)
            }) {
                Icon(imageVector = Icons.Rounded.Home, contentDescription = null)
            }
        }
    )
}

