// Full-time employee pay is monthly salary plus monthly allowance.
public class FullTimeEmployee extends Employee {
    private double monthlySalary;
    private double monthlyAllowance;


    // First initialize common Employee details, then the full-time pay values.
    public FullTimeEmployee(int id, String name, String department,
                            double monthlySalary, double monthlyAllowance)
            throws PayrollException {
        super(id, name, department); // Calls the parent class constructor.
        setMonthlySalary(monthlySalary);
        setMonthlyAllowance(monthlyAllowance);
    }


    // Validate the salary so negative or invalid values are not accepted.
    public void setMonthlySalary(double salary) throws PayrollException {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new PayrollException("Monthly salary must be a valid non-negative amount.");
        }
        monthlySalary = salary;
    }


    public void setMonthlyAllowance(double allowance) throws PayrollException {
        if (!Double.isFinite(allowance) || allowance < 0) {
            throw new PayrollException("Allowance must be a valid non-negative amount.");
        }
        monthlyAllowance = allowance;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public double getMonthlyAllowance() {
        return monthlyAllowance;
    }


    // Overridden formula for full-time employees.
    @Override
    public double calculatePay() {
        return monthlySalary + monthlyAllowance;
    }

    @Override
    public String getEmploymentType() {
        return "Full-time";
    }

    @Override
    public String getPayDetails() {
        return String.format("Salary ₹%.2f + allowance ₹%.2f",
                monthlySalary, monthlyAllowance);
    }
}
