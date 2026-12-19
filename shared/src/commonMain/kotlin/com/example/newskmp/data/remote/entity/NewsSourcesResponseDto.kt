package com.example.newskmp.data.remote.entity

import kotlinx.serialization.Serializable

@Serializable
data class NewsSourcesResponseDto(
    val status: String,
    val sources: List<NewsSourceDto>
)