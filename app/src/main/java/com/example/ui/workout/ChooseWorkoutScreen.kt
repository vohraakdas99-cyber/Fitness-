package com.example.ui.workout

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.viewmodel.FitLifeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChooseWorkoutScreen(
  viewModel: FitLifeViewModel,
  onStartTimerSession: (String, Int) -> Unit,
  onOpenBuilder: () -> Unit,
  onBack: () -> Unit
) {
  var selectedRoutine by remember { mutableStateOf("Chest & Arms Beginner Session") }
  var energyCheckIn by remember { mutableStateOf("Feeling Energetic") }
  var sorenessLevel by remember { mutableStateOf("None") }

  val routineOptions = listOf(
    "Chest & Arms Beginner Session" to 30,
    "Legs & Balance Focus" to 25,
    "Mobility & Recovery Flow" to 20,
    "Back & Shoulders Strength" to 30,
    "Core & Posture Stability" to 25,
    "Walking & Gentle Sports" to 30
  )

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Choose Today's Workout", fontWeight = FontWeight.Bold) },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
      )
    },
    bottomBar = {
      Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
      ) {
        Row(
          modifier = Modifier.padding(16.dp).fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          OutlinedButton(
            onClick = onOpenBuilder,
            modifier = Modifier.weight(1f).height(48.dp).minimumInteractiveComponentSize()
          ) {
            Text("Edit / Custom")
          }
          Button(
            onClick = {
              val duration = routineOptions.firstOrNull { it.first == selectedRoutine }?.second ?: 30
              onStartTimerSession(selectedRoutine, duration)
            },
            modifier = Modifier.weight(1f).height(48.dp).minimumInteractiveComponentSize()
          ) {
            Icon(Icons.Default.PlayArrow, contentDescription = null)
            Spacer(modifier = Modifier.width(4.dp))
            Text("Start Workout")
          }
        }
      }
    }
  ) { padding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .background(MaterialTheme.colorScheme.background)
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      // Daily Check-in Card
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Text("Daily Energy & Comfort Check-in", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
          Text("How are you feeling today? We'll suggest adjustments if needed.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Feeling Energetic", "Normal", "Tired / Need Rest").forEach { eng ->
              FilterChip(
                selected = energyCheckIn == eng,
                onClick = { energyCheckIn = eng },
                label = { Text(eng) }
              )
            }
          }
        }
      }

      Text("Select Routine Focus", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

      LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        items(routineOptions) { (routineName, duration) ->
          val isSelected = selectedRoutine == routineName
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .clickable { selectedRoutine = routineName },
            colors = CardDefaults.cardColors(
              containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(16.dp)
          ) {
            Row(
              modifier = Modifier.padding(16.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Column {
                Text(routineName, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Estimated duration: $duration minutes", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
              }
              RadioButton(selected = isSelected, onClick = { selectedRoutine = routineName })
            }
          }
        }
      }
    }
  }
}
