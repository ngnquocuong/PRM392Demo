package com.example.prm392demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.prm392demo.navigation.AppNavigation
import com.example.prm392demo.ui.theme.PRM392DemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PRM392DemoTheme {
                val navController = rememberNavController()
                AppNavigation(navController = navController)
            }
        }
    }
}