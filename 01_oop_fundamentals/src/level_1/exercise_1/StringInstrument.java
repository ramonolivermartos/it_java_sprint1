package level_1.exercise_1;

public class StringInstrument extends Instrument{

    StringInstrument(String name, double price){
        super(name, price);
    }

    @Override
    public String play() {
        return "Està sonant un instrument de corda";
    }
}
