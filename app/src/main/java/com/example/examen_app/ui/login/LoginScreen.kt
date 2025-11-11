package com.example.examen_app.ui.login



import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.examen_app.ui.components.Input
import androidx.compose.ui.text.font.FontWeight

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onGoToRegister: () -> Unit
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Login", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

        Text("Welcome back!", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold )

        Spacer(modifier = Modifier.height(48.dp))

        Input(
            value = email,
            onValueChange = {
                email = it
                emailError = false
            },
            placeholder = "Email",
            isError = emailError,
            errorMessage = if (emailError) "El email es inválido" else null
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
            errorMessage = if (passwordError) "La contraseña es requerida" else null
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            Text(
                text = "Forgot password?",
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.clickable { onGoToRegister() }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(


            onClick = {
                emailError = !Patterns.EMAIL_ADDRESS.matcher(email).matches()
                passwordError = password.isEmpty()

                if (!emailError && !passwordError) {
                    onLoginSuccess()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(Color.Blue)


        ) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            Text("Don't have an account? ")

            Text(
                text = "Signup",
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.clickable { onGoToRegister() }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    MaterialTheme {
        LoginScreen(
            onLoginSuccess = {},
            onGoToRegister = {}
        )
    }
}
