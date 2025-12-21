package com.hubert.gymnodders.uiScreenOutlooks.appStartingMenu

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.ui.theme.AppColors


enum class OptionsNavigation{
    DEFAULT,
    CONTACT
}

enum class EveryOption{
    Contact
}

@Composable
fun OptionsLayout(returnHome: () -> Unit){
    var currentScreen by remember { mutableStateOf(OptionsNavigation.DEFAULT) }
    when(currentScreen){
        OptionsNavigation.DEFAULT -> {
            EveryOption(modifier = Modifier,
                returnToHome = returnHome,
                onContactClick = {
                    currentScreen = OptionsNavigation.CONTACT
                })
        }

        OptionsNavigation.CONTACT -> {
            ContactInformation(
                returnToOptions = {
                    currentScreen = OptionsNavigation.DEFAULT
                }
            )

        }
    }
}
@Composable
fun EveryOption(modifier: Modifier,
                returnToHome: () -> Unit,
                onContactClick: () -> Unit){
    Column(modifier.fillMaxSize().background(AppColors.globalLightBlue)){
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp).statusBarsPadding(),
            contentAlignment = Alignment.Center
        ) {
            IconButton(
                onClick = { returnToHome() },
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Go Back",
                    modifier = Modifier.size(32.dp),
                    tint = AppColors.White
                )
            }
            Text(
                text = "OPTIONS",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.White
            )
        }
        HorizontalDivider(thickness = 1.dp, color = AppColors.Gray)
        ContactOption(onContactClick = onContactClick)
        HorizontalDivider(thickness = 1.dp, color = AppColors.Gray)

    }
}
@Composable
fun ContactOption(onContactClick: () -> Unit){
        Row(modifier = Modifier.padding(20.dp).fillMaxWidth().clickable(onClick = {onContactClick()}), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically){
                Icon(
                    imageVector = Icons.Default.Mail,
                    contentDescription = "Contact Me",
                    modifier = Modifier.size(30.dp)
                )
                Text(
                    "CONTACT ME",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.White
                )
            }
        }
@Composable
fun ContactInformation(returnToOptions: () -> Unit) {
    Column(modifier = Modifier
            .fillMaxSize()
            .background(AppColors.globalLightBlue)
            .padding(7.dp).statusBarsPadding()
    ) {
        Box(modifier = Modifier.fillMaxWidth().padding(10.dp), contentAlignment = Alignment.Center) {
            IconButton(
                onClick = { returnToOptions() },
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Go Back",
                    modifier = Modifier.size(32.dp),
                    tint = AppColors.White
                )
            }
            Text("CONTACT", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = AppColors.White)
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(AppColors.White.copy(alpha = 0.05f), RoundedCornerShape(8.dp))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(AppColors.globalLightBlue.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = null,
                    tint = AppColors.globalLightBlue,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = "Support Email",
                    color = AppColors.Gray,
                    fontSize = 16.sp
                )
                Text(
                    text = "GYMnodders@proton.me",
                    color = AppColors.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.EditNote,
                    contentDescription = null,
                    tint = AppColors.White,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "A NOTE FROM THE DEV",
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 2.sp,
                        color = AppColors.White
                    )
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = buildAnnotatedString {
                    append("Hey! ")
                    withStyle(style = SpanStyle(fontWeight = FontWeight.ExtraBold)) {
                        append("Thank you ")
                    }
                    append("for trying my app while it's in early development. As for the moment, the functionality of the app may be very restricted with limited functionality and usage. It is in early development so you may encounter some issues. If you would like to contribute to this passion project, you might let me know what you'd like to see in the app in the future! I am very open for any suggestions so feel free to contact me using given email! Thank you for spending your time reading this, I wish you all but the best in your upcoming gym sessions :D ")
                },
                style = TextStyle(
                    fontSize = 15.sp,
                    lineHeight = 22.sp,
                    color = AppColors.White.copy(alpha = 0.8f),
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.SemiBold
                )
            )
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        "GYMAmon",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.White
                    )
                }
            }

        }
    }
