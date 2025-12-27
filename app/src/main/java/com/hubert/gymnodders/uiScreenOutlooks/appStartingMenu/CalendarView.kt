package com.hubert.gymnodders.uiScreenOutlooks.appStartingMenu

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hubert.gymnodders.logic.Calendar.CalendarViewModel
import com.hubert.gymnodders.ui.theme.AppColors

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
fun PreviewMyLayout(){
    WeekLayout()

}



@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun WeekLayout(
               viewModel: CalendarViewModel = viewModel()
) {
    val state by viewModel.calendarState.collectAsState()
    Column(
        modifier = Modifier.fillMaxWidth().background(AppColors.globalLightBlue),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GetCurrentDayLayout(currentWeek = state.currentAbbreviatedWeek, currentDay = state.currentAbbreviatedDay)
        GetCurrentDayOfMonth(state.currentWeek,state.currentDay)
    }
}
@Composable
fun GetCurrentDayLayout(currentWeek: List<String>, currentDay: String){
    Row(
        modifier = Modifier.fillMaxWidth().padding(10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        currentWeek.forEach { day ->
            val isCurrentDay = (currentDay == day)
            Text(
                modifier = Modifier.padding(3.dp),
                text = day,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = if (isCurrentDay) AppColors.Orange else AppColors.White
            )
        }
    }
}
@Composable
fun GetCurrentDayOfMonth(currentDaysOfMonth: List<Int>, currentDay: Int){
    Row(
        modifier = Modifier.fillMaxWidth().background(color = AppColors.menuDarker).padding(5.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        currentDaysOfMonth.forEach { day ->
            val isCurrentDay = (currentDay == day)
            Box(modifier = Modifier.size(40.dp).background(color = if(isCurrentDay) AppColors.globalLightBlue else AppColors.menuMuchDarker, shape = CircleShape), contentAlignment = Alignment.Center){
                Text(
                    text = day.toString(),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isCurrentDay) AppColors.Orange else AppColors.White
                )

            }
        }
    }
}