package com.example.newskmp.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newskmp.domain.NewsRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repo: NewsRepository
): ViewModel() {
    // Create the flow directly and give it an initial value.
    private val _uiState = MutableStateFlow(HomeUIState())

    // The screen can observe the same flow through a read-only type.
    val uiState: StateFlow<HomeUIState> = _uiState.asStateFlow()

    init {
        // Load the first edition once for this ViewModel instance.
        loadHeadlines(country = "us")
    }

    fun loadHeadlines(country: String){
        if(_uiState.value.isLoading) return
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
        try {
                val loadedArticles = repo.getTopHeadLines(country)

                // The request succeeded, even if the returned list is empty.
                _uiState.update { current ->
                    current.copy(
                        article = loadedArticles,
                        isLoading = false
                    )
                }
        } catch(cancelled: CancellationException){
            // Let the coroutine stop normally when the ViewModel is cleared.
            throw cancelled
        } catch (error: Exception){
            // Keep any previous articles and let the user retry.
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