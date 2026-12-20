package level_3.exercise_1.model.article;

import level_3.exercise_1.validation.TextValidator;

import java.math.BigDecimal;

public abstract class Article {

  private String headline;
  protected String text;
  private final int baseScore;
  private final BigDecimal basePrice;

  public Article(String headline, BigDecimal basePrice, int baseScore) {

    this.headline = TextValidator.requireNonBlank(headline);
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
