package string;

import java.util.Scanner;

public class Program42Decode3 {
    public static void main(String[] args){
        Scanner sc=  new Scanner(System.in);
        System.out.print("Enter the String: ");  //   i/p 3B2C2A4D   o/p BBBCCAADDDD
        String s= sc.nextLine();
        String result=decode(s);
        System.out.println("Decode String is: "+result);
    }
    public static String decode(String s){
        if(s==null || s.length()==0)
            return s;
        if(s.length()%2!=0)
            return "Invalid String";
        String res="";
        for(int i=0;i<s.length();i+=2){
            int count=s.charAt(i)-48;
            char c=s.charAt(i+1);
            for(int j=1;j<=count;j++)
            res=res+c;
        }
        return res;
    }
}
