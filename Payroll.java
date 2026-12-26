
import java.time.LocalDate;

public class Payroll {

    private int payrollId;
    private Employee employee;
    private LocalDate generatedDate;

    private static int nextPayrollId = 1;

    public Payroll(Employee employee) {
        this.payrollId = nextPayrollId++;
        this.employee = employee;
        this.generatedDate = LocalDate.now();
    }

    public double calculateGrossSalary() {
        return employee.getBasicSalary() + employee.getAllowance();
    }

    public double calculateNetSalary() {
        return calculateGrossSalary() - employee.getDeduction();
    }

    public void displayPayslip() {

        System.out.println("\n========== EMPLOYEE PAYSLIP ==========");
        System.out.println("Payroll ID: " + payrollId);
        System.out.println("Employee ID: " + employee.getEmployeeId());
        System.out.println("Employee Name: " + employee.getEmployeeName());
        System.out.println("Department: " + employee.getDepartment());

        System.out.println("--------------------------------------");
        System.out.println("Basic Salary: Rs. " + employee.getBasicSalary());
        System.out.println("Allowance: Rs. " + employee.getAllowance());
        System.out.println("Gross Salary: Rs. " + calculateGrossSalary());
        System.out.println("Deduction: Rs. " + employee.getDeduction());

        System.out.println("--------------------------------------");
        System.out.println("Net Salary: Rs. " + calculateNetSalary());
        System.out.println("Generated Date: " + generatedDate);
        System.out.println("======================================");
    }
}
