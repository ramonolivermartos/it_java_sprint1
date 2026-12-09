package level_3.exercise_1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;
import java.util.Scanner;



public class Main {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<Editor> editors = new ArrayList<>();

        menu(editors);



    }

    public static void menu(ArrayList<Editor> editors){

        System.out.println("Select an option ->\n1 - Register new editor");

        int option = input.nextInt();
        input.nextLine();

        switch(option){

            case 1:
                System.out.println(addEditor(editors));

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

            /*DEBUG*/
            /*System.out.println(editors);*/

            return "The editor has been registered successfully";
        }

    }

/*    public static String removeEditor(){

    }

    public static String addArticleToEditor(){

    }

    public static String removeArticle(Editor editor, String headline){

    }

    public static String showAllArticlesFromEditor(Editor editor){

    }

    public static String calcArticleScore(Article article){

    }

    public static String calcArticlePrice(Article article){

    }*/

    public static Optional<Editor> findEditor(String dni, ArrayList<Editor> editors){

        for(Editor editor : editors){
            if (editor.getDni().equalsIgnoreCase(dni)){
                return Optional.of(editor);
            }
        }

        return Optional.empty();

    }

/*    public static Article findArticle(String dni, String headline){

    }*/


}
