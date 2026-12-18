package level_3.exercise_1.model.article;

import level_3.exercise_1.validation.TextValidator;

import java.math.BigDecimal;

public class BasketballArticle extends Article {

  private String league;
  private String club;

  public BasketballArticle(String header, String league, String club) {
    super(header, BigDecimal.valueOf(250), 4);
    this.league = TextValidator.requireNonBlank(league);
    this.club = TextValidator.requireNonBlank(club);
  }

  private boolean isTopTeam() {

    return club.equalsIgnoreCase("Madrid") || club.equalsIgnoreCase("Barça");
  }

  @Override
  public BigDecimal calculatePrice() {

    BigDecimal finalPrice = getBasePrice();

    if (league.equalsIgnoreCase("Euroleague")) {

      finalPrice = finalPrice.add(BigDecimal.valueOf(75));
    }

    if (isTopTeam()) {

      finalPrice = finalPrice.add(BigDecimal.valueOf(75));
    }

    return finalPrice;
  }

  @Override
  public int calculateScore() {

    int finalScore = getBaseScore();

    if (league.equalsIgnoreCase("Euroleague")) {

      finalScore += 3;
    } else if (league.equalsIgnoreCase("ACB")) {

      finalScore += 2;
    }

    if (isTopTeam()) {

      finalScore += 1;
    }

    return finalScore;
  }

  @Override
  public String toString() {
    return super.toString() + "\nLeague: " + league + "\nClub: " + club;
  }
}
