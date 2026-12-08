import java.util.Scanner;
public class Optimized {
    static long gcd(long a,long b){while(b!=0){long t=a%b;a=b;b=t;}return a;}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); long a=Math.abs(sc.nextLong()),b=Math.abs(sc.nextLong());
        long lcm=(a==0||b==0)?0:(a/gcd(a,b))*b;
        System.out.println("LCM = "+lcm);
    }
}
