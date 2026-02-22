package string;

import java.util.Scanner;

public class Program27SortCharacterFirstUpperCaseThenLowerCase {
    public static void main(String[] args){
//        String s="dEaBddeAa";
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: ");

        String s=sc.nextLine();
        String result= sortCharacter(s);
        System.out.println("Sorted character are: "+result);
    }
    public static String  sortCharacter(String s){
        int [] freq= new int[128];
       for(int i=0;i<s.length();i++){
           freq[s.charAt(i)]++;
       }
       String res="";
       for(int i=0;i<128;i++){
           while(freq[i]-->0)
               res=res+(char)(i);
       }
       return res;
    }
}
