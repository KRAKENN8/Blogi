package com.example.blogi

import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.blogi.core.navigation.AppNavGraph
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.blogi.ui.theme.BlogiTheme
import androidx.compose.runtime.remember
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.blogi.feature_navbar.logic.BottomBarNavigator
import com.example.blogi.feature_navbar.ui.AppBottomBar
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.blogi.core.settings.ThemePreferences
import com.example.blogi.feature_blog.logic.BlogViewModel
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity: ComponentActivity() {
    override fun onCreate(savedInstanceStateState: Bundle?) {
        super.onCreate(savedInstanceStateState)
        enableEdgeToEdge()
        setContent {
            //var darkTheme by rememberSaveable() {mutableStateOf(false)}
            val context = LocalContext.current
            val themePrefs = remember { ThemePreferences(context) }
            val darkTheme by themePrefs.darkModeFlow.collectAsState(initial = false)
            BlogiTheme(
                darkTheme = darkTheme,
                dynamicColor = false
            ) {AppEntry(
                darkTheme = darkTheme,
                onDarkThemeChange = {enabled ->
                    lifecycleScope.launch {
                        themePrefs.setDarkMode(enabled)
                    }
                }
                )
        }
    }
}

@Composable
fun AppEntry(
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit
) {

    val navController = rememberNavController()

    val navigator = remember(navController) {
        BottomBarNavigator(navController)
    }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val blogViewModel : BlogViewModel = viewModel()

    Scaffold(
        bottomBar = {
            AppBottomBar(
                currentRoute = currentRoute,
                onHomeClick = { navigator.goHome() },
                onCreateClick = { navigator.goCreate() },
                onProfileClick = { navigator.goProfile() }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding)
        ) {
            AppNavGraph(navController = navController,
                darkTheme = darkTheme,
                onDarkThemeChange = onDarkThemeChange,
                blogViewModel = blogViewModel
            )
            }
        }
    }
}

//@Composable
//fun SimpleBottomBar(
//    onHomeClick: () -> Unit,
//    onCreateClick: () -> Unit,
//    onProfileClick: () -> Unit,
//) {}
//
//@Composable
//fun AppEntry {
//    val navController = rememberNavController()
//
//    Scaffold(
//        bottomBar = {
//            SimpleBottomBar(
//                onHomeClick = {
//                    navController.navigate(AppDestinations.HOME) {
//                        launchSingleTop=true
//                    }
//                },
//                onCreateClick = {
//                    navController.navigate(AppDestinations.CREATE) {
//                        launchSingleTop=true
//                    }
//                },
//                onProfileClick = {
//                    navController.navigate(AppDestinations.PROFILE) {
//                        launchSingleTop = true
//                    }
//                }
//            )
//        }
//    ) { innerPadding ->
//        Box(modifier = Modifier.padding(innerPadding)) {
//            AppNavGraph(navController = navController)
//        }
//    }
//}