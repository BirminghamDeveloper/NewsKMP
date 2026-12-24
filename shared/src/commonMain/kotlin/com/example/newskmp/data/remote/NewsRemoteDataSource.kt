package com.example.newskmp.data.remote

import com.example.newskmp.data.remote.entity.ArticleDto
import com.example.newskmp.data.remote.entity.ArticlesResponseDto
import com.example.newskmp.data.remote.entity.NewsSourceDto
import com.example.newskmp.data.remote.entity.NewsSourcesResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class NewsRemoteDataSource(
    private val client: HttpClient
) {
    suspend fun getNewsSources(): List<NewsSourceDto> {
        // Convert the complete JSON response into our response DTO
        val response = client.get("top-headlines/sources") {}
            // The serialisation library constructs the DTO objects using the received values
            .body<NewsSourcesResponseDto>()
        // Return only the list of publishers
        return response.sources
    }

    suspend fun getTopHeadlines(
        country: String = "us",
        page: Int = 1,
        pageSize: Int = 20
    ): List<ArticleDto> {
        val response = client.get("top-headlines") {
            // Filter headlines by country, page, and pageSize Content
            parameter("country", country)
            parameter("page", page)
            parameter("pageSize", pageSize
            )

        }
            .body<ArticlesResponseDto>()
        return response.articles
    }

    suspend fun searchArticles(
        query: String
    ): List<ArticleDto>{
        val response = client.get("everything"){
            // Pass the user's search term to the API
            parameter("q", query)
        }.body<ArticlesResponseDto>()
        return response.articles
    }
}