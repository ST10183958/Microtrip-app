package com.prog7313.sandbox.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prog7313.sandbox.viewmodel.GemsViewModel
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreScreen(
    gemsVm: GemsViewModel,
    onOpenSettingsScreen: () -> Unit,
    onOpenSavedScreen: () -> Unit,
    onOpenDetails: (Int) -> Unit,
    onExit: () -> Unit
) {
    var text by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val categoryOptions = listOf("All", "Food", "Outdoors", "Museums", "Shopping")
    val provinceOptions = listOf("All", "Gauteng", "Western Cape", "KZN", "Eastern Cape")

    var category by remember { mutableStateOf("All") }
    var province by remember { mutableStateOf("All") }

    var categoryExpanded by remember { mutableStateOf(false) }
    var provinceExpanded by remember { mutableStateOf(false) }

    val gems by gemsVm.gems.collectAsState()
    val bookmarkedIds by gemsVm.bookmarkedIds.collectAsState()

    // Budget slider state
    val minBudget = 0f
    val maxBudget = 5000f
    val step = 100f
    var budget by remember { mutableStateOf(2000f) }
    fun snap(v: Float): Float = ((v / step).roundToInt() * step).coerceIn(minBudget, maxBudget)

    val filtered = remember(gems, text, category, province, budget) {
        gems.filter { gem ->
            val matchesText =
                text.isBlank() ||
                        gem.name.contains(text, ignoreCase = true) ||
                        gem.shortDescription.contains(text, ignoreCase = true)

            val matchesCategory = (category == "All") || gem.category.equals(category, true)
            val matchesProvince = (province == "All") || gem.province.equals(province, true)
            val matchesBudget = gem.budget.total <= budget.roundToInt()

            matchesText && matchesCategory && matchesProvince && matchesBudget
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Micro Trips",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            TextButton(onClick = onOpenSavedScreen) {
                Text("Saved")
            }
        }

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = text,
            onValueChange = {
                text = it
                errorMessage = if (it.length > 50) "Max 50 characters allowed" else null
            },
            placeholder = { Text("Search spots...") },
            isError = errorMessage != null,
            supportingText = { if (errorMessage != null) Text(errorMessage!!) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ExposedDropdownMenuBox(
                expanded = categoryExpanded,
                onExpandedChange = { categoryExpanded = !categoryExpanded },
                modifier = Modifier.weight(1f)
            ) {
                OutlinedTextField(
                    value = category,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Category") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                    modifier = Modifier.fillMaxWidth().menuAnchor()
                )

                ExposedDropdownMenu(
                    expanded = categoryExpanded,
                    onDismissRequest = { categoryExpanded = false }
                ) {
                    categoryOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                category = option
                                categoryExpanded = false
                            }
                        )
                    }
                }
            }

            ExposedDropdownMenuBox(
                expanded = provinceExpanded,
                onExpandedChange = { provinceExpanded = !provinceExpanded },
                modifier = Modifier.weight(1f)
            ) {
                OutlinedTextField(
                    value = province,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Province") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = provinceExpanded) },
                    modifier = Modifier.fillMaxWidth().menuAnchor()
                )

                ExposedDropdownMenu(
                    expanded = provinceExpanded,
                    onDismissRequest = { provinceExpanded = false }
                ) {
                    provinceOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                province = option
                                provinceExpanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Max budget: R${budget.roundToInt()}",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        Slider(
            value = budget,
            onValueChange = { budget = snap(it) },
            valueRange = minBudget..maxBudget,
            steps = ((maxBudget - minBudget) / step).toInt().coerceAtLeast(1) - 1,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filtered, key = { it.id }) { gem ->
                GemCard(
                    gem = gem,
                    isBookmarked = bookmarkedIds.contains(gem.id),
                    onBookmarkClick = { gemsVm.toggleBookmark(gem.id) },
                    onCardClick = { onOpenDetails(gem.id) }
                )
            }
        }
    }
}