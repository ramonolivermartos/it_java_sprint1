package level_3.exercise_1;

import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;



public class Main {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<Editor> editors = new ArrayList<>();

        menu(editors);

    }

    public static void menu(ArrayList<Editor> editors){

        int option = 1;

        while(option != 0){

            System.out.println("Select an option ->\n" +
                    "1 - Register new editor\n" +
                    "2 - Remove editor\n" +
                    "3 - Add article to editor\n" +
                    "4 - Remove article\n" +
                    "5 - Show all articles\n" +
                    "6 - Total Score of Article\n" +
                    "7 - Total Price of Article\n" +
                    "0 - Exit");

            option = readOption();

            String result = switch(option){

                case 1 -> addEditor(editors);
                case 2 -> removeEditor(editors);
                case 3 -> addArticleToEditor(editors);
                case 4 -> removeArticle(editors);
                case 5 -> showAllArticlesFromEditor(editors);
                case 6 -> showArticleScore(editors);
                case 7 -> calcArticlePrice(editors);
                case 0 -> "Exiting";
                default -> "Bad option";

            };

            System.out.println(result);
        }
    }

    public static String addEditor(ArrayList<Editor> editors){

        System.out.println("Enter the dni of the editor");
        String dni = input.nextLine();

        if(dni.isBlank()){
            return "Invalid dni";
        }

        Optional<Editor> editor = findEditor(dni, editors);

        if (editor.isPresent()) {
            return "There is already an editor with that dni";
        }else{

            System.out.println("Enter the name of the editor");
            String name = input.nextLine();

            Editor newEditor = new Editor(dni, name);
            editors.add(newEditor);

            return "The editor has been registered successfully";
        }

    }

   public static String removeEditor(ArrayList<Editor> editors){

       Optional<Editor> editor = findEditor(readDni(), editors);

       if (editor.isPresent()) {
           editors.remove(editor.get());
           return "The editor has been deleted successfully";
       }else{
           return "There's no editor with that dni in the database";
       }

    }

    public static String addArticleToEditor(ArrayList<Editor> editors){

        Optional<Editor> editor = findEditor(readDni(), editors);

        if (editor.isEmpty()) {
            return "There's no editor with that dni in the database";
        }

        Editor currentEditor = editor.get();

        System.out.println("Select an option ->\n" +
                "1 - Football\n" +
                "2 - Basketball\n" +
                "3 - F1\n" +
                "4 - Tennis\n" +
                "5 - MotorBike\n" +
                "0 - Cancel");

        int option = readOption();

        return switch(option){
            case 1 -> createFootballArticle(currentEditor, readHeadLine());
            case 2 -> createBasketballArticle(currentEditor, readHeadLine());
            case 3 -> createF1Article(currentEditor, readHeadLine());
            case 4 -> createTennisArticle(currentEditor, readHeadLine());
            case 5 -> createMotorBikeArticle(currentEditor, readHeadLine());
            case 0 -> "Cancelled";
            default -> "Invalid option";
        };
    }



    public static String removeArticle(ArrayList<Editor> editors){

        Optional<Editor> editor = findEditor(readDni(), editors);

        if(editor.isEmpty()){
            return "there's no editor with that dni";
        }

        Editor currentEditor = editor.get();

        Optional<Article> article = findArticle(currentEditor, readHeadLine());

        if(article.isEmpty()){
            return "there's no article with that headline";
        }

        Article currentArticle = article.get();

        currentEditor.removeArticle(currentArticle);

        return "Article removed successfully";

    }

    public static String showAllArticlesFromEditor(ArrayList<Editor> editors){

        Optional<Editor> editor = findEditor(readDni(), editors);

        if(editor.isEmpty()){
            return "there's no editor with that dni";
        }

        Editor currentEditor = editor.get();

        for(Article article :  currentEditor.getArticles()){
            System.out.println(article);
        }

        return "Those were the editor's articles";
    }

   public static String showArticleScore(ArrayList<Editor> editors){

       Optional<Editor> editor = findEditor(readDni(), editors);

       if(editor.isEmpty()){
           return "there's no editor with that dni";
       }

       Editor currentEditor = editor.get();

       Optional<Article> article = findArticle(currentEditor, readHeadLine());

       if(article.isEmpty()){
           return "there's no article with that headline";
       }

       Article currentArticle = article.get();

       return "The total score is: " + currentArticle.calculateScore();

    }

    public static String calcArticlePrice(ArrayList<Editor> editors){

        Optional<Editor> editor = findEditor(readDni(), editors);

        if(editor.isEmpty()){
            return "there's no editor with that dni";
        }

        Editor currentEditor = editor.get();

        Optional<Article> article = findArticle(currentEditor, readHeadLine());

        if(article.isEmpty()){
            return "there's no article with that headline";
        }

        Article currentArticle = article.get();

        return "The total price is: " + currentArticle.calculatePrice();
    }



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
        return input.nextLine();
    }

    private static String readDni() {
        System.out.println("Enter the dni of the editor");
        return input.nextLine();
    }

    private static int readOption() {
        while (!input.hasNextInt()) {
            System.out.println("Enter a number");
            input.nextLine();
        }
        int option = input.nextInt();
        input.nextLine();
        return option;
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

    public static String createBasketballArticle(Editor editor, String headline){
        System.out.println("League:");
        String league = input.nextLine();
        System.out.println("Club");
        String club = input.nextLine();

        BasketballArticle newBasketballArticle = new BasketballArticle(headline, league, club);
        editor.addArticle(newBasketballArticle);

        return "Basketball article added successfully";
    }

    public static String createF1Article(Editor editor, String headline){
        System.out.println("Racing team:");
        String racingTeam = input.nextLine();

        F1Article newF1Article = new F1Article(headline, racingTeam);
        editor.addArticle(newF1Article);

        return "F1 article added successfully";
    }

    public static String createTennisArticle(Editor editor, String headline){
        System.out.println("League:");
        String league = input.nextLine();
        System.out.println("Player");
        String player =input.nextLine();

        TennisArticle newTennisArticle = new TennisArticle(headline, league, player);
        editor.addArticle(newTennisArticle);

        return "Tennis article added successfully";
    }

    public static String createMotorBikeArticle(Editor editor, String headline){
        System.out.println("Team");
        String team =input.nextLine();

        MotorBikeArticle newMotorBikeArticle = new MotorBikeArticle(headline, team);
        editor.addArticle(newMotorBikeArticle);

        return "MotorBike article added successfully";
    }
}
