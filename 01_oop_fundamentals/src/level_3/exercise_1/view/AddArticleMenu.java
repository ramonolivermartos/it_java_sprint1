package level_3.exercise_1.view;

import level_3.exercise_1.service.ArticleService;

import java.util.Scanner;

public class AddArticleMenu {

  private final ArticleService articleService;
  private final Scanner input;

  public AddArticleMenu(ArticleService articleService, Scanner input) {
    this.articleService = articleService;
    this.input = input;
  }

  public void menu() {

    System.out.println(
        """
        Select an option ->
        1 - Football
        2 - Basketball
        3 - F1
        4 - Tennis
        5 - MotorBike
        0 - Cancel
        """);
  }

  private void createFootballArticle(String dni) {}

  private void createBasketballArticle(String dni) {}

  private void createF1Article(String dni) {}

  private void createTennisArticle(String dni) {}

  private void createMotorBikeArticle(String dni) {}
}
