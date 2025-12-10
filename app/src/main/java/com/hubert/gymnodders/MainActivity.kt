package com.hubert.gymnodders
import android.app.Activity
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.hubert.gymnodders.logic.HandleMainInstance
import com.hubert.gymnodders.logic.TemplateManager
import com.hubert.gymnodders.logic.TemplateStorage
import com.hubert.gymnodders.logic.WorkoutInstanceState
import com.hubert.gymnodders.logic.WorkoutManager
import com.hubert.gymnodders.options.MyOptions
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.ui.theme.GymNoddersTheme
import com.hubert.gymnodders.ui.theme.LocalTemplateManager
import com.hubert.gymnodders.ui.theme.LocalTemplateStorage
import com.hubert.gymnodders.ui.theme.LocalWorkoutStorage
import com.hubert.gymnodders.uiScreenOutlooks.NavigationPanel
import com.hubert.gymnodders.uiScreenOutlooks.addExerciseMenu.ExerciseMenuInitial
import com.hubert.gymnodders.uiScreenOutlooks.appStartingMenu.MyStartingAppMenu
import com.hubert.gymnodders.uiScreenOutlooks.historyMenu.HistoryMenuInitializer
import com.hubert.gymnodders.uiScreenOutlooks.routineMenu.RoutineMenu
import com.hubert.gymnodders.uiScreenOutlooks.routineMenu.StartRoutine
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GymNoddersTheme {
                val workoutManager = remember { WorkoutManager() }

                CompositionLocalProvider(
                    LocalWorkoutStorage provides workoutManager
                ) {
                    if (WorkoutInstanceState.isActive.value) {
                        StartRoutine()
                    } else {
                        val menuLogic = remember { HandleMainInstance() }
                        AppNavigation(menuLogic)
                    }
                }
            }
        }
    }
}
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavigation(menuLogic: HandleMainInstance) {
    val context = LocalContext.current
    val savedTemplateStorage = remember { TemplateStorage(context) }
    val templateManager = remember { TemplateManager() }
    LaunchedEffect(Unit) {
        val loadedTemplates = savedTemplateStorage.loadTemplate()

        templateManager.templates.clear()
        templateManager.templates.addAll(loadedTemplates)
    }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val pagerState = rememberPagerState(pageCount = {4})

    val scope = rememberCoroutineScope()


    LaunchedEffect(drawerState.isOpen){
        val window = (context as Activity).window
        val insetsController = WindowCompat.getInsetsController(window, window.decorView)
        if(drawerState.isOpen){
            insetsController.hide(WindowInsetsCompat.Type.systemBars())
        }else{
            insetsController.show(WindowInsetsCompat.Type.systemBars())
        }
    }

    LaunchedEffect(menuLogic.selectedType){
        val targetPage = when (menuLogic.selectedType){
            NavigationPanel.HOME -> 0
            NavigationPanel.HISTORY -> 1
            NavigationPanel.EXERCISES -> 2
            NavigationPanel.ROUTINE -> 3
        }
        if (pagerState.currentPage != targetPage){
            pagerState.scrollToPage(targetPage)
        }
    }

    LaunchedEffect(pagerState){
        snapshotFlow { pagerState.currentPage }.collect { page ->
            val newSelection = when (page){
                0 -> NavigationPanel.HOME
                1 -> NavigationPanel.HISTORY
                2 -> NavigationPanel.EXERCISES
                3 -> NavigationPanel.ROUTINE
                else -> NavigationPanel.HOME
            }
            if(menuLogic.selectedType != newSelection){
                menuLogic.selectedType = newSelection
            }
        }
    }


    CompositionLocalProvider(
        LocalTemplateManager provides templateManager,
                  LocalTemplateStorage provides savedTemplateStorage,
    ) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = (menuLogic.selectedType == NavigationPanel.HOME),
            drawerContent = {
                ModalDrawerSheet(
                    drawerContainerColor = AppColors.menuNoticeablyDarker,
                    modifier = Modifier.width(200.dp),
                    windowInsets = WindowInsets(0,0,0,0)
                ) {
                    MyOptions()
                }
            }
        ) {
            HorizontalPager(
                state = pagerState,
            ){pageIndex ->
                when(pageIndex){
                    0 -> MyStartingAppMenu(menuLogic = menuLogic, onHomeMenuClick = { scope.launch { drawerState.open() } })
                    1 -> HistoryMenuInitializer(menuLogic = menuLogic)
                    2 -> ExerciseMenuInitial(menuLogic = menuLogic)
                    3 -> RoutineMenu(menuLogic = menuLogic)
                }
            }
        }
    }
}
