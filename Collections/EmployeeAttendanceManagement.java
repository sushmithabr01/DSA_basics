import java.util.LinkedList;
import java.util.Scanner;
public class EmployeeAttendanceManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> employees = new LinkedList<>();
        int choice;
        do {
            System.out.println("\n===== EMPLOYEE ATTENDANCE MANAGEMENT =====");
            System.out.println("1. Employee Check In");
            System.out.println("2. Employee Check Out");
            System.out.println("3. Display Present Employees");
            System.out.println("4. Search Employee");
            System.out.println("5. Total Employees Present");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int checkInId = sc.nextInt();
                    if (!employees.contains(checkInId)) {
                        employees.add(checkInId);
                        System.out.println("Employee checked in successfully!");
                    } else {
                        System.out.println("Employee is already present!");
                    }
                    break;
                case 2:
                    System.out.print("Enter Employee ID: ");
                    int checkOutId = sc.nextInt();
                    if (employees.remove(Integer.valueOf(checkOutId))) {
                        System.out.println("Employee checked out successfully!");
                    } else {
                        System.out.println("Employee not found!");
                    }
                case 3:
                    if (employees.isEmpty()) {
                        System.out.println("No employees are currently present.");
                    } else {
                        System.out.println("\nCurrently Present Employees:");
                        for (int id : employees) {
                            System.out.println("Employee ID: " + id);
                        }
                    }
                    break;
                case 4:
                    System.out.print("Enter Employee ID to search: ");
                    int searchId = sc.nextInt();
                    if (employees.contains(searchId)) {
                        System.out.println("Employee " + searchId + " is present.");
                    } else {
                        System.out.println("Employee " + searchId + " is not present.");
                    }
                    break;
                case 5:
                    System.out.println("Total Employees Present: " + employees.size());
                    break;
                case 6:
                    System.out.println("Exiting Attendance Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 6);
        sc.close();
    }
}
