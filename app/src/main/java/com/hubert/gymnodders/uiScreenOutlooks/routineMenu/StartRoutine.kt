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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.logic.Exercise
import com.hubert.gymnodders.logic.ExercisesManager
import com.hubert.gymnodders.logic.Template
import com.hubert.gymnodders.logic.WorkoutInstanceState
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.ui.theme.LocalWorkoutStorage


@Preview
@Composable
fun previewRoutine(){
    StartRoutine()
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun StartRoutine(){
    val workoutStorage = LocalWorkoutStorage.current
    val currentTemplate = WorkoutInstanceState.getCurrentTemplate()

    var currentIndex = remember { mutableIntStateOf(0) }
    var currentExercise = remember { mutableStateOf(currentTemplate.getExercises()[0]) }

    var pagerState = rememberPagerState(pageCount = {currentTemplate.getNumberOfexercises()})

    LaunchedEffect(pagerState.currentPage){
    currentIndex.intValue = pagerState.currentPage
    currentExercise.value = currentTemplate.getExercises()[pagerState.currentPage]
    }


        Scaffold(
            containerColor = AppColors.globalLightBlue,
            contentColor = AppColors.White,
            modifier = Modifier.fillMaxSize(),
            topBar = {
                topBarContent(currentTemplate = WorkoutInstanceState.getCurrentTemplate(),
                    onDeleteWorkout = { WorkoutInstanceState.isDiscarded()},
                    onSaveWorkout = {
                        workoutStorage.addInstance(WorkoutInstanceState)
                        WorkoutInstanceState.isDiscarded()
                    })
            },
            bottomBar = {
                bottomBarContent(
                    currentTemplate,
                    onBottomBarDotClick = {
                        currentIndex.intValue = it;
                        currentExercise.value = currentTemplate.getExercises()[currentIndex.intValue]
                    },currentIndex
                )
            })
        { innerPadding ->
            HorizontalPager(state = pagerState) { pageIndex ->
                mainContent(modifier = Modifier.padding(innerPadding),currentExercise)
            }

        }
}
@Composable
fun topBarContent(currentTemplate: Template,onDeleteWorkout: () -> Unit,onSaveWorkout: () -> Unit){
    Row(modifier = Modifier.fillMaxWidth().background(AppColors.menuDarker).statusBarsPadding().padding(5.dp),
        verticalAlignment = Alignment.CenterVertically){
        IconButton(onClick = {onDeleteWorkout()}){
            Icon(
                modifier = Modifier.scale(2f),
                imageVector = Icons.Default.Delete,
                tint = AppColors.Red,
                contentDescription = "Delete current workout"
            )
        }
        Column(modifier = Modifier.weight(0.5f).padding(start = 35.dp)) {
            Text(
                currentTemplate.getName(),
                lineHeight = 30.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif
            )
        }

        Box(modifier = Modifier.weight(0.5f),
            contentAlignment = Alignment.CenterEnd) {
            Button(
                modifier = Modifier.padding(3.dp),
                shape = RectangleShape,
                colors = ButtonColors(
                    containerColor = AppColors.Green,
                    contentColor = AppColors.White,
                    disabledContentColor = AppColors.White,
                    disabledContainerColor = AppColors.Green
                ), onClick = (onSaveWorkout)) {
                Text(
                    "FINISH",
                    fontWeight = FontWeight.Bold,
                    fontSize = 19.sp
                )
            }
        }
    }
}
@Composable
fun bottomBarContent(template: Template, onBottomBarDotClick: (Int) -> Unit,currentIndex: MutableIntState){
    Row(modifier = Modifier.fillMaxWidth().background(AppColors.menuDarker).navigationBarsPadding().padding(20.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically){
        template.getExercises().mapIndexed { index,exercise ->

            IconButton(modifier = Modifier.padding(10.dp),
                onClick = {onBottomBarDotClick(index)}) {
                Icon(
                    imageVector =if(index == currentIndex.intValue ) Icons.Default.Circle else Icons.Outlined.Circle,
                    modifier = Modifier.size(25.dp),
                    contentDescription = "Current shown exercise"
                )
            }
        }

    }
}
@Composable
fun mainContent(modifier: Modifier, currentExercise: MutableState<Exercise>){
    Column(modifier = modifier.fillMaxSize()) {
        displayRoutineData(currentExercise)
        displayExerciseData(currentExercise)
    }
}
@Composable
fun displayRoutineData(currentExercise: MutableState<Exercise>){
    Card(modifier = Modifier.fillMaxWidth().padding(20.dp),
         colors = CardDefaults.cardColors(
             containerColor = AppColors.menuDarker,
             contentColor = AppColors.White
         ),
        border = BorderStroke(2.dp, AppColors.menuMuchDarker)) {
        Column(modifier = Modifier.fillMaxWidth().padding(15.dp)){
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
                Text("Duration", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("Rest Time", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("Exercises Left", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
            Row(modifier = Modifier.fillMaxWidth().padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween){
                Text("...", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("${currentExercise.value.restTime}", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(modifier = Modifier.clickable{},text = "...", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
@Composable
fun displayExerciseData(currentExercise: MutableState<Exercise>){
    Column(modifier = Modifier.fillMaxWidth().padding(20.dp)){
        displayCurrentExerciseInfo(currentExercise)
        Spacer(modifier = Modifier.height(30.dp))
        displayCurrentExerciseSets(currentExercise)
    }
}
@Composable
fun displayCurrentExerciseInfo(currentExercise: MutableState<Exercise>){
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
        IconButton(modifier = Modifier.weight(0.3f), onClick = {}) {
            Icon(
                modifier = Modifier.fillMaxSize(),
                imageVector = Icons.Default.Image,
                contentDescription = "Exercise Icon"
            )
        }
        Text(currentExercise.value.name, fontSize = 18.sp, fontWeight = FontWeight.Bold,fontFamily = FontFamily.Serif)
        Box(modifier = Modifier.weight(0.7f).padding(horizontal = 30.dp), contentAlignment = Alignment.CenterEnd) {
            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "Exercise options"
                )
            }
        }
    }
}
@Composable
fun displayCurrentExerciseSets(currentExercise: MutableState<Exercise>){
        Row(modifier = Modifier.fillMaxWidth().background(AppColors.menuDarker), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(
                "SET",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif
            )
            Text(
                "PREVIOUS",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif
            )
            Text(
                "VOLUME",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif
            )
            Text(
                "REPS",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif
            )
        }
    LazyColumn(modifier = Modifier.fillMaxWidth().height(300.dp)) {
        items(currentExercise.value.setExercise, key = {it.id}) { item ->
            Row(
                modifier = Modifier.fillMaxWidth().background(if(item.set%2==1) AppColors.globalLightBlue else AppColors.menuDarker),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    IconButton(onClick = {}) {
                        Text(text = "${item.currentSet()}",fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    }
                }
                previousInput("...", {}, modifier = Modifier.weight(1f))
                weightInput(
                    item.weightInput.value,
                    {item.changeWeight(it)},
                    modifier = Modifier.weight(1f)
                )
                repetitionsInput(item.repetitionsInput.value, {item.changeRepetitions(it)}, modifier = Modifier.weight(1f))
            }
        }
    }
    Box(modifier = Modifier.fillMaxSize()) {
        displayCurrentExerciseOptions(currentExercise, modifier = Modifier.align(Alignment.BottomCenter))
    }
}
@Composable
fun newInput(modifier: Modifier = Modifier,textStyle: TextStyle = LocalTextStyle.current,textAlign: TextAlign = TextAlign.End, value: String, placeholder: (@Composable () -> Unit)? = null, onValueChange: (String) -> Unit, isNumber: Boolean = true, readOnly: Boolean = false){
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
                      placeholder = {Text("$placeholder", textAlign = TextAlign.Center,modifier = Modifier.fillMaxWidth())},
                      readOnly = readOnly,
                      keyboardOptions = KeyboardOptions(
                          keyboardType = if(!isNumber) KeyboardType.Text else KeyboardType.Number))
}

@Composable
fun previousInput(value: String, onValueChange: (String) -> Unit,modifier: Modifier,textAlign: TextAlign = TextAlign.Left) = newInput(
    textAlign = textAlign,
    modifier = modifier,
    value = value,
    placeholder = {Text("Asd")},
    onValueChange = onValueChange,
    readOnly = true,
)
@Composable
fun weightInput(value: String, onValueChange: (String) -> Unit,modifier: Modifier) = newInput(
    modifier = modifier,
    value = value,
    onValueChange = onValueChange,
)
@Composable
fun repetitionsInput(value: String,onValueChange: (String) -> Unit,modifier: Modifier) = newInput(
    modifier = modifier,
    value = value,
    onValueChange = onValueChange,
)
@Composable
fun displayCurrentExerciseOptions(currentExercise: MutableState<Exercise>,modifier: Modifier){
    Row(modifier = modifier.fillMaxWidth().padding(10.dp), horizontalArrangement = Arrangement.SpaceAround){
        Button(shape = RectangleShape, colors = ButtonColors(
            containerColor = AppColors.Red,
            contentColor = AppColors.White,
            disabledContentColor = AppColors.White,
            disabledContainerColor = AppColors.Red),
            modifier = Modifier.weight(1f),onClick = { ExercisesManager.removeExerciseSet(currentExercise)}) {
            Text("Remove set", fontWeight = FontWeight.Bold, fontSize = 17.sp)
        }
        Spacer(Modifier.width(20.dp))
        Button(shape = RectangleShape, colors = ButtonColors(
            containerColor = AppColors.Green,
            contentColor = AppColors.White,
            disabledContentColor = AppColors.White,
            disabledContainerColor = AppColors.Red),modifier = Modifier.weight(1f),
            onClick = { ExercisesManager.addExerciseSet(exercise = currentExercise)}) {
            Text("Add Set", fontWeight = FontWeight.Bold, fontSize = 17.sp)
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
        HRLine()
    }
}
