package Level_1.Exercise_2;

public class Car {

    private static final String BRAND = "Mercedes";
    private String model;
    private final int power;

    public Car(String model, int power){
        this.model = model;
        this.power = power;
    }

    public static String brake(){

        return "El vehicle està frenant";
    }

    public String accelerate(){

        return "El vehicle està accelerant";
    }
}
