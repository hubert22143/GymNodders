package com.hubert.gymnodders.uiScreenOutlooks.routineMenu
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.R
import com.hubert.gymnodders.logic.SetExercise.SetExercise
import com.hubert.gymnodders.logic.Template.Template
import com.hubert.gymnodders.logic.Template.TemplateEditor
import com.hubert.gymnodders.logic.Template.TemplateViewModel
import com.hubert.gymnodders.logic.TemplateManager.TemplateManagerViewModel
import com.hubert.gymnodders.ui.theme.AppColors


@Composable
fun AddRoutineLayout(
    modifier: Modifier,
    addExercise: () -> Unit,
    onBackClick: () -> Unit,
    onSave: (Template) -> Unit,
    viewModel : TemplateManagerViewModel
    ) {
    val uiState = viewModel.draftTemplateInstance.collectAsState()

        Column(modifier.fillMaxSize().background(AppColors.globalLightBlue)) {
        Row(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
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
                onClick = { onSave(uiState.value) },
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
            value = uiState.value.name,
            onValueChange = { TemplateEditor.updateName(uiState.value,it)},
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
                unfocusedContainerColor = AppColors.globalLightBlue,
                focusedContainerColor = AppColors.globalLightBlue,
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
                viewModel.returnFullWeek().forEach { day ->
                    val isSelected = uiState.value.daysActive.contains(day)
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
                            .clickable { TemplateEditor.updateActiveDay(uiState.value,day) }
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
                items(uiState.value.exercises, key = {it.id}){ exercise ->
                    ExerciseLayout(exercise = exercise,
                        onUpdateWeight = {newValue,setExercise -> TemplateEditor.updateWeight(uiState.value,exercise,newValue,setExercise)},
                        onUpdateRepetitions = {newValue,setExercise -> TemplateEditor.updateRepetitions(uiState.value,exercise,newValue,setExercise)},
                        onRemoveSet = {TemplateEditor.removeSet(uiState.value, exercise,it)},
                        onAddSet = { TemplateEditor.addSet(uiState.value,it)})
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