package com.hubert.gymnodders.logic

import java.util.UUID

object ExerciseDatabase{
    data class Muscle(
        val id: String = UUID.randomUUID().toString(),
        val name: String,
        val isPrimary: Boolean = true
    )
    data class ExerciseDefinition(
        val id: Int,
        val name: String,
        val category: String,
        val description: String = "",
        val muscles: List<Muscle> = emptyList(),
        var isMarked: Boolean = false
    )
    private val exercises = listOf(
        ExerciseDefinition(
            id = 1,
            name = "Push-Up",
            category = "Chest",
            description = "A bodyweight exercise that targets the chest, shoulders, and triceps.",
            muscles = listOf(
                Muscle(name = "Pectoralis Major"),
                Muscle(name = "Anterior Deltoid", isPrimary = false),
                Muscle(name = "Triceps Brachii", isPrimary = false),
                Muscle(name = "Serratus Anterior", isPrimary = false)
            )
        ),
        ExerciseDefinition(
            id = 2,
            name = "Squat",
            category = "Legs",
            description = "A lower body exercise that primarily targets the quadriceps, hamstrings, and glutes.",
            muscles = listOf(
                Muscle(name = "Quadriceps"),
                Muscle(name = "Gluteus Maximus"),
                Muscle(name = "Hamstrings", isPrimary = false),
                Muscle(name = "Erector Spinae", isPrimary = false),
                Muscle(name = "Core Stabilizers", isPrimary = false)
            )
        ),
        ExerciseDefinition(
            id = 3,
            name = "Deadlift",
            category = "Back",
            description = "A compound movement that targets the entire posterior chain including the back, glutes, and hamstrings.",
            muscles = listOf(
                Muscle(name = "Erector Spinae"),
                Muscle(name = "Gluteus Maximus"),
                Muscle(name = "Hamstrings"),
                Muscle(name = "Trapezius", isPrimary = false),
                Muscle(name = "Forearms", isPrimary = false),
                Muscle(name = "Core Stabilizers", isPrimary = false)
            )
        ),
        ExerciseDefinition(
            id = 4,
            name = "Bicep Curl",
            category = "Arms",
            description = "An isolation exercise that targets the biceps.",
            muscles = listOf(
                Muscle(name = "Biceps Brachii"),
                Muscle(name = "Brachialis", isPrimary = false),
                Muscle(name = "Brachioradialis", isPrimary = false)
            )
        ),
        ExerciseDefinition(
            id = 5,
            name = "Plank",
            category = "Core",
            description = "An isometric core strength exercise that involves maintaining a position similar to a push-up for the maximum possible time.",
            muscles = listOf(
                Muscle(name = "Rectus Abdominis"),
                Muscle(name = "Transverse Abdominis"),
                Muscle(name = "Obliques", isPrimary = false),
                Muscle(name = "Lower Back", isPrimary = false),
                Muscle(name = "Shoulders", isPrimary = false)
            )
        ),
        ExerciseDefinition(
            id = 6,
            name = "Lunges",
            category = "Legs",
            description = "A lower body exercise that targets the quadriceps, hamstrings, and glutes.",
            muscles = listOf(
                Muscle(name = "Quadriceps"),
                Muscle(name = "Gluteus Maximus"),
                Muscle(name = "Hamstrings", isPrimary = false),
                Muscle(name = "Calves", isPrimary = false)
            )
        ),
        ExerciseDefinition(
            id = 7,
            name = "Bench Press",
            category = "Chest",
            description = "A compound exercise that targets the chest, shoulders, and triceps.",
            muscles = listOf(
                Muscle(name = "Pectoralis Major"),
                Muscle(name = "Anterior Deltoid", isPrimary = false),
                Muscle(name = "Triceps Brachii", isPrimary = false)
            )
        ),
        ExerciseDefinition(
            id = 8,
            name = "Pull-Up",
            category = "Back",
            description = "An upper body exercise that primarily targets the latissimus dorsi and biceps.",
            muscles = listOf(
                Muscle(name = "Latissimus Dorsi"),
                Muscle(name = "Biceps Brachii", isPrimary = false),
                Muscle(name = "Rhomboids", isPrimary = false),
                Muscle(name = "Trapezius", isPrimary = false),
                Muscle(name = "Forearms", isPrimary = false)
            )
        )
    )
    fun getAllUniqueMuscles() : List<Muscle>{
        return exercises.flatMap { it.muscles }.distinctBy { it.name }
    }
    fun getAllMusclesContainingAnyOfMuscle(muscleList: List<Muscle>) : List<Muscle> {
        val matchingExercises = exercises.filter { exercise ->
            exercise.muscles.containsAll(muscleList)
        }

        return matchingExercises.flatMap { it.muscles}.distinctBy { it.name }
     }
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
    fun getAllExercisesContainingMuscles(muscles: List<Muscle>) : List<ExerciseDefinition>{
        return exercises.filter { exercises ->
            exercises.muscles.containsAll(muscles)
        }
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

