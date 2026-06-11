package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.R

@Composable
fun RegisterScreen(
    onRegister: (
        username: String,
        email: String,
        phone: String,
        password: String
    ) -> Unit,
    onBackToLogin: () -> Unit
) {

    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var error by remember { mutableStateOf("") }


    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember {
        mutableStateOf(false)
    }

    val formValid =
        username.isNotBlank() &&
                android.util.Patterns.EMAIL_ADDRESS
                    .matcher(email)
                    .matches() &&
                phone.all { it.isDigit() } &&
                phone.length in 10..11 &&
                password.length >= 6 &&
                password == confirmPassword

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            //shape = RoundedCornerShape(20.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = "Logo",
                    modifier = Modifier.size(220.dp),
                    contentScale = ContentScale.Fit
                )

                Text(
                    text = "Create Account",
                    style = MaterialTheme.typography.displayLarge
                )

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = username,
                    onValueChange = {
                        username = it
                        error = ""
                    },
                    label = { Text("Username",
                        style = MaterialTheme.typography.bodyMedium) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),

                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                        error = ""
                    },
                    label = { Text("Email",
                        style = MaterialTheme.typography.bodyMedium) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = phone,
                    onValueChange = {
                        phone = it
                        error = ""
                    },
                    label = { Text("Phone Number",
                        style = MaterialTheme.typography.bodyMedium) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        error = ""
                    },
                    label = { Text("Password",
                        style = MaterialTheme.typography.bodyMedium) },
                    visualTransformation =
                        if (passwordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(
                            onClick = {
                                passwordVisible = !passwordVisible
                            }
                        ) {
                            Icon(
                                painter = painterResource(
                                    if(passwordVisible)
                                        R.drawable.visibilityoff
                                    else
                                        R.drawable.visibility
                                ),
                                contentDescription = null
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = "Minimum 6 characters",
                    color =
                        if (password.length >= 6)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = {
                        confirmPassword = it
                        error = ""
                    },
                    label = { Text("Confirm Password",
                        style = MaterialTheme.typography.bodyMedium) },
                    visualTransformation =
                        if (confirmPasswordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(
                            onClick = {
                                confirmPasswordVisible = !confirmPasswordVisible
                            }
                        ) {
                            Icon(
                                painter = painterResource(
                                    if(passwordVisible)
                                        R.drawable.visibilityoff
                                    else
                                        R.drawable.visibility
                                ),
                                contentDescription = null
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (error.isNotEmpty()) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    enabled = formValid,
                    onClick = {

                        when {
                            username.isBlank() ||
                                    email.isBlank() ||
                                    phone.isBlank() ||
                                    password.length < 6 -> {

                                error = "Password must be at least 6 characters"

                            }

                            !android.util.Patterns.EMAIL_ADDRESS
                                .matcher(email)
                                .matches() -> {

                                error = "Invalid email"
                            }

                            phone.any { !it.isDigit() } || phone.length !in 10..11 -> {
                                error = "Invalid phone number"
                            }

                            password != confirmPassword -> {
                                error = "Passwords do not match"
                            }

                            else -> {
                                onRegister(
                                    username,
                                    email,
                                    phone,
                                    password
                                )
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Register")
                }

                Spacer(modifier = Modifier.height(8.dp))

                TextButton(
                    onClick = onBackToLogin
                ) {
                    Text("Already have an account? Login")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {

    A209110_NurfarhanahBintiMislan_NazatulAini_Project2Theme {

        RegisterScreen(
            onRegister = { _, _, _, _ -> },
            onBackToLogin = {}
        )
    }
}