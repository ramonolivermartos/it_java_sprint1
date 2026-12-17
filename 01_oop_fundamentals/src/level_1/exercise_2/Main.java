package level_1.exercise_2;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Car carOne = new Car("Benz", 400);

        System.out.println(carOne.getModel());
        Car carTwo = new Car("Cupra", 500);
        System.out.println(carOne.getModel());


        List<Car> cars = new ArrayList<>();

        cars.add(carOne);
        cars.add(carTwo);

        for(Car car : cars){
            System.out.println(car.getModel());
            System.out.println(car.accelerate());
            System.out.println(Car.brake());

        }

        Car carFour = new Car("Salvatore", 400);

        carFour.setModel("Leonardo");

        for(Car car : cars){
            System.out.println(car.getModel());
        }






    }
}
