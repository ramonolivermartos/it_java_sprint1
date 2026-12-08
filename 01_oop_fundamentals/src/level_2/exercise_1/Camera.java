package level_2.exercise_1;

public interface Camera {



    /*
    Since Java 8, interface methods can have a body using the default keyword:
    default void takePhoto() {
            System.out.println("The phone is taking a photo...");
    }
     */

    public String takePhoto();
}
