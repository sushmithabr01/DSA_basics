import java.util.Scanner;
public class BruteForce {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); long n=sc.nextLong(),sum=0;
        for(long i=1;i<=n;i++)sum+=i;
        System.out.println("Sum = "+sum);
    }
}
