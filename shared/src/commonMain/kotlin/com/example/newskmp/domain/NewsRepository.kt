package com.example.newskmp.domain

import com.example.newskmp.domain.entity.Article
import com.example.newskmp.domain.entity.NewsSource

interface NewsRepository {
    suspend fun getNews(): List<NewsSource>

    suspend fun getTopHeadLines(
        country: String = "us",
        category: String? = null,
        page: Int = 1,
        pageSize: Int = 20
    ): List<Article>

    suspend fun searchArticles(
        query: String,
        page: Int = -1,
        pageSize: Int = 20
    ): List<Article>
}