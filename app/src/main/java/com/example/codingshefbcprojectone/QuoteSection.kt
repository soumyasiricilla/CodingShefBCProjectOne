package com.example.codingshefbcprojectone

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.background



@Composable
fun QuoteSection() {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {

        QuoteCard(
            text = "Never forget those that helped before you even had to ask",
            color = Brush.linearGradient(
                listOf(Color(0xFF3F51B5), Color(0xFF5C6BC0))
            )
        )

        QuoteCard(
            text = "The price of greatness is responsibility",
            color = Brush.linearGradient(
                listOf(Color(0xFF37474F), Color(0xFF546E7A))
            )
        )
    }
}

@Composable
fun QuoteCard(text: String, color: Brush) {
    Box(
        modifier = Modifier
            .width(180.dp)
            .height(200.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(color)
            .padding(16.dp)
    ) {

        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxSize()
        ) {

            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Share, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.Default.FavoriteBorder, contentDescription = null, tint = Color.White)
            }

            Column {
                Text(
                    text = text,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "- ig-glossy_minds",
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
            }
        }
    }
}