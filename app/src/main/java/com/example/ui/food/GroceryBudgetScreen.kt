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
import com.example.data.GroceryItemEntity
import com.example.viewmodel.FitLifeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroceryBudgetScreen(
  viewModel: FitLifeViewModel,
  groceryItems: List<GroceryItemEntity>,
  onBack: () -> Unit
) {
  var newItemName by remember { mutableStateOf("") }
  var newItemCategory by remember { mutableStateOf("Vegetables") }
  var newItemPrice by remember { mutableStateOf("100") }

  val totalEstimated = groceryItems.sumOf { it.estimatedPrice }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Grocery Budget & Shopping List", fontWeight = FontWeight.Bold) },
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
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      // Summary Budget Card
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Text("Monthly Grocery Budget", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
          Text("Total Estimated: ₹$totalEstimated", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
          Text("Items to buy: ${groceryItems.size}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f))
        }
      }

      // Add Item Row
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        OutlinedTextField(
          value = newItemName,
          onValueChange = { newItemName = it },
          label = { Text("Add item...") },
          modifier = Modifier.weight(1f)
        )
        Button(
          onClick = {
            if (newItemName.isNotBlank()) {
              viewModel.addGroceryItem(
                GroceryItemEntity(
                  category = newItemCategory,
                  name = newItemName,
                  quantity = "1 unit",
                  estimatedPrice = newItemPrice.toDoubleOrNull() ?: 50.0,
                  actualPrice = newItemPrice.toDoubleOrNull() ?: 50.0,
                  isPurchased = false
                )
              )
              newItemName = ""
            }
          },
          modifier = Modifier.height(56.dp)
        ) {
          Icon(Icons.Default.Add, contentDescription = "Add")
        }
      }

      Text("Shopping Checklist", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

      LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxSize()
      ) {
        items(groceryItems) { item ->
          Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
              ) {
                Checkbox(
                  checked = item.isPurchased,
                  onCheckedChange = { checked ->
                    viewModel.updateGroceryItem(item.copy(isPurchased = checked))
                  }
                )
                Column {
                  Text(item.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
                  Text("${item.category} • ₹${item.estimatedPrice}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
              }
              IconButton(onClick = { viewModel.deleteGroceryItem(item) }) {
                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
              }
            }
          }
        }
      }
    }
  }
}
