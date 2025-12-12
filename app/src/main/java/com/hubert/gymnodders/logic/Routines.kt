package com.hubert.gymnodders.logic


data class TemplateBlock(
    val name: String,
    var templates: MutableList<Template>
)
data class Routine(
    val name: String,
    val templates: MutableList<TemplateBlock>
)

class RoutineManager{
    var routines = mutableListOf<Routine>()

    fun addRoutine(routine: Routine){
        routines.add(routine)
    }
    fun removeRoutine(routine: Routine){
        routines.remove(routine)
    }
}


//object predefinedRoutines{
 //   var pushBlockTemplate = Template(
//        initialName = "Push",
//        initialDaysActive = HandleWeekCreation(initialSelectedDays = listOf("Mon","Thu")),
 //       initialExercises = listOf(
 //           Exercise(name = "Barbell Bench Press", setExercise =  mutableListOf(
 //               SetExercise(set = 1, weightInput = mutableStateOf("40.0"), repetitionsInput = mutableStateOf("10")),
 //               SetExercise(set = 2, weightInput = mutableStateOf("40.0"), repetitionsInput = mutableStateOf("10")),
 //               SetExercise(set = 3, weightInput = mutableStateOf("40.0"), repetitionsInput = mutableStateOf("10")),
 //               SetExercise(set = 4, weightInput = mutableStateOf("40.0"), repetitionsInput = mutableStateOf("10")),),
 //               restTime = 90
 //           ),
 //   )

  //  var pushBlock = mutableListOf(TemplateBlock(name = "Push", templates = mutableListOf<Template>(pushBlockTemplate)))
 //   var pullBlock = TemplateBlock("Pull", mutableListOf())
  //  var legsBlock = TemplateBlock("Legs", mutableListOf())
//}