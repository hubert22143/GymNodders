package com.hubert.gymnodders.uiScreenOutlooks.appStartingMenu
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.logic.Navigation.CurrentInstanceViewModel
import com.hubert.gymnodders.ui.theme.AppColors


enum class HomeNavigation{
    DEFAULT,
    OPTIONS
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MenuLayout(modifier: Modifier = Modifier,currentNavModel : CurrentInstanceViewModel){
    var currentScreen by remember { mutableStateOf(HomeNavigation.DEFAULT) }
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopMenuLayout(onSettingsClick = {
                currentScreen = HomeNavigation.OPTIONS
            })
        }
    ){ innerPadding ->
        when(currentScreen){
            HomeNavigation.DEFAULT -> {
                MiddleMenuLayout(
                    modifier = Modifier.background(AppColors.globalLightBlue).padding(innerPadding)
                )
            }
            HomeNavigation.OPTIONS -> {
                currentNavModel.toggleBottomBarVisibility()
                OptionsLayout(modifier = Modifier.padding(innerPadding),
                              returnHome = {
                                  currentScreen = HomeNavigation.DEFAULT
                              })

            }
        }


    }
}
@Composable
fun TopMenuLayout(onSettingsClick: () -> Unit){
    Row(verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth().background(AppColors.homeTopMenu)) {
        IconButton(onClick = {},
                   modifier = Modifier.size(45.dp)) {
            Icon(
                imageVector = Icons.Filled.Notifications,
                contentDescription = "AppImage",
                tint = AppColors.White,
                modifier = Modifier.size(35.dp)
            )
        }
        IconButton(onClick = {onSettingsClick()}) {
            Icon(
                imageVector = Icons.Filled.Menu,
                tint = AppColors.White,
                contentDescription = "ChangeLayoutOptions->?"
            )
        }

    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MiddleMenuLayout(modifier: Modifier){
    Column(modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally){
        WeekLayout()
        Row(modifier = Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
            Text(
                "Something will appear there soon...",
                color = AppColors.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}