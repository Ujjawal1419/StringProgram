package string;

import java.util.Scanner;

public class Program11PalindromeLargestSubstring {
    static int count=0;
    public static void main(String[]args) {
        //  String s="cdabbadbb";
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: ");
        String s=sc.nextLine();
        String result=getLargestPalindromicSubstring(s);
        System.out.println("Result is: " + result);
    }
    public static String getLargestPalindromicSubstring(String s){
        if (s == null || s.length() == 0) {
            return "";
        }
        int maxLen=0,  start=0, end=0;
        for(int i=0;i<s.length();i++){
            int oddSize= expendAroundCentre(s,i,i);   // to get odd size palindrome
            int evenSize=expendAroundCentre(s,i,i+1);   // to get even size palindrome
            int max= oddSize>evenSize?oddSize:evenSize;
            if(max>maxLen) {
                maxLen = max;
                start = i - (max - 1) / 2;
                end = i + max / 2;
            }
        }
        return s.substring(start,end+1);
    }

    public static int expendAroundCentre(String s,int start,int end){
        while(start>=0 && end<s.length() && s.charAt(start)==s.charAt(end)){
            start--;
            end++;
        }
        return end-start-1;
    }
}
