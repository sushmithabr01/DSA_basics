import java.util.Scanner;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); String s=sc.nextLine(); int[] freq=new int[65536];
        for(int i=0;i<s.length();i++)freq[s.charAt(i)]++;
        for(int i=0;i<s.length();i++)if(freq[s.charAt(i)]==1){System.out.println("First non-repeating character = "+s.charAt(i));return;}
        System.out.println("No non-repeating character");
    }
}
