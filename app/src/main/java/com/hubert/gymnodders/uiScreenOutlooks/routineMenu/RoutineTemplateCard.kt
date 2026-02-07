package com.hubert.gymnodders.uiScreenOutlooks.routineMenu

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.logic.Template.Template
import com.hubert.gymnodders.logic.TemplateManager.TemplateManagerViewModel
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.ui.theme.Dimens
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun RoutineTemplateCard(viewModel: TemplateManagerViewModel,
                        template: Template,
                        onEditClick: () -> Unit,
                        onStartRoutine: (Template) -> Unit){
    var expanded by remember { mutableStateOf(false) }
    var popupState by remember {mutableStateOf(false)}

    val bringIntoViewRequester = remember {BringIntoViewRequester()}
    val coroutineScope = rememberCoroutineScope()
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .bringIntoViewRequester(bringIntoViewRequester = bringIntoViewRequester)
            .padding(Dimens.spaceSm)
            .animateContentSize()
            .clickable {
                expanded = !expanded
                if (expanded) {
                    coroutineScope.launch {
                        delay(300)
                        bringIntoViewRequester.bringIntoView()
                    }
                }
            },
        shape = RoundedCornerShape(Dimens.radiusMd),
        colors = CardDefaults.cardColors(containerColor = AppColors.surfaceDark)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(Dimens.spaceMd),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = template.name,
                    color = AppColors.textPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.size(Dimens.spaceXs))
                Text(
                    text = if (template.daysActive.isNotEmpty()) template.daysActive.joinToString(", ") else "No days set",
                    color = AppColors.textMuted,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "${template.exercises.count()} exercises",
                    fontSize = 13.sp,
                    color = AppColors.textMuted,
                    fontWeight = FontWeight.Medium
                )
            }
            Box {
                IconButton(onClick = { popupState = !popupState }) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings Icon",
                        tint = AppColors.textMuted,
                        modifier = Modifier.size(Dimens.iconMd)
                    )
                }
                if (popupState) {
                    DropdownMenu(
                        expanded = true,
                        onDismissRequest = { popupState = false },
                        containerColor = AppColors.Transparent,
                        tonalElevation = 0.dp,
                        shadowElevation = 0.dp
                    ) {
                        MyTemplateSettingsOptions(
                            onEditClick = { popupState = false; onEditClick() },
                            onDeleteClick = { popupState = false; viewModel.removeTemplate(template) },
                            onCopyClick = { popupState = false; viewModel.createCopyOfTemplate(template) },
                            onReorderClick = { popupState = false }
                        )
                    }
                }
            }
        }
        if (expanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = AppColors.surface)
                    .padding(Dimens.spaceMd)
            ) {
                template.exercises.forEach { exercise ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = Dimens.spaceXs),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            modifier = Modifier.weight(1f),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(Dimens.spaceSm)
                        ) {
                            Card(
                                shape = RoundedCornerShape(Dimens.radiusSm),
                                colors = CardDefaults.cardColors(containerColor = AppColors.surfaceVariant)
                            ) {
                                Box(modifier = Modifier.size(36.dp), contentAlignment = Alignment.Center) {
                                    Text("IC", color = AppColors.textMuted, fontSize = 12.sp)
                                }
                            }
                            Text(
                                text = exercise.name,
                                color = AppColors.textSecondary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Text(
                            text = "${exercise.sets.size} sets",
                            color = AppColors.primary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Spacer(Modifier.size(Dimens.spaceMd))
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonColors(
                        containerColor = AppColors.primary,
                        contentColor = AppColors.textPrimary,
                        disabledContentColor = AppColors.textPrimary,
                        disabledContainerColor = AppColors.primary.copy(alpha = 0.6f)
                    ),
                    shape = RoundedCornerShape(Dimens.radiusSm),
                    onClick = { onStartRoutine(template) }
                ) {
                    Text("START ROUTINE", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
@Composable
fun MyTemplateSettingsOptions(
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onCopyClick: () -> Unit,
    onReorderClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(Dimens.radiusSm),
        colors = CardDefaults.cardColors(containerColor = AppColors.surfaceDark)
    ) {
        Column(modifier = Modifier.width(IntrinsicSize.Max)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onEditClick() }
                    .padding(horizontal = Dimens.spaceLg, vertical = Dimens.spaceMd)
            ) {
                Text(text = "Edit", color = AppColors.textSecondary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onDeleteClick() }
                    .padding(horizontal = Dimens.spaceLg, vertical = Dimens.spaceMd)
            ) {
                Text(text = "Delete", color = AppColors.error, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onCopyClick() }
                    .padding(horizontal = Dimens.spaceLg, vertical = Dimens.spaceMd)
            ) {
                Text(text = "Copy", color = AppColors.textSecondary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onReorderClick() }
                    .padding(horizontal = Dimens.spaceLg, vertical = Dimens.spaceMd)
            ) {
                Text(text = "Reorder Exercises", color = AppColors.textSecondary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            }
        }
    }
}