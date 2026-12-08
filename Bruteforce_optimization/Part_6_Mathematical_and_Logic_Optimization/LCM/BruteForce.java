import java.util.Scanner;
public class BruteForce {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); long a=Math.abs(sc.nextLong()),b=Math.abs(sc.nextLong());
        if(a==0||b==0){System.out.println("LCM = 0");return;}
        long candidate=Math.max(a,b);
        while(candidate%a!=0||candidate%b!=0)candidate++;
        System.out.println("LCM = "+candidate);
    }
}
