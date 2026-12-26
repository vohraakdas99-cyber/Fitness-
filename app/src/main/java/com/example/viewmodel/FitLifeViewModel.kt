package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class FitLifeViewModel(application: Application) : AndroidViewModel(application) {
  private val repository = FitLifeRepository(application)

  val userProfile: StateFlow<UserEntity?> = repository.userProfile
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

  val allExercises: StateFlow<List<ExerciseEntity>> = repository.allExercises
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val allRoutines: StateFlow<List<RoutineEntity>> = repository.allRoutines
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val allJournals: StateFlow<List<JournalEntity>> = repository.allJournals
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val allGroceryItems: StateFlow<List<GroceryItemEntity>> = repository.allGroceryItems
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  // Current selected day for planner / meals
  private val _selectedDay = MutableStateFlow("Monday")
  val selectedDay: StateFlow<String> = _selectedDay

  fun setSelectedDay(day: String) {
    _selectedDay.value = day
  }

  // Timer State
  private val _timerActive = MutableStateFlow(false)
  val timerActive: StateFlow<Boolean> = _timerActive

  private val _timerPaused = MutableStateFlow(false)
  val timerPaused: StateFlow<Boolean> = _timerPaused

  private val _currentSecondsLeft = MutableStateFlow(30)
  val currentSecondsLeft: StateFlow<Int> = _currentSecondsLeft

  private val _totalSessionSeconds = MutableStateFlow(300)
  val totalSessionSeconds: StateFlow<Int> = _totalSessionSeconds

  private val _currentExerciseIndex = MutableStateFlow(0)
  val currentExerciseIndex: StateFlow<Int> = _currentExerciseIndex

  private val _currentRound = MutableStateFlow(1)
  val currentRound: StateFlow<Int> = _currentRound

  private val _timerWorkMode = MutableStateFlow(true) // true = work, false = rest
  val timerWorkMode: StateFlow<Boolean> = _timerWorkMode

  // User actions
  fun saveUserProfile(user: UserEntity) {
    viewModelScope.launch {
      repository.saveUser(user)
    }
  }

  fun saveUser(user: UserEntity) = saveUserProfile(user)

  fun completeOnboarding(
    name: String,
    ageGroup: String,
    language: String,
    foodPref: String,
    allergies: String,
    budget: String,
    equipment: String,
    experience: String,
    goal: String
  ) {
    viewModelScope.launch {
      val current = repository.getUserProfileSync() ?: UserEntity()
      val updated = current.copy(
        name = if (name.isNotBlank()) name else "Aarav",
        ageGroup = ageGroup,
        language = language,
        foodPreference = foodPref,
        foodAllergies = allergies,
        dailyFoodBudget = budget,
        equipment = equipment,
        experience = experience,
        mainGoal = goal,
        isOnboardingCompleted = true
      )
      repository.saveUser(updated)
    }
  }

  fun updateRoutine(routine: RoutineEntity) {
    viewModelScope.launch {
      repository.updateRoutine(routine)
    }
  }

  fun createRoutine(routine: RoutineEntity) {
    viewModelScope.launch {
      repository.insertRoutine(routine)
    }
  }

  fun deleteRoutine(routine: RoutineEntity) {
    viewModelScope.launch {
      repository.deleteRoutine(routine)
    }
  }

  fun updateMeal(meal: MealEntity) {
    viewModelScope.launch {
      repository.updateMeal(meal)
    }
  }

  fun addGroceryItem(item: GroceryItemEntity) {
    viewModelScope.launch {
      repository.insertGroceryItem(item)
    }
  }

  fun updateGroceryItem(item: GroceryItemEntity) {
    viewModelScope.launch {
      repository.updateGroceryItem(item)
    }
  }

  fun deleteGroceryItem(item: GroceryItemEntity) {
    viewModelScope.launch {
      repository.deleteGroceryItem(item)
    }
  }

  fun saveJournalEntry(
    date: String,
    workout: String,
    duration: Int,
    meals: String,
    water: Int,
    sleep: Float,
    energy: String,
    mood: String,
    skincare: Boolean,
    sports: Boolean,
    recovery: Boolean,
    notes: String
  ) {
    viewModelScope.launch {
      val journal = JournalEntity(
        date = date,
        workoutDone = workout,
        durationMinutes = duration,
        mealsEaten = meals,
        waterGlasses = water,
        sleepHours = sleep,
        energyLevel = energy,
        mood = mood,
        skincareDone = skincare,
        sportsDone = sports,
        recoveryDone = recovery,
        notes = notes
      )
      repository.saveJournal(journal)
    }
  }

  // Get today's date formatted as YYYY-MM-DD
  val todayFormatted: String
    get() {
      val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
      return sdf.format(Date())
    }

  // Translations / Language helper
  fun translate(key: String, lang: String): String {
    return when (lang) {
      "Hindi" -> when (key) {
        "app_title" -> "फिटलाइफ स्टूडियो प्रो"
        "home" -> "होम"
        "workout" -> "व्यायाम"
        "food" -> "आहार"
        "records" -> "रिकॉर्ड"
        "profile" -> "प्रोफ़ाइल"
        "good_morning" -> "शुभ प्रभात"
        "good_afternoon" -> "नमस्कार"
        "good_evening" -> "शुभ संध्या"
        "today_workout" -> "आज का वर्कआउट"
        "start_workout" -> "वर्कआउट शुरू करें"
        "skin_care" -> "स्किन केयर"
        "sleep_recovery" -> "नींद और रिकवरी"
        "grocery_budget" -> "किराना बजट"
        "posture_growth" -> "मुद्रा और स्वास्थ्य"
        "daily_journal" -> "दैनिक जर्नल"
        "history" -> "इतिहास"
        "settings" -> "सेटिंग्स"
        "help" -> "सहायता"
        else -> key
      }
      "Gujarati" -> when (key) {
        "app_title" -> "ફિટલાઇફ સ્ટુડિયો પ્રો"
        "home" -> "હોમ"
        "workout" -> "કસરત"
        "food" -> "ખોરાક"
        "records" -> "રેકોર્ડ"
        "profile" -> "પ્રોફાઈલ"
        "good_morning" -> "શુભ સવાર"
        "good_afternoon" -> "નમસ્કાર"
        "good_evening" -> "શુભ સંધ્યા"
        "today_workout" -> "આજની કસરત"
        "start_workout" -> "કસરત શરૂ કરો"
        "skin_care" -> "ત્વચા સંભાળ"
        "sleep_recovery" -> "ઊંઘ અને આરામ"
        "grocery_budget" -> "કરિયાણાનું બજેટ"
        "posture_growth" -> "મુદ્રા અને વિકાસ"
        "daily_journal" -> "દૈનિક જર્નલ"
        "history" -> "ઇતિહાસ"
        "settings" -> "સેટિંગ્સ"
        "help" -> "મદદ"
        else -> key
      }
      else -> when (key) {
        "app_title" -> "FitLife Studio Pro"
        "home" -> "Home"
        "workout" -> "Workout"
        "food" -> "Food"
        "records" -> "Records"
        "profile" -> "Profile"
        "good_morning" -> "Good Morning"
        "good_afternoon" -> "Good Afternoon"
        "good_evening" -> "Good Evening"
        "today_workout" -> "Today's Workout"
        "start_workout" -> "Start Workout"
        "skin_care" -> "Skin Care"
        "sleep_recovery" -> "Sleep & Recovery"
        "grocery_budget" -> "Grocery & Budget"
        "posture_growth" -> "Posture & Growth"
        "daily_journal" -> "Daily Journal"
        "history" -> "History & Calendar"
        "settings" -> "Settings"
        "help" -> "Help & Instructions"
        else -> key
      }
    }
  }
}
