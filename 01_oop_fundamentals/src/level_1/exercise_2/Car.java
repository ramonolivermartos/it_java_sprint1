package level_1.exercise_2;

public class Car {

    private static final String BRAND = "Mercedes";
    private static String model;
    private final int power;

    public Car(String model, int power){
        Car.model = model;
        this.power = power;
    }

    public String getModel(){
        return Car.model;
    }

    public String setModel(String model){
        return Car.model = model;
    }

    public static String brake(){

        return "El vehicle està frenant";
    }

    public String accelerate(){

        return "El vehicle està accelerant";
    }
}
