package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun ParentalControlsScreen(viewModel: MathGameViewModel, onNavigateBack: () -> Unit) {
    val score by viewModel.score.collectAsState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Parental Controls", style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Current child score: $score", style = MaterialTheme.typography.bodyLarge)
        Button(onClick = onNavigateBack, modifier = Modifier.padding(top = 16.dp).testTag("back_to_game_button")) {
            Text("Back to Game")
        }
    }
}
