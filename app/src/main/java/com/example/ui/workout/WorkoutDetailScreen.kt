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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ExerciseEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkoutDetailScreen(
  exercise: ExerciseEntity,
  onBack: () -> Unit,
  onStartTimerForExercise: () -> Unit
) {
  val scrollState = rememberScrollState()

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text(exercise.title, fontWeight = FontWeight.Bold) },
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
            onClick = onStartTimerForExercise,
            modifier = Modifier.fillMaxWidth().height(48.dp).minimumInteractiveComponentSize()
          ) {
            Icon(Icons.Default.PlayArrow, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Start Exercise Timer & Rest Break", fontWeight = FontWeight.Bold)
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
      // Header Card
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Badge { Text(exercise.category) }
            Badge { Text(exercise.equipmentNeeded) }
          }
          Spacer(modifier = Modifier.height(4.dp))
          Text(exercise.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
          Text(exercise.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
      }

      // Demonstration & Animation Preview Card
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          Icon(Icons.Default.PlayCircle, contentDescription = "Demo", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
          Text("Movement Demonstration System", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
          Text("• Starting Position: Stable alignment\n• Step 1 & 2: Controlled movement\n• Step 3: Return to start", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
        }
      }

      // Instructions in English & Hindi
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Text("Instructions (English & Hindi / हिन्दी)", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
          Text(exercise.instructions, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
        }
      }

      // Breathing Guidance & Safety Tips
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Text("Breathing Guidance", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
          Text("Inhale gently during the starting or lowering phase; exhale steadily during the exertion or pushing phase.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

          Divider()

          Text("Safety Tips & Form", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
          Text("• Never rush through movements.\n• Stop immediately if you feel sharp pain or discomfort.\n• Ensure all equipment (chairs, walls, bars) is secure and stable.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
      }
    }
  }
}
