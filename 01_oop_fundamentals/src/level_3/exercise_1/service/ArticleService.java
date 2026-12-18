package level_3.exercise_1.service;

import level_3.exercise_1.model.article.Article;
import level_3.exercise_1.model.editor.Editor;
import level_3.exercise_1.repositori.EditorRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ArticleService {

  private final EditorRepository editorRepository;

  public ArticleService(EditorRepository editorRepository) {
    this.editorRepository = editorRepository;
  }

  public boolean addArticleToEditor(Article article, String dni) {

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return false;
    }

    targetEditor.get().addArticle(article);

    return true;
  }

  public boolean deleteArticle(String dni, String headline) {

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return false;
    }

    Editor currentEditor = targetEditor.get();

    Optional<Article> targetArticle = findArticle(currentEditor, headline);

    if (targetArticle.isEmpty()) {
      return false;
    }

    currentEditor.removeArticle(targetArticle.get());

    return true;
  }

  public List<Article> showAllEditorArticles() {}

  public int showArticleScore(String headline) {}

  public BigDecimal showArticlePrice(String headline) {}

  private Optional<Article> findArticle(Editor editor, String headline) {

    if (headline == null || headline.isBlank()) {
      return Optional.empty();
    }

    headline = headline.trim();

    for (Article article : editor.getArticles()) {
      if (article.getHeadline().equalsIgnoreCase(headline)) {
        return Optional.of(article);
      }
    }

    return Optional.empty();
  }
}
