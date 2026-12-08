import java.util.Scanner;

public class DivideByFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int num = sc.nextInt();
        int count = 0;

        while (num > 0) {
            num /= 5;
            count++;
        }

        System.out.println("Number of divisions: " + count);
        sc.close();
    }
}
// Time Complexity: O(log n)
// Auxiliary Space: O(1)
