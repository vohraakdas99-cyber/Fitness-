package com.example.ui.skincare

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
import com.example.viewmodel.FitLifeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SkinCareScreen(
  viewModel: FitLifeViewModel,
  onBack: () -> Unit
) {
  var morningDone by remember { mutableStateOf(false) }
  var eveningDone by remember { mutableStateOf(false) }
  var skinNotes by remember { mutableStateOf("") }

  val scrollState = rememberScrollState()

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Skin Care & Daily Hygiene", fontWeight = FontWeight.Bold) },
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
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Text("Gentle & Safe Skin Care", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
          Text("Focus on gentle cleansing, hydration, and broad-spectrum sun protection. Avoid harsh treatments or skin-lightening claims.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f))
        }
      }

      // Morning Routine
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier.padding(16.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text("Morning Routine", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text("Gentle cleanser, light moisturizer, and broad-spectrum sunscreen when outdoors.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
          }
          Checkbox(checked = morningDone, onCheckedChange = { morningDone = it })
        }
      }

      // Evening Routine
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier.padding(16.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text("Evening Routine", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text("Gentle cleansing and soothing moisturizer before bedtime.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
          }
          Checkbox(checked = eveningDone, onCheckedChange = { eveningDone = it })
        }
      }

      OutlinedTextField(
        value = skinNotes,
        onValueChange = { skinNotes = it },
        label = { Text("Notes on skin comfort, dryness, or irritation...") },
        modifier = Modifier.fillMaxWidth()
      )
    }
  }
}
