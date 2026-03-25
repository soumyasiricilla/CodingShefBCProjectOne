package com.example.codingshefbcprojectone.screens

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.background

import androidx.compose.foundation.lazy.items
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.text.style.*
import androidx.compose.ui.text.font.*
import androidx.compose.foundation.*
import com.example.codingshefbcprojectone.CategorySection
import com.example.codingshefbcprojectone.QuoteSection
import androidx.navigation.NavController
import androidx.navigation.ui.NavigationUiSaveStateControl
import com.example.codingshefbcprojectone.CategoryRow
import com.example.codingshefbcprojectone.QuoteCard
import com.example.codingshefbcprojectone.getQuotes
import androidx.compose.runtime.*
import com.example.codingshefbcprojectone.Quote






@Composable
fun SearchScreen(savedQuotes: List<Quote> = emptyList(), onToggleSave: (Quote) -> Unit = {}) {
//    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
//        Text("Search Screen")
//    }

    var selectedCategory by remember { mutableStateOf("All") }

    val allQuotes = getQuotes()

    // ✅ Filter logic
    val filteredQuotes = if (selectedCategory == "All") {
        allQuotes
    } else {
        allQuotes.filter { it.category == selectedCategory }
    }


//    Scaffold(
//        bottomBar = { BottomNavBar() }
//    ) { padding ->
         Column(
            modifier = Modifier
                .fillMaxSize()
                //.padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Categories",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

             CategoryRow(
                 selectedCategory = selectedCategory,
                 onCategorySelected = { selectedCategory = it }
             )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(filteredQuotes) { quote ->
                    QuoteCard(
                        quote = quote,
                        isSaved = savedQuotes.contains(quote),
                        onToggleSave = { onToggleSave(quote) }
                    )
                }

            }
        }


}

