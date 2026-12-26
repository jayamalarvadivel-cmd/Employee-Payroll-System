
public class Employee {

    private int employeeId;
    private String employeeName;
    private String department;
    private double basicSalary;
    private double allowance;
    private double deduction;

    public Employee(int employeeId, String employeeName,
                    String department, double basicSalary,
                    double allowance, double deduction) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.basicSalary = basicSalary;
        this.allowance = allowance;
        this.deduction = deduction;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double getAllowance() {
        return allowance;
    }

    public double getDeduction() {
        return deduction;
    }

    public void setEmployeeName(String name) {
        this.employeeName = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setBasicSalary(double salary) {
        this.basicSalary = salary;
    }

    public void setAllowance(double allowance) {
        this.allowance = allowance;
    }

    public void setDeduction(double deduction) {
        this.deduction = deduction;
    }

    public double calculateNetSalary() {
        return basicSalary + allowance - deduction;
    }

    public void displayEmployeeDetails() {

        System.out.println("\n===== EMPLOYEE DETAILS =====");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Basic Salary: Rs." + basicSalary);
        System.out.println("Allowance: Rs." + allowance);
        System.out.println("Deduction: Rs." + deduction);
        System.out.println("Net Salary: Rs." + calculateNetSalary());
        System.out.println("============================");
    }
}
