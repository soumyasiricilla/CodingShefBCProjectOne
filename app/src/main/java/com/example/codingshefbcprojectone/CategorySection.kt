package com.example.codingshefbcprojectone

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.background
import androidx.compose.material.icons.outlined.KeyboardArrowUp
import androidx.compose.ui.Alignment



@Composable
fun CategorySection() {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {

        CategoryItem("Life", Icons.Default.Favorite, Color(0xFFE3F2FD))
        CategoryItem("Motivation", Icons.Default.Star, Color(0xFFFFF3E0))
        CategoryItem("Success", Icons.Outlined.KeyboardArrowUp, Color(0xFFE8F5E9))
        CategoryItem("Wisdom", Icons.Default.Info, Color(0xFFF3E5F5))
    }
}

@Composable
fun CategoryItem(title: String, icon: ImageVector, bgColor: Color) {
    Column(
        modifier = Modifier
            .width(90.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(bgColor)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, contentDescription = null)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = title, fontSize = 12.sp)
    }
}