import java.util.Scanner;

// Main class: starts the program and accepts choices from the user.
public class Main {
    private static final Scanner INPUT = new Scanner(System.in); // Used for console input.
    private static final PayrollSystem payroll = new PayrollSystem(); // Holds employee records.

    public static void main(String[] args) {
        boolean running = true; // Controls whether the menu should keep repeating.


        System.out.println("\n============================================");
        System.out.println("       EMPLOYEE PAYROLL MANAGEMENT");
        System.out.println("============================================");

        // Keep showing the menu until the user selects Exit.
        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            // switch selects the operation based on the menu number.
            switch (choice) {
                case 1 -> addFullTimeEmployee();
                case 2 -> addPartTimeEmployee();
                case 3 -> addContractor();
                case 4 -> addManager();
                case 5 -> displayEmployees();
                case 6 -> searchEmployee();
                case 7 -> removeEmployee();
                case 8 -> payroll.sortByPay();
                case 9 -> payroll.showDepartmentTotals();
                case 10 -> {
                    System.out.println("Closing Employee Payroll Management System.");
                    running = false; // Makes the while loop stop.
                }
                default -> System.out.println("Please select a number from 1 to 10.");
            }
        }
        INPUT.close(); // Release the input resource when program ends.
    }


    // Prints the available operations. Kept separate to make main() easier to read.
    private static void showMenu() {
        System.out.println("""

                --------------- MAIN MENU ---------------
                1. Add full-time employee
                2. Add part-time employee
                3. Add contractor
                4. Add manager
                5. Display all employees
                6. Search employee by ID
                7. Remove employee
                8. Sort employees by calculated pay
                9. Department-wise payroll totals
                10. Exit
                -----------------------------------------
                """);
    }


    // Each add method collects details and creates the correct employee object.
    private static void addFullTimeEmployee() {
        try {
            int id = readInt("Employee ID: ");
            String name = readText("Employee name: ");
            String department = readText("Department: ");
            double salary = readDouble("Monthly basic salary (₹): ");
            double allowance = readDouble("Monthly allowance (₹): ");

            FullTimeEmployee employee =
                    new FullTimeEmployee(id, name, department, salary, allowance);
            addToPayroll(employee);
        } catch (PayrollException exception) {
            showError(exception); // Display validation errors instead of crashing.
        }
    }


    private static void addPartTimeEmployee() {
        try {
            int id = readInt("Employee ID: ");
            String name = readText("Employee name: ");
            String department = readText("Department: ");
            int hours = readInt("Hours worked this month: ");
            double rate = readDouble("Payment per hour (₹): ");

            PartTimeEmployee employee =
                    new PartTimeEmployee(id, name, department, hours, rate);
            addToPayroll(employee);
        } catch (PayrollException exception) {
            showError(exception);
        }
    }


    private static void addContractor() {
        try {
            int id = readInt("Contractor ID: ");
            String name = readText("Contractor name: ");
            String department = readText("Department / project team: ");
            double fee = readDouble("Fee per completed project (₹): ");
            int projects = readInt("Number of completed projects: ");

            Contractor contractor =
                    new Contractor(id, name, department, fee, projects);
            addToPayroll(contractor);
        } catch (PayrollException exception) {
            showError(exception);
        }
    }


    private static void addManager() {
        try {
            int id = readInt("Manager ID: ");
            String name = readText("Manager name: ");
            String department = readText("Department: ");
            double salary = readDouble("Fixed monthly salary (₹): ");
            double bonus = readDouble("Performance bonus (₹): ");

            Manager manager = new Manager(id, name, department, salary, bonus);
            addToPayroll(manager);
        } catch (PayrollException exception) {
            showError(exception);
        }
    }


    // All employee types are accepted here through the common Employee parent class.
    private static void addToPayroll(Employee employee) {
        if (payroll.addEmployee(employee)) {
            System.out.println(employee.getEmploymentType() + " employee added.");
        } else {
            System.out.println("That employee ID is already in use.");
        }
    }


    private static void displayEmployees() {
        payroll.displayAllEmployees();
    }


    private static void searchEmployee() {
        int id = readInt("Enter employee ID to search: ");
        Employee employee = payroll.findEmployee(id);
        if (employee == null) {
            System.out.println("No employee found with ID " + id + ".");
        } else {
            employee.displayDetails();
        }
    }


    private static void removeEmployee() {
        int id = readInt("Enter employee ID to remove: ");
        if (payroll.removeEmployee(id)) {
            System.out.println("Employee record removed.");
        } else {
            System.out.println("No employee found with that ID.");
        }
    }


    // Reads an integer safely. If input is not numeric, it asks again instead of terminating.
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            try {
                return Integer.parseInt(value); // Convert typed text to an int.
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Enter a whole number.");
            }
        }
    }


    // Similar to readInt, but accepts decimal numbers such as salary and hourly rate.
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            try {
                double amount = Double.parseDouble(value);
                if (!Double.isFinite(amount) || amount < 0) {
                    System.out.println("Enter a valid non-negative amount.");
                } else {
                    return amount;
                }
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Enter a numeric amount.");
            }
        }
    }


    // Text fields like name and department should not be left blank.
    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }


    // Shows the reason when employee creation fails validation.
    private static void showError(PayrollException exception) {
        System.out.println("Could not add employee: " + exception.getMessage());
    }
}
