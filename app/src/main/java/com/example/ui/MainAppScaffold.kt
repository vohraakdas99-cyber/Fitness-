package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.data.*
import com.example.ui.food.FoodPlannerScreen
import com.example.ui.food.GroceryBudgetScreen
import com.example.ui.help.HelpScreen
import com.example.ui.history.HistoryCalendarScreen
import com.example.ui.home.HomeScreen
import com.example.ui.journal.DailyJournalScreen
import com.example.ui.posture.PostureGrowthScreen
import com.example.ui.progress.ProgressDashboardScreen
import com.example.ui.settings.SettingsScreen
import com.example.ui.skincare.SkinCareScreen
import com.example.ui.sleep.SleepRecoveryScreen
import com.example.ui.workout.*
import com.example.viewmodel.FitLifeViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScaffold(
  viewModel: FitLifeViewModel,
  user: UserEntity?,
  exercises: List<ExerciseEntity>,
  routines: List<RoutineEntity>,
  journals: List<JournalEntity>,
  groceryItems: List<GroceryItemEntity>
) {
  var currentTab by remember { mutableStateOf("home") } // home, workout, food, records, profile
  var currentSubScreen by remember { mutableStateOf<String?>(null) } // skincare, sleep, grocery, posture, journal, history, progress, settings, help, choose_workout, timer, detail, builder, weekly
  var selectedExerciseForDetail by remember { mutableStateOf<ExerciseEntity?>(null) }
  var activeTimerRoutine by remember { mutableStateOf<Pair<String, Int>?>(null) }

  val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
  val scope = rememberCoroutineScope()

  ModalNavigationDrawer(
    drawerState = drawerState,
    drawerContent = {
      ModalDrawerSheet(
        modifier = Modifier.width(300.dp)
      ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text("FitLife Studio Pro", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(horizontal = 24.dp), color = MaterialTheme.colorScheme.primary)
        Text("Wellness & Fitness", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(horizontal = 24.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.height(16.dp))
        Divider()

        NavigationDrawerItem(
          icon = { Icon(Icons.Default.Face, contentDescription = null) },
          label = { Text("Skin Care Routine") },
          selected = false,
          onClick = {
            scope.launch { drawerState.close() }
            currentSubScreen = "skincare"
          }
        )
        NavigationDrawerItem(
          icon = { Icon(Icons.Default.Bedtime, contentDescription = null) },
          label = { Text("Sleep & Recovery") },
          selected = false,
          onClick = {
            scope.launch { drawerState.close() }
            currentSubScreen = "sleep"
          }
        )
        NavigationDrawerItem(
          icon = { Icon(Icons.Default.ShoppingCart, contentDescription = null) },
          label = { Text("Grocery & Budget") },
          selected = false,
          onClick = {
            scope.launch { drawerState.close() }
            currentSubScreen = "grocery"
          }
        )
        NavigationDrawerItem(
          icon = { Icon(Icons.Default.Accessibility, contentDescription = null) },
          label = { Text("Posture & Growth") },
          selected = false,
          onClick = {
            scope.launch { drawerState.close() }
            currentSubScreen = "posture"
          }
        )
        NavigationDrawerItem(
          icon = { Icon(Icons.Default.History, contentDescription = null) },
          label = { Text("History & Calendar") },
          selected = false,
          onClick = {
            scope.launch { drawerState.close() }
            currentSubScreen = "history"
          }
        )
        NavigationDrawerItem(
          icon = { Icon(Icons.Default.Settings, contentDescription = null) },
          label = { Text("Settings") },
          selected = false,
          onClick = {
            scope.launch { drawerState.close() }
            currentSubScreen = "settings"
          }
        )
        NavigationDrawerItem(
          icon = { Icon(Icons.Default.Help, contentDescription = null) },
          label = { Text("Help & Instructions") },
          selected = false,
          onClick = {
            scope.launch { drawerState.close() }
            currentSubScreen = "help"
          }
        )
      }
    }
  ) {
    Scaffold(
      topBar = {
        TopAppBar(
          title = { Text(viewModel.translate("app_title", user?.language ?: "English")) },
          navigationIcon = {
            IconButton(onClick = { scope.launch { drawerState.open() } }) {
              Icon(Icons.Default.Menu, contentDescription = "Menu")
            }
          },
          colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
        )
      },
      bottomBar = {
        NavigationBar(
          containerColor = MaterialTheme.colorScheme.surface,
          modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
        ) {
          NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") },
            selected = currentTab == "home" && currentSubScreen == null,
            onClick = {
              currentTab = "home"
              currentSubScreen = null
            }
          )
          NavigationBarItem(
            icon = { Icon(Icons.Default.FitnessCenter, contentDescription = "Workout") },
            label = { Text("Workout") },
            selected = currentTab == "workout" && currentSubScreen == null,
            onClick = {
              currentTab = "workout"
              currentSubScreen = null
            }
          )
          NavigationBarItem(
            icon = { Icon(Icons.Default.Restaurant, contentDescription = "Food") },
            label = { Text("Food") },
            selected = currentTab == "food" && currentSubScreen == null,
            onClick = {
              currentTab = "food"
              currentSubScreen = null
            }
          )
          NavigationBarItem(
            icon = { Icon(Icons.Default.Book, contentDescription = "Records") },
            label = { Text("Records") },
            selected = currentTab == "records" && currentSubScreen == null,
            onClick = {
              currentTab = "records"
              currentSubScreen = null
            }
          )
          NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
            label = { Text("Profile") },
            selected = currentTab == "profile" && currentSubScreen == null,
            onClick = {
              currentTab = "profile"
              currentSubScreen = null
            }
          )
        }
      }
    ) { padding ->
      Box(modifier = Modifier.padding(padding).fillMaxSize()) {
        when {
          activeTimerRoutine != null -> {
            val (routineName, duration) = activeTimerRoutine!!
            WorkoutTimerScreen(
              routineName = routineName,
              initialDurationMinutes = duration,
              onFinishWorkout = { totalMins ->
                activeTimerRoutine = null
                currentSubScreen = null
              },
              onCancel = { activeTimerRoutine = null }
            )
          }
          selectedExerciseForDetail != null -> {
            WorkoutDetailScreen(
              exercise = selectedExerciseForDetail!!,
              onBack = { selectedExerciseForDetail = null },
              onStartTimerForExercise = {
                val ex = selectedExerciseForDetail!!
                selectedExerciseForDetail = null
                activeTimerRoutine = Pair(ex.title, 5)
              }
            )
          }
          currentSubScreen == "skincare" -> SkinCareScreen(viewModel) { currentSubScreen = null }
          currentSubScreen == "sleep" -> SleepRecoveryScreen(viewModel) { currentSubScreen = null }
          currentSubScreen == "grocery" -> GroceryBudgetScreen(viewModel, groceryItems) { currentSubScreen = null }
          currentSubScreen == "posture" -> PostureGrowthScreen(viewModel) { currentSubScreen = null }
          currentSubScreen == "journal" -> DailyJournalScreen(viewModel) { currentSubScreen = null }
          currentSubScreen == "history" -> HistoryCalendarScreen(viewModel, journals) { currentSubScreen = null }
          currentSubScreen == "progress" -> ProgressDashboardScreen(viewModel) { currentSubScreen = null }
          currentSubScreen == "settings" -> SettingsScreen(viewModel, user) { currentSubScreen = null }
          currentSubScreen == "help" -> HelpScreen { currentSubScreen = null }
          currentSubScreen == "choose_workout" -> ChooseWorkoutScreen(
            viewModel = viewModel,
            onStartTimerSession = { name, dur -> activeTimerRoutine = Pair(name, dur) },
            onOpenBuilder = { currentSubScreen = "builder" },
            onBack = { currentSubScreen = null }
          )
          currentSubScreen == "builder" -> CustomRoutineBuilderScreen(
            viewModel = viewModel,
            onSaved = { currentSubScreen = null },
            onBack = { currentSubScreen = null }
          )
          currentSubScreen == "weekly" -> WeeklyPlannerScreen(viewModel) { currentSubScreen = null }

          else -> {
            when (currentTab) {
              "home" -> HomeScreen(
                viewModel = viewModel,
                user = user,
                onStartWorkout = { currentSubScreen = "choose_workout" },
                onNavigateFood = { currentTab = "food" },
                onNavigateSkin = { currentSubScreen = "skincare" },
                onNavigateSleep = { currentSubScreen = "sleep" },
                onNavigateJournal = { currentSubScreen = "journal" }
              )
              "workout" -> WorkoutLibraryScreen(
                viewModel = viewModel,
                exercises = exercises,
                onSelectExercise = { ex -> selectedExerciseForDetail = ex },
                onStartRoutine = { currentSubScreen = "choose_workout" },
                onOpenCustomBuilder = { currentSubScreen = "builder" },
                onOpenWeeklyPlanner = { currentSubScreen = "weekly" }
              )
              "food" -> FoodPlannerScreen(
                viewModel = viewModel,
                onOpenGrocery = { currentSubScreen = "grocery" },
                onBack = { currentTab = "home" }
              )
              "records" -> ProgressDashboardScreen(viewModel) { currentTab = "home" }
              "profile" -> SettingsScreen(viewModel, user) { currentTab = "home" }
            }
          }
        }
      }
    }
  }
}
