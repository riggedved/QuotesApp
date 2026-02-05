package com.example.quotesapp.screens

import androidx.compose.foundation.layout.Row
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



@Preview
@Composable
fun QuotesList() {
    Card(elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
                .padding(8.dp))
    {
        Row(
            Modifier.padding(16.dp)
        )
        {
            Icon(
                imageVector = Icons.Filled.FormatQuote,
                contentDescription = "Quote"
            )

        }
    }
}