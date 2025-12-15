package com.hubert.gymnodders
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import com.hubert.gymnodders.logic.Navigation.CurrentInstanceViewModel
import com.hubert.gymnodders.ui.theme.GymNoddersTheme
import com.hubert.gymnodders.uiScreenOutlooks.AppBaseLayout


class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GymNoddersTheme {
                AppBaseLayout()
            }
        }
    }
}
