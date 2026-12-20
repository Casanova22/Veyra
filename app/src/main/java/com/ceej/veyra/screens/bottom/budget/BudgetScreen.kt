
package com.ceej.veyra.screens.bottom.budget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ceej.veyra.screens.bottom.budget.component.BudgetComponent
import org.koin.androidx.compose.koinViewModel

private val Sage = Color(0xFF526B54)
private val SoftSage = Color(0xFFA9C5A5)
private val Cream = Color(0xFFF8F6EF)
private val Mist = Color(0xFFE4EBDD)
private val Charcoal = Color(0xFF343C32)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BudgetScreen(
    component: BudgetComponent,
    viewModel: BudgetViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

    var showSettings by remember { mutableStateOf(false) }

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false
    )

    Column(
        modifier = Modifier
            .fillMaxSize()

    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                horizontal = 20.dp,
                vertical = 20.dp
            ),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Budgets",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = Charcoal
                        )
                        Text(
                            text = "Plan and manage your spending",
                            fontSize = 13.sp,
                            color = Charcoal.copy(alpha = 0.65f)
                        )
                    }

                    IconButton(
                        onClick = { showSettings = true }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Tune,
                            contentDescription = "Budget Settings",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Monthly Overview",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Charcoal
                    )

                    TextButton(onClick = { }) {
                        Text(
                            text = "December 2026  ▾",
                            color = Sage,
                            fontSize = 13.sp
                        )
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Sage
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        Column {
                            Text(
                                text = "TOTAL MONTHLY BUDGET",
                                color = Color.White.copy(alpha = 0.75f),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "—",
                                color = Color.White,
                                fontSize = 30.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Divider(color = Color.White.copy(alpha = 0.2f))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            OverviewAmount("Spent", "—")
                            OverviewAmount("Remaining", "—")
                        }

                        Text(
                            text = "Your budget overview will appear once your budget is set up.",
                            color = Color.White.copy(alpha = 0.8f),
                            fontSize = 12.sp
                        )
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Veyra Budget Insight",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Charcoal
                    )

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Mist
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Your spending guidance will appear here.",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Sage
                            )
                            Text(
                                text = "Once you have a budget and recorded expenses, Veyra can help you understand how much you have left to spend.",
                                fontSize = 12.sp,
                                color = Charcoal.copy(alpha = 0.75f)
                            )
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Category Budgets",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Charcoal
                        )
                        Text(
                            text = "See all",
                            fontSize = 12.sp,
                            color = Sage
                        )
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "No category budgets yet",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Charcoal
                            )
                            Text(
                                text = "Your category allocations will appear here once you create them.",
                                fontSize = 12.sp,
                                color = Charcoal.copy(alpha = 0.65f)
                            )
                        }
                    }
                }
            }
        }
    }

    if (showSettings) {
        ModalBottomSheet(
            onDismissRequest = { showSettings = false },
            sheetState = sheetState,
            shape = RoundedCornerShape(
                topStart = 24.dp,
                topEnd = 24.dp
            ),
            containerColor = Cream
        ) {
            BudgetSettingsSheet(
                onClose = { showSettings = false }
            )
        }
    }
}

@Composable
private fun OverviewAmount(
    label: String,
    amount: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = Color.White.copy(alpha = 0.75f)
        )
        Text(
            text = amount,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White
        )
    }
}

@Composable
private fun BudgetSettingsSheet(
    onClose: () -> Unit
) {
    var alertsEnabled by remember { mutableStateOf(true) }
    var dailyGuidanceEnabled by remember { mutableStateOf(true) }
    var alertThreshold by remember { mutableFloatStateOf(80f) }

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 560.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(
            start = 22.dp,
            end = 22.dp,
            bottom = 32.dp
        ),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Budget Settings",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Charcoal
                    )
                    Text(
                        text = "Customize your budget preferences",
                        fontSize = 12.sp,
                        color = Charcoal.copy(alpha = 0.65f)
                    )
                }

                TextButton(onClick = onClose) {
                    Text("Done", color = Sage)
                }
            }
        }

        item {
            SettingsSectionTitle("Budget Cycle")
            SettingsOption(
                title = "Budget period",
                subtitle = "Monthly",
                trailing = "›"
            )
        }

        item {
            Divider(color = Sage.copy(alpha = 0.15f))
            SettingsSectionTitle("Budget Alerts")
            SettingsSwitch(
                title = "Enable budget alerts",
                subtitle = "Get notified when you approach your budget limit.",
                checked = alertsEnabled,
                onCheckedChange = { alertsEnabled = it }
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Alert threshold",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Charcoal
                )
                Text(
                    text = "Notify me when I have used ${alertThreshold.toInt()}% of my budget.",
                    fontSize = 12.sp,
                    color = Charcoal.copy(alpha = 0.65f)
                )
                Slider(
                    value = alertThreshold,
                    onValueChange = { alertThreshold = it },
                    valueRange = 50f..100f,
                    enabled = alertsEnabled,
                    colors = androidx.compose.material3.SliderDefaults.colors(
                        thumbColor = Sage,
                        activeTrackColor = Sage
                    )
                )
            }
        }

        item {
            Divider(color = Sage.copy(alpha = 0.15f))
            SettingsSectionTitle("Spending Guidance")
            SettingsSwitch(
                title = "Daily allowance guidance",
                subtitle = "Show a suggested daily spending amount based on your remaining budget.",
                checked = dailyGuidanceEnabled,
                onCheckedChange = { dailyGuidanceEnabled = it }
            )
        }

        item {
            Divider(color = Sage.copy(alpha = 0.15f))
            SettingsSectionTitle("Categories")
            SettingsOption(
                title = "Manage categories",
                subtitle = "Organize the categories used in your budgets.",
                trailing = "›"
            )
        }
    }
}

@Composable
private fun SettingsSectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 15.sp,
        fontWeight = FontWeight.SemiBold,
        color = Sage
    )
}

@Composable
private fun SettingsSwitch(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Charcoal
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = Charcoal.copy(alpha = 0.65f)
            )
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
private fun SettingsOption(
    title: String,
    subtitle: String,
    trailing: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Charcoal
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = Charcoal.copy(alpha = 0.65f)
            )
        }

        Text(
            text = trailing,
            fontSize = 22.sp,
            color = Sage
        )
    }
}
