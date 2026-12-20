package level_3.exercise_1.validation;

public final class DniValidator {

  private static final String CONTROL_LETTERS = "TRWAGMYFPDXBNJZSQVHLCKE";

  private DniValidator() {}

  public static boolean isValid(String dni) {
    if (dni == null || dni.length() != 9) {
      return false;
    }

    int number = 0;
    for (int i = 0; i < 8; i++) {
      char digit = dni.charAt(i);
      if (digit < '0' || digit > '9') {
        return false;
      }
      number = number * 10 + (digit - '0');
    }

    char expectedLetter = CONTROL_LETTERS.charAt(number % 23);
    return Character.toUpperCase(dni.charAt(8)) == expectedLetter;
  }
}
