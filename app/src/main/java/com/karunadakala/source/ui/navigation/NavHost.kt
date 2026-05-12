package com.karunadakala.source.ui.navigation

import androidx.compose.animation.*
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.karunadakala.source.ui.screens.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KarunadaKalaNavHost() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val showBottomBar = bottomNavItems.any { screen ->
        currentDestination?.hierarchy?.any { it.route == screen.route } == true
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 4.dp
                ) {
                    bottomNavItems.forEach { screen ->
                        val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) screen.icon else screen.iconOutlined,
                                    contentDescription = screen.title
                                )
                            },
                            label = { Text(screen.title) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onArtFormClick = { artFormId ->
                        navController.navigate(Screen.ArtFormDetail.createRoute(artFormId))
                    },
                    onWorkshopClick = { navController.navigate(Screen.WorkshopSignUp.route) },
                    onChatBotClick = { navController.navigate(Screen.ChatBot.route) }
                )
            }
            composable(Screen.Map.route) {
                ArtisanMapScreen(
                    onArtisanClick = { artisanId ->
                        navController.navigate(Screen.ArtisanDetail.createRoute(artisanId))
                    }
                )
            }
            composable(Screen.Events.route) {
                EventFeedScreen(
                    onSubmitEvent = { navController.navigate(Screen.SubmitEvent.route) }
                )
            }
            composable(Screen.Profile.route) {
                ProfileScreen(
                    onWorkshopClick = { navController.navigate(Screen.WorkshopSignUp.route) },
                    onChatBotClick = { navController.navigate(Screen.ChatBot.route) }
                )
            }
            composable(
                route = Screen.ArtFormDetail.route,
                arguments = listOf(navArgument("artFormId") { type = NavType.StringType })
            ) { backStackEntry ->
                val artFormId = backStackEntry.arguments?.getString("artFormId") ?: ""
                ArtFormDetailScreen(
                    artFormId = artFormId,
                    onArtisanClick = { artisanId ->
                        navController.navigate(Screen.ArtisanDetail.createRoute(artisanId))
                    },
                    onBack = { navController.popBackStack() }
                )
            }
            composable(
                route = Screen.ArtisanDetail.route,
                arguments = listOf(navArgument("artisanId") { type = NavType.StringType })
            ) { backStackEntry ->
                val artisanId = backStackEntry.arguments?.getString("artisanId") ?: ""
                ArtisanDetailScreen(
                    artisanId = artisanId,
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.WorkshopSignUp.route) {
                WorkshopSignUpScreen(onBack = { navController.popBackStack() })
            }
            composable(Screen.ChatBot.route) {
                ChatBotScreen(onBack = { navController.popBackStack() })
            }
            composable(Screen.SubmitEvent.route) {
                SubmitEventScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
