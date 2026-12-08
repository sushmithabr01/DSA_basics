
import java.util.HashMap;
import java.util.Scanner;

public class EmployeeSalaryManagement {

    public static void main(String[] args) {

        HashMap<Integer, Employee> employees = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE SALARY MANAGEMENT =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Update Employee Salary");
            System.out.println("4. Remove Employee");
            System.out.println("5. Display Employees Earning Above 50000");
            System.out.println("6. Display All Employees");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (employees.containsKey(id)) {
                        System.out.println("Employee ID already exists!");
                        break;
                    }

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Employee Salary: ");
                    double salary = sc.nextDouble();

                    employees.put(id, new Employee(name, salary));

                    System.out.println("Employee added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Employee ID to search: ");
                    int searchId = sc.nextInt();

                    if (employees.containsKey(searchId)) {
                        Employee emp = employees.get(searchId);

                        System.out.println("Employee ID: " + searchId);
                        System.out.println("Employee Name: " + emp.name);
                        System.out.println("Employee Salary: ₹" + emp.salary);
                    } else {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    if (employees.containsKey(updateId)) {
                        System.out.print("Enter New Salary: ");
                        double newSalary = sc.nextDouble();

                        employees.get(updateId).salary = newSalary;

                        System.out.println("Salary updated successfully!");
                    } else {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID to remove: ");
                    int removeId = sc.nextInt();

                    if (employees.remove(removeId) != null) {
                        System.out.println("Employee removed successfully!");
                    } else {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 5:
                    System.out.println("\nEmployees Earning Above ₹50,000:");

                    boolean found = false;

                    for (Integer empId : employees.keySet()) {
                        Employee emp = employees.get(empId);

                        if (emp.salary > 50000) {
                            System.out.println("ID: " + empId);
                            System.out.println("Name: " + emp.name);
                            System.out.println("Salary: ₹" + emp.salary);
                            System.out.println("----------------------");

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No employees found earning above ₹50,000.");
                    }
                    break;

                case 6:
                    if (employees.isEmpty()) {
                        System.out.println("No employee records available.");
                    } else {
                        System.out.println("\nAll Employee Records:");

                        for (Integer empId : employees.keySet()) {
                            Employee emp = employees.get(empId);

                            System.out.println("ID: " + empId);
                            System.out.println("Name: " + emp.name);
                            System.out.println("Salary: ₹" + emp.salary);
                            System.out.println("----------------------");
                        }
                    }
                    break;

                case 7:
                    System.out.println("Exiting Employee Salary Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}

class Employee {

    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}
