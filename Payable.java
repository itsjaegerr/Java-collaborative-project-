// This interface makes sure every employee type has its own pay calculation.
public interface Payable {
    double calculatePay(); // Implemented differently in each employee class.
}
