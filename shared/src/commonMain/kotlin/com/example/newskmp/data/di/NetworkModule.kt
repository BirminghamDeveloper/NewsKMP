package com.example.newskmp.data.di

import com.example.newskmp.shared.BuildKonfig
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import org.koin.dsl.module
import org.koin.dsl.onClose

// Create a Koin module containing network dependencies
val networkModule = module {
    single<HttpClient> {
        HttpClient {
            expectSuccess = true

            defaultRequest {
                // Base URL
                url(BuildKonfig.NEWS_BASE_URL)

                // Authentication
                header("X-Api-Key", BuildKonfig.NEWS_API_KEY)
            }

            install(plugin = ContentNegotiation){
                json(
                    Json {
                        ignoreUnknownKeys = true
                    }
                )
            }

            install(Logging) {

                logger = object : Logger {
                    override fun log(message: String) {
                        println("KTOR_DEBUG: $message")
                    }
                }

                // Use during development
                level = LogLevel.ALL

                // Prevent the API key from appearing in header logs
                sanitizeHeader { header ->
                    header.equals(
                        "X-Api-Key",
                        ignoreCase = true
                    )
                }
            }

             install(HttpTimeout){
                 requestTimeoutMillis = 30_000
                 connectTimeoutMillis = 15_000
                 socketTimeoutMillis = 30_000
             }
        }
    } onClose { it?.close() }
    /*
    // Alternative
     onClose { client ->
    client?.close()
}
    */
}