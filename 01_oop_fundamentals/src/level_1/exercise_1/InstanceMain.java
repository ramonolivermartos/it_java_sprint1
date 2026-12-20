package level_1.exercise_1;

import java.util.ArrayList;
import java.util.List;

public class InstanceMain {

    public static void main(String[] args) {

        Instrument guitar = new StringInstrument("Guitar", 54.56);
        Instrument saxophone = new WindInstrument("Saxophone", 120.50);
        Instrument drums = new PercussionInstrument("Drums", 200.00);

        List<Instrument> instruments =  new ArrayList<>();

        instruments.add(guitar);
        instruments.add(saxophone);
        instruments.add(drums);

        for(Instrument instrument : instruments){
            System.out.println(instrument.play());
        }


    }
}
