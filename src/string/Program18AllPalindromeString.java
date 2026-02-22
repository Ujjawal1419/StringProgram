package string;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Program18AllPalindromeString {
    public static void main(String[]args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: ");    //madam   level  radar civic noon
        String s=sc.nextLine();
        PalindromeSubstring(s);

    }
    public  static void PalindromeSubstring(String s){
        Set<String> unique= new LinkedHashSet<>();
        for(int i=0;i<s.length();i++){
            // Even length palindrome
            expendAroundCentre(s,i,i+1,unique);
            // odd length palindrome
            expendAroundCentre(s,i,i,unique);
        }
        System.out.println("Palindrome substring are: ");
        for(String p:unique)
            System.out.println(p);
    }

    public static void expendAroundCentre(String s,int start,int end, Set<String> unique){
      while(start>=0 && end<s.length() && s.charAt(start)==s.charAt(end)){

          // end +1 because substring end index is exclusive
          unique.add(s.substring(start,end+1));
          start--; end++;
      }
    }
}
