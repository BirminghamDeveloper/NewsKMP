package com.example.newskmp.data.remote.entity

import kotlinx.serialization.Serializable

@Serializable
data class ArticlesResponseDto(
    val status: String,
    val totalResults: Int,
    val articles: List<ArticleDto>
)
