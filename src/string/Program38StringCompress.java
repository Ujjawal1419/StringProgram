package string;

import java.util.Scanner;

public class Program38StringCompress {
    public static void main(String[] args){
        Scanner sc=  new Scanner(System.in);
        System.out.print("Enter the  String: ");  // i/p BBBCCAADDDD    o/p B3C2A2D4
        String s= sc.nextLine();
        String result=compress(s);
        System.out.println("Compress String is: "+result);
    }
    public static String compress(String s){
        if(s==null || s.length()==0)
            return s;
        else if (s.length()==1)
            return s+1;
        int count=1;
        String res="";
        for(int i=1;i<s.length();i++){
            if(s.charAt(i-1)==s.charAt(i))
                count++;
            else{
                res=res+s.charAt(i-1)+count;
                count=1;
            }
        }
        return res+s.charAt(s.length()-1)+count;
    }
}
