package com.hubert.gymnodders.uiScreenOutlooks.RoutineMenu

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.Logic.HandleMainInstance
import com.hubert.gymnodders.Logic.Template
import com.hubert.gymnodders.Logic.TemplateManager
import com.hubert.gymnodders.R
import com.hubert.gymnodders.uiScreenOutlooks.AppBaseLayout
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.uiScreenOutlooks.notifications.PreviewNotificationMessage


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

enum class templateNav{
    MY_TEMPLATES,
    CUSTOM_TEMPLATES
}
@Composable
fun RoutineMenuInitializer(onAddRoutine: () -> Unit,
                           templateList: TemplateManager){
    var currentTemplateNavigation by remember { mutableStateOf(templateNav.MY_TEMPLATES)}
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxWidth().statusBarsPadding().navigationBarsPadding()
                .padding(vertical = 5.dp), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Your Routines",
                color = AppColors.DarkWhite,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Text(
                    "My Templates",
                    color = if(currentTemplateNavigation == templateNav.MY_TEMPLATES) AppColors.DarkWhite else AppColors.Gray,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    modifier = Modifier.clickable {
                        currentTemplateNavigation = templateNav.MY_TEMPLATES
                    })
                Text(
                    "Custom Templates",
                    color = if(currentTemplateNavigation == templateNav.CUSTOM_TEMPLATES) AppColors.DarkWhite else AppColors.Gray,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    modifier = Modifier.clickable {
                        currentTemplateNavigation = templateNav.CUSTOM_TEMPLATES
                    })
            }
            HRLine()
            when (currentTemplateNavigation) {
                templateNav.MY_TEMPLATES -> {
                    templateList.templates.forEach { template ->
                        RoutineTemplateCard(template)
                    }
                }

                templateNav.CUSTOM_TEMPLATES -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("There is no custom templates yet", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        Button(
            modifier = Modifier.align(Alignment.BottomEnd).padding(20.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AppColors.Green,
                contentColor = Color.White,
                disabledContainerColor = Color.Gray,
                disabledContentColor = Color.White
            ),
            onClick = onAddRoutine
        ) {
            Text("Add Template", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Icon(
                painter = painterResource(R.drawable.add),
                contentDescription = "Add Template",
                tint = Color.White,
            )
        }
    }
}

@Composable
fun HRLine(modifier: Modifier = Modifier) {
    HorizontalDivider(modifier = modifier.padding(3.dp), thickness = 1.dp, color = AppColors.Gray)
}