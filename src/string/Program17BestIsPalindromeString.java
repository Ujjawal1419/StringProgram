package string;

import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Scanner;
import java.util.Set;

public class Program17BestIsPalindromeString {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String : "); // madam noon abba  level
        String s=sc.nextLine();
        printAllSubstring(s);
    }
    public static void  printAllSubstring(String s){
        Set<String> unique=new LinkedHashSet<>();
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                String sub= s.substring(i,j+1);
                if(isPalindrome(sub))
                unique.add(sub);
            }
        }
        System.out.println("Palindrome substrings: ");
        for(String x:unique)
            System.out.println(x);
    }
    public static boolean isPalindrome(String s){
        s=s.toUpperCase();   // case-insensitive

        int start=0, end=s.length()-1;

        while(start<end){
            if(s.charAt(start)!=s.charAt(end))
                return false;
            start++;
            end--;
        }
        return true;
    }
}
