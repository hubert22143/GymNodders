
import com.hubert.gymnodders.logic.Template.Template

data class TemplateManagerModel(val templates: List<Template> = emptyList(),
                                val activeDraft: Template = Template(),
                                val isEditing: Boolean = false,
                                val currentlyStartingTemplate: Template = Template()
)