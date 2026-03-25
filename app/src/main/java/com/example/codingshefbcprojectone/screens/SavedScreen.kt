package com.example.codingshefbcprojectone.screens

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.unit.dp
import com.example.codingshefbcprojectone.Quote
import com.example.codingshefbcprojectone.QuoteCard

@Composable
fun SavedScreen(savedQuotes: List<Quote> = emptyList(), onToggleSave: (Quote) -> Unit = {}) {
    if (savedQuotes.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No saved quotes yet.")
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(savedQuotes) { quote ->
                QuoteCard(
                    quote = quote,
                    isSaved = true,
                    onToggleSave = { onToggleSave(quote) }
                )
            }
        }
    }
}