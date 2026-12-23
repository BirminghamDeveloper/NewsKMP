package com.example.newskmp.data.repos

import com.example.newskmp.data.remote.NewsRemoteDataSource
import com.example.newskmp.data.remote.mapper.toDomain
import com.example.newskmp.domain.NewsRepository
import com.example.newskmp.domain.entity.Article
import com.example.newskmp.domain.entity.NewsSource

class NewsRepositoryImpl(
    private val remote: NewsRemoteDataSource
) : NewsRepository {
    override suspend fun getNewsSources(): List<NewsSource> {
        val source = remote.getNewsSources()

        val result = source.map { dto ->
            dto.toDomain()
        }
        return result
    }

    override suspend fun getTopHeadLines(
        country: String,
        page: Int,
        pageSize: Int
    ): List<Article> {
        val source = remote.getTopHeadlines(country, page, pageSize)
        val result = source.map { source ->
            source.toDomain()
        }
        return result
    }

    override suspend fun searchArticles(query: String): List<Article> {
        val source = remote.searchArticles(query)
        val result = source.map { source ->
            source.toDomain()
        }
        return result
    }
}