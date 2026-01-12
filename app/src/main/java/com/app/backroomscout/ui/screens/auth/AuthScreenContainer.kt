package com.app.backroomscout.ui.screens.auth

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.lifecycle.viewmodel.compose.viewModel
import com.app.backroomscout.ui.components.CardFace
import com.app.backroomscout.ui.components.HeaderSection
import com.app.backroomscout.ui.theme.BackgroundDark
import com.app.backroomscout.ui.theme.TextSecondary

@Composable
fun AuthScreenContainer(
    modifier: Modifier = Modifier,
    onLoginSuccess: () -> Unit,
    onRegisterSuccess: () -> Unit,
    viewModel: AuthViewModel = viewModel() // ViewModel-ის ინიციალიზაცია
) {
    // 1. ბარათის მხარის მდგომარეობა (წინა/უკანა)
    var cardFace by remember { mutableStateOf(CardFace.Front) }

    // 2. FocusManager გამოიყენება კლავიატურის დასახურად ტრიალის დაწყებისას
    val focusManager = LocalFocusManager.current

    // 3. ანიმაციური კუთხის გამოთვლა - tweenSpec უზრუნველყოფს რბილ გადასვლას
    val animatedRotation by animateFloatAsState(
        targetValue = cardFace.angle, // თუ აქ cardFace გიწერია, შეცდომა არ უნდა იყოს!
        animationSpec = tween(800, easing = FastOutSlowInEasing),
        label = "CardFlip"
    )

    /**
     * 4. ოპტიმიზაცია: derivedStateOf
     * უზრუნველყოფს, რომ Recomposition მოხდეს მხოლოდ 90 გრადუსზე გადასვლისას.
     */
    val isFrontVisible by remember {
        derivedStateOf { animatedRotation <= 90f }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(24.dp))

        /**
         * 5. მთავარი კონტეინერი 3D ეფექტისთვის
         */
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.7f)
                .graphicsLayer {
                    rotationY = animatedRotation
                    cameraDistance = 16 * density
                    clip = true
                    shape = RoundedCornerShape(24.dp)
                }
        ) {
            // --- LOGIN მხარე (FRONT) ---
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        alpha = if (isFrontVisible) 1f else 0f
                    }
                    .zIndex(if (isFrontVisible) 1f else 0f)
            ) {
                if (isFrontVisible) {
                    LoginCardContent(
                        viewModel = viewModel,
                        onSignInClick = { email, password ->
                            viewModel.clearForms()
                            onLoginSuccess()
                        },
                        onCreateAccountClick = {
                            focusManager.clearFocus()
                            viewModel.clearForms() // <--- ვასუფთავებთ აქ, გადატრიალების წინ
                            cardFace = CardFace.Back
                        }
                    )
                }
            }

            // --- SIGNUP მხარე (BACK) ---
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        rotationY = 180f
                        alpha = if (!isFrontVisible) 1f else 0f
                    }
                    .zIndex(if (!isFrontVisible) 1f else 0f)
            ) {
                if (!isFrontVisible) {
                    SignUpCardContent(
                        viewModel = viewModel,
                        onSignInClick = {
                            focusManager.clearFocus()
                            viewModel.clearForms()
                            // 3. აქ ხდება მინიჭება (WRITE)
                            cardFace = CardFace.Front
                        },
                        onRegisterSuccess = {
                            viewModel.clearForms()
                            onRegisterSuccess()
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "© 2026 BR Scout",
            color = TextSecondary,
            style = MaterialTheme.typography.bodySmall
        )
    }
}