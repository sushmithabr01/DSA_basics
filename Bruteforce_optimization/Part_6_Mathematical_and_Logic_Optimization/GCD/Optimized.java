import java.util.Scanner;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); int a=Math.abs(sc.nextInt()),b=Math.abs(sc.nextInt());
        while(b!=0){int t=a%b;a=b;b=t;}
        System.out.println("GCD = "+a);
    }
}
