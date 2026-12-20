package level_3.exercise_1;

import level_3.exercise_1.repositori.EditorRepository;
import level_3.exercise_1.service.ArticleService;
import level_3.exercise_1.service.EditorService;
import level_3.exercise_1.view.AddArticleMenu;
import level_3.exercise_1.view.MainMenu;

import java.util.Scanner;

public class Main {

  public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    EditorRepository editorRepository = new EditorRepository();

    EditorService editorService = new EditorService(editorRepository);
    ArticleService articleService = new ArticleService(editorRepository);

    AddArticleMenu addArticleMenu = new AddArticleMenu(articleService, input);
    MainMenu mainMenu = new MainMenu(editorService, articleService, addArticleMenu, input);

    mainMenu.menu();
  }
}
