import java.util.Scanner;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); int n=sc.nextInt(); if(n<2){System.out.println("Need at least two elements");return;}
        int first=Integer.MIN_VALUE,second=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){int x=sc.nextInt();if(x>=first){second=first;first=x;}else if(x>second)second=x;}
        System.out.println("Maximum pair sum = "+(first+second));
    }
}
