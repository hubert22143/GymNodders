package com.hubert.gymnodders.uiScreenOutlooks.historyMenu

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AppBarColumn
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.type
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.logic.Calendar.CalendarViewModel
import com.hubert.gymnodders.logic.Calendar.MonthInfo
import com.hubert.gymnodders.logic.Calendar.YearInfo
import com.hubert.gymnodders.logic.WorkoutManager.WorkoutManagerViewModel
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.ui.theme.Dimens
import java.time.Month
import kotlin.math.exp


@Composable
fun HistoryMenuInitializer(modifier: Modifier, workoutList: WorkoutManagerViewModel, calendar: CalendarViewModel){
    val currentWorkoutList by workoutList.uiState.collectAsState()
    val currentYearCalendar by calendar.calendarState.collectAsState()
    val currentMonth = currentYearCalendar.year.months.find { it.monthValue == currentYearCalendar.year.currentMonth }

    Box(modifier = modifier.fillMaxSize()){
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(
                "History",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary,
                modifier = Modifier.padding(Dimens.spaceMd)
            )
            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                thickness = Dimens.dividerThin,
                color = AppColors.surface
            )
            DisplayCalendarGrid(
                currentYearCalendar.year.year,
                currentMonth,
                currentYearCalendar.year.months,
                currentYearCalendar.yearHistory
            )
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DisplayCalendarGrid(currentYear: Int, currentMonth: MonthInfo?, listOfMonths: List<MonthInfo>, listOfYears: List<YearInfo>){
    var expandedMonth by remember { mutableStateOf(false) }
    var expandedYear by remember { mutableStateOf(false) }
    var selectedYear by remember { mutableStateOf(currentYear) }
    var selectedMonth by remember { mutableStateOf(currentMonth) }

    Column(modifier = Modifier.fillMaxWidth().padding(Dimens.spaceMd)){
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Dimens.spaceMd)
        ) {
            SelectCurrentYear(
                modifier = Modifier.weight(1f),
                expandedYear = expandedYear,
                onExpandChange = { expandedYear = it },
                onChangeYear = { selectedYear = it.year },
                listOfYears = listOfYears,
                currentYear = currentYear
            )
            SelectCurrentMonth(
                modifier = Modifier.weight(1f),
                expanded = expandedMonth,
                onExpandChange = { expandedMonth = it },
                onChangeMonth = { selectedMonth = it },
                listOfMonths = listOfMonths,
                selectedMonth = selectedMonth
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectCurrentYear(modifier: Modifier = Modifier, expandedYear: Boolean, onExpandChange: (Boolean) -> Unit, onChangeYear: (YearInfo) -> Unit, listOfYears: List<YearInfo>, currentYear: Int){
    Column(modifier = modifier){
        ExposedDropdownMenuBox(expanded = expandedYear, onExpandedChange = onExpandChange) {
            TextField(
                value = "$currentYear",
                onValueChange = {},
                label = {
                    Text(
                        "Year",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                },
                readOnly = true,
                modifier = Modifier.menuAnchor(),
                colors = ExposedDropdownMenuDefaults.textFieldColors(
                    focusedContainerColor = AppColors.surface,
                    unfocusedContainerColor = AppColors.surface,
                    focusedIndicatorColor = AppColors.Transparent,
                    unfocusedIndicatorColor = AppColors.Transparent,
                    focusedLabelColor = AppColors.textMuted,
                    unfocusedLabelColor = AppColors.textMuted
                ),
                textStyle = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.textPrimary
                )
            )
            DropdownMenu(
                expanded = expandedYear,
                onDismissRequest = { onExpandChange(false) },
                modifier = Modifier.background(color = AppColors.surfaceVariant),
                border = BorderStroke(0.dp, color = AppColors.Transparent)
            ) {
                Column(modifier = Modifier.padding(Dimens.spaceSm)) {
                    listOfYears.chunked(3).forEach { rowOfYears ->
                        Row(modifier = Modifier.background(color = AppColors.background)){
                            rowOfYears.forEach {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { onChangeYear(it); onExpandChange(false) }
                                        .padding(Dimens.spaceSm),
                                    contentAlignment = Alignment.Center
                                ){
                                    Text("${it.year}", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = AppColors.textPrimary)
                                }
                            }
                            repeat(3 - rowOfYears.size){
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }
    }
}
@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun SelectCurrentMonth(modifier: Modifier = Modifier, expanded: Boolean, onExpandChange: (Boolean) -> Unit, onChangeMonth: (MonthInfo) -> Unit, listOfMonths: List<MonthInfo>, selectedMonth: MonthInfo?){
    Box(modifier = modifier) {
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { value -> onExpandChange(value) },
            modifier = Modifier.background(color = AppColors.surface)
        ) {
            TextField(
                value = selectedMonth?.name ?: "",
                onValueChange = {},
                readOnly = true,
                label = {
                    Text(
                        "Month",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.menuAnchor(),
                textStyle = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.textPrimary
                ),
                colors = ExposedDropdownMenuDefaults.textFieldColors(
                    focusedContainerColor = AppColors.surface,
                    unfocusedContainerColor = AppColors.surface,
                    focusedIndicatorColor = AppColors.Transparent,
                    unfocusedIndicatorColor = AppColors.Transparent,
                    focusedLabelColor = AppColors.textMuted,
                    unfocusedLabelColor = AppColors.textMuted
                )
            )
            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { onExpandChange(false) }) {
                listOfMonths.forEach { option ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                option.name,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium,
                                color = AppColors.textPrimary
                            )
                        },
                        onClick = { onChangeMonth(option); onExpandChange(false) }
                    )
                }
            }
        }
    }
}











