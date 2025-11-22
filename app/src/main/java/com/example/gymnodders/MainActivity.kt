package com.example.gymnodders
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import com.example.gymnodders.Logic.HandleMainInstance
import com.example.gymnodders.ui.theme.GymNoddersTheme
import com.example.gymnodders.uiScreenOutlooks.AddExerciseMenu.ExerciseMenuInitializer
import com.example.gymnodders.uiScreenOutlooks.AppStartingMenu.MyStartingAppMenu
import com.example.gymnodders.uiScreenOutlooks.NavigationPanel
import com.example.gymnodders.uiScreenOutlooks.HistoryMenu.HistoryMenuInitializer
import com.example.gymnodders.uiScreenOutlooks.RoutineMenu.RoutineMenu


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
    when (menuLogic.selectedType) {
        NavigationPanel.HOME -> MyStartingAppMenu(menuLogic = menuLogic)
        NavigationPanel.HISTORY -> HistoryMenuInitializer(menuLogic = menuLogic)
        NavigationPanel.EXERCISES -> ExerciseMenuInitializer(menuLogic = menuLogic)
        NavigationPanel.ROUTINE -> RoutineMenu(menuLogic = menuLogic)
    }
}
@Preview(name="App Background")
@Composable
fun MyAppBackground(){
    MyStartingAppMenu(menuLogic = HandleMainInstance())
}