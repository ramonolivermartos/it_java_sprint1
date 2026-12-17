package level_2.exercise_1;

public class Main {

    public static void main(String[] args) {

        Smartphone xiaomi = new Smartphone("Xiaomi", "Luxe");

        System.out.println(xiaomi.call("+3445634232"));
        System.out.println(xiaomi.call("+34234343567"));

        System.out.println(xiaomi.ringAlarm());
        System.out.println(xiaomi.takePhoto());
    }
}
