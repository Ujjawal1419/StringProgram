package string;

import java.util.Scanner;

public class Program41Decode2 {
    public static void main(String[] args){
        Scanner sc=  new Scanner(System.in);
        System.out.print("Enter the String: ");  //   i/p B3C2A2D4   o/p BBBCCAADDDD
        String s= sc.nextLine();
        String result=decode(s);
        System.out.println("Decode String is: "+result);
    }
    public static String decode(String s){
        if(s==null || s.length()==0)
            return s;
        String res="";
        for(int i=0;i<s.length();i+=2){
            char c=s.charAt(i);
            int count=s.charAt(i+1)-48;
            for(int j=1;j<=count;j++)
            res=res+c;
        }
        return res;
    }
}
