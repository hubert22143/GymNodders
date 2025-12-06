package com.hubert.gymnodders.Logic

import kotlin.collections.Set

object ExerciseDatabase{
    data class ExerciseDefinition(
        val id: Int,
        val name: String,
        val category: String,
        val description: String = "",
        var isMarked: Boolean = false
    )
    private val exercises = listOf(
        ExerciseDefinition(1, "Push-Up", "Chest", "A bodyweight exercise that targets the chest, shoulders, and triceps."),
        ExerciseDefinition(2, "Squat", "Legs", "A lower body exercise that primarily targets the quadriceps, hamstrings, and glutes."),
        ExerciseDefinition(3, "Deadlift", "Back", "A compound movement that targets the entire posterior chain including the back, glutes, and hamstrings."),
        ExerciseDefinition(4, "Bicep Curl", "Arms", "An isolation exercise that targets the biceps."),
        ExerciseDefinition(5, "Plank", "Core", "An isometric core strength exercise that involves maintaining a position similar to a push-up for the maximum possible time."),
        ExerciseDefinition(6, "Lunges", "Legs", "A lower body exercise that targets the quadriceps, hamstrings, and glutes."),
        ExerciseDefinition(7, "Bench Press", "Chest", "A compound exercise that targets the chest, shoulders, and triceps."),
        ExerciseDefinition(8, "Pull-Up", "Back", "An upper body exercise that primarily targets the latissimus dorsi and biceps.")
    )
    fun updateExerciseFavouriteStatus(id: Int, isMarked: Boolean){
        val exercise = getExerciseById(id)
        exercise?.isMarked = isMarked
    }
    fun getExerciseById(id: Int): ExerciseDefinition? {
        return exercises.find { it.id == id }
    }
    fun getExerciseByCategory(category: String) : List<ExerciseDefinition> {
        return exercises.filter { it.category.equals(category, ignoreCase = true) }
    }
    fun getAllExercises(): List<ExerciseDefinition> {
        return exercises
    }
    fun getAllFavouriteExercises(): List<ExerciseDefinition> {
        return exercises.filter { it.isMarked }
    }
    fun getAllCategories(): Set<String> {
        return exercises.map { it.category }.toSet()
    }
    fun getExerciseByName(name : String) : ExerciseDefinition{
        return exercises.find { it.name.equals(name, ignoreCase = true) }!!
    }
    fun createExerciseInstance(name : String) : Exercise{
        val exerciseDef = getExerciseByName(name)
        return Exercise(
            name = exerciseDef.name,
            setExercise = mutableListOf(),
            restTime = 90
        )
    }

}

fun ExerciseDatabase.ExerciseDefinition.toWorkoutExercise(): Exercise{
    return Exercise(
        name = this.name,
        setExercise = mutableListOf(),
        restTime = 90
    )
}