package com.hubert.gymnodders.logic.Template

import com.hubert.gymnodders.logic.SetExercise.SetExercise
import com.hubert.gymnodders.logic.Workout.Workout

object TemplateEditor {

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
                            currentSet.copy(weight = newWeight)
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
                        if (currentSet.id == setExercise.id) {
                            currentSet.copy(repetitions = newRepetitions)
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
}