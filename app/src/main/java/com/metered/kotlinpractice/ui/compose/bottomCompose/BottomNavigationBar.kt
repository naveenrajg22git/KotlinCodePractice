package com.metered.kotlinpractice.ui.compose.bottomCompose

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    NavigationBar {
        NavigationBarItem(
            selected = currentRoute == "home",
            onClick = {navController.navigate("home")},
            label = {Text(text = "Home")},
            icon = {Icon(Icons.Default.Home, contentDescription = "Home")}
        )
        NavigationBarItem(
            selected = currentRoute == "feedback",
            onClick = { navController.navigate("feedback") },
            icon = { Icon(Icons.Default.Share, contentDescription = "Feedback") },
            label = { Text("Feedback") }
        )
        NavigationBarItem(
            selected = currentRoute == "demo",
            onClick = { navController.navigate("demo") },
            icon = { Icon(Icons.Default.Delete, contentDescription = "Demo") },
            label = { Text("Column Row") }
        )
        NavigationBarItem(
            selected = currentRoute == "Profile",
            onClick = {navController.navigate("Profile")},
            label = {Text(text = "Profile Screen", textAlign = TextAlign.Center)},
            icon = {Icon(Icons.Default.Phone, contentDescription = "Profile")}
        )
        NavigationBarItem(
            selected = currentRoute == "settings",
            onClick = { navController.navigate("settings") },
            icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
            label = { Text("Settings") }
        )
    }

}