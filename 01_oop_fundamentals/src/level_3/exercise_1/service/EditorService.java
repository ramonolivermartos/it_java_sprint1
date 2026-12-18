package level_3.exercise_1.service;

import level_3.exercise_1.model.editor.Editor;
import level_3.exercise_1.repositori.EditorRepository;
import level_3.exercise_1.validation.DniValidator;
import level_3.exercise_1.validation.TextValidator;

import java.util.Optional;

public class EditorService {

  private final EditorRepository editorRepository;

  public EditorService(EditorRepository editorRepository) {
    this.editorRepository = editorRepository;
  }

  public boolean saveEditor(String name, String dni) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    name = TextValidator.requireNonBlank(name);

    Optional<Editor> currentEditor = editorRepository.findEditorByDni(dni);

    if (currentEditor.isPresent()) {
      return false;
    }

    Editor newEditor = new Editor(name, dni);

    editorRepository.saveEditor(newEditor);

    return true;
  }

  public boolean removeEditor(String dni) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    Optional<Editor> currentEditor = editorRepository.findEditorByDni(dni);

    if (currentEditor.isEmpty()) {
      return false;
    }

    editorRepository.removeEditor(currentEditor.get());

    return true;
  }

  public Optional<Editor> findEditorByDni(String dni) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

      return editorRepository.findEditorByDni(dni);
  }
}
