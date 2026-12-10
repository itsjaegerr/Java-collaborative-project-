// Custom exception used when employee details or salary values are invalid.
public class PayrollException extends Exception {
    public PayrollException(String message) {
        super(message); // Pass the error message to Java's Exception class.
    }
}
