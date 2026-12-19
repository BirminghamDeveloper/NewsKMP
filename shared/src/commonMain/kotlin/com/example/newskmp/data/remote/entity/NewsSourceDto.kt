package com.example.newskmp.data.remote.entity

import kotlinx.serialization.Serializable

@Serializable
data class NewsSourceDto(
    val id: String,
    val name: String,
    val description: String,
    val url: String,
    val category: String
)
