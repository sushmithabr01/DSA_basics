import java.util.Scanner;
public class Optimized {
    static int power(int base, int exp) {
        int result = 1;
        for (int i = 0; i < exp; i++) result *= base;
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), x = Math.abs(n), digits = (x == 0 ? 1 : 0);
        for (int t = x; t > 0; t /= 10) digits++;
        int sum = 0;
        do { sum += power(x % 10, digits); x /= 10; } while (x > 0);
        System.out.println(n >= 0 && sum == n ? "Armstrong" : "Not Armstrong");
    }
}
