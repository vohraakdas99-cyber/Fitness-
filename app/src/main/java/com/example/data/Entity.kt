package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserEntity(
  @PrimaryKey val id: Long = 1L,
  val name: String = "",
  val ageGroup: String = "Adult",
  val language: String = "English",
  val foodPreference: String = "Vegetarian",
  val foodAllergies: String = "",
  val dailyFoodBudget: String = "500",
  val equipment: String = "Bodyweight only",
  val morningWorkoutTime: String = "07:00 AM",
  val workSchedule: String = "9 AM - 5 PM",
  val sleepTime: String = "10:30 PM",
  val wakeTime: String = "06:30 AM",
  val experience: String = "Beginner",
  val mainGoal: String = "General Fitness & Health",
  val limitations: String = "None",
  val isOnboardingCompleted: Boolean = false,
  val darkMode: Boolean = true,
  val timerSound: Boolean = true,
  val vibration: Boolean = true,
  val voiceGuidance: Boolean = false
)

@Entity(tableName = "exercises")
data class ExerciseEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0L,
  val title: String,
  val category: String, // Chest, Back, Legs, Core, Mobility, Stretching, Balance, Warm-up, Cool-down, Recovery, Walking
  val description: String,
  val musclesInvolved: String,
  val difficulty: String, // Beginner, Intermediate
  val equipmentNeeded: String,
  val instructions: String,
  val durationOrReps: String,
  val restGuidance: String,
  val easierAlternative: String,
  val commonMistakes: String,
  val isFavorite: Boolean = false
)

@Entity(tableName = "routines")
data class RoutineEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0L,
  val name: String,
  val coverIllustration: String,
  val exercisesJson: String, // comma separated or JSON of exercise IDs
  val totalDurationMinutes: Int,
  val isFavorite: Boolean = false,
  val assignedDay: String = "Monday"
)

@Entity(tableName = "meals")
data class MealEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0L,
  val dayOfWeek: String, // Monday, Tuesday, etc.
  val mealType: String, // Breakfast, Lunch, Snack, Dinner
  val title: String,
  val description: String,
  val foodPreference: String, // Vegetarian, Egg-based, Non-vegetarian
  val isCompleted: Boolean = false
)

@Entity(tableName = "journals")
data class JournalEntity(
  @PrimaryKey val date: String, // YYYY-MM-DD
  val workoutDone: String = "",
  val durationMinutes: Int = 0,
  val mealsEaten: String = "",
  val waterGlasses: Int = 0,
  val sleepHours: Float = 7.0f,
  val energyLevel: String = "Normal", // Energetic, Normal, Tired, Need Rest
  val mood: String = "Good",
  val skincareDone: Boolean = false,
  val sportsDone: Boolean = false,
  val recoveryDone: Boolean = false,
  val notes: String = ""
)

@Entity(tableName = "skincare")
data class SkinCareEntity(
  @PrimaryKey val date: String,
  val morningDone: Boolean = false,
  val eveningDone: Boolean = false,
  val comfortLevel: String = "Comfortable",
  val notes: String = ""
)

@Entity(tableName = "sleep_records")
data class SleepEntity(
  @PrimaryKey val date: String,
  val bedtime: String = "10:30 PM",
  val wakeTime: String = "06:30 AM",
  val sleepHours: Float = 8.0f,
  val sleepQuality: String = "Good",
  val morningEnergy: String = "Refreshed"
)

@Entity(tableName = "grocery_items")
data class GroceryItemEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0L,
  val category: String, // Grains, Dal, Vegetables, Fruits, Dairy, Protein, Nuts, Other
  val name: String,
  val quantity: String,
  val estimatedPrice: Double,
  val actualPrice: Double,
  val isPurchased: Boolean = false
)
