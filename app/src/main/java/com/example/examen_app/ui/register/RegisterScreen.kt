package com.example.examen_app.ui.register

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.examen_app.ui.components.Input

@Composable
fun RegistrationScreen(
    onRegisterSuccess: () -> Unit = {},
    onGoToLogin: () -> Unit = {}
) {

    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }

    var nameError by rememberSaveable { mutableStateOf(false) }
    var emailError by rememberSaveable { mutableStateOf(false) }
    var passwordError by rememberSaveable { mutableStateOf(false) }
    var confirmPasswordError by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(72.dp))



        IconButton(
            onClick = { onGoToLogin() },
            modifier = Modifier.align(Alignment.Start)
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Regresar"
            )
        }

        Spacer(modifier = Modifier.height(24.dp))


        Text("Create your account", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

        Text("Signup", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold )

        Spacer(modifier = Modifier.height(24.dp))


        /** Inputs */
        Input(
            value = name,
            onValueChange = {
                name = it
                nameError = false
            },
            placeholder = "Name",
            isError = nameError,
            errorMessage = if (nameError) "El nombre es requerido" else null
        )

        Spacer(modifier = Modifier.height(24.dp))

        Input(
            value = email,
            onValueChange = {
                email = it
                emailError = false
            },
            placeholder = "Email",
            isError = emailError,
            errorMessage = if (emailError) "Correo inválido" else null
        )

        Spacer(modifier = Modifier.height(24.dp))

        Input(
            value = password,
            onValueChange = {
                password = it
                passwordError = false
            },
            placeholder = "Password",
            visualTransformation = PasswordVisualTransformation(),
            isError = passwordError,
            errorMessage = if (passwordError) "Debe tener 8+ caracteres" else null
        )

        Spacer(modifier = Modifier.height(24.dp))

        Input(
            value = confirmPassword,
            onValueChange = {
                confirmPassword = it
                confirmPasswordError = false
            },
            placeholder = "Confirm Password",
            visualTransformation = PasswordVisualTransformation(),
            isError = confirmPasswordError,
            errorMessage = if (confirmPasswordError) "No coinciden" else null
        )

        Spacer(modifier = Modifier.height(24.dp))


        Button(
            onClick = {
                nameError = name.isEmpty()
                emailError = !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
                passwordError = password.length < 8
                confirmPasswordError = password != confirmPassword

                if (
                    !nameError &&
                    !emailError &&
                    !passwordError &&
                    !confirmPasswordError
                ) {
                    onRegisterSuccess()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text("signup")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistrationPreview() {
    MaterialTheme {
        RegistrationScreen()
    }
}