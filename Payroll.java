
import java.time.LocalDate;

public class Payroll {

    private int payrollId;
    private Employee employee;
    private String month;
    private double netSalary;
    private LocalDate generatedDate;

    public Payroll(int payrollId, Employee employee, String month) {

        this.payrollId = payrollId;
        this.employee = employee;
        this.month = month;
        this.netSalary = employee.calculateNetSalary();
        this.generatedDate = LocalDate.now();
    }

    public void generatePayslip() {

        System.out.println("\n================================");
        System.out.println("          PAYSLIP");
        System.out.println("================================");

        System.out.println("Payroll ID: " + payrollId);
        System.out.println("Employee ID: " + employee.getEmployeeId());
        System.out.println("Employee Name: " + employee.getEmployeeName());
        System.out.println("Department: " + employee.getDepartment());

        System.out.println("--------------------------------");
        System.out.println("Basic Salary: Rs."
                + employee.getBasicSalary());

        System.out.println("Allowance: Rs."
                + employee.getAllowance());

        System.out.println("Deduction: Rs."
                + employee.getDeduction());

        System.out.println("--------------------------------");
        System.out.println("Net Salary: Rs." + netSalary);
        System.out.println("Payroll Month: " + month);
        System.out.println("Generated Date: " + generatedDate);

        System.out.println("================================");
    }

    public int getPayrollId() {
        return payrollId;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public String getMonth() {
        return month;
    }
}
