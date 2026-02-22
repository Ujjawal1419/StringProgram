package string;

import java.util.Scanner;

public class Program43Decode4 {
    public static void main(String[] args){
        Scanner sc=  new Scanner(System.in);
        System.out.print("Enter the String: ");  //   i/p B3C2A12D4   o/p BBBCCAAAAAAAAAAADDDD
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
            int count=0, num=0;
            for(int j=i+1;j<=s.length() &&s.charAt(j)>=48 && s.charAt(j)<57;j++) {
                count++;
                num = 10 * num + s.charAt(j) - 48;
            }
            res=res+(c+"").repeat(num);
            i+=count;
        }
        return res;
    }
}
