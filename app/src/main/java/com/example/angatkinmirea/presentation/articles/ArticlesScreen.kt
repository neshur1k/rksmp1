package com.example.angatkinmirea.presentation.articles

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ArticlesScreen(
    viewModel: ArticlesViewModel = ArticlesViewModel()
) {

    val articles = viewModel.articles

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text("Articles", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(articles) { article ->
                ArticleItem(article)
            }
        }
    }
}