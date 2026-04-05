package com.biamtiero0060.assesment1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.*
import com.biamtiero0060.assesment1.ui.screen.MainScreen
import com.biamtiero0060.assesment1.ui.screen.AboutScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = "main"
            ) {
                composable("main") {
                    MainScreen(navController)
                }
                composable("about") {
                    AboutScreen(navController)
                }
            }
        }
    }
}