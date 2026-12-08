package level_2.exercise_1;

public class Smartphone extends Phone implements Camera, Clock {

    public Smartphone(String brand, String  model){
        super(brand, model);

    }

    @Override
    public String ringAlarm(){

        return "The alarm is ringing...";

    }

    @Override
    public String takePhoto(){

        return "The phone is taking a photo...";

    }

}
