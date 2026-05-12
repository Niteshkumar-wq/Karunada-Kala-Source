package com.karunadakala.source.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector, val iconOutlined: ImageVector) {
    object Home : Screen("home", "Home", Icons.Filled.Home, Icons.Outlined.Home)
    object Map : Screen("map", "Map", Icons.Filled.Map, Icons.Outlined.Map)
    object Events : Screen("events", "Events", Icons.Filled.Event, Icons.Outlined.Event)
    object Profile : Screen("profile", "Profile", Icons.Filled.Person, Icons.Outlined.Person)
    object ArtFormDetail : Screen("art_form/{artFormId}", "Art Form", Icons.Filled.Palette, Icons.Outlined.Palette) {
        fun createRoute(artFormId: String) = "art_form/$artFormId"
    }
    object ArtisanDetail : Screen("artisan/{artisanId}", "Artisan", Icons.Filled.Person, Icons.Outlined.Person) {
        fun createRoute(artisanId: String) = "artisan/$artisanId"
    }
    object WorkshopSignUp : Screen("workshop_signup", "Workshop", Icons.Filled.School, Icons.Outlined.School)
    object ChatBot : Screen("chatbot", "AI Chat", Icons.Filled.Chat, Icons.Outlined.Chat)
    object SubmitEvent : Screen("submit_event", "Submit Event", Icons.Filled.Add, Icons.Outlined.Add)
}

val bottomNavItems = listOf(Screen.Home, Screen.Map, Screen.Events, Screen.Profile)
