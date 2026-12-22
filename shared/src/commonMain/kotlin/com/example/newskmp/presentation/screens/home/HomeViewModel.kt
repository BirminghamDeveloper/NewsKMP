package com.example.newskmp.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newskmp.domain.NewsRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repo: NewsRepository
) : ViewModel() {
    // Create the flow directly and give it an initial value.
    private val _uiState = MutableStateFlow(HomeUIState())

    // The screen can observe the same flow through a read-only type.
    val uiState: StateFlow<HomeUIState> = _uiState.asStateFlow()

    private val pageSize = 20
    private var currentCountry = "us"

    // These values survive between button taps.
    private var nextPage = 1
    private var failedPage: Int? = null

    init {
        // Load the first edition once for this ViewModel instance.
        loadHeadlines(country = currentCountry)
    }

    // Called when Home opens or the user taps Refresh.
    fun loadHeadlines(country: String) {
        if (_uiState.value.isLoading) return

        if (country != currentCountry) {
            currentCountry = country
            nextPage = -1
            _uiState.value = HomeUIState()
        }
        loadPage(requestedPage = 1)
    }
        // Called when the user taps Load more.
        fun loadMore() {
            if (!_uiState.value.canLoadMore) return
            loadPage(requestedPage = nextPage)
        }

        // Called when the user taps Try again.
        fun retry() {
            val pageToRetry = failedPage ?: return
            loadPage(requestedPage = pageToRetry)
        }

        // requestedPage is declared HERE. It belongs to this one request.
        private fun loadPage(requestedPage: Int) {
            if (_uiState.value.isLoading) return

            _uiState.update { current ->
                current.copy(isLoading = true, errorMessage = null)
            }

            viewModelScope.launch(Dispatchers.IO) {
                try {
                    val loadedArticles = repo.getTopHeadLines(
                        country = currentCountry,
                        page = requestedPage,
                        pageSize = pageSize
                    )

                    // Only advance after the repository returns successfully.
                    nextPage = requestedPage + 1 // it should be page 1 everytime fetching the page from api?
                    failedPage = null
                    _uiState.update { current ->
                        val articlesToShow = if (requestedPage == 1) {
                            loadedArticles
                        } else {
                            (current.article + loadedArticles).distinctBy { it.url }
                        }

                        current.copy(
                            article = articlesToShow,
                            isLoading = false,
                            errorMessage = null,
                            canLoadMore = loadedArticles.size == pageSize
                        )
                    }
                } catch (cancelled: CancellationException) {
                    _uiState.update { it.copy(isLoading = false) }
                    throw cancelled
                } catch (error: Exception) {
                    failedPage = requestedPage

                    // copy() preserves the articles already on screen.
                    _uiState.update { current ->
                        current.copy(
                            isLoading = false,
                            errorMessage = "Couldn’t load headlines. Please try again."
                        )
                    }
                }
            }
        }
    }
