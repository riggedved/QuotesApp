package com.example.quotesapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.quotesapp.models.Quote

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun quotesListScreen(data: Array<Quote>, onClick: (quote: Quote) -> Unit) {

    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF0E0E0E),
                            Color.Transparent
                        )
                    )
                )
        ) {
            Text(
                text = "Lines That Stayed",
                style = MaterialTheme.typography.headlineMedium,
                color = Color(0xFFF2F2F2),
                modifier = Modifier
                    .statusBarsPadding()
                    .align(Alignment.CenterStart)
                    .padding(start = 24.dp)

            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 100.dp)
        ) {
            quotesList(data, onClick)
        }
    }

}
