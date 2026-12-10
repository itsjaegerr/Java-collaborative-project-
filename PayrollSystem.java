import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;


// This class manages the employee list and payroll-related operations.
public class PayrollSystem {
    // ArrayList can grow when we add more employees, unlike a fixed-size array.
    private ArrayList<Employee> employees = new ArrayList<>();

    // Avoid adding two employees with the same ID.
    public boolean addEmployee(Employee employee) {
        if (findEmployee(employee.getEmployeeId()) != null) {
            return false;
        }
        employees.add(employee);
        return true;
    }


    // Search the list one by one and return the matching employee.
    // If no match is found, null means that the employee was not found.
    public Employee findEmployee(int id) {
        for (Employee employee : employees) {
            if (employee.getEmployeeId() == id) {
                return employee;
            }
        }
        return null;
    }


    public boolean removeEmployee(int id) {
        Employee employee = findEmployee(id);
        return employee != null && employees.remove(employee);
    }


    public void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employee records are available.");
            return; // Stop here when there is nothing to display.
        }
        for (Employee employee : employees) {
            // The Employee reference can point to any subclass; Java calls its overridden pay method.
            employee.displayDetails();
        }
    }


    public void sortByPay() {
        if (employees.isEmpty()) {
            System.out.println("No employees to sort.");
            return;
        }
        // Comparator compares calculated pay; reversed() puts the highest pay first.
        employees.sort(Comparator.comparingDouble(Employee::calculatePay).reversed());
        System.out.println("Employees sorted from highest pay to lowest pay.");
        displayAllEmployees();
    }


    public void showDepartmentTotals() {
        if (employees.isEmpty()) {
            System.out.println("No employee records are available.");
            return;
        }

        // Map stores one total per department. If the department already exists,
        // add this employee's pay to its current total.
        Map<String, Double> totals = new HashMap<>();
        for (Employee employee : employees) {
            String department = employee.getDepartment();
            totals.put(department,
                    totals.getOrDefault(department, 0.0) + employee.calculatePay());
        }

        System.out.println("\n--- DEPARTMENT-WISE PAYROLL TOTALS ---");
        for (Map.Entry<String, Double> entry : totals.entrySet()) {
            System.out.printf("%-20s ₹%,.2f%n", entry.getKey(), entry.getValue());
        }
    }
}
