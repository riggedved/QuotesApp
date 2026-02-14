package com.example.quotesapp.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import com.example.quotesapp.models.Quote


@Composable
fun quotesList(data :Array<Quote>, onClick: ()-> Unit)
{
    LazyColumn( content = {
        items(data){
            quotesListItem(quote = it)
            {
                onClick()
            }
        }
    })
}

