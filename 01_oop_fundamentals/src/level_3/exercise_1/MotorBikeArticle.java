package level_3.exercise_1;

public class MotorBikeArticle extends Article {

    private String team;

    public MotorBikeArticle(String headline, String team) {
        super(headline);
        this.price = 100;
        this.score = 3;
        this.team = team;
        this.text = "";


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
    public double calculateScore() {

        double finalScore = this.score;

        if(isTopTeam()){
            finalScore += 3;
        }

        return finalScore;
    }

    private boolean isTopTeam(){

        return team.equalsIgnoreCase("Honda") || team.equalsIgnoreCase("Yamaha");
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTeam: " + team;
    }
}
