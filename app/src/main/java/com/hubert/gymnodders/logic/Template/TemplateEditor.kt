package com.hubert.gymnodders.logic.Template

import com.hubert.gymnodders.logic.ExerciseDefinition.ExerciseDefinition
import com.hubert.gymnodders.logic.SetExercise.SetExercise
import com.hubert.gymnodders.logic.Workout.Workout

object TemplateEditor {
    val FULL_DAYS_OF_WEEK = listOf("MON","TUE","WED","THUR","FRI","SAT","SUN")
    fun addExercise(template: Template,exercise: ExerciseDefinition) : Template{
        val convertToWorkout = Workout(
            exerciseDefinitionId = exercise.id,
            name = exercise.name
        )
        val modifiedTemplateList = template.exercises.plus(convertToWorkout)
        return template.copy(exercises = modifiedTemplateList)
    }
    fun updateActiveDay(template: Template, newDay: String) : Template {
        val updatedDaysActive =
            if(newDay in template.daysActive){
                template.daysActive - newDay
            }else{
                template.daysActive + newDay
            }
        return template.copy(daysActive = updatedDaysActive)
    }
    fun updateName(template: Template,newName: String) : Template{
        return template.copy(name = newName)
    }
    fun updateWeight(template: Template, exercise: Workout, newWeight: String, setExercise: SetExercise): Template {
        val updatedExercises = template.exercises.map { currentExercise ->
            if (currentExercise.id == exercise.id) {
                currentExercise.copy(
                    sets = currentExercise.sets.map { currentSet ->
                        if (currentSet.id == setExercise.id) {
                            if(newWeight == "") {
                                return@map currentSet.copy(weight = 0)

                            }
                            currentSet.copy(weight = newWeight.toInt())
                        } else {
                            currentSet
                        }
                    }
                )
            } else {
                currentExercise
            }
        }
        return template.copy(exercises = updatedExercises)
    }
    fun updateRepetitions(template: Template, exercise: Workout, newRepetitions: String, setExercise: SetExercise): Template {
        val updatedExercises = template.exercises.map { currentExercise ->
            if (currentExercise.id == exercise.id) {
                currentExercise.copy(
                    sets = currentExercise.sets.map { currentSet ->
                        if(newRepetitions == ""){
                            return@map currentSet.copy(repetitions = 0)
                        }
                        if (currentSet.id == setExercise.id) {
                            currentSet.copy(repetitions = newRepetitions.toInt())
                        } else {
                            currentSet
                        }
                    }
                )
            } else {
                currentExercise
            }
        }
        return template.copy(exercises = updatedExercises)
    }
    fun addSet(template: Template, exercise: Workout): Template {
        val updatedExercises = template.exercises.map { currentExercise ->
            if (currentExercise.id == exercise.id) {
                val newSet = SetExercise()
                currentExercise.copy(sets = currentExercise.sets + newSet)
            } else {
                currentExercise
            }
        }
        return template.copy(exercises = updatedExercises)
    }
    fun removeSet(template: Template, exercise: Workout, setExercise: SetExercise): Template {
        val updatedExercises = template.exercises.map { currentExercise ->
            if (currentExercise.id == exercise.id) {
                currentExercise.copy(sets = currentExercise.sets.filter { it.id != setExercise.id })
            } else {
                currentExercise
            }
        }
        return template.copy(exercises = updatedExercises)
    }
    fun dropLastSet(template: Template,exercise: Workout) : Template {
        val updatedSet = template.exercises.map { currentExercise ->
            if(currentExercise.sets.size > 0 && exercise.id == currentExercise.id){
                currentExercise.copy(sets = currentExercise.sets.dropLast(1))
            }else {
                currentExercise
            }
        }
        return template.copy(exercises = updatedSet)
    }
    fun toggleCompletedSet(template: Template,exercise: Workout,setExercise: SetExercise) : Template{
        val toggledSetExercise = template.exercises.map {
            if(it.id == exercise.id){
                it.copy(sets = it.sets.map {
                    if(it.id == setExercise.id){
                        it.copy(isCompleted = !it.isCompleted)
                    }else{
                        it
                    }
                }
                )}else{
                it
            }
        }
        return template.copy(exercises = toggledSetExercise)
    }
}