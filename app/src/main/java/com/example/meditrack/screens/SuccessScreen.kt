package com.example.meditrack.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.meditrack.components.MedicineCard
import com.example.meditrack.model.Medicine

@Composable
fun SuccessScreen(
    medicines: List<Medicine>,
    onShowError: () -> Unit,
    modifier: Modifier = Modifier
) {

    var selectedCategory by remember {
        mutableStateOf("All")
    }

    var selectedBottomItem by remember {
        mutableIntStateOf(0)
    }

    val categories = listOf(
        "All",
        "Morning",
        "Afternoon",
        "Night"
    )

    val filteredMedicines =
        if (selectedCategory == "All") {
            medicines
        } else {
            medicines.filter {
                it.category == selectedCategory
            }
        }

    Scaffold(
        modifier = modifier,
        bottomBar = {

            val bottomItems = listOf(
                Triple("Today", Icons.Default.Home, "Today"),
                Triple("History", Icons.Default.History, "History"),
                Triple("Insights", Icons.Default.Insights, "Insights"),
                Triple("Settings", Icons.Default.Settings, "Settings")
            )

            NavigationBar {

                bottomItems.forEachIndexed { index, item ->

                    NavigationBarItem(
                        selected = selectedBottomItem == index,
                        onClick = {
                            selectedBottomItem = index
                        },
                        icon = {
                            Icon(
                                imageVector = item.second,
                                contentDescription = item.first
                            )
                        },
                        label = {
                            Text(item.first)
                        }
                    )
                }
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(horizontal = 20.dp)
        ) {

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column {

                    Text(
                        text = "Good Morning!",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(
                        modifier = Modifier.height(5.dp)
                    )

                    Text(
                        text = "Here are your medicines for today.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                androidx.compose.material3.IconButton(
                    onClick = onShowError
                ) {

                    Icon(
                        imageVector = Icons.Default.ErrorOutline,
                        contentDescription = "Test error"
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Text(
                text = "Today's Medicines",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(
                    horizontal = 2.dp
                )
            ) {

                items(categories) { category ->

                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = {
                            selectedCategory = category
                        },
                        label = {
                            Text(category)
                        },
                        leadingIcon = if (
                            selectedCategory == category
                        ) {
                            {
                                Icon(
                                    imageVector =
                                        Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        } else {
                            null
                        }
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(
                    top = 8.dp,
                    bottom = 20.dp
                ),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {

                items(
                    items = filteredMedicines,
                    key = { it.id }
                ) { medicine ->

                    MedicineCard(
                        medicine = medicine
                    )
                }
            }
        }
    }
}