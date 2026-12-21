package com.example.newskmp.presentation.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.newskmp.domain.entity.Article
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = koinViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val uriHandler = LocalUriHandler.current
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        modifier = modifier,
        snackbarHost = { SnackbarHost(snackbar) }
    ) { insets ->
        HomeContent(
            state = state,
            onReload = { viewModel.loadHeadlines("us") },
            onOpenArticle = { url ->
                try {
                    uriHandler.openUri(url)
                } catch (_: IllegalArgumentException) {
                    scope.launch { snackbar.showSnackbar("Unable to open this article.") }
                }
            },
            modifier = Modifier.padding(insets).consumeWindowInsets(insets)
        )
    }
}

// Takes plain state and callbacks so the feed can be rendered without Koin or a network call.
@Composable
fun HomeContent(
    state: HomeUIState,
    onReload: () -> Unit,
    onOpenArticle: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val stories = state.article
    val lead = stories.firstOrNull()
    val message = state.errorMessage
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.widthIn(max = 760.dp).fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("TrendSpot", style = MaterialTheme.typography.headlineLarge,
                            fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold)
                        Text("US edition", style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary)
                    }
                    if (lead != null && message == null) {
                        TextButton(onClick = onReload, enabled = !state.isLoading) {
                            Text("Refresh")
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.onSurface, thickness = 2.dp)
            }

            if (state.isLoading) {
                item {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                    if (lead == null) {
                        Spacer(Modifier.height(12.dp))
                        Text("Loading headlines…")
                    }
                }
            }

            if (message != null) {
                item { FeedNotice(message, "Try again", onReload) }
            } else if (lead == null && !state.isLoading) {
                item { FeedNotice("No headlines in the US edition yet.", "Refresh", onReload) }
            }

            if (lead != null) {
                item { Story(lead, featured = true, onOpenArticle = onOpenArticle) }
                if (stories.size > 1) {
                    item {
                        Text("More headlines", modifier = Modifier.semantics { heading() },
                            style = MaterialTheme.typography.titleLarge)
                    }
                    items(stories.size - 1) { index ->
                        Story(stories[index + 1], featured = false, onOpenArticle = onOpenArticle)
                        Spacer(Modifier.height(16.dp))
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}

@Composable
private fun Story(article: Article, featured: Boolean, onOpenArticle: (String) -> Unit) {
    val colors = MaterialTheme.colorScheme
    val url = article.url.orEmpty().trim()
    val canOpen = url.startsWith("https://", ignoreCase = true) ||
            url.startsWith("http://", ignoreCase = true)
    val openModifier = if (canOpen) {
        Modifier.clickable(role = Role.Button, onClickLabel = "Open original article") {
            onOpenArticle(url)
        }
    } else Modifier

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = if (featured) colors.inverseSurface else colors.surface,
        contentColor = if (featured) colors.inverseOnSurface else colors.onSurface,
        shape = if (featured) MaterialTheme.shapes.large else MaterialTheme.shapes.extraSmall
    ) {
        Column(
            modifier = openModifier.padding(if (featured) 24.dp else 4.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (featured) {
                Text("Lead story", style = MaterialTheme.typography.labelLarge,
                    color = colors.inversePrimary)
            }
            Text(
                text = article.title.orEmpty().ifBlank { "Untitled article" },
                style = if (featured) MaterialTheme.typography.headlineMedium
                else MaterialTheme.typography.titleLarge,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold
            )
            if (featured) {
                article.description?.takeIf { it.isNotBlank() }?.let {
                    Text(it, style = MaterialTheme.typography.bodyLarge)
                }
            }
            article.sourceName?.takeIf { it.isNotBlank() }?.let {
                Text(it, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
private fun FeedNotice(message: String, action: String, onAction: () -> Unit) {
    Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = MaterialTheme.shapes.medium) {
        Column(Modifier.fillMaxWidth().padding(16.dp)) {
            Text(message, style = MaterialTheme.typography.bodyLarge)
            TextButton(onClick = onAction) { Text(action) }
        }
    }
}

@Preview(name = "NewsTrend Home", showBackground = true)
@Composable
private fun HomeScreenPreview() {
    val leadStory = Article(
        sourceId = "city-journal",
        sourceName = "City Journal",
        author = null,
        title = "A new chapter for the city library",
        description = "The renovated reading room opens its doors this weekend.",
        url = "https://example.com/library",
        imageUrl = null,
        publishedAt = "2026-12-21",
        content = null
    )

    // A second article makes the “More headlines” section visible.
    val secondStory = leadStory.copy(
        sourceId = "rail-review",
        sourceName = "Rail Review",
        title = "Night trains return this spring",
        url = "https://example.com/night-trains",
        description = null
    )

    MaterialTheme {
        Surface {
            HomeContent(
                state = HomeUIState(article = listOf(leadStory, secondStory)),
                onReload = {},
                onOpenArticle = {}
            )
        }
    }
}