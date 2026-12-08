import java.util.Scanner;
public class BruteForce {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); String s=sc.nextLine(); String result="";
        for(int i=0;i<s.length();i++){boolean exists=false;for(int j=0;j<result.length();j++)if(s.charAt(i)==result.charAt(j)){exists=true;break;}if(!exists)result+=s.charAt(i);}
        System.out.println(result);
    }
}
