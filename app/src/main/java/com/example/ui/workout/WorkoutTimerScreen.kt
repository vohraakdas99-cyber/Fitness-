package com.example.ui.workout

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkoutTimerScreen(
  routineName: String,
  initialDurationMinutes: Int,
  onFinishWorkout: (Int) -> Unit,
  onCancel: () -> Unit
) {
  var isRunning by remember { mutableStateOf(true) }
  var secondsLeft by remember { mutableStateOf(45) } // per exercise interval
  var totalSecondsElapsed by remember { mutableStateOf(0) }
  var currentRound by remember { mutableStateOf(1) }
  var isWorkMode by remember { mutableStateOf(true) }
  var currentExerciseStep by remember { mutableStateOf(1) }
  val totalSteps = 6

  var showExitDialog by remember { mutableStateOf(false) }

  BackHandler {
    showExitDialog = true
  }

  // Timer coroutine
  LaunchedEffect(isRunning) {
    while (isRunning) {
      delay(1000L)
      totalSecondsElapsed++
      if (secondsLeft > 0) {
        secondsLeft--
      } else {
        // Switch work / rest or next exercise
        isWorkMode = !isWorkMode
        if (isWorkMode) {
          currentExerciseStep = (currentExerciseStep % totalSteps) + 1
          if (currentExerciseStep == 1) currentRound++
          secondsLeft = 45
        } else {
          secondsLeft = 15 // rest duration
        }
      }
    }
  }

  if (showExitDialog) {
    AlertDialog(
      onDismissRequest = { showExitDialog = false },
      title = { Text("Exit Workout?") },
      text = { Text("Your workout progress will be saved. Are you sure you want to finish or exit?") },
      confirmButton = {
        TextButton(onClick = {
          showExitDialog = false
          onFinishWorkout(totalSecondsElapsed / 60)
        }) {
          Text("Finish & Save")
        }
      },
      dismissButton = {
        TextButton(onClick = { showExitDialog = false }) {
          Text("Resume")
        }
      }
    )
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text(routineName) },
        navigationIcon = {
          IconButton(onClick = { showExitDialog = true }) {
            Icon(Icons.Default.Close, contentDescription = "Exit")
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
        .padding(24.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.SpaceBetween
    ) {
      // Top info
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Badge { Text(if (isWorkMode) "WORK INTERVAL" else "REST BREAK") }
        Badge { Text("Round $currentRound of 3") }
      }

      // Current Exercise & Circular Countdown simulation
      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        Text(
          text = if (isWorkMode) "Step $currentExerciseStep: Wall & Modified Push-ups" else "Rest & Breathe",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onBackground
        )

        Surface(
          shape = CircleShape,
          color = if (isWorkMode) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.secondaryContainer,
          modifier = Modifier.size(200.dp)
        ) {
          Box(contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
              Text(
                text = String.format("%02d:%02d", secondsLeft / 60, secondsLeft % 60),
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = if (isWorkMode) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSecondaryContainer
              )
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = if (isWorkMode) "Remaining" else "Resting",
                style = MaterialTheme.typography.bodyMedium,
                color = if (isWorkMode) MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
              )
            }
          }
        }

        Text(
          text = "Total elapsed: ${totalSecondsElapsed / 60}m ${totalSecondsElapsed % 60}s",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }

      // Controls
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
      ) {
        IconButton(
          onClick = {
            if (secondsLeft > 5) secondsLeft -= 5
          },
          modifier = Modifier.size(48.dp).minimumInteractiveComponentSize()
        ) {
          Icon(Icons.Default.Replay5, contentDescription = "Rewind 5s")
        }

        FloatingActionButton(
          onClick = { isRunning = !isRunning },
          containerColor = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(64.dp)
        ) {
          Icon(
            imageVector = if (isRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
            contentDescription = if (isRunning) "Pause" else "Play",
            tint = MaterialTheme.colorScheme.onPrimary
          )
        }

        IconButton(
          onClick = {
            secondsLeft = 0 // Skip interval
          },
          modifier = Modifier.size(48.dp).minimumInteractiveComponentSize()
        ) {
          Icon(Icons.Default.SkipNext, contentDescription = "Skip interval")
        }
      }

      // Finish Button
      Button(
        onClick = { onFinishWorkout(totalSecondsElapsed / 60) },
        modifier = Modifier.fillMaxWidth().height(48.dp).minimumInteractiveComponentSize(),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.errorContainer, contentColor = MaterialTheme.colorScheme.onErrorContainer)
      ) {
        Icon(Icons.Default.Check, contentDescription = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text("Finish & Save Workout", fontWeight = FontWeight.Bold)
      }
    }
  }
}
