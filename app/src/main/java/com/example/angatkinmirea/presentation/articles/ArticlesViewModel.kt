package com.example.angatkinmirea.presentation.articles

import androidx.lifecycle.ViewModel
import com.example.angatkinmirea.data.model.Article
import com.example.angatkinmirea.data.repository.ArticleRepository

class ArticlesViewModel : ViewModel() {

    private val repository = ArticleRepository()

    val articles: List<Article> = repository.getArticles()
}