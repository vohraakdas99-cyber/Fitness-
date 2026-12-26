package com.example.data

import android.content.Context
import kotlinx.coroutines.flow.Flow

class FitLifeRepository(context: Context) {
  private val database = AppDatabase.getDatabase(context)
  private val userDao = database.userDao()
  private val exerciseDao = database.exerciseDao()
  private val routineDao = database.routineDao()
  private val mealDao = database.mealDao()
  private val journalDao = database.journalDao()
  private val skinCareDao = database.skinCareDao()
  private val sleepDao = database.sleepDao()
  private val groceryDao = database.groceryDao()

  val userProfile: Flow<UserEntity?> = userDao.getUserProfile()
  val allExercises: Flow<List<ExerciseEntity>> = exerciseDao.getAllExercises()
  val allRoutines: Flow<List<RoutineEntity>> = routineDao.getAllRoutines()
  val allJournals: Flow<List<JournalEntity>> = journalDao.getAllJournals()
  val allGroceryItems: Flow<List<GroceryItemEntity>> = groceryDao.getAllGroceryItems()

  suspend fun getUserProfileSync(): UserEntity? = userDao.getUserProfileSync()

  suspend fun saveUser(user: UserEntity) = userDao.insertOrUpdateUser(user)

  fun getExercisesByCategory(category: String): Flow<List<ExerciseEntity>> =
    exerciseDao.getExercisesByCategory(category)

  suspend fun insertExercise(exercise: ExerciseEntity) = exerciseDao.insertExercise(exercise)

  suspend fun updateExercise(exercise: ExerciseEntity) = exerciseDao.updateExercise(exercise)

  fun getRoutinesForDay(day: String): Flow<List<RoutineEntity>> = routineDao.getRoutinesForDay(day)

  suspend fun insertRoutine(routine: RoutineEntity): Long = routineDao.insertRoutine(routine)

  suspend fun updateRoutine(routine: RoutineEntity) = routineDao.updateRoutine(routine)

  suspend fun deleteRoutine(routine: RoutineEntity) = routineDao.deleteRoutine(routine)

  fun getMealsForDay(day: String): Flow<List<MealEntity>> = mealDao.getMealsForDay(day)

  suspend fun updateMeal(meal: MealEntity) = mealDao.updateMeal(meal)

  suspend fun getJournalForDate(date: String): JournalEntity? = journalDao.getJournalForDateSync(date)

  suspend fun saveJournal(journal: JournalEntity) = journalDao.insertOrUpdateJournal(journal)

  suspend fun getSkinCare(date: String): SkinCareEntity? = skinCareDao.getSkinCareSync(date)

  suspend fun saveSkinCare(skinCare: SkinCareEntity) = skinCareDao.insertOrUpdateSkinCare(skinCare)

  suspend fun getSleep(date: String): SleepEntity? = sleepDao.getSleepSync(date)

  suspend fun saveSleep(sleep: SleepEntity) = sleepDao.insertOrUpdateSleep(sleep)

  suspend fun insertGroceryItem(item: GroceryItemEntity) = groceryDao.insertGroceryItem(item)

  suspend fun updateGroceryItem(item: GroceryItemEntity) = groceryDao.updateGroceryItem(item)

  suspend fun deleteGroceryItem(item: GroceryItemEntity) = groceryDao.deleteGroceryItem(item)
}
