package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
  @Query("SELECT * FROM user_profile WHERE id = 1")
  fun getUserProfile(): Flow<UserEntity?>

  @Query("SELECT * FROM user_profile WHERE id = 1")
  suspend fun getUserProfileSync(): UserEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertOrUpdateUser(user: UserEntity)
}

@Dao
interface ExerciseDao {
  @Query("SELECT * FROM exercises")
  fun getAllExercises(): Flow<List<ExerciseEntity>>

  @Query("SELECT * FROM exercises WHERE category = :category")
  fun getExercisesByCategory(category: String): Flow<List<ExerciseEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertExercises(exercises: List<ExerciseEntity>)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertExercise(exercise: ExerciseEntity)

  @Update
  suspend fun updateExercise(exercise: ExerciseEntity)
}

@Dao
interface RoutineDao {
  @Query("SELECT * FROM routines")
  fun getAllRoutines(): Flow<List<RoutineEntity>>

  @Query("SELECT * FROM routines WHERE assignedDay = :day")
  fun getRoutinesForDay(day: String): Flow<List<RoutineEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertRoutine(routine: RoutineEntity): Long

  @Update
  suspend fun updateRoutine(routine: RoutineEntity)

  @Delete
  suspend fun deleteRoutine(routine: RoutineEntity)
}

@Dao
interface MealDao {
  @Query("SELECT * FROM meals WHERE dayOfWeek = :day")
  fun getMealsForDay(day: String): Flow<List<MealEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertMeals(meals: List<MealEntity>)

  @Update
  suspend fun updateMeal(meal: MealEntity)
}

@Dao
interface JournalDao {
  @Query("SELECT * FROM journals ORDER BY date DESC")
  fun getAllJournals(): Flow<List<JournalEntity>>

  @Query("SELECT * FROM journals WHERE date = :date")
  suspend fun getJournalForDateSync(date: String): JournalEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertOrUpdateJournal(journal: JournalEntity)
}

@Dao
interface SkinCareDao {
  @Query("SELECT * FROM skincare WHERE date = :date")
  suspend fun getSkinCareSync(date: String): SkinCareEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertOrUpdateSkinCare(skinCare: SkinCareEntity)
}

@Dao
interface SleepDao {
  @Query("SELECT * FROM sleep_records WHERE date = :date")
  suspend fun getSleepSync(date: String): SleepEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertOrUpdateSleep(sleep: SleepEntity)
}

@Dao
interface GroceryDao {
  @Query("SELECT * FROM grocery_items")
  fun getAllGroceryItems(): Flow<List<GroceryItemEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertGroceryItem(item: GroceryItemEntity)

  @Update
  suspend fun updateGroceryItem(item: GroceryItemEntity)

  @Delete
  suspend fun deleteGroceryItem(item: GroceryItemEntity)
}
