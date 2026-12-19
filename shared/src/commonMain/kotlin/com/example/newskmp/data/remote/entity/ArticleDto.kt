package com.example.newskmp.data.remote.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ArticleDto(
    val source: Map<String, String?>,
    val author: String? = null,
    val title: String,
    val description: String? = null,
    val url: String,

    @SerialName("urlToImage")
    val imageUrl: String? = null,

    val publishedAt: String,
    val content: String? = null
) {
    val sourceId: String?
        get() = source["id"]

    val sourceName: String
        get() = source["name"].orEmpty()
}

