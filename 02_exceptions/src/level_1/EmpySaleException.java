package level_1;

public class EmpySaleException extends Exception {

    private String message;
    public EmpySaleException() {
        this.message = "To make a sale, you must first add products.";
    }

    @Override
    public String toString() {
        return this.message;
    }
}
