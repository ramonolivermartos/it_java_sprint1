package Level_1.Exercise_1;

public class WindInstrument extends Instrument{

    WindInstrument(String name, double price){
        super(name, price);
    }

    @Override
    public String play(){
        return "Està sonant un instrument de vent";
    }
}
