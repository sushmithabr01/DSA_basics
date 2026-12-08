import java.util.Scanner;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); int n=sc.nextInt(); if(n==0){System.out.println("Empty array");return;}
        int current=sc.nextInt(),best=current;
        for(int i=1;i<n;i++){int x=sc.nextInt();current=Math.max(x,current+x);best=Math.max(best,current);}
        System.out.println("Maximum subarray sum = "+best);
    }
}
