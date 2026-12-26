package com.example.ui.workout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
fun WeeklyPlannerScreen(
  viewModel: FitLifeViewModel,
  onBack: () -> Unit
) {
  var selectedDay by remember { mutableStateOf("Monday") }
  val days = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")

  val scrollState = rememberScrollState()

  val scheduleDetails = when (selectedDay) {
    "Monday" -> Triple("Chest & Arms", "Vegetable poha, curd, fruit", "Gentle marching, wall push-ups, arm strength")
    "Tuesday" -> Triple("Legs & Balance", "Idli, sambar, fruit", "Bodyweight squats, supported step-ups, balance")
    "Wednesday" -> Triple("Mobility & Recovery", "Besan chilla, curd", "Easy walking, shoulder mobility, relaxed breathing")
    "Thursday" -> Triple("Back & Shoulders", "Oats, milk, nuts", "Supported pulling, shoulder stability, easy walk")
    "Friday" -> Triple("Core & Posture", "Moong dal chilla, curd", "Core stability, posture practice, gentle movement")
    "Saturday" -> Triple("Sports & Recreation", "Vegetable upma, curd", "Cycling, badminton, outdoor games, or dancing")
    else -> Triple("Rest & Weekly Review", "Paratha, curd, fruit", "Comfortable walking, stretching, meal prep")
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Seven-Day Weekly Planner", fontWeight = FontWeight.Bold) },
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
      // Days Selector
      LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        items(days) { day ->
          FilterChip(
            selected = selectedDay == day,
            onClick = { selectedDay = day },
            label = { Text(day) }
          )
        }
      }

      // Day Title Card
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Text(selectedDay, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
          Text("Focus: ${scheduleDetails.first}", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        }
      }

      // Morning Session
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.FitnessCenter, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Text("Morning Routine (up to 30 mins)", fontWeight = FontWeight.Bold)
          }
          Text(scheduleDetails.third, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
      }

      // Meal Suggestions
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.Restaurant, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
            Text("Meal Suggestions", fontWeight = FontWeight.Bold)
          }
          Text(scheduleDetails.second, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
      }

      // Skin Care & Sleep Checklist
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.Face, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
            Text("Skin Care & Recovery Reminders", fontWeight = FontWeight.Bold)
          }
          Text("• Morning gentle cleanse & moisturizer\n• Broad-spectrum sunscreen when outdoors\n• 7-8 hours restful sleep", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
      }
    }
  }
}
