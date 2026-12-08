package level_1.exercise_1;

public abstract class Instrument {

    private String name;
    private double price;

    public Instrument(String name, double price){
        this.name = name;
        this.price = price;
    }

    public abstract String play();

    public static String whatAmI(){
        return "I'm an instrument";
    }
}
