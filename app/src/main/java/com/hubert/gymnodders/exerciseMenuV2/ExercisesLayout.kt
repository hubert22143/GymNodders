package com.hubert.gymnodders.exerciseMenuV2

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.Logic.ExerciseDatabase
import com.hubert.gymnodders.Logic.HandleMainInstance
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.uiScreenOutlooks.AppBaseLayout
import com.hubert.gymnodders.uiScreenOutlooks.RoutineMenu.HRLine


@Composable
fun ExerciseMenuInitial(menuLogic: HandleMainInstance){
    AppBaseLayout(menuLogic = menuLogic) {
        ExercisesScreenHandler()
    }
}
enum class ExerciseScreen{
    EXERCISE,
    CATEGORY,
    MUSCLES
}
@Composable
fun ExercisesScreenHandler(onExerciseSelected: (String) -> Unit = {}){
    var exerciseScreen by remember { mutableStateOf(ExerciseScreen.EXERCISE)}
    var selectedCategory by remember { mutableStateOf("")}
    when(exerciseScreen){
        ExerciseScreen.EXERCISE -> {
            ExercisesLayout(
                categoryClick = {exerciseScreen = ExerciseScreen.CATEGORY},
                categoryChange = {if(selectedCategory=="")"CATEGORY" else "CATEGORY[$selectedCategory]"},
                selectedCategory = selectedCategory,
                onExerciseClick = { onExerciseSelected(it) }
            )
        }
        ExerciseScreen.CATEGORY -> {
            SelectCategory(selectedCategory = selectedCategory,
                           onCategorySelected = {
                               newCat ->
                               selectedCategory = if(selectedCategory == newCat){""} else{ newCat }
                           },
                           onBackClick = {exerciseScreen = ExerciseScreen.EXERCISE},
                           onRowClick = {exerciseScreen = ExerciseScreen.EXERCISE})
        }
        ExerciseScreen.MUSCLES -> {
        }
    }

}

@Composable
fun ExercisesLayout(categoryClick: () -> Unit, categoryChange: () -> String, selectedCategory: String, onExerciseClick: (String) -> Unit){
    var isStarred by remember { mutableStateOf(false) }
    var searchInputText by remember { mutableStateOf("") }
    Box(modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
        Column(modifier = Modifier.fillMaxWidth().padding(10.dp)){
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                SearchInput(searchInputText , onTextChange = {text -> searchInputText = text})
                ShowStarExercises(isStarred , onStarClick = { isStarred = !isStarred})
            }
            FilterExercises(onCategoryClick = { categoryClick() }, onCategoryChange = {categoryChange()})
            ShowEveryExercise(selectedCategory = selectedCategory, isFavouriteSelected = isStarred, onExerciseClick = { onExerciseClick(it)}, searchText = searchInputText)

        }
    }
}

@Composable
fun SearchInput(text : String , onTextChange: (String) -> Unit){
    TextField(
        modifier = Modifier.clip(RoundedCornerShape(16.dp)).fillMaxWidth(0.9f),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = AppColors.BrownishMenu,
            unfocusedContainerColor = AppColors.GrayDark,
            focusedTextColor = AppColors.DarkWhite,
            unfocusedTextColor = AppColors.DarkWhite,
            focusedPlaceholderColor = AppColors.BrownishMenu,
            unfocusedPlaceholderColor = AppColors.Gray,
            focusedIndicatorColor = AppColors.Transparent,
            unfocusedIndicatorColor = AppColors.Transparent,
            cursorColor = AppColors.White.copy(alpha = 1f)
        ),
        value = text,
        onValueChange = onTextChange,
        placeholder = {Text("Search exercises")},
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search for an exercise",
                tint = AppColors.DarkWhite
            )
        },
        trailingIcon = {
            /// add navigation through exercises tab
            IconButton({}) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = "How to navigate through search menu",
                    tint = AppColors.DarkWhite.copy(alpha = 0.8f)
                )
            }
        }
    )
}

fun starIconHandler(isStarred: Boolean): Pair<ImageVector, Color> {
    return if(isStarred) Icons.Filled.Star to Color.Cyan
    else Icons.Outlined.Star to Color.Gray
}
@Composable
fun ShowStarExercises(isStarred: Boolean , onStarClick: () -> Unit){
    val (icon,color) = starIconHandler(isStarred)
    IconButton(onStarClick) {
        Icon(imageVector = icon, contentDescription = "Star Icon", tint = color)
    }
}

@Composable
fun ShowEveryExercise(selectedCategory: String, isFavouriteSelected: Boolean, onExerciseClick: (String) -> Unit, searchText : String){

    var exerciseDatabase by remember(selectedCategory, isFavouriteSelected , searchText) {
        val initialList = if (isFavouriteSelected) {
                ExerciseDatabase.getAllFavouriteExercises()
            } else if (selectedCategory == "") {
                ExerciseDatabase.getAllExercises()
            } else {
                ExerciseDatabase.getExerciseByCategory(selectedCategory)
            }

        mutableStateOf(
        if(searchText.isNotBlank()){
            initialList.filter{
                it.name.contains(searchText,ignoreCase = true)
            }
        }else{
            initialList
        }
        )
    }
    LazyColumn(modifier = Modifier.fillMaxSize()){
        items(exerciseDatabase, key = {it.id}){ exercise ->
            ExerciseCard(exercise, onStarClick = {
                    val newStatus = !exercise.isMarked
                    if(isFavouriteSelected) {
                        exerciseDatabase = exerciseDatabase.filter { it.id != exercise.id }
                    } else {
                        exerciseDatabase = exerciseDatabase.map {
                            if (it.id == exercise.id) {
                                it.copy(isMarked = newStatus)
                            } else {
                                it
                            }
                        }
                    }
                ExerciseDatabase.updateExerciseFavouriteStatus(exercise.id, newStatus)
                },
                onExerciseClick = { onExerciseClick(it) }
            )
            HorizontalDivider(thickness = 2.dp, color = AppColors.GrayDark)

        }
    }
}
@Composable
fun ExerciseCard(exercise: ExerciseDatabase.ExerciseDefinition, onStarClick: () -> Unit, onExerciseClick: (String) -> Unit){
    Row(modifier = Modifier.padding(15.dp).clickable{onExerciseClick(exercise.name)}
        .fillMaxWidth()
        .height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically){
        Card(shape = RoundedCornerShape(10.dp)) {
            Icon(
                modifier = Modifier.size(65.dp),
                imageVector = Icons.Default.Image,
                contentDescription = "Exercise Icon"
            )
        }
        Column(modifier = Modifier.fillMaxHeight(),verticalArrangement = Arrangement.Center){
            Text(exercise.name, fontWeight = FontWeight.Bold, fontSize = 18.sp,color = AppColors.DarkWhite)
            Text(exercise.category, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = AppColors.Gray)
        }
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd){
            IconButton(onClick = onStarClick) {
                Icon(
                    imageVector = if(exercise.isMarked) Icons.Default.Star else Icons.Default.StarBorder,
                    contentDescription = "Exercise Info"
                )
            }
        }
    }
}

@Composable
fun FilterExercises(onCategoryClick: () -> Unit, onCategoryChange: () -> String){
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(top = 7.dp),
        horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        Button(modifier = Modifier
            .weight(1f),
            onClick = {onCategoryClick()},
            colors = ButtonDefaults.buttonColors(
                containerColor = AppColors.GrayDark,
                contentColor = AppColors.DarkWhite
            )) {
            Text(
                text = onCategoryChange(),
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = AppColors.DarkWhite
            )
        }
        Button(modifier = Modifier
            .weight(1f),
            onClick = {},
            colors = ButtonDefaults.buttonColors(
                containerColor = AppColors.GrayDark,
                contentColor = AppColors.DarkWhite
            )) {
            Text(
                "Muscles",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
            )
        }
    }
}
@Composable
fun SelectCategory(selectedCategory: String,onCategorySelected: (String) -> Unit, onBackClick: () -> Unit, onRowClick: () -> Unit){
    Column(modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()){
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(7.dp)){
            IconButton(onClick = {onBackClick()}) {
                Icon(
                    modifier = Modifier.size(32.dp),
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = AppColors.DarkWhite
                )
            }
            Text(
                text = "Select Type",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = AppColors.White
            )
        }
        HRLine()
        val everyCategory by remember { mutableStateOf(ExerciseDatabase.getAllCategories().toList())}
        LazyColumn(modifier = Modifier.fillMaxSize()){
            items(everyCategory, key = {it}) { category ->
                CategoryCard(category = category,
                             onRowClick = { onCategorySelected(category)},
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
                    onRowClick2 = {onRowClick()}
                )
                HorizontalDivider(thickness = 2.dp,color = AppColors.Gray)

            }
        }
    }
}
@Composable
fun CategoryCard(category: String,
                 onRowClick: () -> Unit,
                 onRowClick2: () -> Unit,
                 trailingContent: @Composable () -> Unit = {}){
    Row(modifier = Modifier.fillMaxWidth().padding(15.dp).clickable{onRowClick();onRowClick2()}, horizontalArrangement = Arrangement.spacedBy(10.dp) , verticalAlignment = Alignment.CenterVertically) {
        Card(shape = RoundedCornerShape(5.dp),colors = CardDefaults.cardColors(containerColor = AppColors.GrayDark)) {
            Icon(
                modifier = Modifier.size(50.dp ),
                imageVector = Icons.Default.Image,
                contentDescription = "Category Icon"
            )
        }
        Text(
            text = category,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.DarkWhite
        )
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd){
            trailingContent()
        }
    }
}


