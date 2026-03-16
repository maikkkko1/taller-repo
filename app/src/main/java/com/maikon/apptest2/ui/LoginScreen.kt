package com.maikon.apptest2.ui

import android.R.attr.password
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.maikon.apptest2.Direction
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data object Credentials {
    const val EMAIL = "test@test.com"
    const val PASSWORD = "123"

    fun validate(email: String, password: String): Boolean {
        return email == EMAIL && password == PASSWORD
    }
}

@Composable
fun LoginScreen(navController: NavController) {
    var email by remember {
        mutableStateOf(TextFieldValue(""))
    }

    var password by remember {
        mutableStateOf(TextFieldValue(""))
    }

    var hasError by remember {
        mutableStateOf(false)
    }

    var isLoading by remember {
        mutableStateOf(false)
    }

    val coroutineScope = rememberCoroutineScope()

    suspend fun validateCredentials() {
        isLoading = true

        // Fake loading
        delay(1000)

        if (Credentials.validate(email = email.text.trim(), password = password.text.trim())) {
            navController.navigate(Direction.Welcome.route)
        } else {
            hasError = true
        }

        isLoading = false
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Login Screen!")

        TextField(
            value = email,
            label = {
                Text("Email")
            },
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Email
            ),
            onValueChange = {
                email = it
                hasError = false
            },
            isError = hasError,
        )

        TextField(
            value = password,
            label = {
                Text("Password")
            },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Password
            ),
            onValueChange = {
                password = it
                hasError = false
            },
            isError = hasError,
        )

        Button(
            enabled = !isLoading,
            onClick = {
                coroutineScope.launch {
                    validateCredentials()
                }
            }
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
            } else {
                Text("Login")
            }
        }
    }
}