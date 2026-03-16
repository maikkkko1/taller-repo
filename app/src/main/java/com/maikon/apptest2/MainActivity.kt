package com.maikon.apptest2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.maikon.apptest2.ui.LoginScreen
import com.maikon.apptest2.ui.WelcomeScreen
import com.maikon.apptest2.ui.theme.AppTest2Theme

sealed class Direction(val route: String) {
    data object Login : Direction("login")
    data object Welcome : Direction("welcome")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            AppTest2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        Navigation(navController)
                    }
                }
            }
        }
    }
}

@Composable
private fun Navigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Direction.Login.route) {
        composable(Direction.Login.route) {
            LoginScreen(navController)
        }
        composable(Direction.Welcome.route) {
            WelcomeScreen()
        }
    }
}