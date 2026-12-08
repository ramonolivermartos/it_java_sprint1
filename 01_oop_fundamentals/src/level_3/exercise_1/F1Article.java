package level_3.exercise_1;

public class F1Article extends Article {

    private String racingTeam;

    public F1Article(String headline, String racingTeam) {
        super(headline);
        this.racingTeam = racingTeam;
        this.price = 100;
        this.score = 4;
    }

    @Override
    public double calculateScore() {

        double finalScore = this.score;

        if(racingTeam.equalsIgnoreCase("Ferrari") || racingTeam.equalsIgnoreCase("Mercedes")){

            finalScore += 2;
        }

        return finalScore;
    }

    @Override
    public double calculatePrice() {

        double finalPrice = this.price;

        if(racingTeam.equalsIgnoreCase("Ferrari") || racingTeam.equalsIgnoreCase("Mercedes")){

            finalPrice += 50;
        }

        return finalPrice;
    }
}
