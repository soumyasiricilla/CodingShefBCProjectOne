package com.example.codingshefbcprojectone.navigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController
import com.example.codingshefbcprojectone.screens.*
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateListOf
import com.example.codingshefbcprojectone.Quote

@Composable
fun NavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    val savedQuotes = remember { mutableStateListOf<Quote>() }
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
        composable(BottomNavItem.Search.route) {
            SearchScreen(savedQuotes = savedQuotes, onToggleSave = { quote ->
                if (savedQuotes.contains(quote)) savedQuotes.remove(quote)
                else savedQuotes.add(quote)
            })
        }
        composable(BottomNavItem.Saved.route) {
            SavedScreen(savedQuotes = savedQuotes, onToggleSave = { quote ->
                if (savedQuotes.contains(quote)) savedQuotes.remove(quote)
                else savedQuotes.add(quote)
            })
        }
    }
}