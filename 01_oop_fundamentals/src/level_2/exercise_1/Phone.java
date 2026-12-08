package level_2.exercise_1;

import java.util.Optional;
import java.util.OptionalInt;

public class Phone {

    private String brand;
    private String model;

    public Phone(String brand, String model){
        this.brand = brand;
        this.model = model;
    }

    public String call(int phoneNumber){

        if(String.valueOf(phoneNumber).length() != 9 || phoneNumber <= 0){
            return "Invalid phone number";
        }

        return "Calling: " + phoneNumber;
    }
}
