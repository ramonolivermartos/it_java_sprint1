package level_3.exercise_1;

public class BasketballArticle extends Article {

    private String league;
    private String club;

    public BasketballArticle(String header, String league, String club){
        super(header);
        this.price = 250;
        this.score = 4;
        this.league = league;
        this.club = club;
        this.text = "";

    }

    private boolean isTopTeam(){

        return club.equalsIgnoreCase("Madrid") || club.equalsIgnoreCase("Barça");
    }

    @Override
    public double calculatePrice() {

        double finalPrice = this.price;

        if(league.equalsIgnoreCase("Euroliga")){

            finalPrice += 75;
        }

        if(isTopTeam()){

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

        if(isTopTeam()){

            finalScore += 1;
        }

        return finalScore;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nLeague: " + league +
                "\nClub: " + club;

    }


}
