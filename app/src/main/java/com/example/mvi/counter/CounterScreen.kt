package com.example.mvi.counter

import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults



@Composable
fun CounterScreen(viewModel: CounterViewModel = viewModel()) {



    val state by viewModel.state.collectAsState()

    val animatedCount by animateIntAsState(targetValue = state.count)

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF2193b0), Color(0xFF6dd5ed))
                )
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {



        Card(
            modifier = Modifier.padding(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "$animatedCount",
                style = MaterialTheme.typography.displayMedium,
                modifier = Modifier
                    .padding(horizontal = 32.dp, vertical = 16.dp)
            )
        }


        Spacer(modifier = Modifier.height(20.dp))

        Row {
            Button(onClick = { viewModel.handleIntent(CounterIntent.Increment) }) {
                Text("+")
            }
            Spacer(modifier = Modifier.width(12.dp))
            Button(onClick = { viewModel.handleIntent(CounterIntent.Decrement) }) {
                Text("-")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { viewModel.handleIntent(CounterIntent.Reset) }) {
            Text("Reset")
        }
    }
}
