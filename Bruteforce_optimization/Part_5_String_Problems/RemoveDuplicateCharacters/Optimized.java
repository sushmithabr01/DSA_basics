import java.util.Scanner;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); String s=sc.nextLine(); boolean[] seen=new boolean[65536]; StringBuilder result=new StringBuilder();
        for(int i=0;i<s.length();i++){char c=s.charAt(i);if(!seen[c]){seen[c]=true;result.append(c);}}
        System.out.println(result);
    }
}
