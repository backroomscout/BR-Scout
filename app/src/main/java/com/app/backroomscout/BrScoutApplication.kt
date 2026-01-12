package com.app.backroomscout

import android.app.Application
import com.app.backroomscout.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

/**
 * The base Application class for BR Scout.
 * This is the first code that runs when the app process starts.
 */
class BrScoutApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // Initialize Koin Dependency Injection
        startKoin {
            // Log Koin events to Android Logcat (useful for debugging DI issues)
            androidLogger()

            // Reference the Android context (required for Room DB, SharedPreferences, etc.)
            androidContext(this@BrScoutApplication)

            // Load the list of modules (dependencies) defined in our DI layer
            modules(appModule)
        }
    }
}