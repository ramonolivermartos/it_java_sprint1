package level_3.exercise_1.model.editor;

import level_3.exercise_1.model.article.Article;
import level_3.exercise_1.validation.DniValidator;

import java.util.ArrayList;

public class Editor {

  private final String dni;
  private String name;
  private static double baseSalary = 1500;
  private ArrayList<Article> articles = new ArrayList<>();
  private DniValidator dniValidator;

  public Editor(String name, String dni) {

    if (!DniValidator.isValid(dni)) {
      throw new IllegalArgumentException("There was a problem adding the DNI");
    }

    if(name == null || name.isBlank()){
      throw new IllegalArgumentException("The name of the Editor cannot be empty");
    }

    this.name = name;
    this.dni = dni;
    this.articles = new ArrayList<>();
  }

  public String getDni() {
    return this.dni;
  }

  public static double getSalary() {

    return baseSalary;
  }

  public static void setSalary(double salary) {
    baseSalary = salary;
  }

  public void addArticle(Article article) {

    if (article == null) {
      throw new IllegalArgumentException("The article cannot be null");
    }

    for (Article targetArticle : this.articles) {
      if (targetArticle.getHeadline().equalsIgnoreCase(article.getHeadline())) {
        throw new IllegalArgumentException(("An article with that headline already exists"));
      }
    }

    this.articles.add(article);
  }

  public void removeArticle(Article article) {

    this.articles.remove(article);
  }

  public ArrayList<Article> getArticles() {

    return this.articles;
  }

  @Override
  public String toString() {
    return "Editor(dni= " + dni + ", name= " + name + ")";
  }
}
