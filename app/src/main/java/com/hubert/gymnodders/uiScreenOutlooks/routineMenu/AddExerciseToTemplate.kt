package com.hubert.gymnodders.uiScreenOutlooks.routineMenu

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
import com.hubert.gymnodders.logic.ExerciseDatabase.ExerciseDatabase
import com.hubert.gymnodders.logic.SetExercise.SetExercise
import com.hubert.gymnodders.logic.Template.TemplateViewModel
import com.hubert.gymnodders.logic.Workout.Workout
import com.hubert.gymnodders.ui.theme.AppColors


@Composable
fun ExerciseLayout(exercise: Workout,
                   onUpdateWeight: (String, SetExercise) -> Unit,
                   onUpdateRepetitions: (String, SetExercise) -> Unit,
                   onRemoveSet: (SetExercise) -> Unit,
                   onAddSet: (Workout) -> Unit){
    Card(
        modifier = Modifier.padding(bottom = 6.dp),
        shape = RoundedCornerShape(6.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.DarkWhite
        )
    ) {
        Row(
            modifier = Modifier
                .padding(3.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Exercise Image",
                modifier = Modifier.size(80.dp)
            )
            Column {
                Text(
                    text = exercise.name,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(bottom = 5.dp),
                    fontWeight = FontWeight.Bold,
                    color = AppColors.Black
                )
                Text("Body part: ${ExerciseDatabase.getCategoryById(exercise.exerciseDefinitionId)}", color = AppColors.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("Rest Time: '${exercise.restTime}'", color = AppColors.Gray , fontSize = 12.sp , fontWeight = FontWeight.Bold)
            }
            Icon(
                modifier = Modifier.size(25.dp),
                imageVector = Icons.Default.DriveFileRenameOutline,
                contentDescription = "Edit Exercise"
            )
        }
        Column(
            modifier = Modifier
                .padding(6.dp)
                .background(AppColors.Gray)
                .fillMaxWidth(),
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
            exercise.sets.forEachIndexed { index,set ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "${index}", color = AppColors.Black , fontSize = 15.sp , fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            textAlign = TextAlign.Center)
                            NumberWeightInputField(modifier = Modifier.weight(1f), value = set.weight , onValueChange = {onUpdateWeight(it,set)}, label = "Weight:")
                            NumberRepetitionsInputField(modifier = Modifier.weight(1f), value = set.repetitions, onValueChange = { onUpdateRepetitions(it,set)}, label = "Repetitions:")
                        Icon(
                            modifier = Modifier
                                .size(25.dp)
                                .clickable {
                                    onRemoveSet(set)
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
                    containerColor = AppColors.globalLightBlue,
                    contentColor = AppColors.DarkWhite
                ),
                onClick = {onAddSet(exercise)},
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