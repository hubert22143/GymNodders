package com.hubert.gymnodders.options

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.ui.theme.AppColors

@Preview
@Composable
fun PreviewMySwipeOptions() {
    MyOptions()

}

@Composable
fun MyOptions() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .width(intrinsicSize = IntrinsicSize.Max)
            .navigationBarsPadding()
            .background(color = AppColors.menuNoticeablyDarker),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Options...", color = AppColors.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)


    }


}