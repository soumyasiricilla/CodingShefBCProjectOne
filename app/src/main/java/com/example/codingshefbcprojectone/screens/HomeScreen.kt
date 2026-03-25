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


@Composable
fun HomeScreen(onNavigateToSearch: () -> Unit = {}) {
//    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
//        Text("Home Screen")
//    }
    LazyColumn (

        modifier = Modifier
        .fillMaxSize()
       // .padding(padding)
        .padding(16.dp)
       // .verticalScroll(rememberScrollState())

    )

    {
        // Single item (header)
        item {
            Column {
            Text(
                text = "Explore",
                style = MaterialTheme.typography.headlineMedium
            )
                Spacer(modifier = Modifier.height(12.dp))
        }
        }

        item {
            Text(
                text = "Awesome quotes from our community",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color.Black.copy(alpha = 0.5f)
                )
            )
            Spacer(modifier = Modifier.height(20.dp))
        }

        item {
            BannerCard()
            Spacer(modifier = Modifier.height(20.dp))
        }

        item {
            SectionHeader("Latest Quotes", onViewAllClick = onNavigateToSearch)
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            QuoteSection()
            Spacer(modifier = Modifier.height(20.dp))
        }

        item {
            SectionHeader("Catergories", onViewAllClick = onNavigateToSearch)
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            CategorySection()
            Spacer(modifier = Modifier.height(12.dp))
        }


    }
}


@Composable
fun BannerCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFFFC107)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "BELIEVE IN\nYOURSELF",
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 22.sp,
            color = Color.Black
        )
    }
}

/*Section Header*/

//@Composable
//fun SectionHeader(title: String) {
//    Row(
//        modifier = Modifier.fillMaxWidth(),
//        horizontalArrangement = Arrangement.SpaceBetween
//    ) {
//        Text(
//            text = title,
//            fontWeight = FontWeight.Bold,
//            fontSize = 18.sp
//        )
//
//        Text(
//            text = "View All",
//            color = Color(0xFF3F51B5)
//        )
//    }
//}
@Composable
//fun SectionHeader(
//    title: String,
//    navController: NavController
//)
fun SectionHeader(title: String, onViewAllClick: () -> Unit = {}) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        Text(
            text = "View All",
            color = Color(0xFF3F51B5),
            modifier = Modifier.clickable { onViewAllClick() }
        )
    }
}