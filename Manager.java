// Manager pay includes fixed salary and a performance bonus.
public class Manager extends Employee {
    private double fixedSalary;
    private double performanceBonus;


    public Manager(int id, String name, String department,
                   double fixedSalary, double performanceBonus)
            throws PayrollException {
        super(id, name, department);
        setFixedSalary(fixedSalary);
        setPerformanceBonus(performanceBonus);
    }


    public void setFixedSalary(double salary) throws PayrollException {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new PayrollException("Fixed salary must be a valid non-negative amount.");
        }
        fixedSalary = salary;
    }


    public void setPerformanceBonus(double bonus) throws PayrollException {
        if (!Double.isFinite(bonus) || bonus < 0) {
            throw new PayrollException("Performance bonus must be a valid non-negative amount.");
        }
        performanceBonus = bonus;
    }

    public double getFixedSalary() {
        return fixedSalary;
    }

    public double getPerformanceBonus() {
        return performanceBonus;
    }


    // Manager formula: fixed monthly salary plus bonus.
    @Override
    public double calculatePay() {
        return fixedSalary + performanceBonus;
    }

    @Override
    public String getEmploymentType() {
        return "Manager";
    }

    @Override
    public String getPayDetails() {
        return String.format("Fixed salary ₹%.2f + performance bonus ₹%.2f",
                fixedSalary, performanceBonus);
    }
}
