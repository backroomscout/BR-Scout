package com.app.backroomscout.ui.screens.auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.backroomscout.ui.components.CustomInputField
import com.app.backroomscout.ui.theme.CardDark
import com.app.backroomscout.ui.theme.PrimaryBlue
import com.app.backroomscout.ui.theme.TextSecondary

@Composable
fun SignUpCardContent(
    viewModel: AuthViewModel,
    onSignInClick: () -> Unit,
    onRegisterSuccess: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().fillMaxHeight(),
        colors = CardDefaults.cardColors(containerColor = CardDark),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Company Sign Up",
                color = Color.White,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            CustomInputField(
                value = viewModel.companyName,
                onValueChange = { viewModel.companyName = it },
                label = "Company Name",
                placeholder = "Enter company name",
                leadingIcon = Icons.Default.Business
            )

            CustomInputField(
                value = viewModel.industry,
                onValueChange = { viewModel.industry = it },
                label = "Industry",
                placeholder = "e.g. Technology",
                leadingIcon = Icons.Default.List
            )

            CustomInputField(
                value = viewModel.signUpEmail, // ViewModel-ში შევცვალეთ signUpEmail-ზე
                onValueChange = { viewModel.signUpEmail = it },
                label = "Business Email",
                placeholder = "name@company.com",
                leadingIcon = Icons.Default.Email,
                isError = !viewModel.isSignUpEmailValid,
                errorMessage = if (!viewModel.isSignUpEmailValid) "არასწორი მეილის ფორმატი" else null
            )

            CustomInputField(
                value = viewModel.signUpPassword,
                onValueChange = { viewModel.signUpPassword = it },
                label = "Password",
                placeholder = "Min. 6 characters",
                leadingIcon = Icons.Default.Lock,
                isPasswordField = true,
                isError = viewModel.passwordError != null,
                errorMessage = viewModel.passwordError
            )

            CustomInputField(
                value = viewModel.confirmPassword,
                onValueChange = { viewModel.confirmPassword = it },
                label = "Confirm Password",
                placeholder = "Repeat password",
                leadingIcon = Icons.Default.Lock,
                isPasswordField = true,
                isError = !viewModel.passwordsMatch,
                errorMessage = if (!viewModel.passwordsMatch) "პაროლები არ ემთხვევა" else null
            )

            Button(
                onClick = onRegisterSuccess,
                enabled = viewModel.isSignUpFormValid,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryBlue,
                    disabledContainerColor = PrimaryBlue.copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Get Started", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Row(
                modifier = Modifier.padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Already registered? ", color = TextSecondary)
                Text(
                    "Sign In",
                    color = PrimaryBlue,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onSignInClick() }
                )
            }
        }
    }
}