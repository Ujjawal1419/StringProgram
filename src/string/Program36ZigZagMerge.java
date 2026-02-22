package string;

import java.util.Scanner;

public class Program36ZigZagMerge {
    public static void main(String[] args){
      Scanner sc=  new Scanner(System.in);
      System.out.print("Enter the First String: "); // abdc
      String s1= sc.nextLine();
      System.out.print("Enter the Second String: ");// xyz    the output is axbydzc
      String s2=sc.nextLine();
      String result=zigZagMerge(s1,s2);
      System.out.println(result);
    }
    public static String zigZagMerge(String s1, String s2){
       int i=0;   String res="";
       while(i< s1.length() && i<s2.length()){
           res=res+s1.charAt(i)+s2.charAt(i);
           i++;
       }
         res=res+s1.substring(i)+s2.substring(i);
       return res;
    }
}
