package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.data.MathDatabase
import com.example.ui.MathGameViewModel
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
        val db = Room.databaseBuilder(applicationContext, MathDatabase::class.java, "math-db").build()
        val viewModel = remember { MathGameViewModel(db) }
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
          NavHost(
            navController = navController,
            startDestination = PuzzleRoute,
            modifier = Modifier.padding(innerPadding)
          ) {
            composable<PuzzleRoute> {
              PuzzleScreen(viewModel = viewModel, onNavigateToParental = { navController.navigate(ParentalControlsRoute) })
            }
            composable<ParentalControlsRoute> {
              ParentalControlsScreen(viewModel = viewModel, onNavigateBack = { navController.popBackStack() })
            }
          }
        }
      }
    }
  }
}
