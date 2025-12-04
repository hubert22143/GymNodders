package com.example.gymnodders.uiScreenOutlooks.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gymnodders.Logic.Template
import com.example.gymnodders.ui.theme.AppColors


@Composable
fun PreviewNotificationMessage(templateName: Template, onDisappear: () -> Unit){
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(5000)
        onDisappear()
    }
    NotificationMessage(
        name = templateName.getName(),
        onClose = {
            onDisappear()
        }
    )
}


@Composable
fun NotificationMessage(name: String,
                        onClose: () -> Unit = {} ) {
    Box(modifier = Modifier
        .fillMaxSize()
        .padding(bottom = 20.dp)) {
        Row(
            modifier = Modifier
                .widthIn(max = 250.dp)
                .background(AppColors.darkGray)
                .align(Alignment.BottomEnd)
                .padding(horizontal = 10.dp, vertical = 15.dp),
                horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)) {
                Text(
                    buildAnnotatedString{
                        append("You've created your sample template properly ")
                        withStyle(style = SpanStyle(fontSize = 18.sp)){
                            append("\u2705")
                        }
                    },
                    color = AppColors.DarkWhite,
                    fontSize = 17.sp,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Italic
                )
            }
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Check Mark",
                tint = AppColors.Red,
                modifier = Modifier.offset(x = 7.dp, y = -10.dp)
                    .clickable(
                        onClick = {
                            onClose()
                        }
                    )
            )
        }
    }
}