import java.util.Scanner;

public class PowersOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int power = 1;
        while (power <= n) {
            System.out.println(power);
            if (power > n / 2) {
                break; // Prevent integer overflow on the next multiplication.
            }
            power *= 2;
        }
        sc.close();
    }
}
// Time Complexity: O(log n)
// Auxiliary Space: O(1)
