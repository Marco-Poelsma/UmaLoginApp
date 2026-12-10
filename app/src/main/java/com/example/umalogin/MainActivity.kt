package com.example.umalogin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.umalogin.model.Routes
import com.example.umalogin.ui.theme.UmaLoginTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UmaLoginTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navigationController = rememberNavController ()
                    NavHost(
                        navController = navigationController ,
                        startDestination = Routes.loginMedium .route
                    ) {
                        composable(Routes.loginCompact.route) {  }
                        composable(Routes.registerCompact.route) {  }
                        composable(Routes.loginMedium.route) {  }
                        composable(Routes.registerMedium.route) {  }
                        composable(Routes.loginExpanded.route) {  }
                        composable(Routes.registerExpanded.route) {  }
                    }
                }
            }
        }
    }
}
