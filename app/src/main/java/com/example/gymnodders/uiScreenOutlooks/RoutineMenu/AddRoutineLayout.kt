package com.example.gymnodders.uiScreenOutlooks.RoutineMenu
import android.R.attr.fontWeight
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gymnodders.ui.theme.AppColors
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.example.gymnodders.Logic.HandleWeekCreation
import com.example.gymnodders.R
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.AppBarColumn
import androidx.compose.ui.text.font.FontWeight
import com.example.gymnodders.Logic.ExercisesManager
import com.example.gymnodders.Logic.Template


@Composable
fun AddRoutineLayout(
    addExercise: () -> Unit,
    onBackClick: () -> Unit,
    onSave: (Template) -> Unit,
    templateName: String,
    templateDaysActive: HandleWeekCreation,
    templateExercises: Template
    ) {
        Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.BrownishMenu)
            .navigationBarsPadding()
            .statusBarsPadding()
    ) {

        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Black,
                    modifier = Modifier.size(24.dp)
                )
            }

            Text("Routine Template",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.DarkWhite
            )

            IconButton(onClick = { onSave(templateExercises)}) {
                Icon(
                    imageVector = Icons.Filled.Check,
                    contentDescription = "Save",
                    tint = Color.Black,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        BottomMenuLine()

        OutlinedTextField(
            value = templateName,
            onValueChange = { templateName },
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            label = {
                Text(
                    "Template Name",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.DarkWhite
                )
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                disabledContainerColor = Color.Transparent
            )
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Row(modifier = Modifier.fillMaxWidth().padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start){
                Icon(
                    imageVector = Icons.Default.AccessTime,
                    contentDescription = "Routine days active",
                    modifier = Modifier
                        .size(28.dp)
                )

                Text(
                    modifier = Modifier.padding(start = 4.dp),
                    text = "Select Days",
                    color = AppColors.DarkWhite,
                    fontSize = 25.sp,
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                templateDaysActive.weekOfDays.forEach { day ->
                    val isSelected = templateDaysActive.selectedDays.value.contains(day)

                    Text(
                        text = day,
                        fontSize = 14.sp,
                        color = if (isSelected) AppColors.DarkWhite else AppColors.GrayBlack,
                        modifier = Modifier
                            .background(
                                if (isSelected) AppColors.lightGray
                                else AppColors.GrayDark,
                            )
                            .clickable { templateDaysActive.toggleDay(day) }
                            .padding(8.dp)
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .weight(1f)
        ) {

            Text(
                text = "Exercises:",
                color = AppColors.DarkWhite,
                fontSize = 20.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                items(templateExercises.getExercises()){exercise ->
                    ExerciseLayout(currentTemplate = templateExercises,
                                   exercise = exercise,
                                   onAddSet = {
                                       ExercisesManager.addSet(exercise)
                                   },
                                   onRemoveSet = {setNumber ->
                                       ExercisesManager.removeSet(exercise,setNumber)
                                   }
                        )
                }
            }

        }

        Surface(
            modifier = Modifier
                .align(Alignment.End)
                .padding(12.dp)
                .clickable {addExercise() },
            color = Color.DarkGray,
            shape = RoundedCornerShape(50.dp)
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Add Exercise",
                    fontSize = 14.sp,
                    color = Color.White
                )

                Icon(
                    imageVector = ImageVector.vectorResource(id = R.drawable.add),
                    contentDescription = "Add Exercise",
                    tint = Color.White,
                    modifier = Modifier
                        .size(28.dp)
                        .padding(start = 4.dp)
                )
            }
        }

    }
}




@Composable
fun BottomMenuLine(){
    HorizontalDivider(
        color = AppColors.BottomMenuLine,
        thickness = 0.5.dp
    )
}