package level_3.exercise_1;

import java.util.ArrayList;

public class Editor {

    private final String dni;
    private String name;
    private static double salary = 1500;
    private ArrayList<Article> articles = new ArrayList<>();

    public Editor(String dni, String name){

        this.dni = dni;
        this.name = name;
        this.articles = new ArrayList<>();
    }

    public String getDni() {
        return dni;
    }

    public void addArticle(Article article) throws Exception {

        this.articles.add(article);

    }

    @Override
    public String toString(){
        return "Editor(dni= " + this.dni + ", name= " + name + ")";
    }
}
