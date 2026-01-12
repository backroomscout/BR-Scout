package com.app.backroomscout.ui.screens.auth

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import android.util.Patterns

class AuthViewModel : ViewModel() {

    // --- 1. LOGIN STATE (ბარათის წინა მხარე) ---
    var loginEmail by mutableStateOf("")
    var loginPassword by mutableStateOf("")

    // --- 2. SIGNUP STATE (ბარათის უკანა მხარე) ---
    var companyName by mutableStateOf("")
    var industry by mutableStateOf("")
    var signUpEmail by mutableStateOf("")    // UI-ში ეწერა 'signUpEmail'
    var signUpPassword by mutableStateOf("") // UI-ში ეწერა 'signUpPassword'
    var confirmPassword by mutableStateOf("")

    // --- 3. VALIDATION LOGIC (ოპტიმიზირებული derivedStateOf-ით) ---

    // რეგისტრაციის მეილის ვალიდაცია
    val isSignUpEmailValid by derivedStateOf {
        signUpEmail.isEmpty() || Patterns.EMAIL_ADDRESS.matcher(signUpEmail).matches()
    }

    // პაროლის ვალიდაცია (მინიმუმ 6 სიმბოლო)
    val passwordError by derivedStateOf {
        if (signUpPassword.isNotEmpty() && signUpPassword.length < 6)
            "პაროლი უნდა იყოს მინიმუმ 6 სიმბოლო"
        else null
    }

    // პაროლების თანხვედრა
    val passwordsMatch by derivedStateOf {
        confirmPassword.isEmpty() || signUpPassword == confirmPassword
    }

    // მთლიანი ფორმის ვალიდაცია (ღილაკის Enable/Disable-სთვის)
    val isSignUpFormValid by derivedStateOf {
        companyName.isNotEmpty() &&
                industry.isNotEmpty() &&
                signUpEmail.isNotEmpty() &&
                isSignUpEmailValid &&
                signUpPassword.length >= 6 &&
                signUpPassword == confirmPassword
    }

    // --- 4. დამხმარე ფუნქციები ---

    // ფორმის გასუფთავება
    fun clearForms() {
        loginEmail = ""
        loginPassword = ""
        companyName = ""
        industry = ""
        signUpEmail = ""
        signUpPassword = ""
        confirmPassword = ""
    }
}