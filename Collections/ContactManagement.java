
import java.util.LinkedHashSet;
import java.util.Scanner;

public class ContactManagement {

    public static void main(String[] args) {

        LinkedHashSet<String> contacts = new LinkedHashSet<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== CONTACT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Remove Contact");
            System.out.println("4. Display All Contacts");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter contact name: ");
                    String name = sc.nextLine();

                    if (contacts.add(name)) {
                        System.out.println("Contact added successfully!");
                    } else {
                        System.out.println("Contact already exists!");
                    }
                    break;

                case 2:
                    System.out.print("Enter contact name to search: ");
                    String searchName = sc.nextLine();

                    if (contacts.contains(searchName)) {
                        System.out.println("Contact found: " + searchName);
                    } else {
                        System.out.println("Contact not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter contact name to remove: ");
                    String removeName = sc.nextLine();

                    if (contacts.remove(removeName)) {
                        System.out.println("Contact removed successfully!");
                    } else {
                        System.out.println("Contact not found!");
                    }
                    break;

                case 4:
                    if (contacts.isEmpty()) {
                        System.out.println("No contacts available.");
                    } else {
                        System.out.println("\nContacts in Insertion Order:");

                        for (String contact : contacts) {
                            System.out.println(contact);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Contact Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
