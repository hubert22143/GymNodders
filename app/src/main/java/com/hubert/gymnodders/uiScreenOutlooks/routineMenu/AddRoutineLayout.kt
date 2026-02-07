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
import com.hubert.gymnodders.logic.Template.Template
import com.hubert.gymnodders.logic.Template.TemplateEditor
import com.hubert.gymnodders.logic.TemplateManager.TemplateManagerViewModel
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.ui.theme.Dimens


@Composable
fun AddRoutineLayout(
    modifier: Modifier,
    addExercise: () -> Unit,
    onBackClick: () -> Unit,
    onSave: (Template) -> Unit,
    viewModel : TemplateManagerViewModel
) {
    val uiState = viewModel.uiState.collectAsState()
    Column(modifier.fillMaxSize().background(AppColors.background)) {
        Row(
            modifier = Modifier
                .padding(Dimens.spaceMd)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = AppColors.textPrimary,
                    modifier = Modifier.size(Dimens.iconLg)
                )
            }

            Text(
                "Routine Template",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary
            )

            Button(
                onClick = { onSave(uiState.value.activeDraft) },
                shape = RoundedCornerShape(Dimens.radiusSm),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.primary,
                    contentColor = AppColors.textPrimary,
                    disabledContainerColor = AppColors.primary.copy(alpha = 0.6f),
                    disabledContentColor = AppColors.textPrimary
                )
            ) {
                Text(
                    text = "SAVE",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        BottomMenuLine()
            TextField(
            modifier = Modifier.fillMaxWidth(),
            value = uiState.value.activeDraft.name,
            onValueChange = { viewModel.updateTemplateName(it)},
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



        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(Dimens.spaceMd),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Dimens.spaceSm)
            ) {
                Icon(
                    imageVector = Icons.Default.AccessTime,
                    contentDescription = "Routine days active",
                    modifier = Modifier.size(Dimens.iconMd),
                    tint = AppColors.textMuted
                )
                Text(
                    text = "Select Days",
                    color = AppColors.textPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.spaceMd),
                horizontalArrangement = Arrangement.spacedBy(Dimens.spaceXs)
            ) {
                TemplateEditor.FULL_DAYS_OF_WEEK.forEach { day ->
                    val isSelected = uiState.value.activeDraft.daysActive.contains(day)
                    Text(
                        text = day,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) AppColors.surfaceDark else AppColors.textSecondary,
                        modifier = Modifier
                            .background(
                                if (isSelected) AppColors.primary else AppColors.neutral500,
                                RoundedCornerShape(Dimens.radiusSm)
                            )
                            .clickable { viewModel.updateDaysActive(day) }
                            .padding(horizontal = Dimens.spaceSm, vertical = Dimens.spaceSm)
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.spaceMd)
                .weight(1f)
        ) {
            Text(
                text = "Exercises",
                color = AppColors.textPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = Dimens.spaceMd)
            )

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(Dimens.spaceSm)
            ) {
                items(uiState.value.activeDraft.exercises, key = { it.id }) { exercise ->
                    ExerciseLayout(
                        exercise = exercise,
                        onUpdateWeight = { newValue, setExercise -> viewModel.updateWeight(exercise, newValue, setExercise) },
                        onUpdateRepetitions = { newValue, setExercise -> viewModel.updateRepetitions(exercise, newValue, setExercise) },
                        onRemoveSet = { viewModel.removeSet(exercise, it) },
                        onAddSet = { viewModel.addSet(exercise) }
                    )
                }
            }
        }
        Surface(
            modifier = Modifier
                .align(Alignment.End)
                .padding(Dimens.spaceMd)
                .clickable { addExercise() },
            color = AppColors.primary,
            shape = RoundedCornerShape(Dimens.radiusFull)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = Dimens.spaceLg, vertical = Dimens.spaceMd),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Dimens.spaceSm)
            ) {
                Text(
                    text = "Add Exercise",
                    fontSize = 14.sp,
                    color = AppColors.textPrimary,
                    fontWeight = FontWeight.Bold
                )
                Icon(
                    imageVector = ImageVector.vectorResource(id = R.drawable.add),
                    contentDescription = "Add Exercise",
                    tint = AppColors.textPrimary,
                    modifier = Modifier.size(Dimens.iconSm)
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