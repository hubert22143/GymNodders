package com.hubert.gymnodders.uiScreenOutlooks.AppStartingMenu;
import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.currentRecomposeScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview;
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.Logic.HandleMainInstance
import com.hubert.gymnodders.uiScreenOutlooks.AppBaseLayout
import com.hubert.gymnodders.R
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.ui.theme.rememberFrozenStatusBarHeight
import kotlinx.coroutines.coroutineScope


@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
fun previewMyStartingAppMenu(){
    MyStartingAppMenu(menuLogic = HandleMainInstance() , onHomeMenuClick = {})
}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MyStartingAppMenu(menuLogic: HandleMainInstance, modifier: Modifier = Modifier , onHomeMenuClick: () -> Unit){
    AppBaseLayout(menuLogic = menuLogic) {
        MenuLayout(onHomeMenuClick = {onHomeMenuClick()})
    }
}



@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MenuLayout(modifier: Modifier = Modifier, onHomeMenuClick: () -> Unit){
    val frozenStatusBar = rememberFrozenStatusBarHeight()
    val frozenNavigationBar = rememberFrozenStatusBarHeight()
    Scaffold(
        contentWindowInsets = WindowInsets(
            top = frozenStatusBar,
            bottom = frozenNavigationBar
        ),
        modifier = modifier.fillMaxSize(),
        topBar = {TopMenuLayout(onHomeMenuClick)}
    ){ innerPadding ->
        MiddleMenuLayout(modifier = Modifier.background(AppColors.BrownishMenu).padding(innerPadding))


    }
}



@Composable
fun TopMenuLayout(onHomeMenuClick: () -> Unit = {} ){
    val frozenBarPadding = rememberFrozenStatusBarHeight()
    Row(verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth().background(AppColors.homeTopMenu).padding(top = frozenBarPadding )) {
        IconButton(onClick = {},
                   modifier = Modifier.size(45.dp)) {
            Icon(
                imageVector = Icons.Filled.Notifications,
                contentDescription = "AppImage",
                tint = AppColors.White,
                modifier = Modifier.size(35.dp)
            )
        }
        IconButton(onClick = {onHomeMenuClick()}) {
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
fun MiddleMenuLayout(modifier: Modifier = Modifier){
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