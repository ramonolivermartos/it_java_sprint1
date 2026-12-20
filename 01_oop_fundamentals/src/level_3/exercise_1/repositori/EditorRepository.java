package level_3.exercise_1.repositori;

import level_3.exercise_1.model.editor.Editor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EditorRepository {

  private final List<Editor> editors = new ArrayList<>();

  public void saveEditor(Editor editor) {

    editors.add(editor);
  }

  public void removeEditor(Editor editor) {

    editors.remove(editor);
  }

  public Optional<Editor> findEditorByDni(String dni) {

    for (Editor editor : editors) {
      if (editor.getDni().equalsIgnoreCase(dni)) {
        return Optional.of(editor);
      }
    }

    return Optional.empty();
  }
}
