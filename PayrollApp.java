
import java.util.ArrayList;
import java.util.Scanner;

public class PayrollApp {

    static ArrayList<Employee> employees = new ArrayList<>();
    static ArrayList<Payroll> payrolls = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Employee e : employees) {
            if (e.getEmployeeId() == id) {
                System.out.println("Employee ID already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basic = Double.parseDouble(sc.nextLine());

        System.out.print("Enter Allowance: ");
        double allowance = Double.parseDouble(sc.nextLine());

        System.out.print("Enter Deduction: ");
        double deduction = Double.parseDouble(sc.nextLine());

        if (basic < 0 || allowance < 0 || deduction < 0
                || deduction > basic + allowance) {
            System.out.println("Invalid salary details!");
            return;
        }

        Employee employee = new Employee(
            id, name, department, basic, allowance, deduction
        );

        employees.add(employee);

        System.out.println("Employee added successfully!");
    }

    static void viewEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        for (Employee e : employees) {
            e.displayEmployeeDetails();
        }
    }

    static void searchEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Employee e : employees) {
            if (e.getEmployeeId() == id) {
                e.displayEmployeeDetails();
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    static void generatePayroll() {

        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Employee e : employees) {
            if (e.getEmployeeId() == id) {

                System.out.print("Enter Payroll Month: ");
                String month = sc.nextLine();

                Payroll p = new Payroll(
                    payrolls.size() + 1, e, month
                );

                payrolls.add(p);
                p.generatePayslip();

                return;
            }
        }

        System.out.println("Employee not found!");
    }

    static void viewPayrollHistory() {

        if (payrolls.isEmpty()) {
            System.out.println("No payroll records found!");
            return;
        }

        for (Payroll p : payrolls) {
            System.out.println(
                "Payroll ID: " + p.getPayrollId()
                + " | Month: " + p.getMonth()
                + " | Net Salary: Rs." + p.getNetSalary()
            );
        }
    }

    static void updateEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Employee e : employees) {
            if (e.getEmployeeId() == id) {
                System.out.println(
                    "Employee found. Please use the employee "
                    + "registration form to update details."
                );
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    static void deleteEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Employee e : employees) {
            if (e.getEmployeeId() == id) {
                employees.remove(e);
                System.out.println("Employee deleted!");
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n================================");
            System.out.println(" EMPLOYEE PAYROLL MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Generate Payslip");
            System.out.println("7. View Payroll History");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1": addEmployee(); break;
                case "2": viewEmployees(); break;
                case "3": searchEmployee(); break;
                case "4": updateEmployee(); break;
                case "5": deleteEmployee(); break;
                case "6": generatePayroll(); break;
                case "7": viewPayrollHistory(); break;
                case "8":
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
