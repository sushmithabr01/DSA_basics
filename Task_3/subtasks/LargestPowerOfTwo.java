import java.util.Scanner;

public class LargestPowerOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive N: ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("Enter a number greater than 0.");
        } else {
            int power = 1;
            while (power <= n / 2) {
                power *= 2;
            }
            System.out.println("Largest power of 2 <= N: " + power);
        }
        sc.close();
    }
}
// Time Complexity: O(log n)
// Auxiliary Space: O(1)
