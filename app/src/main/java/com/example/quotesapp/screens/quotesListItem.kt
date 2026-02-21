package com.example.quotesapp.screens

import com.example.quotesapp.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.quotesapp.models.Quote



@Composable
fun quotesListItem(quote: Quote , onClick: (quote: Quote)-> Unit) {
    Card(elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
                .clickable{ onClick(quote) }
                .padding(8.dp))
    {
        Row(
            Modifier.padding(16.dp)
        )
        {
            Column {
                Spacer(modifier = Modifier.padding(top = 3.dp))
                Icon(
                    imageVector = Icons.Filled.FormatQuote,
                    contentDescription = "Quote",
                    tint = Color.White,
                    modifier = Modifier
                        .rotate(180f)
                        .background(Color.Black)
                )
            }
            Spacer(modifier = Modifier.padding(2.dp))
            Column(modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Top
                )
            {
                Text(
                    text = quote.text,
                    fontFamily = FontFamily(Font(R.font.playfair_regular)),
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.padding(3.dp))
                Box(
                    modifier = Modifier
                        .background(Color.Gray)
                        .height(1.dp)
                        .fillMaxWidth(.4f)
                )
                Text(
                    text = quote.author,
                    fontWeight = FontWeight.Thin,
                    modifier = Modifier.padding(top = 4.dp),
                    fontFamily = FontFamily(Font(R.font.playfair_regular)),
                    fontSize = 14.sp
                )
            }


        }
    }
}