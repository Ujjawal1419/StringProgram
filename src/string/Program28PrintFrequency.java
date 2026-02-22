package string;

import java.util.Scanner;

public class Program28PrintFrequency {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: ");
        String s= sc.nextLine();
        printFrequency(s);
    }
    public static  void printFrequency(String s){
        if(s==null  || s.length()==0)
            return;
        s=s.toLowerCase();
        int[] freq= new int[26];
        for(int i=0;i<s.length();i++){
            char x=s.charAt(i);
            if(x>97 && x<=122)
                freq[s.charAt(i)-'a']++;
        }
        for(int i=0;i<26;i++){
            if(freq[i]>0)
                System.out.println((char)(i+97)+"is: "+freq[i]+" times");
        }
    }
}
