
import com.hubert.gymnodders.logic.Template.Template
import com.hubert.gymnodders.logic.Timer.Timer

data class TemplateManagerModel(val templates: List<Template> = emptyList(),
                                val activeDraft: Template = Template(),
                                val isEditing: Boolean = false,
                                val latestStartingTemplate: Template = Template(),

                                val workoutDuration: Timer = Timer(),
                                val currentlyStartingTemplate: Template = Template(),
                                val currentIndex: Int = 0,
                                val workoutStarted: Boolean = false
)