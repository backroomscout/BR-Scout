package com.app.backroomscout.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*
import com.app.backroomscout.ui.screens.*
import com.app.backroomscout.ui.screens.auth.AuthScreenContainer
import com.app.backroomscout.ui.theme.BackgroundDark
import kotlinx.serialization.Serializable

// 1. Define Destinations (Routes)
@Serializable object LoginRoute
@Serializable object DashboardRoute
@Serializable object SignUpRoute

@Composable
fun BrScoutNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = LoginRoute
    ) {
        composable<LoginRoute> {
            AuthScreenContainer(
                // დატოვე მხოლოდ fillMaxSize, სხვა ყველაფერი ეკრანის შიგნითაა
                modifier = Modifier.fillMaxSize(),
                onLoginSuccess = {
                    navController.navigate(DashboardRoute) {
                        popUpTo(LoginRoute) { inclusive = true }
                    }
                },
                onRegisterSuccess = {
                    navController.navigate(DashboardRoute) {
                        popUpTo(LoginRoute) { inclusive = true }
                    }
                }
            )
        }
        composable<DashboardRoute> {
            DashboardScreen() // ეს შენი Dashboard-ის ეკრანია
        }
        // LoginRoute და SignUpRoute კომპოზაბლები აღარ გვჭირდება პირდაპირ NavHost-ში,
        // რადგან მათ შიგთავსს AuthScreenContainer მართავს.
        // მაგრამ, რადგან NavHost-ს კლასები სჭირდება, შეგვიძლია ცარიელი კომპოზაბლები დავტოვოთ
        // ან გადავაკეთოთ, რომ AuthScreenContainer-ის `startDestination`-ად გამოვიყენოთ.
        // ამ კონკრეტულ შემთხვევაში, რადგან LoginRoute-ში ჩავსვით კონტეინერი, SignUpRoute
        // აღარ არის საჭირო NavHost-ში ცალკე.
        // თუ მაინც გინდა ცალკე იყოს, მაშინ ცოტა სხვაგვარად უნდა გადაკეთდეს ლოგიკა.
    }
}