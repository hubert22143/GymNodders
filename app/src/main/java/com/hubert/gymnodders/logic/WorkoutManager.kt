package com.hubert.gymnodders.logic

class WorkoutManager {
    var workoutStorage =  mutableListOf<WorkoutInstanceState>()


    fun addInstance(workoutInstance: WorkoutInstanceState){
        workoutStorage.add(workoutInstance)
    }
    fun discardInstance(workoutInstance: WorkoutInstanceState){
        workoutStorage.remove(workoutInstance)
    }
    fun displayWorkouts() : MutableList<WorkoutInstanceState>{
        return workoutStorage
    }


}