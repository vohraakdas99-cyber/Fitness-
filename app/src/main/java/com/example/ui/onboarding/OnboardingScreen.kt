package com.example.ui.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.viewmodel.FitLifeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingScreen(viewModel: FitLifeViewModel, onFinished: () -> Unit) {
  var step by remember { mutableStateOf(1) }
  var name by remember { mutableStateOf("Aarav") }
  var ageGroup by remember { mutableStateOf("Adult (18-40)") }
  var language by remember { mutableStateOf("English") }
  var foodPref by remember { mutableStateOf("Vegetarian") }
  var allergies by remember { mutableStateOf("None") }
  var budget by remember { mutableStateOf("500") }
  var equipment by remember { mutableStateOf("Bodyweight only") }
  var experience by remember { mutableStateOf("Beginner") }
  var goal by remember { mutableStateOf("General Fitness & Health") }

  val scrollState = rememberScrollState()

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("FitLife Studio Pro — Welcome (Step $step of 3)") },
        colors = TopAppBarDefaults.topAppBarColors(
          containerColor = MaterialTheme.colorScheme.surface,
          titleContentColor = MaterialTheme.colorScheme.onSurface
        )
      )
    }
  ) { padding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .background(MaterialTheme.colorScheme.background)
        .verticalScroll(scrollState)
        .padding(24.dp),
      verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
      when (step) {
        1 -> {
          Text("Personal & Language Preferences", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
          Text("Tell us a bit about yourself to personalize your fitness and daily wellness journey.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

          OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Your Preferred Name or Nickname") },
            modifier = Modifier.fillMaxWidth()
          )

          Text("Select Language:", style = MaterialTheme.typography.titleMedium)
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("English", "Hindi", "Gujarati").forEach { lang ->
              FilterChip(
                selected = language == lang,
                onClick = { language = lang },
                label = { Text(lang) }
              )
            }
          }

          Text("Age Group:", style = MaterialTheme.typography.titleMedium)
          listOf("Youth (13-17)", "Adult (18-40)", "Master (40+)").forEach { ag ->
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.fillMaxWidth()
            ) {
              RadioButton(selected = ageGroup == ag, onClick = { ageGroup = ag })
              Spacer(modifier = Modifier.width(8.dp))
              Text(ag, color = MaterialTheme.colorScheme.onBackground)
            }
          }
        }
        2 -> {
          Text("Nutrition & Food Preferences", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
          Text("We respect your diet and food choices. No restrictive calorie counting or fasting required.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

          Text("Food Preference:", style = MaterialTheme.typography.titleMedium)
          listOf("Vegetarian", "Egg-based", "Non-vegetarian").forEach { fp ->
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.fillMaxWidth()
            ) {
              RadioButton(selected = foodPref == fp, onClick = { foodPref = fp })
              Spacer(modifier = Modifier.width(8.dp))
              Text(fp, color = MaterialTheme.colorScheme.onBackground)
            }
          }

          OutlinedTextField(
            value = allergies,
            onValueChange = { allergies = it },
            label = { Text("Food Allergies / Ingredients to Avoid (Optional)") },
            modifier = Modifier.fillMaxWidth()
          )

          OutlinedTextField(
            value = budget,
            onValueChange = { budget = it },
            label = { Text("Approximate Daily Food Budget (₹ / $)") },
            modifier = Modifier.fillMaxWidth()
          )
        }
        3 -> {
          Text("Workout & Goals", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
          Text("Prioritizing health, strength, enjoyment, recovery, and consistency.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

          Text("Available Equipment:", style = MaterialTheme.typography.titleMedium)
          listOf("Bodyweight only", "Resistance bands", "Pull-up bar & dumbbells", "Home gym setup").forEach { eq ->
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.fillMaxWidth()
            ) {
              RadioButton(selected = equipment == eq, onClick = { equipment = eq })
              Spacer(modifier = Modifier.width(8.dp))
              Text(eq, color = MaterialTheme.colorScheme.onBackground)
            }
          }

          Text("Fitness Experience:", style = MaterialTheme.typography.titleMedium)
          listOf("Beginner", "Intermediate", "Experienced").forEach { exp ->
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.fillMaxWidth()
            ) {
              RadioButton(selected = experience == exp, onClick = { experience = exp })
              Spacer(modifier = Modifier.width(8.dp))
              Text(exp, color = MaterialTheme.colorScheme.onBackground)
            }
          }

          Text("Main Goal:", style = MaterialTheme.typography.titleMedium)
          listOf("General Fitness & Health", "Strength & Posture", "Flexibility & Mobility", "Energy & Sports").forEach { g ->
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.fillMaxWidth()
            ) {
              RadioButton(selected = goal == g, onClick = { goal = g })
              Spacer(modifier = Modifier.width(8.dp))
              Text(g, color = MaterialTheme.colorScheme.onBackground)
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        if (step > 1) {
          OutlinedButton(
            onClick = { step-- },
            modifier = Modifier.height(48.dp).minimumInteractiveComponentSize()
          ) {
            Text("Back")
          }
        } else {
          TextButton(
            onClick = {
              viewModel.completeOnboarding(name, ageGroup, language, foodPref, allergies, budget, equipment, experience, goal)
              onFinished()
            },
            modifier = Modifier.height(48.dp).minimumInteractiveComponentSize()
          ) {
            Text("Skip")
          }
        }

        Button(
          onClick = {
            if (step < 3) {
              step++
            } else {
              viewModel.completeOnboarding(name, ageGroup, language, foodPref, allergies, budget, equipment, experience, goal)
              onFinished()
            }
          },
          modifier = Modifier.height(48.dp).minimumInteractiveComponentSize()
        ) {
          Text(if (step == 3) "Get Started" else "Next")
        }
      }
    }
  }
}
