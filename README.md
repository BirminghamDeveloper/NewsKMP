![TrendSpot editorial masthead with folded navy and terracotta newsprint](docs/images/trendspot-cover.png)

# TrendSpot | A Kotlin Multiplatform news reader

Open the US edition, scan the lead story, and tap a headline to read the original reporting. If a refresh fails halfway through your morning read, the stories already on screen stay right where they are.

I built TrendSpot to explore a practical mobile engineering question: **how should a news feed behave when its data changes, arrives empty, or stops arriving altogether?** The Home feature brings that decision into the UI, from the first loading indicator to the retry button beside a previously loaded story.

**Kotlin Multiplatform · Compose Multiplatform · Coroutines and StateFlow · Ktor · Koin**

## The reading experience

![Illustrated comparison of a populated US edition and a refresh failure with the lead story still visible](docs/images/feed-and-retry.png)

*Design illustration with fictional headlines. The two panels show the reading and retry experiences.*

The lead story has room for its summary. The rest of the edition is a compact list of headlines and publishers. Each story with a supported link opens at its source. A successful request with zero articles gives the reader an empty edition and a refresh action. A failed first request offers a retry.

## Three decisions worth a look in the code

| Product decision | Where to look | Why it matters |
| --- | --- | --- |
| Keep headlines visible during a failed refresh | HomeViewModel and HomeUIState | The failure updates the message and loading flag while preserving the last successful list in memory. |
| Let the feed render from sample data | HomeScreen and HomeContent | The screen connects to Koin and observes state. The content accepts plain values and callbacks, so a reviewer can exercise it without a live news request. |
| Keep the API format out of the UI | NewsRepositoryImpl and the DTO mappers | Ktor decodes the wire response. The repository returns domain articles, so the presentation code works with the same model throughout. |

Start with [the shared Kotlin source](./shared/src/commonMain/kotlin), then explore the [Android entry point](./androidApp) and [iOS host](./iosApp). The data layer supports publishers, headlines and article search. The current Home experience presents US headlines.

## Try it locally

1. Open NewsKMP in Android Studio and sync Gradle.
2. Register for a [NewsAPI key](https://newsapi.org/register). Create the locally ignored `NewsApiSecrets.kt` with the package and declaration referenced by the networking configuration.
3. Select the Android app configuration and run it on an emulator or device with internet access.

For a quick product walkthrough, load the edition, open an article, and return. Disable the connection and tap **Refresh**. The existing headlines should remain visible. Reconnect and select **Try again** to refresh the feed.

To build the Android debug APK on Windows:

```powershell
.\gradlew.bat :androidApp:assembleDebug
```

On macOS or Linux, use `./gradlew :androidApp:assembleDebug`.

## Development status

The Home milestone has been built and run locally. Shared presentation and data code are in place for the multiplatform project. The roadmap includes iOS runtime validation, persistent local storage, filtering, pagination and integration tests.
