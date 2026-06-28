package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.ParentalControlsScreen
import com.example.ui.PuzzleScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        val navController = rememberNavController()
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
          NavHost(
            navController = navController,
            startDestination = PuzzleRoute,
            modifier = Modifier.padding(innerPadding)
          ) {
            composable<PuzzleRoute> {
              PuzzleScreen(onNavigateToParental = { navController.navigate(ParentalControlsRoute) })
            }
            composable<ParentalControlsRoute> {
              ParentalControlsScreen(onNavigateBack = { navController.popBackStack() })
            }
          }
        }
      }
    }
  }
}
