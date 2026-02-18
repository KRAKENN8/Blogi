package com.example.blogi.feature_navbar.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.NavigationBar
import androidx.compose.runtime.Composable
import androidx.compose.material3.NavigationBarItem
import com.example.blogi.core.navigation.AppDestinations
import androidx.compose.material3.Text
import androidx.compose.material3.Icon

@Composable
fun AppBottomBar(
    currentRoute: String?,
    onHomeClick: () -> Unit,
    onCreateClick: () -> Unit,
    onProfileClick: () -> Unit,
) {
    NavigationBar() {
        NavigationBarItem(
            selected = currentRoute == AppDestinations.HOME,
            onClick = onHomeClick,
            icon = {Icon(Icons.Filled.Home, contentDescription = "Home")},
            label = {Text("Home")}
        )
        NavigationBarItem(
            selected = currentRoute == AppDestinations.CREATE,
            onClick = onCreateClick,
            icon = {Icon(Icons.Filled.AddCircle, contentDescription = "Create")},
            label = {Text("Create")}
        )
        NavigationBarItem(
            selected = currentRoute == AppDestinations.PROFILE,
            onClick = onProfileClick,
            icon = {Icon(Icons.Filled.Person, contentDescription = "Profile")},
            label = {Text("Profile")}
        )
    }
}