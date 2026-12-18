package level_3.exercise_1.model.article;

import level_3.exercise_1.validation.TextValidator;

import java.math.BigDecimal;

public class FootballArticle extends Article {

  private String player;
  private String league;
  private String club;

  public FootballArticle(String headline, String league, String club, String player) {
    super(headline, BigDecimal.valueOf(300), 5);
    this.league = TextValidator.requireNonBlank(league);
    this.club = TextValidator.requireNonBlank(club);
    this.player = TextValidator.requireNonBlank(player);
  }

  private boolean isTopTeam() {

    return club.equalsIgnoreCase("Barça") || club.equalsIgnoreCase("Madrid");
  }

  private boolean isTopPlayer() {

    return player.equalsIgnoreCase("Ferran Torres") || player.equalsIgnoreCase("Benzema");
  }

  @Override
  public BigDecimal calculatePrice() {

    BigDecimal finalPrice = getBasePrice();

    if (league.equalsIgnoreCase("Lliga de Campions")) {

      finalPrice = finalPrice.add(BigDecimal.valueOf(100));
    }

    if (isTopTeam()) {

      finalPrice = finalPrice.add(BigDecimal.valueOf(100));
    }

    if (isTopPlayer()) {

      finalPrice = finalPrice.add(BigDecimal.valueOf(50));
    }

    return finalPrice;
  }

  @Override
  public int calculateScore() {

    int finalScore = getBaseScore();

    if (league.equalsIgnoreCase("Lliga de Campions")) {

      finalScore += 3;

    } else if (league.equalsIgnoreCase("Lliga")) {

      finalScore += 2;
    }

    if (isTopTeam()) {

      finalScore += 1;
    }

    if (isTopPlayer()) {

      finalScore += 1;
    }

    return finalScore;
  }

  @Override
  public String toString() {
    return super.toString() + "\nLeague: " + league + "\nClub: " + club + "\nPlayer: " + player;
  }
}
