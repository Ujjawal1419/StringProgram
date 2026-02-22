package string;

import java.util.Scanner;

public class Program29RemoveDuplicates {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: ");
        String s= sc.nextLine();
        String uniq=removeDuplicate(s);
        System.out.println("After Remove String: "+uniq);
    }
    public static String removeDuplicate(String s){
        int[] freq= new int[128];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)]++;
        }
        String res="";
        for(int i=0;i<128;i++){
            if(freq[i]>0)
                res=res+(char)i;
        }
        return res;
    }
}
