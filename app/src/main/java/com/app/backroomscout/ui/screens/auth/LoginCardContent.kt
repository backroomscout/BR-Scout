package com.app.backroomscout.ui.screens.auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.backroomscout.ui.components.CustomInputField
import com.app.backroomscout.ui.theme.CardDark
import com.app.backroomscout.ui.theme.PrimaryBlue
import com.app.backroomscout.ui.theme.TextSecondary

@Composable
fun LoginCardContent(
    viewModel: AuthViewModel, // ViewModel-ის დამატება
    onSignInClick: (String, String) -> Unit,
    onCreateAccountClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(),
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
                text = "Company Login",
                color = Color.White,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            // Email ინპუტი ViewModel-იდან
            CustomInputField(
                value = viewModel.loginEmail,
                onValueChange = { viewModel.loginEmail = it },
                label = "Company Email",
                placeholder = "company@domain.com",
                leadingIcon = Icons.Default.Email,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                )
            )

            // Password ინპუტი ViewModel-იდან
            CustomInputField(
                value = viewModel.loginPassword,
                onValueChange = { viewModel.loginPassword = it },
                label = "Password",
                placeholder = "Enter your password",
                leadingIcon = Icons.Default.Lock,
                isPasswordField = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                )
            )

            TextButton(
                onClick = { /* Handle Forgot Password */ },
                modifier = Modifier.align(Alignment.Start),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text("Forgot Password?", color = PrimaryBlue)
            }

            Button(
                onClick = { onSignInClick(viewModel.loginEmail, viewModel.loginPassword) },
                // ღილაკი აქტიურია მხოლოდ მაშინ, როცა ორივე ველი შევსებულია
                enabled = viewModel.loginEmail.isNotEmpty() && viewModel.loginPassword.isNotEmpty(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryBlue,
                    disabledContainerColor = PrimaryBlue.copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Sign In", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Row(
                modifier = Modifier.padding(top = 8.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Text("New company? ", color = TextSecondary)
                Text(
                    text = "Create Account",
                    color = PrimaryBlue,
                    modifier = Modifier.clickable { onCreateAccountClick() },
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}