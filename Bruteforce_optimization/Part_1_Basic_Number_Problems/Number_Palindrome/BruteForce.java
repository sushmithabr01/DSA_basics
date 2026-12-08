import java.util.Scanner;
public class BruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong(), original = n, reverse = 0;
        long x = Math.abs(n);
        while (x > 0) { reverse = reverse * 10 + x % 10; x /= 10; }
        if (n < 0) reverse = -reverse;
        System.out.println(original == reverse ? "Palindrome" : "Not Palindrome");
    }
}
