// Part-time pay depends on the number of hours worked and hourly rate.
public class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;


    public PartTimeEmployee(int id, String name, String department,
                            int hoursWorked, double hourlyRate)
            throws PayrollException {
        super(id, name, department);
        setHoursWorked(hoursWorked);
        setHourlyRate(hourlyRate);
    }


    // 744 is used as a simple upper limit for the hours in a month (31 days x 24 hours).
    public void setHoursWorked(int hours) throws PayrollException {
        if (hours < 0 || hours > 744) {
            throw new PayrollException("Hours must be between 0 and 744 per month.");
        }
        hoursWorked = hours;
    }


    public void setHourlyRate(double rate) throws PayrollException {
        if (!Double.isFinite(rate) || rate < 0) {
            throw new PayrollException("Hourly rate must be a valid non-negative amount.");
        }
        hourlyRate = rate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }


    // Overridden formula: hours worked multiplied by rate per hour.
    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }

    @Override
    public String getEmploymentType() {
        return "Part-time";
    }

    @Override
    public String getPayDetails() {
        return hoursWorked + " hours × ₹" + String.format("%.2f", hourlyRate) + "/hour";
    }
}
