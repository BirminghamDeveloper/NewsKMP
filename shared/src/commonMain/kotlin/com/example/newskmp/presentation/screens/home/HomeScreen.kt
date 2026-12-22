package com.example.newskmp.presentation.screens.home

import com.example.newskmp.presentation.settings.AppText
import com.example.newskmp.presentation.settings.LocalAppLanguage
import newskmp.shared.generated.resources.Res
import newskmp.shared.generated.resources.settings_gear
import org.jetbrains.compose.resources.painterResource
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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.newskmp.domain.entity.Article
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel

// HomeScreen connects the real running app to the design.
// It obtains the ViewModel, observes its state and handles platform actions.
@Composable
fun HomeScreen(
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = koinViewModel()
) {
    // "by" lets us write state.article instead of state.value.article.
    // A new HomeUIState causes Compose to update the UI that reads it.
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    // Opens a web link using the current platform's URI handler.
    val language = LocalAppLanguage.current
    val uriHandler = LocalUriHandler.current

    // Keep the same snackbar state across recompositions.
    // showSnackbar() is a suspend function, so it needs a coroutine.
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        modifier = modifier,
        snackbarHost = { SnackbarHost(snackbar) }
    ) { insets ->
        HomeContent(
            state = state,
            onOpenSettings = onOpenSettings,

            // Refresh explicitly asks for the first page of the US edition.
            onReload = { viewModel.loadHeadlines("us") },

            // "::" passes a function for the button to call later.
            // Nothing loads just because Compose draws the button.
            onLoadMore = viewModel::loadMore,
            onRetry = viewModel::retry,

            // Story supplies the URL of the particular article that was tapped.
            onOpenArticle = { url ->
                try {
                    uriHandler.openUri(url)
                } catch (_: IllegalArgumentException) {
                    scope.launch {
                        snackbar.showSnackbar(AppText.OpenError.inLanguage(language))
                    }
                }
            },

            // Apply Scaffold's padding once, then mark it as consumed
            // so children know those insets have already been handled.
            modifier = Modifier
                .padding(insets)
                .consumeWindowInsets(insets)
        )
    }
}

// HomeContent draws the feed. Its caller supplies both the data and the actions.
// In the running app the caller is HomeScreen. In Preview, it is HomeScreenPreview.
@Composable
fun HomeContent(
    state: HomeUIState,
    onReload: () -> Unit,
    onOpenArticle: (String) -> Unit,
    onLoadMore: () -> Unit,
    onRetry: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Your property is named "article", but its type is List<Article>.
    val language = LocalAppLanguage.current
    val stories = state.article

    // The first article gets the large lead card.
    // firstOrNull() returns null safely when there are zero articles.
    val lead = stories.firstOrNull()
    val message = state.errorMessage

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        // On a phone the list fills the available width.
        // On a wider screen it stays centred and at most 760.dp wide.
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // item { } adds one entry to the scrolling list.
            // This first entry contains the masthead and divider.
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Take the width left over after the Refresh button.
                    Column(Modifier.weight(1f)) {
                        Text(
                            text = "NewsTrend",
                            style = MaterialTheme.typography.headlineLarge,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = AppText.Edition.inLanguage(language),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    IconButton(onClick = onOpenSettings) {
                        Icon(painterResource(Res.drawable.settings_gear), AppText.Settings.inLanguage(language))
                    }

                    // A populated feed offers Refresh. If there's an error,
                    // the notice below offers the more specific Try again action.
                    if (lead != null && message == null) {
                        TextButton(
                            onClick = onReload,
                            enabled = !state.isLoading
                        ) {
                            Text(AppText.Refresh.inLanguage(language))
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.onSurface,
                    thickness = 2.dp
                )
            }

            // Loading and displayed stories can coexist. During a refresh or
            // page request, the reader can keep reading the existing articles.
            if (state.isLoading) {
                item {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())

                    if (lead == null) {
                        Spacer(Modifier.height(12.dp))
                        Text(AppText.Loading.inLanguage(language))
                    }
                }
            }

            // An error takes priority over the empty-feed message.
            if (message != null) {
                item {
                    // The ViewModel remembers which page failed.
                    FeedNotice(AppText.translateMessage(message, language), AppText.Retry.inLanguage(language), onRetry)
                }
            } else if (lead == null && !state.isLoading) {
                item {
                    // No articles, no request in progress and no error.
                    FeedNotice(
                        AppText.Empty.inLanguage(language),
                        AppText.Refresh.inLanguage(language),
                        onReload
                    )
                }
            }

            if (lead != null) {
                // Draw article 0 once as the featured story.
                item {
                    Story(lead, featured = true, onOpenArticle = onOpenArticle)
                }

                if (stories.size > 1) {
                    item {
                        Text(
                            text = AppText.MoreHeadlines.inLanguage(language),
                            // Identify this text as a heading for accessibility.
                            modifier = Modifier.semantics { heading() },
                            style = MaterialTheme.typography.titleLarge
                        )
                    }

                    // Example: stories = [A, B, C]. A is already the lead.
                    // We need 2 rows. Row index 0 displays stories[1], which is B.
                    // Row index 1 displays stories[2], which is C.
                    items(stories.size - 1) { index ->
                        Story(
                            article = stories[index + 1],
                            featured = false,
                            onOpenArticle = onOpenArticle
                        )

                        Spacer(Modifier.height(16.dp))
                        HorizontalDivider()
                    }
                }
            }

            // Pagination footer. Only the ViewModel decides whether another
            // page might exist. The screen simply reads canLoadMore.
            if (state.canLoadMore && message == null) {
                item {
                    TextButton(
                        onClick = onLoadMore,
                        enabled = !state.isLoading,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(AppText.LoadMore.inLanguage(language))
                    }
                }
            }
        }
    }
}

// One composable draws both kinds of article.
// featured = true: large lead card with a description.
// featured = false: compact headline row.
@Composable
private fun Story(
    article: Article,
    featured: Boolean,
    onOpenArticle: (String) -> Unit
) {
    val language = LocalAppLanguage.current
    val colors = MaterialTheme.colorScheme
    val url = article.url.trim()

    // Only offer the open action for an HTTP or HTTPS link.
    val canOpen = url.startsWith("https://", ignoreCase = true) ||
            url.startsWith("http://", ignoreCase = true)

    val openModifier = if (canOpen) {
        Modifier.clickable(
            role = Role.Button,
            onClickLabel = AppText.OpenArticle.inLanguage(language)
        ) {
            onOpenArticle(url)
        }
    } else {
        Modifier
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = if (featured) colors.inverseSurface else colors.surface,
        contentColor = if (featured) colors.inverseOnSurface else colors.onSurface,
        shape = if (featured) MaterialTheme.shapes.large else MaterialTheme.shapes.extraSmall
    ) {
        Column(
            // Padding comes after clickable, so the padded area is tappable too.
            modifier = openModifier.padding(if (featured) 24.dp else 4.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (featured) {
                Text(
                    text = AppText.Lead.inLanguage(language),
                    style = MaterialTheme.typography.labelLarge,
                    color = colors.inversePrimary
                )
            }

            Text(
                text = article.title.ifBlank { AppText.Untitled.inLanguage(language) },
                style = if (featured) {
                    MaterialTheme.typography.headlineMedium
                } else {
                    MaterialTheme.typography.titleLarge
                },
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold
            )

            if (featured) {
                // description is nullable. takeIf also filters out blank text.
                // The let block runs only when there is a description to show.
                article.description?.takeIf { it.isNotBlank() }?.let { description ->
                    Text(description, style = MaterialTheme.typography.bodyLarge)
                }
            }

            // sourceName is a String in your Article model, but it can be blank.
            article.sourceName.takeIf { it.isNotBlank() }?.let { sourceName ->
                Text(sourceName, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

// Both empty and failed feeds need a message and a button.
// The caller supplies the button label and what tapping it does.
@Composable
private fun FeedNotice(
    message: String,
    action: String,
    onAction: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(message, style = MaterialTheme.typography.bodyLarge)

            TextButton(onClick = onAction) {
                Text(action)
            }
        }
    }
}

// The preview calls HomeContent directly with sample articles.
// It can draw the whole feed without starting Koin or contacting NewsAPI.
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
                state = HomeUIState(
                    article = listOf(leadStory, secondStory),
                    canLoadMore = true // Show the footer in this preview.
                ),
                // Empty callbacks are enough for a visual preview.
                onOpenSettings = {},
                onReload = {},
                onOpenArticle = {},
                onLoadMore = {},
                onRetry = {}
            )
        }
    }
}