package com.example.newskmp.domain

import com.example.newskmp.domain.entity.Article
import com.example.newskmp.domain.entity.NewsSource

interface NewsRepository {
    suspend fun getNews(): List<NewsSource>

    suspend fun getTopHeadLines(
        country: String = "us"
    ): List<Article>

    suspend fun searchArticles(
        query: String
    ): List<Article>
}