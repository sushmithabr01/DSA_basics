import java.util.Scanner;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); long n=sc.nextLong();
        System.out.println(n>0&&(n&(n-1))==0?"Power of 2":"Not a power of 2");
    }
}
