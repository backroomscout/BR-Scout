package com.app.backroomscout.di

import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module

val appModule = module {

    // Define a Singleton for HttpClient.
    // 'single' ensures we use one connection pool for the whole app, which is memory efficient.
    single {
        HttpClient(Android) {

            // Logging Plugin: Prints all network traffic to the Logcat.
            // LogLevel.ALL is great for development as it shows headers, body, and URLs.
            install(Logging) {
                level = LogLevel.ALL
            }

            // ContentNegotiation: Tells the app how to convert JSON from the server into Kotlin objects.
            install(ContentNegotiation) {
                json(Json {
                    // If the backend adds a new field we don't use yet, don't crash the app.
                    ignoreUnknownKeys = true

                    // Makes the JSON logs readable in the console (formatted with indents).
                    prettyPrint = true
                })
            }
        }
    }
}