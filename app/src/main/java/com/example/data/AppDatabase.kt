package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
  entities = [
    UserEntity::class,
    ExerciseEntity::class,
    RoutineEntity::class,
    MealEntity::class,
    JournalEntity::class,
    SkinCareEntity::class,
    SleepEntity::class,
    GroceryItemEntity::class
  ],
  version = 1,
  exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
  abstract fun userDao(): UserDao
  abstract fun exerciseDao(): ExerciseDao
  abstract fun routineDao(): RoutineDao
  abstract fun mealDao(): MealDao
  abstract fun journalDao(): JournalDao
  abstract fun skinCareDao(): SkinCareDao
  abstract fun sleepDao(): SleepDao
  abstract fun groceryDao(): GroceryDao

  companion object {
    @Volatile private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
      return INSTANCE ?: synchronized(this) {
        val instance = Room.databaseBuilder(
          context.applicationContext,
          AppDatabase::class.java,
          "fitlife_database"
        )
          .addCallback(DatabaseCallback())
          .build()
        INSTANCE = instance
        instance
      }
    }

    private class DatabaseCallback : RoomDatabase.Callback() {
      override fun onCreate(db: SupportSQLiteDatabase) {
        super.onCreate(db)
        INSTANCE?.let { database ->
          CoroutineScope(Dispatchers.IO).launch {
            populateInitialData(database)
          }
        }
      }

      suspend fun populateInitialData(database: AppDatabase) {
        // Default User Profile
        database.userDao().insertOrUpdateUser(
          UserEntity(
            id = 1L,
            name = "Aarav",
            ageGroup = "Teen/Adult",
            language = "English",
            foodPreference = "Vegetarian",
            foodAllergies = "None",
            dailyFoodBudget = "400",
            equipment = "No equipment, Wall, Sturdy chair, Exercise mat",
            morningWorkoutTime = "07:00 AM",
            workSchedule = "9 AM - 4 PM",
            sleepTime = "10:30 PM",
            wakeTime = "06:30 AM",
            experience = "Beginner",
            mainGoal = "General Fitness & Health",
            limitations = "None",
            isOnboardingCompleted = false
          )
        )

        // Complete Home Workout Library (Push-ups, Planks, Chair, Legs, Back, Floor, Equipment categories)
        val exercises = listOf(
          // 1. Push-up exercises
          ExerciseEntity(
            title = "Wall Push-ups",
            category = "Push-ups",
            description = "Gentle upper body strength builder against a stable wall.",
            musclesInvolved = "Chest, Shoulders, Triceps",
            difficulty = "Beginner",
            equipmentNeeded = "Wall",
            instructions = "English: Stand facing a wall at arm's length. Place palms flat at shoulder height. Bend elbows to bring chest toward wall, then push back.\nHindi (हिन्दी): दीवार के सामने खड़े हों, हथेलियाँ दीवार पर रखें और कोहनी मोड़कर छाती दीवार की ओर ले जाएं।",
            durationOrReps = "30 seconds / 10 reps",
            restGuidance = "30 seconds rest",
            easierAlternative = "Stand closer to the wall for less resistance.",
            commonMistakes = "Letting lower back sag."
          ),
          ExerciseEntity(
            title = "Knee Push-ups",
            category = "Push-ups",
            description = "Accessible push-up variation performed on knees.",
            musclesInvolved = "Chest, Shoulders, Core",
            difficulty = "Beginner",
            equipmentNeeded = "Exercise mat",
            instructions = "English: Start in a kneeling plank position on a mat. Lower your chest toward the floor with controlled movement, then press back up.\nHindi (हिन्दी): मैट पर घुटनों के बल आएं और छाती को नीचे की ओर झुकाकर वापस ऊपर आएं।",
            durationOrReps = "30 seconds / 8 reps",
            restGuidance = "30 seconds rest",
            easierAlternative = "Wall push-ups",
            commonMistakes = "Flaring elbows out too wide."
          ),
          ExerciseEntity(
            title = "Standard Floor Push-ups",
            category = "Push-ups",
            description = "Classic upper body strength exercise.",
            musclesInvolved = "Chest, Triceps, Core",
            difficulty = "Intermediate",
            equipmentNeeded = "No equipment",
            instructions = "English: Maintain a rigid plank position on hands and toes. Lower body until elbows form 90 degrees, then push up.\nHindi (हिन्दी): शरीर को सीधा रखते हुए हाथों और पंजों के बल पुश-अप करें।",
            durationOrReps = "30 seconds / 10 reps",
            restGuidance = "45 seconds rest",
            easierAlternative = "Knee push-ups",
            commonMistakes = "Sagging hips."
          ),
          ExerciseEntity(
            title = "Incline Push-ups",
            category = "Push-ups",
            description = "Push-ups performed with hands elevated on a stable surface.",
            musclesInvolved = "Chest, Shoulders",
            difficulty = "Beginner",
            equipmentNeeded = "Sturdy chair",
            instructions = "English: Place hands securely on a sturdy, non-wheeled chair or stable ledge. Lower chest toward the chair and push back up.\nHindi (हिन्दी): मजबूत कुर्सी पर हाथ रखकर पुश-अप करें।",
            durationOrReps = "30 seconds / 10 reps",
            restGuidance = "30 seconds rest",
            easierAlternative = "Wall push-ups",
            commonMistakes = "Using an unstable chair or surface."
          ),

          // 2. Plank and core exercises
          ExerciseEntity(
            title = "Standard Plank",
            category = "Plank & Core",
            description = "Builds deep abdominal and core stability.",
            musclesInvolved = "Core, Abdominals, Shoulders",
            difficulty = "Beginner",
            equipmentNeeded = "Exercise mat",
            instructions = "English: Hold a straight line from head to heels on forearms and toes. Engage core.\nHindi (हिन्दी): फोरआर्म्स और पंजों पर शरीर को सीधा रोक कर रखें।",
            durationOrReps = "30 seconds",
            restGuidance = "30 seconds rest",
            easierAlternative = "Knee plank",
            commonMistakes = "Lifting hips too high or letting lower back drop."
          ),
          ExerciseEntity(
            title = "Knee Plank",
            category = "Plank & Core",
            description = "Gentle core stabilization on knees.",
            musclesInvolved = "Core, Abdominals",
            difficulty = "Beginner",
            equipmentNeeded = "Exercise mat",
            instructions = "English: Hold forearm plank position resting on knees instead of toes.\nHindi (हिन्दी): पंजों की बजाय घुटनों के बल फोरआर्म्स पर प्लैंक स्थिति बनाएं।",
            durationOrReps = "30 seconds",
            restGuidance = "30 seconds rest",
            easierAlternative = "Bird dog",
            commonMistakes = "Holding breath."
          ),
          ExerciseEntity(
            title = "Side Plank",
            category = "Plank & Core",
            description = "Strengthens oblique muscles and lateral stability.",
            musclesInvolved = "Obliques, Core",
            difficulty = "Intermediate",
            equipmentNeeded = "Exercise mat",
            instructions = "English: Support body on one forearm and side of foot, lifting hips to form a straight diagonal line.\nHindi (हिन्दी): एक बाजू और पैर के किनारे पर शरीर को उठाकर साइड प्लैंक बनाएं।",
            durationOrReps = "20 seconds per side",
            restGuidance = "30 seconds rest",
            easierAlternative = "Kneeling side plank",
            commonMistakes = "Rolling forward or backward."
          ),
          ExerciseEntity(
            title = "Bird Dog",
            category = "Plank & Core",
            description = "Improves balance, lower back health, and core stability.",
            musclesInvolved = "Lower Back, Core, Glutes",
            difficulty = "Beginner",
            equipmentNeeded = "Exercise mat",
            instructions = "English: On hands and knees, extend opposite arm and leg straight out. Hold briefly, then switch sides.\nHindi (हिन्दी): घुटनों और हाथों के बल रहते हुए विपरीत हाथ और पैर को सीधा आगे-पीछे फैलाएं।",
            durationOrReps = "45 seconds",
            restGuidance = "15 seconds rest",
            easierAlternative = "Extend only arm or only leg.",
            commonMistakes = "Arching lower back excessively."
          ),
          ExerciseEntity(
            title = "Dead Bug",
            category = "Plank & Core",
            description = "Protects lower back while strengthening core.",
            musclesInvolved = "Core, Deep Abdominals",
            difficulty = "Beginner",
            equipmentNeeded = "Exercise mat",
            instructions = "English: Lie on back with arms raised and knees bent at 90 degrees. Slowly lower opposite arm and leg toward floor without arching back.\nHindi (हिन्दी): पीठ के बल लेटकर विपरीत हाथ और पैर को जमीन की तरफ धीरे-धीरे नीचे ले जाएं।",
            durationOrReps = "45 seconds",
            restGuidance = "30 seconds rest",
            easierAlternative = "Tap heels lightly on floor instead of full extension.",
            commonMistakes = "Allowing lower back to arch off the mat."
          ),
          ExerciseEntity(
            title = "Gentle Crunches",
            category = "Plank & Core",
            description = "Controlled upper abdominal movement.",
            musclesInvolved = "Abdominals",
            difficulty = "Beginner",
            equipmentNeeded = "Exercise mat",
            instructions = "English: Lie on back with knees bent, feet flat. Gently lift shoulder blades off the floor using abdominal muscles.\nHindi (हिन्दी): घुटने मोड़कर पीठ के बल लेटें और पेट की ताकत से कंधे थोड़े ऊपर उठाएं।",
            durationOrReps = "30 seconds / 12 reps",
            restGuidance = "30 seconds rest",
            easierAlternative = "Seated core bracing.",
            commonMistakes = "Pulling on neck with hands."
          ),

          // 3. Chair exercises
          ExerciseEntity(
            title = "Chair Sit-to-Stand",
            category = "Chair Exercises",
            description = "Functional lower body strength using a sturdy, non-wheeled chair.",
            musclesInvolved = "Legs, Glutes",
            difficulty = "Beginner",
            equipmentNeeded = "Sturdy chair",
            instructions = "English: Sit on a sturdy, non-wheeled chair. Stand up fully, then lower back down with control.\nHindi (हिन्दी): मजबूत कुर्सी से खड़े हों और फिर नियंत्रित तरीके से बैठ जाएं।",
            durationOrReps = "45 seconds / 10 reps",
            restGuidance = "30 seconds rest",
            easierAlternative = "Use arms for support on chair handles.",
            commonMistakes = "Slumping down quickly."
          ),
          ExerciseEntity(
            title = "Seated Marching",
            category = "Chair Exercises",
            description = "Safe seated cardio and hip mobility.",
            musclesInvolved = "Hip Flexors, Cardio",
            difficulty = "Beginner",
            equipmentNeeded = "Sturdy chair",
            instructions = "English: Sit upright on a sturdy chair, alternating lifting knees up in a marching motion.\nHindi (हिन्दी): कुर्सी पर सीधे बैठकर बारी-बारी से घुटने ऊपर उठाएं।",
            durationOrReps = "60 seconds",
            restGuidance = "15 seconds rest",
            easierAlternative = "Slower pace marching.",
            commonMistakes = "Slouching."
          ),
          ExerciseEntity(
            title = "Seated Leg Raises",
            category = "Chair Exercises",
            description = "Strengthens quadriceps while seated securely.",
            musclesInvolved = "Quadriceps",
            difficulty = "Beginner",
            equipmentNeeded = "Sturdy chair",
            instructions = "English: Sit upright on a sturdy chair and extend one leg straight out, hold for 2 seconds, then lower.\nHindi (हिन्दी): कुर्सी पर बैठकर एक पैर को सीधा आगे की तरफ उठाएं और रोकें।",
            durationOrReps = "30 seconds per leg",
            restGuidance = "15 seconds rest",
            easierAlternative = "Lift halfway.",
            commonMistakes = "Swinging the leg using momentum."
          ),

          // 4. Leg exercises
          ExerciseEntity(
            title = "Bodyweight Squats",
            category = "Leg Exercises",
            description = "Fundamental lower body strength.",
            musclesInvolved = "Quads, Glutes, Hamstrings",
            difficulty = "Beginner",
            equipmentNeeded = "No equipment",
            instructions = "English: Stand with feet shoulder-width apart, push hips back into a squat, and press back up.\nHindi (हिन्दी): पैरों को कंधों की चौड़ाई में रखकर स्क्वाट करें।",
            durationOrReps = "45 seconds / 12 reps",
            restGuidance = "30 seconds rest",
            easierAlternative = "Chair sit-to-stand",
            commonMistakes = "Knees caving inward."
          ),
          ExerciseEntity(
            title = "Glute Bridges",
            category = "Leg Exercises",
            description = "Strengthens glutes and lower back safely on mat.",
            musclesInvolved = "Glutes, Hamstrings",
            difficulty = "Beginner",
            equipmentNeeded = "Exercise mat",
            instructions = "English: Lie on back with knees bent and feet flat. Lift hips toward ceiling by squeezing glutes, then lower.\nHindi (हिन्दी): पीठ के बल लेटकर कूल्हों को ऊपर उठाएं और फिर नीचे लाएं।",
            durationOrReps = "45 seconds / 12 reps",
            restGuidance = "30 seconds rest",
            easierAlternative = "Smaller lift height.",
            commonMistakes = "Hyperextending lower back at the top."
          ),
          ExerciseEntity(
            title = "Standing Calf Raises",
            category = "Leg Exercises",
            description = "Strengthens lower legs and ankle stability.",
            musclesInvolved = "Calves",
            difficulty = "Beginner",
            equipmentNeeded = "No equipment",
            instructions = "English: Stand tall, rise up onto your toes as high as possible, then lower heels back down.\nHindi (हिन्दी): सीधे खड़े होकर पंजों के बल ऊपर उठें और फिर एड़ी नीचे लाएं।",
            durationOrReps = "45 seconds / 15 reps",
            restGuidance = "15 seconds rest",
            easierAlternative = "Hold onto a wall for balance.",
            commonMistakes = "Rolling ankles outward."
          ),
          ExerciseEntity(
            title = "Supported Lunges",
            category = "Leg Exercises",
            description = "Improves single-leg stability and leg strength.",
            musclesInvolved = "Quads, Glutes, Balance",
            difficulty = "Beginner",
            equipmentNeeded = "No equipment",
            instructions = "English: Take a small step backward and lower hips gently toward floor with a wall nearby for support.\nHindi (हिन्दी): एक पैर पीछे ले जाकर हल्का सा नीचे झुकें (सहारे के लिए दीवार पास रखें)।",
            durationOrReps = "30 seconds per leg",
            restGuidance = "30 seconds rest",
            easierAlternative = "Smaller step back depth.",
            commonMistakes = "Knee moving too far past front toes."
          ),

          // 5. Back and upper-body exercises
          ExerciseEntity(
            title = "Standing Shoulder Movements",
            category = "Back & Upper Body",
            description = "Relieves upper back and shoulder tension.",
            musclesInvolved = "Shoulders, Upper Back",
            difficulty = "Beginner",
            equipmentNeeded = "No equipment",
            instructions = "English: Roll shoulders gently backward in large circles, then forward.\nHindi (हिन्दी): कंधों को गोल घुमाते हुए पीछे और आगे की ओर घुमाएं।",
            durationOrReps = "30 seconds",
            restGuidance = "15 seconds rest",
            easierAlternative = "Smaller arm circles.",
            commonMistakes = "Shrugging up to ears."
          ),
          ExerciseEntity(
            title = "Superman Exercise",
            category = "Back & Upper Body",
            description = "Strengthens entire posterior chain and back muscles.",
            musclesInvolved = "Lower Back, Glutes, Upper Back",
            difficulty = "Beginner",
            equipmentNeeded = "Exercise mat",
            instructions = "English: Lie face down on a mat, gently lift arms and legs a few inches off the floor, hold briefly, and lower.\nHindi (हिन्दी): पेट के बल लेटकर हाथ और पैर जमीन से थोड़े ऊपर उठाएं।",
            durationOrReps = "30 seconds",
            restGuidance = "30 seconds rest",
            easierAlternative = "Lift only arms or only legs.",
            commonMistakes = "Lifting too high or straining neck."
          ),
          ExerciseEntity(
            title = "Gentle Back Extensions",
            category = "Back & Upper Body",
            description = "Mobility exercise for spine and back posture.",
            musclesInvolved = "Spine, Back",
            difficulty = "Beginner",
            equipmentNeeded = "Exercise mat",
            instructions = "English: Lying on stomach, gently lift chest slightly off the mat using back muscles while keeping gaze downward.\nHindi (हिन्दी): पेट के बल लेटकर केवल छाती को हल्का सा ऊपर उठाएं।",
            durationOrReps = "30 seconds",
            restGuidance = "15 seconds rest",
            easierAlternative = "Cat-cow stretch on hands and knees.",
            commonMistakes = "Looking straight up and pinching neck."
          ),
          ExerciseEntity(
            title = "Assisted Pull-up Practice",
            category = "Back & Upper Body",
            description = "Upper body pulling strength on a properly installed bar.",
            musclesInvolved = "Lats, Biceps, Upper Back",
            difficulty = "Intermediate",
            equipmentNeeded = "Properly installed pull-up bar",
            instructions = "English: Using a securely installed pull-up bar with adult supervision, practice dead hangs or assisted pulls with feet on a stable stool.\nHindi (हिन्दी): ठीक से लगे हुए पुल-अप बार पर बड़ों की देखरेख में ग्रिप और हैंग अभ्यास करें। Safety Note: Never use doors or unstable furniture.",
            durationOrReps = "20 seconds hold / 5 assisted reps",
            restGuidance = "45 seconds rest",
            easierAlternative = "Resistance band rows or seated rows.",
            commonMistakes = "Using unverified bars or improvised doors."
          ),

          // 6. Floor exercises
          ExerciseEntity(
            title = "Yoga & Full-Body Stretching",
            category = "Floor Exercises",
            description = "Promotes relaxation, flexibility, and stress relief.",
            musclesInvolved = "Full Body",
            difficulty = "Beginner",
            equipmentNeeded = "Exercise mat",
            instructions = "English: Flow through gentle restorative yoga poses focusing on deep breathing and flexibility.\nHindi (हिन्दी): गहरी सांस लेते हुए योग और स्ट्रेचिंग आसन करें।",
            durationOrReps = "5 minutes",
            restGuidance = "None",
            easierAlternative = "Seated stretching.",
            commonMistakes = "Rushing through movements."
          ),
          ExerciseEntity(
            title = "Mobility & Flow",
            category = "Floor Exercises",
            description = "Dynamic joint mobility exercises.",
            musclesInvolved = "Joints, Spine, Hips",
            difficulty = "Beginner",
            equipmentNeeded = "Exercise mat",
            instructions = "English: Perform gentle hip openers, spinal twists, and wrist/ankle rotations on the mat.\nHindi (हिन्दी): मैट पर बैठकर हिप्स और रीढ़ की हड्डी के लिए गतिशीलता व्यायाम करें।",
            durationOrReps = "3 minutes",
            restGuidance = "None",
            easierAlternative = "Standing mobility.",
            commonMistakes = "Forcing stiffness."
          )
        )
        database.exerciseDao().insertExercises(exercises)

        // Default 7-Day Meals
        val days = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
        val meals = mutableListOf<MealEntity>()
        for (day in days) {
          meals.add(MealEntity(dayOfWeek = day, mealType = "Breakfast", title = "Vegetable Poha & Curd", description = "Freshly prepared flattened rice with peanuts, mild spices, and a bowl of curd.", foodPreference = "Vegetarian"))
          meals.add(MealEntity(dayOfWeek = day, mealType = "Lunch", title = "Roti, Dal & Seasonal Vegetables", description = "Whole wheat rotis, nutritious yellow dal, seasonal sabzi, and fresh salad.", foodPreference = "Vegetarian"))
          meals.add(MealEntity(dayOfWeek = day, mealType = "Snack", title = "Roasted Chana & Fruit", description = "Crunchy roasted split gram with a fresh seasonal banana or apple.", foodPreference = "Vegetarian"))
          meals.add(MealEntity(dayOfWeek = day, mealType = "Dinner", title = "Paneer Curry, Rice & Salad", description = "Soft paneer curry with steamed rice and green vegetables.", foodPreference = "Vegetarian"))
        }
        database.mealDao().insertMeals(meals)

        // Default Grocery Items
        val groceries = listOf(
          GroceryItemEntity(category = "Grains", name = "Whole Wheat Atta", quantity = "5 kg", estimatedPrice = 250.0, actualPrice = 240.0),
          GroceryItemEntity(category = "Dal", name = "Toor Dal & Moong Dal", quantity = "2 kg", estimatedPrice = 280.0, actualPrice = 270.0),
          GroceryItemEntity(category = "Vegetables", name = "Seasonal Vegetables (Tomatoes, Onions, Spinach)", quantity = "4 kg", estimatedPrice = 300.0, actualPrice = 290.0),
          GroceryItemEntity(category = "Fruits", name = "Bananas & Apples", quantity = "2 dozen / kg", estimatedPrice = 200.0, actualPrice = 190.0),
          GroceryItemEntity(category = "Dairy", name = "Fresh Curd & Milk", quantity = "Daily", estimatedPrice = 350.0, actualPrice = 350.0),
          GroceryItemEntity(category = "Protein", name = "Paneer & Sprouts", quantity = "1 kg", estimatedPrice = 250.0, actualPrice = 240.0),
          GroceryItemEntity(category = "Nuts", name = "Roasted Chana & Almonds", quantity = "500g", estimatedPrice = 220.0, actualPrice = 200.0)
        )
        for (item in groceries) {
          database.groceryDao().insertGroceryItem(item)
        }
      }
    }
  }
}
