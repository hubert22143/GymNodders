
import com.hubert.gymnodders.logic.Template.Template
import com.hubert.gymnodders.logic.Timer.Timer
import com.hubert.gymnodders.logic.Workout.PerformedWorkout

data class TemplateManagerModel(val templates: List<Template> = emptyList(),
                                val activeDraft: Template = Template(),
                                val isEditing: Boolean = false,

                                val workoutDuration: Timer = Timer(),
                                val currentlyStartingTemplate: Template = Template(),
                                val currentIndex: Int = 0,
                                val workoutStarted: Boolean = false
)