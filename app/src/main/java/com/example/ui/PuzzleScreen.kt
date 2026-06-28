package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.theme.BorderColor
import com.example.ui.theme.LightBlue

@Composable
fun PuzzleScreen(onNavigateToParental: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Simple Header Placeholder to match design
        Text(text = "Math Explorer", style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))

        // Main Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(32.dp))
                .border(2.dp, BorderColor, RoundedCornerShape(32.dp))
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "The Big Count!", style = MaterialTheme.typography.headlineMedium)
            Text(text = "How many apples do you see?", style = MaterialTheme.typography.bodyMedium)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Grid of buttons
            val buttons = listOf("3", "5", "8", "2")
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.height(200.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(buttons.size) { index ->
                    Button(
                        onClick = { /* Handle click */ },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = LightBlue),
                        modifier = Modifier.fillMaxWidth().height(80.dp)
                    ) {
                        Text(text = buttons[index], style = MaterialTheme.typography.headlineLarge)
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        Button(onClick = onNavigateToParental, modifier = Modifier.testTag("parental_controls_button")) {
            Text("Parental Controls")
        }
    }
}
