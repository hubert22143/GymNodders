    package com.hubert.gymnodders.logic

    import androidx.compose.runtime.MutableState
    import androidx.compose.runtime.mutableStateListOf
    import androidx.compose.runtime.mutableStateOf
    import java.util.UUID

    data class Exercise(
        val name: String,
        val setExercise: MutableList<SetExercise> = mutableStateListOf(SetExercise()),
        val restTime: Int = 90

    ){
        fun toDtoExercises() : ExerciseDTO {
            val newDto = ExerciseDTO(
                name = name,
                setExercise = setExercise.map { it.toDtoSetExercises() },
                restTime = restTime
            )
            return newDto
        }
        fun getExerciseByItsName(name : String) : ExerciseDatabase.ExerciseDefinition{
            return ExerciseDatabase.getExerciseByName(name)
        }
    }
    data class SetExercise(
        val id: String = UUID.randomUUID().toString(),
        var set: Int = 1,
        var weightInput: MutableState<String> = mutableStateOf("0.0"),
        var repetitionsInput: MutableState<String> = mutableStateOf("0")
    ){
        fun currentSet() : Int{
            return set
        }
        fun getWeight() : String{
            return weightInput.toString()
        }
        fun getRepetitions(): String{
            return repetitionsInput.toString()
        }
        fun changeWeight(newWeight: String){
            weightInput = mutableStateOf(newWeight)
        }
        fun changeRepetitions(newRepetitions: String){
            repetitionsInput = mutableStateOf(newRepetitions)
        }
        fun toDtoSetExercises() : SetExerciseDTO {
            return SetExerciseDTO(
                set = set,
                weightInput = weightInput.value,
                repetitionsInput = repetitionsInput.value
            )
        }
    }
    object ExercisesManager{
        fun addSet(exercise: Exercise){
            val nextNumber = (exercise.setExercise.maxOfOrNull { it.set }?: 0) + 1
            val newSet = SetExercise( set = nextNumber)

            exercise.setExercise.add(newSet)
        }
        fun addExerciseSet(exercise: MutableState<Exercise>){
            val nextNumber = (exercise.value.setExercise.maxOfOrNull { it.set }?: 0) + 1
            val newSet = SetExercise( set = nextNumber)

            exercise.value.setExercise.add(newSet)
        }
        fun removeSet(exercise: Exercise, setNumber: Int){
            val indexToRemove = exercise.setExercise.indexOfFirst { it.set == setNumber }
            if (indexToRemove != -1){
                exercise.setExercise.removeAt(indexToRemove)

            }
            refreshIndexes(exercise)
        }
        fun removeExerciseSet(exercise: MutableState<Exercise>){
            val setNumber = exercise.value.setExercise.size
            val indexToRemove = exercise.value.setExercise.indexOfFirst { it.set == setNumber }
            if (indexToRemove != -1){
                exercise.value.setExercise.removeAt(indexToRemove)

            }
        }
        fun refreshIndexes(exercise: Exercise){
            var idx = 0
            for (setExercise in exercise.setExercise) {
                setExercise.set = idx + 1
                idx++
            }
        }
    }


