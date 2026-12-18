package level_3.exercise_1.service;

import level_3.exercise_1.model.article.Article;
import level_3.exercise_1.model.article.BasketballArticle;
import level_3.exercise_1.model.article.F1Article;
import level_3.exercise_1.model.article.FootballArticle;
import level_3.exercise_1.model.article.MotorBikeArticle;
import level_3.exercise_1.model.article.TennisArticle;
import level_3.exercise_1.model.editor.Editor;
import level_3.exercise_1.repositori.EditorRepository;
import level_3.exercise_1.validation.DniValidator;
import level_3.exercise_1.validation.TextValidator;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ArticleService {

  private final EditorRepository editorRepository;

  public ArticleService(EditorRepository editorRepository) {
    this.editorRepository = editorRepository;
  }

  public boolean addArticleToEditor(Article article, String dni) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return false;
    }

    targetEditor.get().addArticle(article);

    return true;
  }

  public boolean createFootballArticle(
      String dni, String headline, String league, String club, String player) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return false;
    }

    Editor currentEditor = targetEditor.get();
    FootballArticle newFootballArticle = new FootballArticle(headline, league, club, player);

    currentEditor.addArticle(newFootballArticle);

    return true;
  }

  public boolean createBasketballArticle(String dni, String headline, String league, String club) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return false;
    }

    Editor currentEditor = targetEditor.get();
    BasketballArticle newBasketballArticle = new BasketballArticle(headline, league, club);

    currentEditor.addArticle(newBasketballArticle);

    return true;
  }

  public boolean createF1Article(String dni, String headline, String racingTeam) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return false;
    }

    Editor currentEditor = targetEditor.get();
    F1Article newF1Article = new F1Article(headline, racingTeam);

    currentEditor.addArticle(newF1Article);

    return true;
  }

  public boolean createTennisArticle(String dni, String headline, String league, String player) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return false;
    }

    Editor currentEditor = targetEditor.get();
    TennisArticle newTennisArticle = new TennisArticle(headline, league, player);

    currentEditor.addArticle(newTennisArticle);

    return true;
  }

  public boolean createMotorBikeArticle(String dni, String headline, String team) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return false;
    }

    Editor currentEditor = targetEditor.get();
    MotorBikeArticle newMotorBikeArticle = new MotorBikeArticle(headline, team);

    currentEditor.addArticle(newMotorBikeArticle);

    return true;
  }

  public boolean deleteArticle(String dni, String headline) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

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

  public Optional<List<Article>> showAllEditorArticles(String dni) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return Optional.empty();
    }

    Editor currentEditor = targetEditor.get();

    List<Article> currentArticles = currentEditor.getArticles();

    return Optional.of(currentArticles);
  }

  public int showArticleScore(String dni, String headline) {

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return -1;
    }

    Editor currentEditor = targetEditor.get();

    Optional<Article> targetArticle = findArticle(currentEditor, headline);

    if (targetArticle.isEmpty()) {
      return -1;
    }

    Article currentArticle = targetArticle.get();

    return currentArticle.calculateScore();
  }

  public BigDecimal showArticlePrice(String dni, String headline) {

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return BigDecimal.valueOf(-1);
    }

    Editor currentEditor = targetEditor.get();

    Optional<Article> targetArticle = findArticle(currentEditor, headline);

    if (targetArticle.isEmpty()) {
      return BigDecimal.valueOf(-1);
    }

    Article currentArticle = targetArticle.get();

    return currentArticle.calculatePrice();
  }

  private Optional<Article> findArticle(Editor editor, String headline) {

    headline = TextValidator.requireNonBlank(headline);

    for (Article article : editor.getArticles()) {
      if (article.getHeadline().equalsIgnoreCase(headline)) {
        return Optional.of(article);
      }
    }

    return Optional.empty();
  }
}
