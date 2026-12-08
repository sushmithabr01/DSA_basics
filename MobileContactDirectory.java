import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MobileContactDirectory {

    static HashMap<String, String> contacts = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void addContact() {
        System.out.print("Enter contact name: ");
        String name = sc.nextLine();

        if (contacts.containsKey(name)) {
            System.out.println("Contact already exists!");
            return;
        }

        System.out.print("Enter mobile number: ");
        String mobile = sc.nextLine();

        contacts.put(name, mobile);

        System.out.println("Contact added successfully!");
    }

    public static void searchContact() {
        System.out.print("Enter contact name to search: ");
        String name = sc.nextLine();

        if (contacts.containsKey(name)) {
            System.out.println("Contact Name: " + name);
            System.out.println("Mobile Number: " + contacts.get(name));
        } else {
            System.out.println("Contact not found!");
        }
    }
    public static void updateContact() {
        System.out.print("Enter contact name to update: ");
        String name = sc.nextLine();

        if (contacts.containsKey(name)) {
            System.out.print("Enter new mobile number: ");
            String mobile = sc.nextLine();

            contacts.put(name, mobile);

            System.out.println("Mobile number updated successfully!");
        } else {
            System.out.println("Contact not found!");
        }
    }

    public static void deleteContact() {
        System.out.print("Enter contact name to delete: ");
        String name = sc.nextLine();

        if (contacts.containsKey(name)) {
            contacts.remove(name);
            System.out.println("Contact deleted successfully!");
        } else {
            System.out.println("Contact not found!");
        }
    }

    public static void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Contact directory is empty!");
            return;
        }

        System.out.println("\n====== CONTACT DIRECTORY ======");

        System.out.printf("%-20s %-15s%n", "Contact Name", "Mobile Number");
        System.out.println("------------------------------------------");

        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            System.out.printf("%-20s %-15s%n",
                    entry.getKey(), entry.getValue());
        }
    }

    public static void checkContact() {
        System.out.print("Enter contact name to check: ");
        String name = sc.nextLine();

        if (contacts.containsKey(name)) {
            System.out.println("Contact exists in the directory!");
        } else {
            System.out.println("Contact does not exist!");
        }
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== MOBILE CONTACT DIRECTORY =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Update Mobile Number");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display All Contacts");
            System.out.println("6. Check Contact Exists");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addContact();
                    break;

                case 2:
                    searchContact();
                    break;

                case 3:
                    updateContact();
                    break;

                case 4:
                    deleteContact();
                    break;

                case 5:
                    displayContacts();
                    break;

                case 6:
                    checkContact();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
