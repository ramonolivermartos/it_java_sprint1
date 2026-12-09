package level_3.exercise_1;

public class FootballArticle extends Article {

    private String player;
    private String league;
    private String club;

    public FootballArticle(String headline, String league, String club, String player) {
        super(headline);
        this.price = 300;
        this.score = 5;
        this.league = league;
        this.club = club;
        this.player = player;
        this.text = "";

    }

    private boolean isTopTeam(){

        return club.equalsIgnoreCase("Barça") || club.equalsIgnoreCase("Madrid");
    }

    private boolean isTopPlayer(){

        return player.equalsIgnoreCase("Ferran Torres") || player.equalsIgnoreCase("Benzema");
    }

    @Override
    public double calculatePrice() {

        double finalPrice = this.price;

        if(league.equalsIgnoreCase("Lliga de Campions")){

            finalPrice += 100;

        }

        if(isTopTeam()){

            finalPrice += 100;
        }

        if(isTopPlayer()){

            finalPrice += 50;
        }

        return finalPrice;
    }

    @Override
    public double calculateScore() {

        double finalPrice = this.score;

        if(league.equalsIgnoreCase("Lliga de Campions")){

            finalPrice += 3;

        }else if(league.equalsIgnoreCase("Lliga")){

            finalPrice += 2;
        }

        if(isTopTeam()){

            finalPrice += 1;
        }

        if(isTopPlayer()){

            finalPrice += 1;
        }

        return finalPrice;

    }

    @Override
    public String toString() {
        return super.toString() +
                "\nLeague: " + league +
                "\nClub: " + club +
                "\nPlayer: " + player;
    }
}

