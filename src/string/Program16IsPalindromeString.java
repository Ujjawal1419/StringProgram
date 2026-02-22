package string;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;



public class Program16IsPalindromeString {
    public static void main(String[]args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String : "); // abc madam  abba noon racecar  xyz
        String s=sc.nextLine();
        boolean result= printAllSubstring(s);
         System.out.println("Palindrome exists: "+result);

    }
    public static boolean printAllSubstring(String s) {
        Set<String> unique = new LinkedHashSet<>();
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                String sub = s.substring(i, j + 1);
                if (isPalindrome(sub)) {
                    unique.add(sub);
                }
            }
        }
        // Optional: print palindromic substrings
        System.out.print("Palindrome substrings: ");
        System.out.println(unique);

        return !unique.isEmpty(); // returning boolean
    }
    public static boolean isPalindrome(String s){
        String rev="";

        for(int i=0;i<s.length();i++){
            rev= s.charAt(i)+rev;
        }
        return rev.equalsIgnoreCase(s);
    }
}
