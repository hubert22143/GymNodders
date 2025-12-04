    package com.example.gymnodders.Logic

    import androidx.compose.runtime.MutableState
    import androidx.compose.runtime.getValue
    import androidx.compose.runtime.mutableStateListOf
    import androidx.compose.runtime.mutableStateOf
    import androidx.compose.runtime.setValue

    data class Exercise(
        val name: String,
        val setExercise: MutableList<SetExercise> = mutableStateListOf(SetExercise()),
        val restTime: Int = 90
    )
    data class SetExercise(
        var set: Int = 1,
        var weightInput: MutableState<String> = mutableStateOf("0.0"),
        var repetitionsInput: MutableState<String> = mutableStateOf("0")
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
            val nextNumber = (exercise.setExercise.maxOfOrNull { it.set }?: 0) + 1
            val newSet = SetExercise( set = nextNumber)

            exercise.setExercise.add(newSet)
        }
        fun removeSet(exercise: Exercise, setNumber: Int){
            val indexToRemove = exercise.setExercise.indexOfFirst { it.set == setNumber }
            if (indexToRemove != -1){
                exercise.setExercise.removeAt(indexToRemove)

            }
            refreshIndexes(exercise)
        }
        fun refreshIndexes(exercise: Exercise){
            var idx = 0;
            for (setExercise in exercise.setExercise) {
                setExercise.set = idx + 1;
                idx++;
            }
        }
    }


