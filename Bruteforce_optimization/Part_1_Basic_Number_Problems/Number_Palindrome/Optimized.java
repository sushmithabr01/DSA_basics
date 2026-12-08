import java.util.Scanner;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long x = Math.abs(n);
        long divisor = 1;
        while (x / divisor >= 10) divisor *= 10;
        boolean palindrome = true;
        while (x > 0 && divisor > 1) {
            if (x / divisor != x % 10) { palindrome = false; break; }
            x = (x % divisor) / 10;
            divisor /= 100;
        }
        System.out.println(palindrome ? "Palindrome" : "Not Palindrome");
    }
}
