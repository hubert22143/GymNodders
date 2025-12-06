package com.hubert.gymnodders.uiScreenOutlooks.RoutineMenu
import androidx.compose.foundation.background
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
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.ui.theme.AppColors
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.hubert.gymnodders.R
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.TextField
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.hubert.gymnodders.Logic.ExercisesManager
import com.hubert.gymnodders.Logic.Template


@Composable
fun AddRoutineLayout(
    addExercise: () -> Unit,
    onBackClick: () -> Unit,
    onSave: (Template) -> Unit,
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
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }

            Text("Routine Template",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.DarkWhite
            )

            Button(
                onClick = { onSave(templateExercises) },
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.Green,
                    contentColor = AppColors.DarkWhite,
                    disabledContainerColor = AppColors.Green,
                    disabledContentColor = AppColors.DarkWhite
                )
            ) {
                Text(
                    text = "SAVE",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.SansSerif,
                    color = AppColors.DarkWhite
                )
            }
        }

        BottomMenuLine()
            TextField(
            modifier = Modifier.fillMaxWidth(),
            value = templateExercises.getName(),
            onValueChange = { templateExercises.updateName(it) },
            label = {Text("Enter your routine name", color = AppColors.DarkWhite , fontSize = 16.sp , fontWeight = FontWeight.Bold)},
            readOnly = false,
            textStyle = TextStyle(
                color = AppColors.DarkWhite,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            ),
            placeholder = { Text("Routine Name", color = AppColors.DarkWhite) },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = AppColors.BrownishMenu,
                focusedContainerColor = AppColors.BrownishMenu,
            )
        )



        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Row(modifier = Modifier.fillMaxWidth().padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center){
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
                    fontWeight = FontWeight.Bold
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                templateExercises.returnWeekHandler().weekOfDays.forEach { day ->
                    val isSelected = templateExercises.returnWeekHandler().selectedDays.contains(day)

                    Text(
                        text = day,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) AppColors.GrayDark else AppColors.DarkWhite,
                        modifier = Modifier
                            .background(
                                if (isSelected) AppColors.lightGray
                                else AppColors.GrayDark,
                            )
                            .clickable { templateExercises.returnWeekHandler().toggleDay(day) }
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
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                items(templateExercises.getExercises(), key = {it.name}){exercise ->
                    ExerciseLayout(exercise = exercise,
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
            color = AppColors.Green,
            shape = RoundedCornerShape(50.dp)
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Add Exercise",
                    fontSize = 18.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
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