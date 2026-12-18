package level_3.exercise_1.model.article;

import level_3.exercise_1.validation.TextValidator;

import java.math.BigDecimal;

public class TennisArticle extends Article {

  private String league;
  private String player;

  public TennisArticle(String headline, String league, String player) {
    super(headline, BigDecimal.valueOf(150), 4);
    this.league = TextValidator.requireNonBlank(league);
    this.player = TextValidator.requireNonBlank(player);
  }

  private boolean isTopPlayer() {

    return player.equalsIgnoreCase("Federer")
        || player.equalsIgnoreCase("Nadal")
        || player.equalsIgnoreCase("Djokovic");
  }

  @Override
  public BigDecimal calculatePrice() {

    BigDecimal finalPrice = getBasePrice();

    if (isTopPlayer()) {

      finalPrice = finalPrice.add(BigDecimal.valueOf(100));
    }

    return finalPrice;
  }

  @Override
  public int calculateScore() {
    int finalScore = getBaseScore();

    if (isTopPlayer()) {

      finalScore += 3;
    }

    return finalScore;
  }

  @Override
  public String toString() {
    return super.toString() + "\nLeague: " + league + "\nPlayer: " + player;
  }
}
