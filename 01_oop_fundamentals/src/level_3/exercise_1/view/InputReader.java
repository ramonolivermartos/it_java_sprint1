package level_3.exercise_1.view;

import java.util.Scanner;

public final class InputReader {

  private InputReader() {}

  public static String readDni(Scanner input) {
    System.out.println("Enter the dni of the editor:");
    return input.nextLine();
  }

  public static String readHeadline(Scanner input) {
    System.out.println("Enter the headline:");
    return input.nextLine();
  }

  public static int readOption(Scanner input) {
    while (!input.hasNextInt()) {
      System.out.println("Enter a number");
      input.nextLine();
    }
    int option = input.nextInt();
    input.nextLine();
    return option;
  }
}
