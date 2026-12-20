package level_3.exercise_1.model.article;

import level_3.exercise_1.validation.TextValidator;

import java.math.BigDecimal;

public class MotorBikeArticle extends Article {

  private String team;

  public MotorBikeArticle(String headline, String team) {
    super(headline, BigDecimal.valueOf(100), 3);
    this.team = TextValidator.requireNonBlank(team);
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
  public int calculateScore() {

    int finalScore = getBaseScore();

    if (isTopTeam()) {
      finalScore += 3;
    }

    return finalScore;
  }

  private boolean isTopTeam() {

    return team.equalsIgnoreCase("Honda") || team.equalsIgnoreCase("Yamaha");
  }

  @Override
  public String toString() {
    return super.toString() + "\nTeam: " + team;
  }
}
