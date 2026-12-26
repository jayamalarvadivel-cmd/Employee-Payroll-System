

import java.util.Scanner;

class Employee {
    int id;
    String name;
    String department;
    double basicSalary;
    double allowance;
    double deduction;

    Employee(int id, String name, String department,
             double basicSalary, double allowance,
             double deduction) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.basicSalary = basicSalary;
        this.allowance = allowance;
        this.deduction = deduction;
    }

    double calculateSalary() {
        return basicSalary + allowance - deduction;
    }

    void display() {
        System.out.println("\nEmployee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Basic Salary: Rs." + basicSalary);
        System.out.println("Allowance: Rs." + allowance);
        System.out.println("Deduction: Rs." + deduction);
        System.out.println("Net Salary: Rs." + calculateSalary());
    }
}

public class PayrollApp {

    static Employee[] employees = new Employee[100];
    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    static void addEmployee() {
        if (count >= employees.length) {
            System.out.println("Employee limit reached!");
            return;
        }

        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < count; i++) {
            if (employees[i].id == id) {
                System.out.println("Employee ID already exists!");
                return;
            }
        }

        System.out.print("Enter Employee Name: ");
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

        employees[count++] = new Employee(
            id, name, department, basic, allowance, deduction
        );

        System.out.println("Employee added successfully!");
    }

    static void viewEmployees() {
        if (count == 0) {
            System.out.println("No employees found!");
            return;
        }

        System.out.println("\n===== EMPLOYEE DETAILS =====");

        for (int i = 0; i < count; i++) {
            employees[i].display();
        }
    }

    static void searchEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < count; i++) {
            if (employees[i].id == id) {
                employees[i].display();
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    static void updateEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < count; i++) {
            if (employees[i].id == id) {

                System.out.print("Enter New Name: ");
                employees[i].name = sc.nextLine();

                System.out.print("Enter New Department: ");
                employees[i].department = sc.nextLine();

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

                employees[i].basicSalary = basic;
                employees[i].allowance = allowance;
                employees[i].deduction = deduction;

                System.out.println("Employee updated successfully!");
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    static void deleteEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < count; i++) {
            if (employees[i].id == id) {
                for (int j = i; j < count - 1; j++) {
                    employees[j] = employees[j + 1];
                }

                employees[--count] = null;
                System.out.println("Employee deleted successfully!");
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    static void generatePayslip() {
        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < count; i++) {
            if (employees[i].id == id) {
                System.out.println("\n====== EMPLOYEE PAYSLIP ======");
                employees[i].display();
                System.out.println("==============================");
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n================================");
            System.out.println(" EMPLOYEE PAYROLL MANAGEMENT ");
            System.out.println("================================");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Generate Payslip");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    addEmployee();
                    break;
                case "2":
                    viewEmployees();
                    break;
                case "3":
                    searchEmployee();
                    break;
                case "4":
                    updateEmployee();
                    break;
                case "5":
                    deleteEmployee();
                    break;
                case "6":
                    generatePayslip();
                    break;
                case "7":
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
