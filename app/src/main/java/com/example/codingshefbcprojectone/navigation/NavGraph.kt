package com.example.codingshefbcprojectone.navigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController
import com.example.codingshefbcprojectone.screens.*

@Composable
fun NavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Home.route,
                modifier = modifier
    ) {
        composable(BottomNavItem.Home.route) {
            HomeScreen(onNavigateToSearch = {
                navController.navigate(BottomNavItem.Search.route)
            })
        }
        composable(BottomNavItem.Search.route) { SearchScreen() }
        composable(BottomNavItem.Saved.route) { SavedScreen() }
    }
}