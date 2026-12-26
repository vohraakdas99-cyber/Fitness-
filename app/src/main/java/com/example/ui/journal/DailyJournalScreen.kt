package com.example.ui.journal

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
fun DailyJournalScreen(
  viewModel: FitLifeViewModel,
  onBack: () -> Unit
) {
  var workoutDone by remember { mutableStateOf("Chest & Arms Beginner Session") }
  var duration by remember { mutableStateOf("30") }
  var waterGlasses by remember { mutableStateOf("6") }
  var energy by remember { mutableStateOf("Feeling Energetic") }
  var notes by remember { mutableStateOf("") }

  var savedSuccess by remember { mutableStateOf(false) }

  val scrollState = rememberScrollState()

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Daily Health & Wellness Journal", fontWeight = FontWeight.Bold) },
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
        Box(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
          Button(
            onClick = {
              viewModel.saveJournalEntry(
                date = viewModel.todayFormatted,
                workout = workoutDone,
                duration = duration.toIntOrNull() ?: 30,
                meals = "Vegetable Poha, Roti, Dal, Salad",
                water = waterGlasses.toIntOrNull() ?: 6,
                sleep = 7.5f,
                energy = energy,
                mood = "Good",
                skincare = true,
                sports = false,
                recovery = true,
                notes = notes
              )
              savedSuccess = true
            },
            modifier = Modifier.fillMaxWidth().height(48.dp).minimumInteractiveComponentSize()
          ) {
            Icon(Icons.Default.Check, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Save Today's Journal Entry", fontWeight = FontWeight.Bold)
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
        .verticalScroll(scrollState)
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      if (savedSuccess) {
        Card(
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text("Journal entry saved successfully!", modifier = Modifier.padding(16.dp), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
        }
      }

      OutlinedTextField(
        value = workoutDone,
        onValueChange = { workoutDone = it },
        label = { Text("Today's Workout") },
        modifier = Modifier.fillMaxWidth()
      )

      OutlinedTextField(
        value = duration,
        onValueChange = { duration = it },
        label = { Text("Duration (Minutes)") },
        modifier = Modifier.fillMaxWidth()
      )

      OutlinedTextField(
        value = waterGlasses,
        onValueChange = { waterGlasses = it },
        label = { Text("Water Glasses Drank") },
        modifier = Modifier.fillMaxWidth()
      )

      Text("Energy Level", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
      Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("Feeling Energetic", "Normal", "Tired", "Need Rest").forEach { eng ->
          FilterChip(
            selected = energy == eng,
            onClick = { energy = eng },
            label = { Text(eng) }
          )
        }
      }

      OutlinedTextField(
        value = notes,
        onValueChange = { notes = it },
        label = { Text("Personal Notes & Reflections...") },
        modifier = Modifier.fillMaxWidth().height(120.dp)
      )
    }
  }
}
