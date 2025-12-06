package com.hubert.gymnodders
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.hubert.gymnodders.Logic.HandleMainInstance
import com.hubert.gymnodders.Logic.TemplateManager
import com.hubert.gymnodders.exerciseMenuV2.ExerciseMenuInitial
import com.hubert.gymnodders.exerciseMenuV2.ExercisesScreenHandler
import com.hubert.gymnodders.ui.theme.GymNoddersTheme
import com.hubert.gymnodders.ui.theme.LocalTemplateManager
import com.hubert.gymnodders.uiScreenOutlooks.AddExerciseMenu.ExerciseMenuInitializer
import com.hubert.gymnodders.uiScreenOutlooks.AppStartingMenu.MyStartingAppMenu
import com.hubert.gymnodders.uiScreenOutlooks.NavigationPanel
import com.hubert.gymnodders.uiScreenOutlooks.HistoryMenu.HistoryMenuInitializer
import com.hubert.gymnodders.uiScreenOutlooks.RoutineMenu.RoutineMenu


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GymNoddersTheme {
                val menuLogic = remember { HandleMainInstance() }
                AppNavigation(menuLogic)
            }
        }
    }
}
@Composable
fun AppNavigation(menuLogic: HandleMainInstance) {
    val templateManager = remember { TemplateManager() }
    CompositionLocalProvider(
        LocalTemplateManager provides templateManager
    ) {
        when (menuLogic.selectedType) {
            NavigationPanel.HOME -> MyStartingAppMenu(menuLogic = menuLogic)
            NavigationPanel.HISTORY -> HistoryMenuInitializer(menuLogic = menuLogic)
            NavigationPanel.EXERCISES -> ExerciseMenuInitial(menuLogic = menuLogic)
            NavigationPanel.ROUTINE -> RoutineMenu(menuLogic = menuLogic)
        }
    }
}
@Preview(name="App Background")
@Composable
fun MyAppBackground(){
    MyStartingAppMenu(menuLogic = HandleMainInstance())
}