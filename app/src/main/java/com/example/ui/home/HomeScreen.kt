package com.example.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.UserEntity
import com.example.viewmodel.FitLifeViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HomeScreen(
  viewModel: FitLifeViewModel,
  user: UserEntity?,
  onStartWorkout: () -> Unit,
  onNavigateFood: () -> Unit,
  onNavigateSkin: () -> Unit,
  onNavigateSleep: () -> Unit,
  onNavigateJournal: () -> Unit
) {
  val lang = user?.language ?: "English"
  val name = user?.name ?: "Aarav"
  val greeting = viewModel.translate("good_morning", lang)

  val sdf = SimpleDateFormat("EEEE, MMMM d", Locale.getDefault())
  val currentDate = sdf.format(Date())

  var waterCount by remember { mutableStateOf(5) }
  var skinChecked by remember { mutableStateOf(false) }

  val scrollState = rememberScrollState()

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .verticalScroll(scrollState)
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // Header
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column {
        Text("$greeting, $name!", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
        Text(currentDate, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
      }
      Surface(
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.primaryContainer,
        modifier = Modifier.size(48.dp)
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(Icons.Default.Person, contentDescription = "Profile", tint = MaterialTheme.colorScheme.onPrimaryContainer)
        }
      }
    }

    // Daily Motivation Card
    Card(
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
      shape = RoundedCornerShape(16.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Icon(Icons.Default.Favorite, contentDescription = "Motivation", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(32.dp))
        Column {
          Text("Daily Wellness Thought", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
          Text("Consistency and joyful movement matter more than speed. Take care of your body and mind today!", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
      }
    }

    // Quick Workout Banner
    Card(
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
      shape = RoundedCornerShape(16.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text("Today's Selected Routine", color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f), style = MaterialTheme.typography.bodySmall)
            Text("Chest & Arms Beginner Session", color = MaterialTheme.colorScheme.onPrimary, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
          }
          Badge { Text("30 mins") }
        }
        Button(
          onClick = onStartWorkout,
          colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.onPrimary, contentColor = MaterialTheme.colorScheme.primary),
          modifier = Modifier.fillMaxWidth().height(48.dp).minimumInteractiveComponentSize()
        ) {
          Icon(Icons.Default.PlayArrow, contentDescription = null)
          Spacer(modifier = Modifier.width(8.dp))
          Text("Quick Start Workout", fontWeight = FontWeight.Bold)
        }
      }
    }

    // Weekly Calendar Strip
    Text("This Week", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun").forEachIndexed { index, day ->
        val isToday = index == 0
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = if (isToday) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
          modifier = Modifier.size(48.dp, 64.dp)
        ) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
          ) {
            Text(day, style = MaterialTheme.typography.bodySmall, color = if (isToday) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(4.dp))
            Text("${15 + index}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = if (isToday) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface)
          }
        }
      }
    }

    // Daily Habit Check-ins
    Text("Daily Habits & Check-ins", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      // Water Tracker Card
      Card(
        modifier = Modifier.weight(1f).clickable { waterCount++ },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Icon(Icons.Default.WaterDrop, contentDescription = "Water", tint = MaterialTheme.colorScheme.primary)
          Text("Water Intake", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
          Text("$waterCount / 8 glasses", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
        }
      }

      // Skin Care Card
      Card(
        modifier = Modifier.weight(1f).clickable { skinChecked = !skinChecked },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Icon(Icons.Default.Face, contentDescription = "Skin Care", tint = MaterialTheme.colorScheme.secondary)
          Text("Skin Care", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
          Text(if (skinChecked) "Completed" else "Tap to check", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
        }
      }
    }

    // Navigation Shortcuts
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      Button(
        onClick = onNavigateFood,
        modifier = Modifier.weight(1f).height(48.dp).minimumInteractiveComponentSize(),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surfaceVariant, contentColor = MaterialTheme.colorScheme.onSurface)
      ) {
        Icon(Icons.Default.Restaurant, contentDescription = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text("Meal Planner")
      }

      Button(
        onClick = onNavigateJournal,
        modifier = Modifier.weight(1f).height(48.dp).minimumInteractiveComponentSize(),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surfaceVariant, contentColor = MaterialTheme.colorScheme.onSurface)
      ) {
        Icon(Icons.Default.Book, contentDescription = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text("Daily Journal")
      }
    }
  }
}
