package com.example.newskmp.presentation.screens.home

import com.example.newskmp.domain.entity.Article

data class HomeUIState(
    val article: List<Article> = emptyList(),
    val isLoading: Boolean = false,
    val canLoadMore: Boolean = false,
    val errorMessage: String? = null
)
