package com.example.gymnodders.uiScreenOutlooks.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gymnodders.Logic.HandleMainInstance
import com.example.gymnodders.ui.theme.AppColors
import com.example.gymnodders.uiScreenOutlooks.AppBaseLayout



@Preview
@Composable
fun PreviewNotificationMessage(){
    AppBaseLayout(menuLogic = HandleMainInstance()) {
        NotificationMessage(name = "Sample" )
    }
}


@Composable
fun NotificationMessage(name: String) {
    Box(modifier = Modifier
        .fillMaxSize()
        .background(color = AppColors.BrownishMenu)
        .padding(bottom = 20.dp)) {
        Row(
            modifier = Modifier
                .widthIn(max = 250.dp)
                .background(AppColors.darkGray)
                .align(Alignment.BottomEnd)
                .padding(horizontal = 10.dp, vertical = 15.dp),
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "You've created your $name template properly!",
                    color = AppColors.DarkWhite,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.SansSerif
                )
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Check Mark",
                    tint = AppColors.Green
                )
            }
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Check Mark",
                tint = AppColors.Red
            )
        }
    }
}