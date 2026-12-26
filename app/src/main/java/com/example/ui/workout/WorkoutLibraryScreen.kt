package com.example.ui.workout

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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
import com.example.data.ExerciseEntity
import com.example.viewmodel.FitLifeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkoutLibraryScreen(
  viewModel: FitLifeViewModel,
  exercises: List<ExerciseEntity>,
  onSelectExercise: (ExerciseEntity) -> Unit,
  onStartRoutine: () -> Unit,
  onOpenCustomBuilder: () -> Unit,
  onOpenWeeklyPlanner: () -> Unit
) {
  var searchQuery by remember { mutableStateOf("") }
  var selectedCategory by remember { mutableStateOf("All") }

  val categories = listOf("All", "No Equipment", "Chair Exercises", "Wall Exercises", "Pull-up Bar")

  val filteredExercises = exercises.filter { ex ->
    val matchesSearch = ex.title.contains(searchQuery, ignoreCase = true) || ex.category.contains(searchQuery, ignoreCase = true)
    val matchesCategory = selectedCategory == "All" || ex.category.equals(selectedCategory, ignoreCase = true)
    matchesSearch && matchesCategory
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Home Workout & Equipment Filter", fontWeight = FontWeight.Bold) },
        actions = {
          IconButton(onClick = onOpenWeeklyPlanner) {
            Icon(Icons.Default.CalendarMonth, contentDescription = "Weekly Planner")
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
      )
    },
    floatingActionButton = {
      FloatingActionButton(
        onClick = onOpenCustomBuilder,
        containerColor = MaterialTheme.colorScheme.primary
      ) {
        Icon(Icons.Default.Add, contentDescription = "Create Routine")
      }
    }
  ) { padding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .background(MaterialTheme.colorScheme.background)
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      // Search Bar
      OutlinedTextField(
        value = searchQuery,
        onValueChange = { searchQuery = it },
        placeholder = { Text("Search home workouts (e.g. chair, wall, no equipment)...") },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
      )

      // Equipment Categories Filter
      Text("Home Equipment Filter", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
      LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        items(categories) { cat ->
          FilterChip(
            selected = selectedCategory == cat,
            onClick = { selectedCategory = cat },
            label = { Text(cat) }
          )
        }
      }

      // Action Buttons
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        Button(
          onClick = onStartRoutine,
          modifier = Modifier.weight(1f).height(48.dp).minimumInteractiveComponentSize()
        ) {
          Icon(Icons.Default.PlayArrow, contentDescription = null)
          Spacer(modifier = Modifier.width(4.dp))
          Text("Start Workout")
        }
        OutlinedButton(
          onClick = onOpenCustomBuilder,
          modifier = Modifier.weight(1f).height(48.dp).minimumInteractiveComponentSize()
        ) {
          Icon(Icons.Default.Edit, contentDescription = null)
          Spacer(modifier = Modifier.width(4.dp))
          Text("Build Routine")
        }
      }

      Spacer(modifier = Modifier.height(4.dp))
      Text("Matching Exercises (${filteredExercises.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

      // Exercise List
      LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
      ) {
        items(filteredExercises) { ex ->
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .clickable { onSelectExercise(ex) },
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(16.dp)
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Text(ex.title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Badge { Text(ex.equipmentNeeded) }
              }
              Text(ex.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
              Divider()
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Text("Duration/Reps: ${ex.durationOrReps}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                Text("Rest: ${ex.restGuidance}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
              }
            }
          }
        }
      }
    }
  }
}
