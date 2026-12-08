package level_2.exercise_1;

public interface Clock {

    /*
    Since Java 8, interface methods can have a body using the default keyword:
    default void ringAlarm() {
            System.out.println("The alarm is ringing...");
    }
     */

    public String ringAlarm();
}
