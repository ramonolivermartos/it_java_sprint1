package level_1.exercise_1;

public class Main {

    public static void main(String[] args) {

        Instrument guitar = new StringInstrument("Guitar", 54.56);
        Instrument saxophone = new WindInstrument("Saxophone", 120.50);
        Instrument drums = new PercussionInstrument("Drums", 200.00);

        System.out.println(guitar.play());
        System.out.println(saxophone.play());
        System.out.println(drums.play());

        System.out.println(Instrument.whatAmI());


    }
}
