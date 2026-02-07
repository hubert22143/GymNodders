package com.hubert.gymnodders.uiScreenOutlooks.addExerciseMenu

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hubert.gymnodders.logic.ExerciseDatabase.ExerciseDatabase
import com.hubert.gymnodders.logic.ExerciseDefinition.ExerciseDefinition
import com.hubert.gymnodders.logic.Muscles.Muscle
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.ui.theme.Dimens


@Composable
fun ExerciseMenuInitial(modifier: Modifier){
    ExercisesScreenHandler(modifier, onExerciseRowClick = {
        //todozrobienia
    })
}
enum class ExerciseScreen{
    EXERCISE,
    CATEGORY,
    MUSCLES
}
@Composable
fun ExercisesScreenHandler(modifier: Modifier,viewModel: ExerciseMenuViewModel = viewModel(),onExerciseRowClick: (ExerciseDefinition) -> Unit){
    var exerciseScreen by remember { mutableStateOf(ExerciseScreen.EXERCISE)}
    val uiState by viewModel.uiState.collectAsState()
    when(exerciseScreen){
        ExerciseScreen.EXERCISE -> {
            ExercisesLayout(modifier,
                uiState,
                categoryClick = {
                    exerciseScreen = ExerciseScreen.CATEGORY
                },
                categoryChange = {if(uiState.selectedCategory=="")"CATEGORY" else "CATEGORY[${uiState.selectedCategory}]"},
                onMusclesClick = { exerciseScreen = ExerciseScreen.MUSCLES },
                muscleChange = {if(uiState.selectedMuscles.isEmpty())"MUSCLES" else "MUSCLES[${uiState.selectedMuscles.map { it.name }}]"},
                updateFavoriteState = {viewModel.onToggleExerciseFavorites(it)},
                onStarClick = {viewModel.onToggleFavorites()},
                onTextChange = {viewModel.onChangeSearchText(it)},
                onExerciseClick = {onExerciseRowClick(it)}
            )
        }
        ExerciseScreen.CATEGORY -> {
            SelectCategory(selectedCategory = uiState.selectedCategory,
                           onCategorySelected = { newCat -> viewModel.onCategoryChange(newCat)},
                           onBackClick = {exerciseScreen = ExerciseScreen.EXERCISE},
                           muscleCategories = (ExerciseDatabase.getAllCategories().toList()),
                           onRowClick = {exerciseScreen = ExerciseScreen.EXERCISE})
        }
        ExerciseScreen.MUSCLES -> { SelectMuscles(
                    onRowClick = {
                    if(uiState.selectedMuscles.contains(it)){
                     viewModel.onMuscleRemove(it)
                    }else {
                        viewModel.onMuscleAdd(it)
                    }},
                onBackClick = {exerciseScreen = ExerciseScreen.EXERCISE},
                onApplyButton = { exerciseScreen = ExerciseScreen.EXERCISE},
                menuModel = uiState
            )
        }
    }

}

@Composable
fun ExercisesLayout(modifier: Modifier,
                    viewModel: ExerciseMenuModel,
                    muscleChange: () -> String,
                    categoryClick: () -> Unit,
                    categoryChange: () -> String,
                    onMusclesClick: () -> Unit,
                    updateFavoriteState: (ExerciseDefinition) -> Unit,
                    onStarClick: () -> Unit,
                    onTextChange: (String) -> Unit,
                    onExerciseClick: (ExerciseDefinition) -> Unit){
    Box(modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxWidth().padding(10.dp)){
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                SearchInput(viewModel,onTextChange)
                ShowStarExercises(viewModel,onStarClick)
            }
            FilterExercises(onCategoryClick = { categoryClick() },
                onCategoryChange = {categoryChange()},
                onMusclesClick = {onMusclesClick()},
                onMuscleChange = {muscleChange()})
            ShowEveryExercise(viewModel, updateFavoriteState = updateFavoriteState, onExerciseClick = onExerciseClick)
        }
    }
}

@Composable
fun SearchInput(viewModel: ExerciseMenuModel, onTextChange: (String) -> Unit){
    TextField(
        modifier = Modifier
            .clip(RoundedCornerShape(Dimens.radiusLg))
            .fillMaxWidth(0.9f),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = AppColors.surface,
            unfocusedContainerColor = AppColors.neutral500,
            focusedTextColor = AppColors.textSecondary,
            unfocusedTextColor = AppColors.textSecondary,
            focusedPlaceholderColor = AppColors.textMuted,
            unfocusedPlaceholderColor = AppColors.textMuted,
            focusedIndicatorColor = AppColors.Transparent,
            unfocusedIndicatorColor = AppColors.Transparent,
            cursorColor = AppColors.textPrimary
        ),
        value = viewModel.searchText,
        onValueChange = onTextChange,
        placeholder = { Text("Search exercises", color = AppColors.textMuted) },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search for an exercise",
                tint = AppColors.textSecondary
            )
        },
        trailingIcon = {
            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = "How to navigate through search menu",
                    tint = AppColors.textMuted
                )
            }
        }
    )
}
@Composable
fun ShowStarExercises(viewModel: ExerciseMenuModel,onStarClick: () -> Unit){
    IconButton(onStarClick) {
        Icon(imageVector = if(viewModel.isFavoritesOnly) Icons.Default.Star else Icons.Outlined.Star, contentDescription = "Star Icon", tint = if(viewModel.isFavoritesOnly) AppColors.Green else AppColors.Gray)
    }
}

@Composable
fun ShowEveryExercise(viewModel: ExerciseMenuModel,updateFavoriteState: (ExerciseDefinition) -> Unit, onExerciseClick: (ExerciseDefinition) -> Unit){
    LazyColumn(modifier = Modifier.fillMaxSize()){
        items(viewModel.currentExercises, key = {it.id}){ exercise ->
            ExerciseCard(exercise, onStarClick = {updateFavoriteState(exercise)},
                onExerciseClick = { onExerciseClick(exercise) }
                //cossiemawydarzyc
            )
            HorizontalDivider(thickness = 2.dp, color = AppColors.GrayDark)

        }
    }
}
@Composable
fun ExerciseCard(exercise: ExerciseDefinition, onStarClick: () -> Unit, onExerciseClick: (String) -> Unit){
    Row(
        modifier = Modifier
            .padding(Dimens.spaceMd)
            .clickable { onExerciseClick(exercise.name) }
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(Dimens.spaceMd),
        verticalAlignment = Alignment.CenterVertically
    ){
        Card(
            shape = RoundedCornerShape(Dimens.radiusMd),
            colors = CardDefaults.cardColors(containerColor = AppColors.surfaceVariant)
        ) {
            Icon(
                modifier = Modifier.size(56.dp).padding(Dimens.spaceSm),
                imageVector = Icons.Default.Image,
                contentDescription = "Exercise Icon",
                tint = AppColors.textMuted
            )
        }
        Column(
            modifier = Modifier.fillMaxHeight().weight(1f),
            verticalArrangement = Arrangement.Center
        ){
            Text(
                exercise.name,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = AppColors.textSecondary
            )
            Text(
                exercise.category,
                fontWeight = FontWeight.Medium,
                fontSize = 12.sp,
                color = AppColors.textMuted
            )
        }
        IconButton(onClick = onStarClick) {
            Icon(
                imageVector = if(exercise.isMarked) Icons.Filled.Star else Icons.Outlined.Star,
                tint = if(exercise.isMarked) AppColors.secondary else AppColors.textMuted,
                contentDescription = "Favorite exercise"
            )
        }
    }
}

@Composable
fun FilterExercises(onCategoryClick: () -> Unit,
                    onCategoryChange: () -> String,
                    onMusclesClick: () -> Unit,
                    onMuscleChange: () -> String){
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(top = Dimens.spaceSm),
        horizontalArrangement = Arrangement.spacedBy(Dimens.spaceSm)
    ) {
        Button(
            modifier = Modifier.weight(1f),
            onClick = { onCategoryClick() },
            shape = RoundedCornerShape(Dimens.radiusSm),
            colors = ButtonDefaults.buttonColors(
                containerColor = AppColors.neutral500,
                contentColor = AppColors.textSecondary
            )
        ) {
            Text(
                text = onCategoryChange(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                maxLines = 1
            )
        }
        Button(
            modifier = Modifier.weight(1f),
            onClick = { onMusclesClick() },
            shape = RoundedCornerShape(Dimens.radiusSm),
            colors = ButtonDefaults.buttonColors(
                containerColor = AppColors.neutral500,
                contentColor = AppColors.textSecondary
            )
        ) {
            Text(
                text = onMuscleChange(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                maxLines = 1
            )
        }
    }
}
@Composable
fun SelectCategory(muscleCategories: List<String>,
                   selectedCategory: String,
                   onCategorySelected: (String) -> Unit,
                   onBackClick: () -> Unit,
                   onRowClick: () -> Unit){
    Column(modifier = Modifier.fillMaxSize().background(color = AppColors.globalLightBlue).statusBarsPadding().navigationBarsPadding()){
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(7.dp)){
            IconButton(onClick = {onBackClick()}) {
                Icon(
                    modifier = Modifier.size(45.dp),
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = AppColors.DarkWhite
                )
            }
            Text(
                text = "Select Type",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.White
            )
        }
        LazyColumn(modifier = Modifier.fillMaxWidth().weight(1f).padding(10.dp)){
            items(muscleCategories, key = {it}) { category ->
                CategoryCard(category = category,
                             onGrabCategoryName = { onCategorySelected(category)},
                             trailingContent = {
                        if(selectedCategory == category){
                            Icon(
                                modifier = Modifier.size(25.dp),
                                imageVector = Icons.Default.Check,
                                contentDescription = "Selected Category",
                                tint = AppColors.DarkWhite
                            )
                        }
                    },
                    onCategoryRowClick = {onRowClick()}
                )
            }
        }
    }
}
@Composable
fun CategoryCard(
    category: String,
    onGrabCategoryName : (String) -> Unit,
    trailingContent: @Composable () -> Unit,
    onCategoryRowClick: () -> Unit
) {
    val shape = RoundedCornerShape(10.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .clip(shape)
            .background(AppColors.GrayDark)
            .clickable { onGrabCategoryName(category);onCategoryRowClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                shape = RoundedCornerShape(5.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.globalLightBlue.copy(alpha = 0.1f))
            ) {
                Icon(
                    modifier = Modifier.size(50.dp).padding(10.dp),
                    imageVector = Icons.Default.Image,
                    contentDescription = "Category Icon",
                    tint = AppColors.White
                )
            }
            Text(
                text = category,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.DarkWhite
            )
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterEnd) {
                trailingContent()
            }
        }
    }
}
@Composable
fun SelectMuscles(menuModel: ExerciseMenuModel,
                  onApplyButton: () -> Unit,
                  onBackClick: () -> Unit,
                  onRowClick: (Muscle) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(AppColors.globalLightBlue).statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            IconButton(onClick = { onBackClick() }) {
                Icon(
                    modifier = Modifier.size(45.dp),
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = AppColors.DarkWhite
                )
            }
            Text(
                text = "Select Type",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.White
            )
            Box(modifier = Modifier.weight(1f).padding(10.dp), contentAlignment = Alignment.CenterEnd) {
                Button(
                    onClick = onApplyButton,
                    shape = RectangleShape,
                    colors = ButtonColors(
                        containerColor = AppColors.Green,
                        contentColor = AppColors.White,
                        disabledContentColor = AppColors.White,
                        disabledContainerColor = AppColors.Green
                    )
                )
                {
                    Text("APPLY", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        LazyColumn(modifier = Modifier.fillMaxWidth()
            .weight(1f)
            .padding(10.dp, bottom = 100.dp)) {
            items(menuModel.everyMuscle, key = { it.id }) { item ->
                val isSelected = menuModel.selectedMuscles.contains(item)
                MusclesCard(
                    muscle = item.name,
                    onRowClick = { onRowClick(item) },
                    trailingContent = {
                        if(isSelected){
                            Icon(
                                modifier = Modifier.size(25.dp),
                                imageVector = Icons.Default.Check,
                                contentDescription = "Selected",
                                tint = AppColors.DarkWhite
                            )
                        }
                    })
            }
        }
    }
}
@Composable
fun MusclesCard(
    muscle: String,
    trailingContent: @Composable () -> Unit,
    onRowClick: (String) -> Unit
) {
    val shape = RoundedCornerShape(10.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .clip(shape)
            .background(AppColors.GrayDark)
            .clickable { onRowClick(muscle) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                shape = RoundedCornerShape(5.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.globalLightBlue.copy(alpha = 0.1f))
            ) {
                Icon(
                    modifier = Modifier.size(50.dp),
                    imageVector = Icons.Default.Image,
                    contentDescription = "Category Icon",
                    tint = AppColors.White
                )
            }
            Text(
                text = muscle,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.DarkWhite
            )
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterEnd) {
                trailingContent()
            }
        }
    }
}

