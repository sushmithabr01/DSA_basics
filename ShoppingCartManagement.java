import java.util.ArrayList;
import java.util.Scanner;

class Product {
    private String productName;
    private double price;
    private int quantity;

    public Product(String productName, double price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public double getTotalPrice() {
        return price * quantity;
    }
    public void displayProduct() {
        System.out.printf("%-15s %-10.2f %-10d %-10.2f%n",
                productName, price, quantity, getTotalPrice());
    }
}

public class ShoppingCartManagement {

    static ArrayList<Product> cart = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void addProduct() {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();

        System.out.print("Enter product price: ");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        if (price <= 0 || quantity <= 0) {
            System.out.println("Price and quantity must be greater than zero!");
            return;
        }

        cart.add(new Product(name, price, quantity));
        System.out.println("Product added successfully!");
    }
    public static void removeProduct() {
        System.out.print("Enter product name to remove: ");
        String name = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < cart.size(); i++) {
            if (cart.get(i).getProductName().equalsIgnoreCase(name)) {
                cart.remove(i);
                found = true;
                System.out.println("Product removed successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Product not found!");
        }
    }

    public static void updateQuantity() {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();
        boolean found = false;
        for (Product p : cart) {
            if (p.getProductName().equalsIgnoreCase(name)) {
                System.out.print("Enter new quantity: ");
                int quantity = sc.nextInt();
                sc.nextLine();

                if (quantity <= 0) {
                    System.out.println("Quantity must be greater than zero!");
                    return;
                }
                p.setQuantity(quantity);
                found = true;
                System.out.println("Quantity updated successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Product not found!");
        }
    }

    public static void calculateTotal() {
        double total = 0;

        for (Product p : cart) {
            total += p.getTotalPrice();
        }

        System.out.printf("Total Cart Amount: Rs. %.2f%n", total);
    }

    public static void displayCart() {
        if (cart.isEmpty()) {
            System.out.println("Shopping cart is empty!");
            return;
        }

        System.out.println("\n========== SHOPPING CART ==========");
        System.out.printf("%-15s %-10s %-10s %-10s%n",
                "Product", "Price", "Quantity", "Total");
        System.out.println("-----------------------------------------------");
        for (Product p : cart) {
            p.displayProduct();
        }

        System.out.println("-----------------------------------------------");

        calculateTotal();
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== SHOPPING CART MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Product Quantity");
            System.out.println("4. Calculate Total Amount");
            System.out.println("5. Display Shopping Cart");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addProduct();
                    break;

                case 2:
                    removeProduct();
                    break;

                case 3:
                    updateQuantity();
                    break;

                case 4:
                    calculateTotal();
                    break;

                case 5:
                    displayCart();
                    break;

                case 6:
                    System.out.println("Thank you for shopping!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}

