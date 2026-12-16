package level_1.exercise_1;

import javax.naming.directory.InvalidAttributesException;

public abstract class Instrument {

    private final String baseName;
    private double basePrice; // I haven't declared price as final beause I think that the price will can change

    public Instrument(String name, double price){

        if(name.isEmpty()){
            throw new IllegalArgumentException("The name field cannot be empty");
        }
        this.baseName = name;

        if(price <= 0){
            throw new IllegalArgumentException("The price must be positive");
        }
        this.basePrice = price;
    }

    {
        System.out.println("Initializing Instrument class");
    }

    static{

        System.out.println("Initializing Instrument class ");
    }

    public abstract String play();

    public static String whatAmI(){
        return "I'm an instrument";
    }
}
