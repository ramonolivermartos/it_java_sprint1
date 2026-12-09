package level_3.exercise_1;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;
import java.util.Scanner;



public class Main {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<Editor> editors = new ArrayList<>();

/*       Editor editor = new Editor("123d", "editor");
       editors.add(editor);
       F1Article article1 = new F1Article("Benzema marca", "Mercedes");
       F1Article article2 = new F1Article("Benzema marca", "Mercedes");
       editor.addArticle(article1);
       editor.addArticle(article2);*/

        /*DEBUG*/


        menu(editors);

    }

    public static void menu(ArrayList<Editor> editors){

        System.out.println("Select an option ->\n" +
                "1 - Register new editor\n" +
                "2 - Remove editor\n" +
                "3 - Add article to editor\n " +
                "4 - Remove article\n " +
                "5 - Show all articles");

        int option = input.nextInt();
        input.nextLine();

        switch(option){

            case 1:
                System.out.println(addEditor(editors));
                break;
            case 2:
                System.out.println(removeEditor(editors));
                break;
            case 3:
                System.out.println(addArticleToEditor(editors));
                break;
            case 4:
                System.out.println(removeArticle(editors));
                break;
            case 5:
                System.out.println(showAllArticlesFromEditor(editors));

        }

    }

    public static String addEditor(ArrayList<Editor> editors){

        System.out.println("Enter the dni of the editor");
        String dni = input.nextLine();

        Optional<Editor> editor = findEditor(dni, editors);

        if (editor.isPresent()) {
            return "There is already an editor with that DNI";
        }else{

            System.out.println("Enter the name of the editor");
            String name = input.nextLine();

            Editor newEditor = new Editor(dni, name);
            editors.add(newEditor);

            return "The editor has been registered successfully";
        }

    }

   public static String removeEditor(ArrayList<Editor> editors){

       System.out.println(editors);
       System.out.println("Enter the dni of the editor");
       String dni = input.nextLine();

       Optional<Editor> editor = findEditor(dni, editors);

       if (editor.isPresent()) {
           editors.remove(editor.get());
           return "The editor has been deleted successfully";
       }else{
           return "There's no editor with that dni in the database";
       }

    }

    public static String addArticleToEditor(ArrayList<Editor> editors){

        System.out.println("Enter the dni of the editor");
        String dni = input.nextLine();

        Optional<Editor> editor = findEditor(dni, editors);

        if (editor.isPresent()) {

            int option = 1;

            while(option != 0){

                Editor currentEditor = editor.get();

                System.out.println("Select an option ->\n" +
                        "1 - Football\n" +
                        "2 - Basketball\n" +
                        "3 - F1\n" +
                        "4 - Tenis\n" +
                        "5 - Motobike\n " +
                        "0 - Exit");

                option = input.nextInt();
                input.nextLine();

                switch(option){
                    case 1:
                        System.out.println(createFootballArticle(currentEditor, readHeadLine()));
                        break;
                    case 2:
                        System.out.println(createBasketArticle(currentEditor, readHeadLine()));
                        break;
                    case 3:
                        System.out.println(createF1rticle(currentEditor, readHeadLine()));
                        break;
                    case 4:
                        System.out.println(createTenisArticle(currentEditor, readHeadLine()));
                        break;
                    case 5:
                        System.out.println(createMotobikeArticle(currentEditor, readHeadLine()));
                        break;
                    case 0:
                        return "Exiting";
                    default:
                        System.out.println("Invalid option");
                }

            }
            }else{
                return "There's no editor with that dni in the database";
            }

        return "Article added successfully";
    }



    public static String removeArticle(ArrayList<Editor> editors){

        System.out.println("Enter the dni of the editor");
        String dni = input.nextLine();

        System.out.println("Enter the headline of the article");
        String headline = input.nextLine();

        Optional<Editor> editor = findEditor(dni, editors);

        if(editor.isEmpty()){
            return "there's no editor with that dni";
        }

        Editor currentEditor = editor.get();

        Optional<Article> article = findArticle(currentEditor, headline);

        if(article.isEmpty()){
            return "there's no article with that headline";
        }

        Article currentarticle = article.get();

        currentEditor.removeArticle(currentarticle);

        return "Article removed successfully";

    }

    public static String showAllArticlesFromEditor(ArrayList<Editor> editors){
        System.out.println("Enter the dni of the editor");
        String dni = input.nextLine();

        Optional<Editor> editor = findEditor(dni, editors);

        if(editor.isEmpty()){
            return "there's no editor with that dni";
        }

        Editor currentEditor = editor.get();

        for(Article article :  currentEditor.getArticles()){
            System.out.println(article);
        }

        return "Those were the editor's articles";
    }

/*    public static String calcArticleScore(Article article){
        TODO
    }

    public static String calcArticlePrice(Article article){
        TODO
    }*/


    public static Optional<Editor> findEditor(String dni, ArrayList<Editor> editors){

        for(Editor editor : editors){
            if (editor.getDni().equalsIgnoreCase(dni)){
                return Optional.of(editor);
            }
        }

        return Optional.empty();

    }


    public static Optional<Article> findArticle(Editor editor, String headline){

        for(Article article : editor.getArticles()){
            if(article.getHeadline().equalsIgnoreCase(headline)){
                return Optional.of(article);
            }

        }

            return Optional.empty();

        }

    public static String readHeadLine(){
        System.out.println("Headline:");
        String headline = input.nextLine();

        return headline;
    }


    public static String createFootballArticle(Editor editor, String headline){
        System.out.println("League:");
        String league = input.nextLine();
        System.out.println("Club");
        String club = input.nextLine();
        System.out.println("Player");
        String player =input.nextLine();

        FootballArticle newFootballArticle = new FootballArticle(headline, league, club, player);

        editor.addArticle(newFootballArticle);

        return "Football article added successfully";
    }

    public static String createBasketArticle(Editor editor, String headline){
        System.out.println("League:");
        String league = input.nextLine();
        System.out.println("Club");
        String club = input.nextLine();

        BasketArticle newBasketArticle = new BasketArticle(headline, league, club);
        editor.addArticle(newBasketArticle);

        return "Basket article added successfully";
    }

    public static String createF1rticle(Editor editor, String headline){
        System.out.println("Racing team:");
        String racingTeam = input.nextLine();

        F1Article newF1Article = new F1Article(headline, racingTeam);
        editor.addArticle(newF1Article);

        return "F1 article added successfully";
    }

    public static String createTenisArticle(Editor editor, String headline){
        System.out.println("League:");
        String league = input.nextLine();
        System.out.println("Player");
        String player =input.nextLine();

        TenisArticle newTenisArticle = new TenisArticle(headline, league, player);
        editor.addArticle(newTenisArticle);

        return "Tenis article added successfully";
    }

    public static String createMotobikeArticle(Editor editor, String headline){
        System.out.println("Team");
        String team =input.nextLine();

        MotoBikeArticle newMotobikeArticle = new MotoBikeArticle(headline, team);
        editor.addArticle(newMotobikeArticle);

        return "Motobike article added successfully";
    }

}
