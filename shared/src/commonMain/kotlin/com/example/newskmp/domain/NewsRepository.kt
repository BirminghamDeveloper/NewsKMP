package com.example.newskmp.domain

import com.example.newskmp.domain.entity.Article
import com.example.newskmp.domain.entity.NewsSource

interface NewsRepository {
    suspend fun getNewsSources(): List<NewsSource>

    suspend fun getTopHeadLines(
        country: String = "us",
        page: Int = 1,
        pageSize: Int = 20
    ): List<Article>

    suspend fun searchArticles(
        query: String
    ): List<Article>
}