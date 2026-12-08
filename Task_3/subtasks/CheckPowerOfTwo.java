import java.util.Scanner;

public class CheckPowerOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int value = num;

        if (value <= 0) {
            System.out.println("Not a power of 2");
        } else {
            while (value % 2 == 0) {
                value /= 2;
            }

            if (value == 1) {
                System.out.println(num + " is a power of 2");
            } else {
                System.out.println(num + " is not a power of 2");
            }
        }
        sc.close();
    }
}
// Time Complexity: O(log n)
// Auxiliary Space: O(1)
