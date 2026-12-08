import java.util.Scanner;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = Math.abs(sc.nextLong());
        int max = 0;
        do { max = Math.max(max, (int)(n % 10)); n /= 10; } while (n > 0);
        System.out.println("Largest digit = " + max);
    }
}
