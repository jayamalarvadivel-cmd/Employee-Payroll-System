
import java.util.ArrayList;
import java.util.Scanner;

public class PayrollApp {

    private static ArrayList<Employee> employees = new ArrayList<>();
    private static ArrayList<Payroll> payrolls = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE PAYROLL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Generate Payslip");
            System.out.println("7. View Payroll History");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    searchEmployee();
                    break;
                case 4:
                    updateEmployee();
                    break;
                case 5:
                    deleteEmployee();
                    break;
                case 6:
                    generatePayslip();
                    break;
                case 7:
                    viewPayrollHistory();
                    break;
                case 8:
                    System.out.println("Thank you for using the Payroll System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 8);

        sc.close();
    }

    // Add Employee
    private static void addEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findEmployee(id) != null) {
            System.out.println("Employee ID already exists!");
            return;
        }

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basicSalary = sc.nextDouble();

        System.out.print("Enter Allowance: ");
        double allowance = sc.nextDouble();

        System.out.print("Enter Deduction: ");
        double deduction = sc.nextDouble();

        if (basicSalary < 0 || allowance < 0 || deduction < 0
                || deduction > basicSalary + allowance) {
            System.out.println("Invalid salary details!");
            return;
        }

        Employee emp = new Employee(
                id, name, department,
                basicSalary, allowance, deduction
        );

        employees.add(emp);

        System.out.println("Employee added successfully!");
    }

    // View All Employees
    private static void viewEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee emp : employees) {
            emp.displayEmployeeDetails();
        }
    }

    // Search Employee
    private static void searchEmployee() {

        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();

        Employee emp = findEmployee(id);

        if (emp != null) {
            emp.displayEmployeeDetails();
        } else {
            System.out.println("Employee not found!");
        }
    }

    // Update Employee
    private static void updateEmployee() {

        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Employee emp = findEmployee(id);

        if (emp == null) {
            System.out.println("Employee not found!");
            return;
        }

        System.out.print("Enter New Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Department: ");
        String department = sc.nextLine();

        System.out.print("Enter New Basic Salary: ");
        double basicSalary = sc.nextDouble();

        System.out.print("Enter New Allowance: ");
        double allowance = sc.nextDouble();

        System.out.print("Enter New Deduction: ");
        double deduction = sc.nextDouble();

        if (basicSalary < 0 || allowance < 0 || deduction < 0
                || deduction > basicSalary + allowance) {
            System.out.println("Invalid salary details. Update cancelled.");
            return;
        }

        emp.setEmployeeName(name);
        emp.setDepartment(department);
        emp.setBasicSalary(basicSalary);
        emp.setAllowance(allowance);
        emp.setDeduction(deduction);

        System.out.println("Employee updated successfully!");
    }

    // Delete Employee
    private static void deleteEmployee() {

        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();

        Employee emp = findEmployee(id);

        if (emp != null) {
            employees.remove(emp);
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    // Generate Payslip
    private static void generatePayslip() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Employee emp = findEmployee(id);

        if (emp == null) {
            System.out.println("Employee not found!");
            return;
        }

        Payroll payroll = new Payroll(emp);
        payrolls.add(payroll);

        payroll.displayPayslip();
    }

    // View Payroll History
    private static void viewPayrollHistory() {

        if (payrolls.isEmpty()) {
            System.out.println("No payroll records found.");
            return;
        }

        for (Payroll payroll : payrolls) {
            payroll.displayPayslip();
        }
    }

    // Find Employee by ID
    private static Employee findEmployee(int id) {

        for (Employee emp : employees) {
            if (emp.getEmployeeId() == id) {
                return emp;
            }
        }

        return null;
    }
}
