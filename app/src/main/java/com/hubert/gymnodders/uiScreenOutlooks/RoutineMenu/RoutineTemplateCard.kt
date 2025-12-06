package com.hubert.gymnodders.uiScreenOutlooks.RoutineMenu

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.Logic.Template
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.uiScreenOutlooks.HRLine

@Preview
@Composable
fun previewMyRoutineCard(){
    val template: Template = Template()
    RoutineTemplateCard(template)
}




@Composable
fun RoutineTemplateCard(template: Template){
    var expanded by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .animateContentSize()
            .clickable{ expanded = !expanded},
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.GrayBlack
        )
    ){
        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween){
            Column(modifier = Modifier.weight(1f).padding(5.dp)) {
                Text(
                    modifier = Modifier.padding(3.dp),
                    text = "Template Name: ${template.getName()}",
                    color = AppColors.DarkWhite,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = androidx.compose.ui.text.font.FontFamily.SansSerif
                )
                Text(
                    modifier = Modifier.padding(3.dp),
                    text = "Workout Days: ${template.getWeekHandler()}",
                    color = AppColors.DarkWhite,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    modifier = Modifier.padding(3.dp),
                    text = "Number of exercises: ${template.getNumberOfexercises()}",
                    fontSize = 13.sp,
                    color = AppColors.DarkWhite,
                    fontWeight = FontWeight.Bold,
                )
            }
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Settings Icon",
                tint = AppColors.DarkWhite,
                modifier = Modifier
                    .padding(8.dp)
                    .size(25.dp)
            )
        }
        if(expanded){
            Column(modifier = Modifier.fillMaxWidth().padding(5.dp)) {
            template.getExercises().forEach { exercise ->
                        Row(modifier = Modifier
                            .fillMaxWidth()
                            .background(color = AppColors.Gray),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically){
                            Text(
                                modifier = Modifier.padding(3.dp),
                                text = "ICON",
                                fontSize = 12.sp,
                                color = AppColors.DarkWhite,
                                fontWeight = FontWeight.Bold,

                            )

                            Text(
                                modifier = Modifier.padding(3.dp),
                                text = "Exercise Name:${exercise.name}",
                                color = AppColors.DarkWhite,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                            )
                            Text(
                                modifier = Modifier.padding(3.dp),
                                text = "Rest time: ${exercise.restTime}",
                                color = AppColors.DarkWhite,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                            )
                            Column(modifier = Modifier.padding(3.dp).align(Alignment.Top)) {
                            exercise.setExercise.forEach { setExercise ->
                                    Text(
                                        modifier = Modifier.padding(3.dp),
                                        text = "S:${setExercise.set} R:${setExercise.repetitionsInput.value} W:${setExercise.weightInput.value}",
                                        color = AppColors.DarkWhite,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                    )
                                }
                            }
                        }
                         HRLine(modifier = Modifier.fillMaxWidth())
                    }
            }
        }

    }
}