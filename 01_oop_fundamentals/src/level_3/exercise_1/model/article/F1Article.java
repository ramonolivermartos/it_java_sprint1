package level_3.exercise_1.model.article;

import level_3.exercise_1.validation.TextValidator;

import java.math.BigDecimal;

public class F1Article extends Article {

  private String racingTeam;

  public F1Article(String headline, String racingTeam) {
    super(headline, BigDecimal.valueOf(100), 4);
    this.racingTeam = TextValidator.requireNonBlank(racingTeam);
  }

  private boolean isTopTeam() {

    return racingTeam.equalsIgnoreCase("Ferrari") || racingTeam.equalsIgnoreCase("Mercedes");
  }

  @Override
  public int calculateScore() {

    int finalScore = getBaseScore();

    if (isTopTeam()) {

      finalScore += 2;
    }

    return finalScore;
  }

  @Override
  public BigDecimal calculatePrice() {

    BigDecimal finalPrice = getBasePrice();

    if (isTopTeam()) {

      finalPrice = finalPrice.add(BigDecimal.valueOf(50));
    }

    return finalPrice;
  }

  @Override
  public String toString() {
    return super.toString() + "\nRacingTeam: " + racingTeam;
  }
}
