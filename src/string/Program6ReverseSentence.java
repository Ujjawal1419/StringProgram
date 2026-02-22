package string;

import java.util.Scanner;

public class Program6ReverseSentence {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: ");
        String s=sc.nextLine();
        String result=reverse(s);
        System.out.print("The Reverse Sentence is: "+result);


    }
    public static String reverse(String s){
        String rev="";
        for(int i=0;i<s.length();i++){
            rev=s.charAt(i)+rev;
        }
        return rev;
    }
}
