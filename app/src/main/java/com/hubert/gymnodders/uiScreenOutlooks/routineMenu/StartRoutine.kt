package com.hubert.gymnodders.uiScreenOutlooks.routineMenu

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.logic.SetExercise.SetExercise
import com.hubert.gymnodders.logic.Template.Template
import com.hubert.gymnodders.logic.TemplateManager.TemplateManagerViewModel
import com.hubert.gymnodders.logic.Workout.Workout
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.ui.theme.Dimens


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter", "SuspiciousIndentation")
@Composable
fun StartRoutine(currentTemplate: TemplateManagerViewModel,
                 onDiscardTemplate: () -> Unit,
                 onSaveWorkout: () -> Unit){
    val currentManager by currentTemplate.uiState.collectAsState()
    val timerState by currentManager.workoutDuration.uiState.collectAsState()
    val pagerState = rememberPagerState(
        initialPage = currentManager.currentIndex,
        pageCount = {currentManager.currentlyStartingTemplate.exercises.size}
    )
        Scaffold(
            containerColor = AppColors.globalLightBlue,
            contentColor = AppColors.White,
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopBarContent(currentManager.currentlyStartingTemplate,
                    onDeleteWorkout = {
                        currentTemplate.discardStartingTemplate()
                        onDiscardTemplate()
                    },
                    onSaveWorkout = onSaveWorkout)
            },
            bottomBar = {
                bottomBarContent(
                    template = currentManager.currentlyStartingTemplate,
                    onBottomBarDotClick = {
                        currentTemplate.updateCurrentIndex(it)
                    },
                    currentIndex = pagerState.currentPage
                )
            })
        { innerPadding ->
            HorizontalPager(state = pagerState) { pageIndex ->
                mainContent(modifier = Modifier.padding(innerPadding),
                    currentManager.currentlyStartingTemplate.exercises[pageIndex],
                            onRepetitionsChange = {newRepetitions,set -> currentTemplate.updateRepetitions(currentManager.currentlyStartingTemplate.exercises[pageIndex],newRepetitions,set)},
                            onWeightChange = {newWeight,set -> currentTemplate.updateWeight(currentManager.currentlyStartingTemplate.exercises[pageIndex],newWeight,set)},
                            onRemoveSet = {currentTemplate.removeLastSet(currentManager.currentlyStartingTemplate.exercises[pageIndex])},
                            onAddSet = {currentTemplate.addSet(currentManager.currentlyStartingTemplate.exercises[pageIndex])},
                            onCompleteSet = {},
                            onStateChange = {currentState ->
                                currentTemplate.updateCurrentSetExerciseState(currentManager.currentlyStartingTemplate.exercises[pageIndex],currentState)

                            },
                            exercisesLeft = currentManager.currentlyStartingTemplate.exercises.size - pageIndex,
                            getCurrentTime = {timerState.totalTime}
                )
            }
            }

}
@Composable
fun TopBarContent(currentTemplate: Template, onDeleteWorkout: () -> Unit, onSaveWorkout: () -> Unit){
    Row(modifier = Modifier
        .fillMaxWidth()
        .background(AppColors.surface)
        .statusBarsPadding()
        .padding(horizontal = Dimens.spaceMd, vertical = Dimens.spaceSm),
        verticalAlignment = Alignment.CenterVertically){
        IconButton(onClick = {onDeleteWorkout()}){
            Icon(
                modifier = Modifier.size(Dimens.iconLg),
                imageVector = Icons.Default.Delete,
                tint = AppColors.error,
                contentDescription = "Delete current workout"
            )
        }
        Column(modifier = Modifier.weight(1f).padding(start = Dimens.spaceLg)) {
            Text(
                currentTemplate.name,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary
            )
        }
        Button(
            modifier = Modifier.padding(Dimens.spaceXs),
            shape = RoundedCornerShape(Dimens.radiusSm),
            colors = ButtonColors(
                containerColor = AppColors.primary,
                contentColor = AppColors.textPrimary,
                disabledContentColor = AppColors.textPrimary,
                disabledContainerColor = AppColors.primary.copy(alpha = 0.6f)
            ),
            onClick = {onSaveWorkout()}
        ) {
            Text(
                "FINISH",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}
@Composable
fun bottomBarContent(template: Template, onBottomBarDotClick: (Int) -> Unit,currentIndex: Int){
    Row(modifier = Modifier
        .fillMaxWidth()
        .background(AppColors.surface)
        .navigationBarsPadding()
        .padding(Dimens.spaceLg),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically){
        template.exercises.mapIndexed { index, _ ->
            IconButton(modifier = Modifier.padding(Dimens.spaceSm),
                onClick = {onBottomBarDotClick(index)}) {
                Icon(
                    imageVector = if(index == currentIndex) Icons.Default.Circle else Icons.Outlined.Circle,
                    modifier = Modifier.size(Dimens.iconSm),
                    tint = if(index == currentIndex) AppColors.primary else AppColors.textMuted,
                    contentDescription = "Exercise ${index + 1}"
                )
            }
        }
    }
}
@Composable
fun mainContent(modifier: Modifier, exercise: Workout,
                onWeightChange: (String, SetExercise) -> Unit,
                onRepetitionsChange: (String, SetExercise) -> Unit,
                onAddSet: () -> Unit,
                onRemoveSet: () -> Unit,
                onCompleteSet: () -> Unit,
                onStateChange: (SetExercise) -> Unit,
                exercisesLeft: Int,
                getCurrentTime: () -> String){
    Column(modifier = modifier.fillMaxSize()) {
        displayRoutineData(exercise, exercisesLeft,getCurrentTime)
        displayExerciseData(exercise, onWeightChange = onWeightChange, onRepetitionsChange = onRepetitionsChange, onAddSet = onAddSet, onRemoveSet = onRemoveSet, onCompleteSet = onCompleteSet,onStateChange = onStateChange)
    }
}
@Composable
fun displayRoutineData(currentExercise: Workout,exercisesLeft: Int,getCurrentTime: () -> String){
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(Dimens.spaceLg),
        shape = RoundedCornerShape(Dimens.radiusMd),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.surface,
            contentColor = AppColors.textPrimary
        ),
        border = BorderStroke(Dimens.dividerThin, AppColors.surfaceDark)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(Dimens.spaceLg)){
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
                Text(text = "Time Spent", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = AppColors.textMuted)
                Text("Rest Time", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = AppColors.textMuted)
                Text("Exercises Left", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = AppColors.textMuted)
            }
            Spacer(modifier = Modifier.height(Dimens.spaceSm))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
                Text(text = getCurrentTime(), fontSize = 18.sp, fontWeight = FontWeight.Bold, color = AppColors.textPrimary)
                Text("${currentExercise.restTime}s", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = AppColors.textPrimary)
                Text(text = "$exercisesLeft", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = AppColors.primary)
            }
        }
    }
}
@Composable
fun displayExerciseData(currentExercise: Workout,
                        onWeightChange: (String, SetExercise) -> Unit,
                        onRepetitionsChange: (String, SetExercise) -> Unit,
                        onAddSet: () -> Unit,
                        onRemoveSet: () -> Unit,
                        onCompleteSet: () -> Unit,
                        onStateChange: (SetExercise) -> Unit){
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = Dimens.spaceLg)){
        displayCurrentExerciseInfo(currentExercise)
        Spacer(modifier = Modifier.height(Dimens.spaceXl))
        displayCurrentExerciseSets(currentExercise,
            onWeightChange = onWeightChange,
            onRepetitionsChange = onRepetitionsChange,
            onAddSet = onAddSet,
            onRemoveSet = onRemoveSet,
            onCompleteSet = onCompleteSet,
            onStateChange = onStateChange
        )
    }
}
@Composable
fun displayCurrentExerciseInfo(currentExercise: Workout){
    Row(modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Dimens.spaceMd)
    ) {
        Card(
            shape = RoundedCornerShape(Dimens.radiusSm),
            colors = CardDefaults.cardColors(containerColor = AppColors.surfaceVariant)
        ) {
            Icon(
                modifier = Modifier.size(48.dp).padding(Dimens.spaceSm),
                imageVector = Icons.Default.Image,
                contentDescription = "Exercise Icon",
                tint = AppColors.textMuted
            )
        }
        Text(
            currentExercise.name,
            modifier = Modifier.weight(1f),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.textPrimary
        )
        IconButton(onClick = {}) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "Exercise options",
                tint = AppColors.textMuted
            )
        }
    }
}
@Composable
fun displayCurrentExerciseSets(currentExercise: Workout, onWeightChange: (String, SetExercise) -> Unit,
                               onRepetitionsChange: (String, SetExercise) -> Unit,
                               onRemoveSet: () -> Unit,
                               onAddSet: () -> Unit,
                               onCompleteSet: () -> Unit,
                               onStateChange: (SetExercise) -> Unit){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppColors.surface, RoundedCornerShape(topStart = Dimens.radiusMd, topEnd = Dimens.radiusMd))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Dimens.spaceLg, vertical = Dimens.spaceMd),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("SET", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppColors.textMuted, modifier = Modifier.weight(1f))
            Text("PB", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppColors.textMuted, modifier = Modifier.weight(1f))
            Text("KG", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppColors.textMuted, modifier = Modifier.weight(1f))
            Text("REPS", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppColors.textMuted, modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.width(48.dp))
        }
    }
    LazyColumn(modifier = Modifier.fillMaxWidth().height(300.dp)) {
        itemsIndexed(currentExercise.sets, key = { _, item -> item.id }) { index, item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (item.isCompleted) AppColors.surface else AppColors.surfaceVariant),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    Text(
                        text = "${index + 1}",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (item.isCompleted) AppColors.primary else AppColors.textPrimary
                    )
                }
                previousInput("...", {}, modifier = Modifier.weight(1f))
                weightInput(
                    item.weight,
                    onValueChange = { newWeight ->
                        val weightRegex = Regex("^\\d{0,4}$")
                        if (newWeight.matches(weightRegex)) {
                            onWeightChange(newWeight, item)
                        }
                    },
                    modifier = Modifier.weight(1f)
                )
                repetitionsInput(
                    item.repetitions,
                    onValueChange = { newRepetitions ->
                        val repsRegex = Regex("^\\d{0,4}$")
                        if (newRepetitions.matches(repsRegex))
                            onRepetitionsChange(newRepetitions, item)
                    },
                    modifier = Modifier.weight(1f)
                )
                checkBoxInput(modifier = Modifier.weight(1f), item = item, onStateChange = onStateChange)
            }
        }
    }
    Box(modifier = Modifier.fillMaxSize()) {
        displayCurrentExerciseOptions(
            onRemoveSet = onRemoveSet,
            onAddSet = onAddSet,
            onCompleteSet = onCompleteSet,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
@Composable
fun checkBoxInput(modifier: Modifier,item: SetExercise,onStateChange: (SetExercise) -> Unit){
    Checkbox(
        modifier = modifier,
        checked = item.isCompleted,
        onCheckedChange = {onStateChange(item)}
    )
}
@Composable
fun newInput(modifier: Modifier = Modifier,
             textStyle: TextStyle = LocalTextStyle.current,
             textAlign: TextAlign = TextAlign.End,
             value: String,
             placeholder: (String),
             onValueChange: (String) -> Unit,
             isNumber: Boolean = true,
             readOnly: Boolean = false){
    OutlinedTextField(value = value,
                      textStyle = textStyle.copy(
                          fontSize = 16.sp,
                          fontWeight = FontWeight.Bold,
                          textAlign = textAlign
                      ),
                      colors = OutlinedTextFieldDefaults.colors(
                          unfocusedTextColor = AppColors.White,
                          focusedTextColor = AppColors.White,
                          errorTextColor = AppColors.White,
                          focusedBorderColor = AppColors.Transparent,
                          unfocusedBorderColor = AppColors.Transparent,
                          disabledBorderColor = AppColors.Transparent,
                          errorBorderColor = AppColors.Transparent
                      ),
                      onValueChange = onValueChange,
                      modifier = modifier,
                      placeholder = {Text(placeholder, textAlign = TextAlign.Center,modifier = Modifier.fillMaxWidth())},
                      readOnly = readOnly,
                      keyboardOptions = KeyboardOptions(
                          keyboardType = if(!isNumber) KeyboardType.Text else KeyboardType.Number))
}

@Composable
fun previousInput(value: String, onValueChange: (String) -> Unit,modifier: Modifier,textAlign: TextAlign = TextAlign.Left) = newInput(
    textAlign = textAlign,
    modifier = modifier,
    value = value,
    placeholder = "...",
    onValueChange = onValueChange,
    readOnly = true,
)
@Composable
fun weightInput(value: String, onValueChange: (String) -> Unit,modifier: Modifier) = newInput(
    modifier = modifier,
    value = value,
    onValueChange = onValueChange,
    placeholder = "0"
)
@Composable
fun repetitionsInput(value: String,onValueChange: (String) -> Unit,modifier: Modifier) = newInput(
    modifier = modifier,
    value = value,
    onValueChange = onValueChange,
    placeholder = "0"
)
@Composable
fun displayCurrentExerciseOptions(onRemoveSet: () -> Unit, onAddSet: () -> Unit, onCompleteSet: () -> Unit, modifier: Modifier){
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(Dimens.spaceMd),
        horizontalArrangement = Arrangement.spacedBy(Dimens.spaceMd)
    ){
        Button(
            shape = RoundedCornerShape(Dimens.radiusSm),
            colors = ButtonColors(
                containerColor = AppColors.error,
                contentColor = AppColors.textPrimary,
                disabledContentColor = AppColors.textPrimary,
                disabledContainerColor = AppColors.error.copy(alpha = 0.6f)
            ),
            modifier = Modifier.weight(1f),
            onClick = onRemoveSet
        ) {
            Text("Remove Set", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
        Button(
            shape = RoundedCornerShape(Dimens.radiusSm),
            colors = ButtonColors(
                containerColor = AppColors.primary,
                contentColor = AppColors.textPrimary,
                disabledContentColor = AppColors.textPrimary,
                disabledContainerColor = AppColors.primary.copy(alpha = 0.6f)
            ),
            modifier = Modifier.weight(1f),
            onClick = onAddSet
        ) {
            Text("Add Set", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
    }
}
@Composable
fun displaySetMarkings(){
    Column(modifier = Modifier.fillMaxWidth()){
        Row(modifier = Modifier.fillMaxWidth().background(AppColors.menuDarker).padding(10.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center){
            Text("Select Set Type", fontSize = 19.sp, fontWeight = FontWeight.Bold,color = AppColors.White)
        }
    }
}
