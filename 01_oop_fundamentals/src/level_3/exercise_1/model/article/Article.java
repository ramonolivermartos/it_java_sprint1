package level_3.exercise_1.model.article;

import java.math.BigDecimal;

public abstract class Article {

  private String headline;
  protected String text;
  private final int baseScore;
  private final BigDecimal basePrice;

  public Article(String headline, BigDecimal basePrice, int baseScore) {

    if (headline == null) {
      throw new IllegalArgumentException("There was a problem reading the headline");
    }

    if (headline.isBlank()) {
      throw new IllegalArgumentException("There was a problem reading the headline");
    }

    this.headline = headline.trim();
    this.baseScore = baseScore;
    this.basePrice = basePrice;
    this.text = "";
  }

  public String getHeadline() {
    return headline;
  }

  public void setText(String text) {
    this.text = text;
  }

  protected int getBaseScore() {
    return baseScore;
  }

  protected BigDecimal getBasePrice() {
    return basePrice;
  }

  public abstract int calculateScore();

  public abstract BigDecimal calculatePrice();

  @Override
  public String toString() {
    return "Headline: " + headline;
  }
}
