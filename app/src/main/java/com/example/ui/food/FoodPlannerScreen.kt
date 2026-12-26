package com.example.ui.food

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun FoodPlannerScreen(
  viewModel: FitLifeViewModel,
  onOpenGrocery: () -> Unit,
  onBack: () -> Unit
) {
  var selectedMealType by remember { mutableStateOf("All") }

  val meals = listOf(
    Triple("Breakfast", "Vegetable Poha with Curd", "Flattened rice sautéed with peanuts, mustard seeds, curry leaves, turmeric, and served with fresh curd."),
    Triple("Breakfast", "Besan Chilla with Paneer", "Savory gram flour pancakes stuffed with crumbled paneer and fresh herbs."),
    Triple("Lunch", "Roti, Dal & Seasonal Vegetables", "Whole wheat rotis, yellow toor dal tempered with cumin, and seasonal sabzi."),
    Triple("Lunch", "Rajma with Steamed Rice", "Kidney bean curry cooked in aromatic tomato-onion gravy with rice."),
    Triple("Snack", "Roasted Chana & Fruit", "Crunchy roasted split gram with a fresh seasonal banana or apple."),
    Triple("Snack", "Paneer Sandwich", "Lightly toasted whole wheat bread with spiced paneer filling."),
    Triple("Dinner", "Vegetable Khichdi & Curd", "Comforting rice and lentil porridge cooked with vegetables and mild spices."),
    Triple("Dinner", "Roti, Dal & Cooked Greens", "Warm rotis, protein-rich dal, and leafy greens or seasonal vegetables.")
  )

  val filteredMeals = if (selectedMealType == "All") meals else meals.filter { it.first.equals(selectedMealType, ignoreCase = true) }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Healthy Indian Food Planner", fontWeight = FontWeight.Bold) },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
          }
        },
        actions = {
          IconButton(onClick = onOpenGrocery) {
            Icon(Icons.Default.ShoppingCart, contentDescription = "Grocery & Budget")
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
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text("Balanced Homemade Meals", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Button(onClick = onOpenGrocery) {
          Icon(Icons.Default.ShoppingCart, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(4.dp))
          Text("Grocery Budget")
        }
      }

      // Meal type filters
      Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("All", "Breakfast", "Lunch", "Snack", "Dinner").forEach { type ->
          FilterChip(
            selected = selectedMealType == type,
            onClick = { selectedMealType = type },
            label = { Text(type) }
          )
        }
      }

      LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
      ) {
        items(filteredMeals) { (type, title, desc) ->
          Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier.padding(16.dp),
              horizontalArrangement = Arrangement.spacedBy(16.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.secondaryContainer,
                modifier = Modifier.size(56.dp)
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(Icons.Default.Restaurant, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondaryContainer)
                }
              }

              Column(modifier = Modifier.weight(1f)) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween
                ) {
                  Text(title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                  Badge { Text(type) }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
              }
            }
          }
        }
      }
    }
  }
}
