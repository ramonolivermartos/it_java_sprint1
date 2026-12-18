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

    if (article == null) {
      throw new IllegalArgumentException("The article cannot be null");
    }

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return false;
    }

    return targetEditor.get().addArticle(article);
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

    return currentEditor.addArticle(newFootballArticle);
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

    return currentEditor.addArticle(newBasketballArticle);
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

    return currentEditor.addArticle(newF1Article);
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

    return currentEditor.addArticle(newTennisArticle);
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

    return currentEditor.addArticle(newMotorBikeArticle);
  }

  public boolean deleteArticle(String dni, String headline) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    headline = TextValidator.requireNonBlank(headline);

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

  public Optional<Integer> showArticleScore(String dni, String headline) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    headline = TextValidator.requireNonBlank(headline);

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return Optional.empty();
    }

    Editor currentEditor = targetEditor.get();

    Optional<Article> targetArticle = findArticle(currentEditor, headline);

    if (targetArticle.isEmpty()) {
      return Optional.empty();
    }

    Article currentArticle = targetArticle.get();

    return Optional.of(currentArticle.calculateScore());
  }

  public Optional<BigDecimal> showArticlePrice(String dni, String headline) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    headline = TextValidator.requireNonBlank(headline);

    Optional<Editor> targetEditor = editorRepository.findEditorByDni(dni);

    if (targetEditor.isEmpty()) {
      return Optional.empty();
    }

    Editor currentEditor = targetEditor.get();

    Optional<Article> targetArticle = findArticle(currentEditor, headline);

    if (targetArticle.isEmpty()) {
      return Optional.empty();
    }

    Article currentArticle = targetArticle.get();

    return Optional.of(currentArticle.calculatePrice());
  }

  private Optional<Article> findArticle(Editor editor, String headline) {

    for (Article article : editor.getArticles()) {
      if (article.getHeadline().equalsIgnoreCase(headline)) {
        return Optional.of(article);
      }
    }

    return Optional.empty();
  }
}
