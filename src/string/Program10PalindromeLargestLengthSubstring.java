package string;

import java.util.Scanner;

public class Program10PalindromeLargestLengthSubstring {
    static int count=0;
    public static void main(String[]args) {
      //  String s="cdabbadbb";
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: ");
        String s=sc.nextLine();
       int l=getLargestPalindromicSubstringLength(s);
       System.out.println("Largest Palindromic Substring Length: " + l);
    }
    public static int getLargestPalindromicSubstringLength(String s){
        int maxLen=0;
        for(int i=0;i<s.length();i++){
           int oddSize= expendAroundCentre(s,i,i);   // to get odd size palindrome
            int evenSize=expendAroundCentre(s,i,i+1);   // to get even size palindrome
            int max= oddSize>evenSize?oddSize:evenSize;
            if(max>maxLen)
                maxLen=max;
        }
        return maxLen;
    }

    public static int expendAroundCentre(String s,int start,int end){
        while(start>=0 && end<s.length() && s.charAt(start)==s.charAt(end)){
            start--;
            end++;
        }
        return end-start-1;
    }
}
