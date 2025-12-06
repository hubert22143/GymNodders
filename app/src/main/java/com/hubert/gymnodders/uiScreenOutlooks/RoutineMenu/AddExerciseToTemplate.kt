package com.hubert.gymnodders.uiScreenOutlooks.RoutineMenu

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DriveFileRenameOutline
import androidx.compose.material.icons.filled.RestoreFromTrash
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.Logic.Exercise
import com.hubert.gymnodders.Logic.ExerciseDatabase.getExerciseByName
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.uiScreenOutlooks.HRLine



@Composable
fun ExerciseLayout(exercise: Exercise,
                   onAddSet: () -> Unit,
                   onRemoveSet: (Int) -> Unit){
    Card(
        modifier = Modifier.padding(bottom = 6.dp),
        shape = RoundedCornerShape(6.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.DarkWhite
        )
    ) {
        Row(
            modifier = Modifier.padding(3.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Exercise Image",
                modifier = Modifier.size(80.dp)
            )
            Column() {
                Text(
                    text = exercise.name,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(bottom = 5.dp),
                    fontWeight = FontWeight.Bold,
                    color = AppColors.Black
                )
                val grabBodyPart = getExerciseByName(exercise.name)
                Text("Body part: ${grabBodyPart.category}", color = AppColors.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("Rest Time: '${exercise.restTime}'", color = AppColors.Gray , fontSize = 12.sp , fontWeight = FontWeight.Bold)
            }
            Icon(
                modifier = Modifier.size(25.dp),
                imageVector = Icons.Default.DriveFileRenameOutline,
                contentDescription = "Edit Exercise"
            )
        }
        HRLine()
        Column(
            modifier = Modifier
                .padding(6.dp)
                .background(AppColors.Gray).fillMaxWidth(),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("SET", color = AppColors.Black , fontSize = 15.sp , fontWeight = FontWeight.Bold)
                Text("WEIGHT(kg)", color = AppColors.Black , fontSize = 15.sp , fontWeight = FontWeight.Bold)
                Text("REPS", color = AppColors.Black , fontSize = 15.sp , fontWeight = FontWeight.Bold)
            }
            exercise.setExercise.forEach { set ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "${set.set}", color = AppColors.Black , fontSize = 15.sp , fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            textAlign = TextAlign.Center)
                            NumberWeightInputField(modifier = Modifier.weight(1f), value = set.weightInput.value , onValueChange = {newValue -> set.weightInput.value = newValue}, label = "Weight:")
                            NumberRepetitionsInputField(modifier = Modifier.weight(1f), value = set.repetitionsInput.value, onValueChange = {newValue -> set.repetitionsInput.value = newValue}, label = "Repetitions:")
                        Icon(
                            modifier = Modifier.size(25.dp)
                                .clickable{
                                    onRemoveSet(set.set)
                                },
                            imageVector = Icons.Default.RestoreFromTrash,
                            contentDescription = "Remove Set"
                        )
                    }
                }
            }
            Button(
                modifier = Modifier.align(Alignment.End),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.BrownishMenu,
                    contentColor = AppColors.DarkWhite
                ),
                onClick = {onAddSet()},
            ){
                Text("Add Set", color = AppColors.DarkWhite , fontSize = 12.sp , fontWeight = FontWeight.Bold)
            }
        }
    }
}
@Composable
fun NumberRepetitionsInputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String = "",
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = { newValue ->
            val repsRegex = Regex("^\\d{0,4}$")
            if(newValue.matches(repsRegex)){
                onValueChange(newValue)
            }
        },
        label = { Text(label) },
        singleLine = true,
        modifier = modifier,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number
        )
    )
}
@Composable
fun NumberWeightInputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String = "",
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = { newValue ->
            val weightRegex = Regex("^\\d{0,4}([.,]\\d{0,2})?$")
            if(newValue.matches(weightRegex)){
                onValueChange(newValue)
            }
        },
        label = { Text(label) },
        singleLine = true,
        modifier = modifier,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number
        )
    )
}