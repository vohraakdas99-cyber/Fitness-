package com.example.ui.workout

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
import com.example.data.RoutineEntity
import com.example.viewmodel.FitLifeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomRoutineBuilderScreen(
  viewModel: FitLifeViewModel,
  onSaved: () -> Unit,
  onBack: () -> Unit
) {
  var routineName by remember { mutableStateOf("My Custom Routine") }
  var selectedDay by remember { mutableStateOf("Monday") }
  var durationMinutes by remember { mutableStateOf("25") }

  val days = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
  val scrollState = rememberScrollState()

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Custom Routine Builder", fontWeight = FontWeight.Bold) },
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
              val routine = RoutineEntity(
                name = routineName,
                coverIllustration = "fitness",
                exercisesJson = "Wall Push-ups, Squats, Mobility",
                totalDurationMinutes = durationMinutes.toIntOrNull() ?: 25,
                assignedDay = selectedDay,
                isFavorite = true
              )
              viewModel.createRoutine(routine)
              onSaved()
            },
            modifier = Modifier.fillMaxWidth().height(48.dp).minimumInteractiveComponentSize()
          ) {
            Icon(Icons.Default.Check, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Save Custom Routine", fontWeight = FontWeight.Bold)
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
      OutlinedTextField(
        value = routineName,
        onValueChange = { routineName = it },
        label = { Text("Routine Name") },
        modifier = Modifier.fillMaxWidth()
      )

      OutlinedTextField(
        value = durationMinutes,
        onValueChange = { durationMinutes = it },
        label = { Text("Total Duration (Minutes)") },
        modifier = Modifier.fillMaxWidth()
      )

      Text("Assign to Day:", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
      Column {
        days.forEach { day ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
          ) {
            RadioButton(selected = selectedDay == day, onClick = { selectedDay = day })
            Spacer(modifier = Modifier.width(8.dp))
            Text(day, color = MaterialTheme.colorScheme.onBackground)
          }
        }
      }

      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Text("Included Exercises", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
          Text("• Wall Push-ups (30s)\n• Bodyweight Squats (45s)\n• Arm Circles & Mobility (30s)\n• Single-Leg Balance (30s)", style = MaterialTheme.typography.bodyMedium)
        }
      }
    }
  }
}
