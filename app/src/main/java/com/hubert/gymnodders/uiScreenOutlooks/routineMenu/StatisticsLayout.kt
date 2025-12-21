package com.hubert.gymnodders.uiScreenOutlooks.routineMenu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.ui.theme.AppColors

@Composable
fun StatisticsLayout(){
    Box(modifier = Modifier.background(AppColors.globalLightBlue).fillMaxSize(), contentAlignment = Alignment.Center){
        Text("Functionality under development... check out again soon!",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.White,
            textAlign = TextAlign.Center)
    }

}