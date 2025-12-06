package com.hubert.gymnodders.uiScreenOutlooks.AppStartingMenu;
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable;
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

@Composable
fun MyStartingAppMenu(menuLogic: HandleMainInstance, modifier: Modifier = Modifier){
    AppBaseLayout(menuLogic = menuLogic) {
        MenuLayout()
    }
}



@Preview(name = "Preview of Menu Layout")
@Composable
fun MenuLayout(modifier: Modifier = Modifier){
    val TopWeight = 0.1f
    val MiddleWeight = 0.8f
    val BottomWeight = 0.1f
    Column(modifier = Modifier.fillMaxSize()){
    TopMenuLayout(modifier = modifier.weight(TopWeight))
    MiddleMenuLayout(modifier = modifier.weight(MiddleWeight))
    }
}



@Composable
fun TopMenuLayout(modifier: Modifier = Modifier){
    Row(verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier.fillMaxWidth().statusBarsPadding()
            ) {
        IconButton(onClick = {},
                   modifier = Modifier.size(100.dp)) {
            Icon(
                imageVector = Icons.Filled.Notifications,
                contentDescription = "AppImage",
                modifier = Modifier.size(80.dp)
            )
        }
        IconButton(onClick = {}) {
            Icon(
                imageVector = Icons.Filled.Menu,
                contentDescription = "ChangeLayoutOptions->?"
            )
        }

    }
}
@Composable
fun MiddleMenuLayout(modifier: Modifier = Modifier){
    Column(modifier = modifier.fillMaxWidth(),
           verticalArrangement = Arrangement.Center,
           horizontalAlignment = Alignment.CenterHorizontally){
        Box(
            modifier = Modifier.weight(0.6f).fillMaxWidth()
        ){
            Image(
                painter = painterResource(R.drawable.my_main_menu),
                contentDescription = "Main Layout Image",
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                contentScale = ContentScale.Crop
            )
        }
        Column(
            modifier = Modifier.weight(0.4f).fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text("Your next workout will appear there...",
                color = AppColors.DarkWhite,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp)
            LazyColumn() {

            }
        }
    }
}