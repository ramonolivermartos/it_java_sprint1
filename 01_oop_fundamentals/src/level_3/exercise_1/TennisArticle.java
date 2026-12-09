package level_3.exercise_1;

public class TennisArticle extends Article {

    private String league;
    private String player;

    public TennisArticle(String headline, String  league, String player){
        super(headline);
        this.price = 150;
        this.score = 4;
        this.league = league;
        this.player = player;
        this.text = "";

    }

    private boolean isTopPlayer(){

        return player.equalsIgnoreCase("Federer") || player.equalsIgnoreCase("Nadal") || player.equalsIgnoreCase("Djokovic");
    }

    @Override
    public double calculatePrice() {

        double finalPrice = this.price;

        if(isTopPlayer()){

            finalPrice += 100;
        }

        return finalPrice;
    }

    @Override
    public double calculateScore() {
        double finalScore = this.score;

        if(isTopPlayer()){

            finalScore += 3;
        }

        return finalScore;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nLeague: " + league +
                "\nPlayer: " + player;
    }
}
