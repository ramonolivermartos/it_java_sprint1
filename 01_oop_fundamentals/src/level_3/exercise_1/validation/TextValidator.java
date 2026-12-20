package level_3.exercise_1.validation;

public final class TextValidator {

  private TextValidator() {}

  public static String requireNonBlank(String text) {

    if (text == null) {
      throw new IllegalArgumentException("The text cannot be null");
    }
    if (text.isBlank()) {
      throw new IllegalArgumentException("The text cannot be empty");
    }

    return text.trim();
  }
}
