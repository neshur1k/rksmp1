package com.example.angatkinmirea.data.repository

import com.example.angatkinmirea.data.model.Article

class ArticleRepository {

    fun getArticles(): List<Article> {
        return listOf(
            Article(1, "Mindfulness basics", "Learn how to stay present..."),
            Article(2, "Anxiety relief", "Breathing techniques..."),
            Article(3, "Meditation guide", "Step by step meditation...")
        )
    }
}