import java.util.Scanner;
public class BruteForce {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); long n=sc.nextLong(); boolean power=n>0;
        while(n>1){if(n%2!=0){power=false;break;}n/=2;}
        System.out.println(power?"Power of 2":"Not a power of 2");
    }
}
