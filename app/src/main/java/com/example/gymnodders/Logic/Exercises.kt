    package com.example.gymnodders.Logic

    import androidx.compose.runtime.mutableStateListOf

    data class Exercise(
        val name: String,
        val setExercise: MutableList<SetExercise> = mutableStateListOf(SetExercise()),
        val restTime: Int = 90
    )
    data class SetExercise(
        var number: Int = 1,
        val weight: Double = 0.0,
        val repetitions: Int = 0
    )


    object ExercisesManager{

        fun addExercise(template: Template,exercise: Exercise) {
            val exerciseWithNoSets = if(exercise.setExercise.isEmpty()){
                exercise.copy(setExercise = mutableStateListOf(SetExercise()))
            }else{
                exercise
            }
            template.addExercise(exerciseWithNoSets)
        }
        fun addSet(exercise: Exercise){
            val nextNumber = (exercise.setExercise.maxOfOrNull { it.number }?: 0) + 1
            val newSet = SetExercise( number = nextNumber)

            exercise.setExercise.add(newSet)
        }
        fun removeSet(exercise: Exercise, setNumber: Int){
            val indexToRemove = exercise.setExercise.indexOfFirst { it.number == setNumber }
            if (indexToRemove != -1){
                exercise.setExercise.removeAt(indexToRemove)

            }
            refreshIndexes(exercise)
        }
        fun refreshIndexes(exercise: Exercise){
            var idx = 0;
            for (setExercise in exercise.setExercise) {
                setExercise.number = idx + 1;
                idx++;
            }
        }
    }


