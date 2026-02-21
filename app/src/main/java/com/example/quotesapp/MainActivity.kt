package com.example.quotesapp

import android.R.attr.onClick
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draganddrop.DragAndDropTargetModifierNode
import com.example.quotesapp.screens.expandedQuote
import com.example.quotesapp.screens.quotesList
import com.example.quotesapp.screens.quotesListScreen
import com.example.quotesapp.ui.DataManager
import com.example.quotesapp.ui.DataManager.data
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        CoroutineScope(Dispatchers.IO).launch {
            DataManager.loadAssetsFronFile(applicationContext)
        }

        setContent {
            App()
        }
    }

    @Composable
    fun App()
    {
        if(DataManager.isDataLoaded.value)
        {
            if(DataManager.currentPage.value == Pages.LISTING)
            quotesListScreen(data = DataManager.data)
            {
                DataManager.switchPages(it)
            }
            else DataManager.currentQuote?.let { expandedQuote(quote = it) }


        }
        else
        {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize(1f)
            )
            {
                Text(
                    text = "Loading...",
                    style = MaterialTheme.typography.headlineSmall
                )
            }

        }
    }

}

enum class Pages
{
    LISTING,
    DETAIL
}



