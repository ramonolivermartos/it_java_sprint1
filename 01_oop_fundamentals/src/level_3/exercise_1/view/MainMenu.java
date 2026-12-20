package level_3.exercise_1.view;

import level_3.exercise_1.service.ArticleService;
import level_3.exercise_1.service.EditorService;

import java.util.Scanner;

public class MainMenu {

  private final EditorService editorService;
  private final ArticleService articleService;
  private final AddArticleMenu addArticleMenu;
  private final Scanner input;

  public MainMenu(
      EditorService editorService,
      ArticleService articleService,
      AddArticleMenu addArticleMenu,
      Scanner input) {
    this.editorService = editorService;
    this.articleService = articleService;
    this.addArticleMenu = addArticleMenu;
    this.input = input;
  }

  public void menu() {

    System.out.println(
        """
        Select an option ->
        1 - Register new editor
        2 - Remove editor
        3 - Add article to editor
        4 - Remove article
        5 - Show all articles
        6 - Total Score of Article
        7 - Total Price of Article
        0 - Exit
        """);
  }

  private String saveEditor() {

    String dni = InputReader.readDni(input);

    System.out.println("Name:");
    String name = input.nextLine();

    if (editorService.saveEditor(name, dni)) {
      return "Editor saved successfully";
    } else {
      return "There was a problem saving editor";
    }
  }

  private String removeEditor() {

    String dni = InputReader.readDni(input);

    if (editorService.removeEditor(dni)) {
      return "Editor deleted successfully";
    } else {
      return "There was a problem deleting editor";
    }
  }

  private String deleteArticle() {}

  private String showAllEditorArticles() {}

  private String showArticleScore() {}

  private String showArticlePrice() {}
}
