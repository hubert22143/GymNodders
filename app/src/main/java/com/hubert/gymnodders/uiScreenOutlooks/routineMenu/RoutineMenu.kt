@file:Suppress("AssignedValueIsNeverRead")

package com.hubert.gymnodders.uiScreenOutlooks.routineMenu

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.R
import com.hubert.gymnodders.logic.ExerciseDatabase
import com.hubert.gymnodders.logic.HandleMainInstance
import com.hubert.gymnodders.logic.Template
import com.hubert.gymnodders.logic.TemplateManager
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.ui.theme.LocalTemplateManager
import com.hubert.gymnodders.ui.theme.LocalTemplateStorage
import com.hubert.gymnodders.uiScreenOutlooks.AppBaseLayout
import com.hubert.gymnodders.uiScreenOutlooks.addExerciseMenu.ExercisesScreenHandler
import com.hubert.gymnodders.uiScreenOutlooks.notifications.PreviewNotificationMessage


object RoutineScreen{
    const val MAIN = "ROUTINE_MENU"
    const val ADD = "ADD_ROUTINE"
    const val SELECT = "SELECT_EXERCISE"
}
@Composable
fun RoutineMenu(menuLogic: HandleMainInstance){
    val templateStorage = LocalTemplateStorage.current
    val templateManager = LocalTemplateManager.current
    var routineScreen by remember { mutableStateOf(RoutineScreen.MAIN)}
    var currentTemplate by remember { mutableStateOf(Template())}
    var visible by remember { mutableStateOf(false) }
    var index by remember { mutableIntStateOf(1) }

    var isEditing by remember { mutableStateOf(false) }

    AppBaseLayout(menuLogic) {
        when(routineScreen){
            RoutineScreen.MAIN -> RoutineMenuInitializer(onAddRoutine = {routineScreen = RoutineScreen.ADD},
                                                         templateList = templateManager,
                                                         onEditClick = { templateToEdit ->
                                                            isEditing = true
                                                            currentTemplate = currentTemplate.createTemplateCopy(templateToEdit)
                                                            routineScreen = RoutineScreen.ADD
                                                         })
            RoutineScreen.ADD -> AddRoutineLayout(
                onBackClick = { routineScreen = RoutineScreen.MAIN },
                addExercise = { routineScreen = RoutineScreen.SELECT},
                onSave = {template ->
                    if(isEditing){
                        templateManager.updateTemplate(template)
                        templateStorage.saveTemplate(templateManager)
                        currentTemplate = Template()
                        routineScreen = RoutineScreen.MAIN
                        isEditing = false
                    }else {
                        val copyIsFound =
                            templateManager.templates.any { it.getName() == template.getName() }
                        if (copyIsFound) {
                            template.updateName(template.getName() + "$index")
                            index++
                        }
                        templateManager.addTemplate(template)
                        try {
                            templateStorage.saveTemplate(templateManager)
                        }catch(e: Exception) {
                            Log.e("Error!", "Critical error saving ${e.message} $templateStorage")
                        }
                        currentTemplate = Template()
                        routineScreen = RoutineScreen.MAIN
                        visible = true
                    }
                },
                templateExercises = currentTemplate
            )
            RoutineScreen.SELECT -> ExercisesScreenHandler(
                onExerciseSelected = {exerciseName ->
                    val exercise = ExerciseDatabase.createExerciseInstance(exerciseName)
                    currentTemplate.addExercise(exercise)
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

enum class TemplateNav{
    MY_TEMPLATES,
    CUSTOM_TEMPLATES
}
@Composable
fun RoutineMenuInitializer(onAddRoutine: () -> Unit,
                           templateList: TemplateManager,
                           onEditClick: (Template) -> Unit){
    var currentTemplateNavigation by remember { mutableStateOf(TemplateNav.MY_TEMPLATES)}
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
                    color = if(currentTemplateNavigation == TemplateNav.MY_TEMPLATES) AppColors.DarkWhite else AppColors.Gray,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    modifier = Modifier.clickable {
                        currentTemplateNavigation = TemplateNav.MY_TEMPLATES
                    })
                Text(
                    "Custom Routines",
                    color = if(currentTemplateNavigation == TemplateNav.CUSTOM_TEMPLATES) AppColors.DarkWhite else AppColors.Gray,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    modifier = Modifier.clickable {
                        currentTemplateNavigation = TemplateNav.CUSTOM_TEMPLATES
                    })
            }
            HRLine()
            when (currentTemplateNavigation) {
                TemplateNav.MY_TEMPLATES -> {
                    LazyColumn(modifier = Modifier.fillMaxWidth()){
                        items(templateList.templates , key = {it.getId()}){ template ->
                            RoutineTemplateCard(template = template, onEditClick = {onEditClick(template)} )
                        }
                    }
                }

                TemplateNav.CUSTOM_TEMPLATES -> {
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
fun HRLine() {
    HorizontalDivider(thickness = 1.dp, color = AppColors.Gray)
}

@Preview
@Composable
fun customTemplatesPreview(){
    CustomTemplates()

}




@Composable
fun CustomTemplates(){
    Column(modifier = Modifier.fillMaxWidth().background(AppColors.menuDarker).padding(15.dp)){
        Text("asd")
    }

}
@Composable
fun PrintCustomTemplates(template: Template){
    Row(modifier = Modifier.background(AppColors.globalLightBlue)){

    }

}