// Common details for all employees are kept in this parent class.
// abstract means we do not create a plain Employee object; we create a specific employee type.
public abstract class Employee implements Payable {
    // ID is fixed after creating the employee, while name and department can be updated.
    private final int employeeId;
    private String name;
    private String department;


    // Constructor runs whenever a subclass employee object is created.
    protected Employee(int employeeId, String name, String department)
            throws PayrollException {
        if (employeeId <= 0) {
            throw new PayrollException("Employee ID must be a positive number.");
        }
        this.employeeId = employeeId;
        setName(name); // Use setters so validation is also applied during creation.
        setDepartment(department);
    }


    // Getter methods allow other classes to read these private values.
    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }


    // Setters validate data before storing it (encapsulation).
    public void setName(String name) throws PayrollException {
        if (name == null || name.isBlank()) {
            throw new PayrollException("Employee name cannot be empty.");
        }
        this.name = name.trim(); // Remove extra spaces at the start/end.
    }


    public void setDepartment(String department) throws PayrollException {
        if (department == null || department.isBlank()) {
            throw new PayrollException("Department cannot be empty.");
        }
        this.department = department.trim();
    }


    // Each child class provides its own employment type and salary details.
    public abstract String getEmploymentType();
    public abstract String getPayDetails();


    // Common display method, so we do not repeat employee details in every subclass.
    public void displayDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Name        : " + name);
        System.out.println("Department  : " + department);
        System.out.println("Type        : " + getEmploymentType());
        System.out.println("Pay details : " + getPayDetails());
        System.out.printf("Monthly pay : ₹%.2f%n", calculatePay()); // Calls the subclass pay formula.
    }
}
