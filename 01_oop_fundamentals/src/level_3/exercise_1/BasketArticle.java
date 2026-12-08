package level_3.exercise_1;

public class BasketArticle extends Article {

    private String league;
    private String club;

    public BasketArticle(String header, String league, String club){
        super(header);
        this.price = 250;
        this.score = 4;
        this.league = league;
        this.club = club;
    }

    @Override
    public double calculatePrice() {

        double finalPrice = this.price;

        if(league.equalsIgnoreCase("Euroliga")){

            finalPrice += 75;
        }

        if(club.equalsIgnoreCase("Madrid") || club.equalsIgnoreCase("Barça")){

            finalPrice += 75;
        }

        return finalPrice;
    }

    @Override
    public double calculateScore() {

        double finalScore = this.score;

        if(league.equalsIgnoreCase("Euroliga")){

            finalScore += 3;
        }else if(league.equalsIgnoreCase("ACB")){

            finalScore += 2;
        }

        if(club.equalsIgnoreCase("Madrid") || club.equalsIgnoreCase("Barça")){

            finalScore += 1;
        }

        return finalScore;
    }
}
