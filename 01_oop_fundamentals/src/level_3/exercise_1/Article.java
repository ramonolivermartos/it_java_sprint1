package level_3.exercise_1;

public abstract class Article {

    private String headline;
    protected String text;
    protected double score;
    protected double price;

    public Article(String headline) {

        if(headline.length() > 50){
            throw new IllegalArgumentException("The headline cannot have more than 50 characters");
        }
        this.headline = headline;
        this.score = 0;
        this.price = 0;
        this.text = "";
    }

    public String getHeadline() {
        return headline;
    }

    public void setText(String text) {
        this.text = text;
    }

    public abstract double calculateScore();
    public abstract double calculatePrice();

    @Override
    public String toString() {
        return "Headline: " + headline +
                "\nText: " + text +
                "\nPrice: " + calculatePrice() +
                "\nScore: " + calculateScore();
    }
}
