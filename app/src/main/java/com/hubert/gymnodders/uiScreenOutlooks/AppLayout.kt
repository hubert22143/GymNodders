package com.hubert.gymnodders.uiScreenOutlooks

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.hubert.gymnodders.R
import com.hubert.gymnodders.logic.HandleMainInstance
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.ui.theme.rememberFrozenNavigationBarHeight

@Composable
fun AppBaseLayout(menuLogic: HandleMainInstance,
                  content: @Composable () -> Unit){
    val bottomMenuItems = getComposableItems()
    Column(modifier = Modifier.fillMaxSize().background(AppColors.globalLightBlue)){
        Box(modifier = Modifier.weight(0.8f)){
            content()
        }
            BottomMenuLayout(
                items = bottomMenuItems,
                selectedType = menuLogic.selectedType,
                onItemClick = {menuLogic.onMenuItemSelected(it)}
            )
    }
}
@Composable
fun BottomMenuLayout(items: List<NavigationPanelStructure>,
                     selectedType: NavigationPanel,
                     onItemClick: (NavigationPanel) -> Unit){
    HRLine()
    val frozenNavigationStatusBar = rememberFrozenNavigationBarHeight()
    Row(modifier = Modifier
        .fillMaxWidth()
        .background(AppColors.BottomMenuLayout)
        .padding(bottom = frozenNavigationStatusBar),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically){
        items.forEach { item ->
            val isSelected = item.type == selectedType
            Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp).clickable{ onItemClick(item.type) },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.contentDescription,
                        tint = if (isSelected) AppColors.SelectedButtonColor else AppColors.UnselectedButtonColor,
                    )
                Text(
                    text = "${item.type}",
                    color = if (isSelected) AppColors.SelectedButtonColor else AppColors.UnselectedButtonColor
                )

            }
        }

    }

}
enum class NavigationPanel { HOME , HISTORY , EXERCISES , ROUTINE}
data class NavigationPanelStructure(
    val type: NavigationPanel,
    val icon: ImageVector,
    val contentDescription: String
)
@Composable
fun getComposableItems(): List<NavigationPanelStructure> {
    return listOf(
        NavigationPanelStructure(NavigationPanel.HOME, ImageVector.vectorResource(R.drawable.home), "Home"),
        NavigationPanelStructure(NavigationPanel.HISTORY, ImageVector.vectorResource(R.drawable.date_range), "History"),
        NavigationPanelStructure(NavigationPanel.EXERCISES, ImageVector.vectorResource(R.drawable.weight), "Workouts"),
        NavigationPanelStructure(NavigationPanel.ROUTINE, ImageVector.vectorResource(R.drawable.calendar), "Routine")
    )
}


@Composable
fun HRLine(){
    HorizontalDivider(
        color = AppColors.BottomMenuLine,
        thickness = 0.5.dp
    )
}
