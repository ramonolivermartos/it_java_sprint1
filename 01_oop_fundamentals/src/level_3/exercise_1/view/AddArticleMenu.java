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

    int option = 1;

    while (option != 0) {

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

      option = InputReader.readOption(input);

      String result =
          switch (option) {
            case 1 -> createFootballArticle();
            case 2 -> createBasketballArticle();
            case 3 -> createF1Article();
            case 4 -> createTennisArticle();
            case 5 -> createMotorBikeArticle();
            case 0 -> "Exiting...";
            default -> "Invalid option";
          };

      System.out.println(result);
    }
  }

  private String createFootballArticle() {

    String dni = InputReader.readDni(input);
    String headline = InputReader.readHeadline(input);

    System.out.println("League:");
    String league = input.nextLine();
    System.out.println("Club:");
    String club = input.nextLine();
    System.out.println("Player:");
    String player = input.nextLine();

    try {
      if (articleService.createFootballArticle(dni, headline, league, club, player)) {
        return "Football article created successfully";
      } else {
        return "There was a problem adding the article";
      }
    } catch (IllegalArgumentException e) {
      return e.getMessage();
    }
  }

  private String createBasketballArticle() {

    String dni = InputReader.readDni(input);
    String headline = InputReader.readHeadline(input);

    System.out.println("League:");
    String league = input.nextLine();
    System.out.println("Club:");
    String club = input.nextLine();

    try {
      if (articleService.createBasketballArticle(dni, headline, league, club)) {
        return "Basketball article created successfully";
      } else {
        return "There was a problem adding the article";
      }
    } catch (IllegalArgumentException e) {
      return e.getMessage();
    }
  }

  private String createF1Article() {

    String dni = InputReader.readDni(input);
    String headline = InputReader.readHeadline(input);

    System.out.println("Racing team:");
    String racingTeam = input.nextLine();

    try {
      if (articleService.createF1Article(dni, headline, racingTeam)) {
        return "F1 article created successfully";
      } else {
        return "There was a problem adding the article";
      }
    } catch (IllegalArgumentException e) {
      return e.getMessage();
    }
  }

  private String createTennisArticle() {

    String dni = InputReader.readDni(input);
    String headline = InputReader.readHeadline(input);

    System.out.println("League:");
    String league = input.nextLine();
    System.out.println("Player:");
    String player = input.nextLine();

    try {
      if (articleService.createTennisArticle(dni, headline, league, player)) {
        return "Tennis article created successfully";
      } else {
        return "There was a problem adding the article";
      }
    } catch (IllegalArgumentException e) {
      return e.getMessage();
    }
  }

  private String createMotorBikeArticle() {

    String dni = InputReader.readDni(input);
    String headline = InputReader.readHeadline(input);

    System.out.println("Team:");
    String team = input.nextLine();

    try {
      if (articleService.createMotorBikeArticle(dni, headline, team)) {
        return "MotorBike article created successfully";
      } else {
        return "There was a problem adding the article";
      }
    } catch (IllegalArgumentException e) {
      return e.getMessage();
    }
  }
}
