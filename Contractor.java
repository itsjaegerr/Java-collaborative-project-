// Contractor pay is based on how many projects were completed.
public class Contractor extends Employee {
    private double feePerProject;
    private int completedProjects;


    public Contractor(int id, String name, String department,
                      double feePerProject, int completedProjects)
            throws PayrollException {
        super(id, name, department);
        setFeePerProject(feePerProject);
        setCompletedProjects(completedProjects);
    }


    public void setFeePerProject(double fee) throws PayrollException {
        if (!Double.isFinite(fee) || fee < 0) {
            throw new PayrollException("Project fee must be a valid non-negative amount.");
        }
        feePerProject = fee;
    }


    public void setCompletedProjects(int count) throws PayrollException {
        if (count < 0) {
            throw new PayrollException("Project count cannot be negative.");
        }
        completedProjects = count;
    }

    public double getFeePerProject() {
        return feePerProject;
    }

    public int getCompletedProjects() {
        return completedProjects;
    }


    // Contractor formula: fee for one project multiplied by completed projects.
    @Override
    public double calculatePay() {
        return feePerProject * completedProjects;
    }

    @Override
    public String getEmploymentType() {
        return "Contractor";
    }

    @Override
    public String getPayDetails() {
        return completedProjects + " projects × ₹" + String.format("%.2f", feePerProject);
    }
}
