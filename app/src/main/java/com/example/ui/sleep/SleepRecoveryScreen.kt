package com.example.ui.sleep

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.viewmodel.FitLifeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SleepRecoveryScreen(
  viewModel: FitLifeViewModel,
  onBack: () -> Unit
) {
  var sleepQuality by remember { mutableStateOf("Good (7-8 hours)") }
  var morningEnergy by remember { mutableStateOf("Refreshed") }
  val scrollState = rememberScrollState()

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Sleep & Recovery Dashboard", fontWeight = FontWeight.Bold) },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
      )
    }
  ) { padding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .background(MaterialTheme.colorScheme.background)
        .verticalScroll(scrollState)
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.Bedtime, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Text("Rest & Recovery Matter", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
          }
          Text("Adequate sleep and rest days are essential for muscle recovery, growth, and overall wellness. Never punish yourself for taking rest days.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
      }

      Text("Sleep Quality Check-in", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("Deep & Restful (8+ hrs)", "Good (7-8 hrs)", "Moderate (6 hrs)", "Needs More Rest").forEach { q ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
          ) {
            RadioButton(selected = sleepQuality == q, onClick = { sleepQuality = q })
            Spacer(modifier = Modifier.width(8.dp))
            Text(q, color = MaterialTheme.colorScheme.onBackground)
          }
        }
      }
    }
  }
}
