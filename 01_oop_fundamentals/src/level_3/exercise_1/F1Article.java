package level_3.exercise_1;

public class F1Article extends Article {

    private String racingTeam;

    public F1Article(String headline, String racingTeam) {
        super(headline);
        this.racingTeam = racingTeam;
        this.price = 100;
        this.score = 4;
        this.text = "";

    }

    private boolean isTopTeam(){

        return racingTeam.equalsIgnoreCase("Ferrari") || racingTeam.equalsIgnoreCase("Mercedes");
    }

    @Override
    public double calculateScore() {

        double finalScore = this.score;

        if(isTopTeam()){

            finalScore += 2;
        }

        return finalScore;
    }

    @Override
    public double calculatePrice() {

        double finalPrice = this.price;

        if(isTopTeam()){

            finalPrice += 50;
        }

        return finalPrice;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nRacingTeam: " + racingTeam;
    }
}
