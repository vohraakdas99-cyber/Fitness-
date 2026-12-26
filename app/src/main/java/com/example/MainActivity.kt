package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.ui.MainAppScaffold
import com.example.ui.onboarding.OnboardingScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.FitLifeViewModel

class MainActivity : ComponentActivity() {
  private val viewModel: FitLifeViewModel by viewModels()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      val user by viewModel.userProfile.collectAsState()
      val exercises by viewModel.allExercises.collectAsState()
      val routines by viewModel.allRoutines.collectAsState()
      val journals by viewModel.allJournals.collectAsState()
      val groceryItems by viewModel.allGroceryItems.collectAsState()

      MyApplicationTheme(darkTheme = user?.darkMode ?: true) {
        Surface(modifier = Modifier.fillMaxSize()) {
          if (user == null || !user!!.isOnboardingCompleted) {
            OnboardingScreen(viewModel = viewModel) {
              // Onboarding finished callback
            }
          } else {
            MainAppScaffold(
              viewModel = viewModel,
              user = user,
              exercises = exercises,
              routines = routines,
              journals = journals,
              groceryItems = groceryItems
            )
          }
        }
      }
    }
  }
}
