package com.example.gymnodders.uiScreenOutlooks.RoutineMenu

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gymnodders.Logic.HandleMainInstance
import com.example.gymnodders.Logic.Template
import com.example.gymnodders.Logic.TemplateManager
import com.example.gymnodders.R
import com.example.gymnodders.uiScreenOutlooks.AppBaseLayout
import com.example.gymnodders.uiScreenOutlooks.HRLine
import com.example.gymnodders.ui.theme.AppColors
import com.example.gymnodders.uiScreenOutlooks.notifications.PreviewNotificationMessage


object RoutineScreen{
    const val MAIN = "ROUTINE_MENU"
    const val ADD = "ADD_ROUTINE"
    const val SELECT = "SELECT_EXERCISE"
}
@Composable
fun RoutineMenu(menuLogic: HandleMainInstance){
    var templateManager by remember { mutableStateOf(TemplateManager())}
    var routineScreen by remember { mutableStateOf(RoutineScreen.MAIN)}
    var currentTemplate by remember { mutableStateOf(Template())}
    var visible by remember { mutableStateOf(false) }

    AppBaseLayout(menuLogic) {
        when(routineScreen){
            RoutineScreen.MAIN -> RoutineMenuInitializer(onAddRoutine = {routineScreen = RoutineScreen.ADD},
                                                         templateList = templateManager)
            RoutineScreen.ADD -> AddRoutineLayout(
                onBackClick = { routineScreen = RoutineScreen.MAIN },
                addExercise = { routineScreen = RoutineScreen.SELECT},
                onSave = {template ->
                    templateManager.addTemplate(template)
                    currentTemplate = Template()
                    routineScreen = RoutineScreen.MAIN
                    visible = true
                },
                templateExercises = currentTemplate
            )
            RoutineScreen.SELECT -> ExerciseSelection(
                onExerciseSelected = {exerciseName ->
                    currentTemplate.addExercise(exerciseName)
                    routineScreen = RoutineScreen.ADD
                }

            )
        }
        if (visible){
            PreviewNotificationMessage(
                templateName = currentTemplate,
                onDisappear = { visible = false }
            )
        }
    }
}
@Composable
fun RoutineMenuInitializer(onAddRoutine: () -> Unit,
                           templateList: TemplateManager) {
    var selectedTemplate by remember { mutableStateOf("MY TEMPLATES") }

        Column(
            modifier = Modifier
                .statusBarsPadding()
                .navigationBarsPadding()
                .fillMaxSize()
                .padding(bottom = 75.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Column(modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(modifier = Modifier.padding(2.dp)){
                    Text(
                        text = "Your Routines",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )

                }
                Row(Modifier.padding(2.dp)){
                    HRLine()

                }
            }
            Column(modifier = Modifier
                .fillMaxWidth()
                .weight(0.8f)) {
                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center){
                    Text(
                        text = "Templates:",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Row(modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically){
                    Column(modifier = Modifier.clickable{ selectedTemplate = "MY TEMPLATES" },){
                        Text(
                            text = "MY TEMPLATES",
                            fontSize = 15.sp,
                            fontWeight = if(selectedTemplate == "MY TEMPLATES") FontWeight.Bold else FontWeight.Normal,
                            color = if(selectedTemplate == "MY TEMPLATES") AppColors.Gray else AppColors.darkGray
                        )
                    }
                    Column(modifier = Modifier.clickable { selectedTemplate = "CUSTOM TEMPLATES" },) {
                        Text(
                            text = "CUSTOM TEMPLATES",
                            fontSize = 15.sp,
                            fontWeight = if (selectedTemplate == "CUSTOM TEMPLATES") FontWeight.Bold else FontWeight.Normal,
                            color = if (selectedTemplate == "CUSTOM TEMPLATES") AppColors.Gray else AppColors.darkGray
                        )
                    }
                }
                when(selectedTemplate == "MY TEMPLATES"){
                    true -> {
                        if(templateList.templates.isEmpty()) {
                            Column(
                                modifier = Modifier.fillMaxWidth().weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "You have no saved routines yet.",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }else {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ){
                                templateList.templates.forEach{template ->
                                    RoutineTemplateCard(template = template)

                                }
                        }
                        }
                    }
                    false -> {
                        Column(
                            modifier = Modifier.fillMaxWidth().weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "There is no available custom as for the given moment.",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

            }
            Surface(modifier = Modifier.align(Alignment.End)
                .padding(10.dp)
                .offset(x = (-10).dp,y = (-10).dp)
                .size(50.dp),
                color = Color.DarkGray,
                shape = RoundedCornerShape(50.dp),

            ) {
            IconButton(
                onClick = {
                    onAddRoutine()
                },
                modifier = Modifier
                    .align(Alignment.End)
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.add),
                    contentDescription = "Add Routine",
                    modifier = Modifier.size(52.dp)
                )
            }
                }
        }
}