
import com.hubert.gymnodders.logic.Template.Template

data class TemplateManagerModel(val templates: List<Template> = emptyList(),
                                val currentEditedTemplate: Template = Template(),
                                val isEditing: Boolean = false
)