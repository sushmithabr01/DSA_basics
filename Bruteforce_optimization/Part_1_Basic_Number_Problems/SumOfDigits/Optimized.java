import java.util.Scanner;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = Math.abs(sc.nextLong());
        int sum = 0;
        while (n > 0) { sum += n % 10; n /= 10; }
        System.out.println("Sum = " + sum);
    }
}
