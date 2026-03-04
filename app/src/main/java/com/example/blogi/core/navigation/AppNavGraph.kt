package com.example.blogi.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.blogi.feature_create.ui.CreateScreen
import com.example.blogi.feature_home.ui.HomeScreen
import com.example.blogi.feature_profile.ui.ProfileScreen
import com.example.blogi.feature_blog.logic.BlogViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    blogViewModel: BlogViewModel
) {
    NavHost(
        navController = navController,
        startDestination = AppDestinations.HOME
    ) {
        composable(AppDestinations.HOME) {
            HomeScreen(
                posts = blogViewModel.posts,
                onPostClick = { postId ->
                    navController.navigate(route = "")
                }
            )
        }
        composable(AppDestinations.CREATE) {
            CreateScreen(
                onSavePost = { title, content ->
                    blogViewModel.addpost(title, content)
                    navController.navigate(AppDestinations.HOME) {
                        launchSingleTop = true
                    }
                }
            ) }
        composable(AppDestinations.PROFILE) {
            ProfileScreen(
                darkTheme= darkTheme,
                onDarkThemeChange
        ) }
    }
}