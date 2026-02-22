package string;

import java.util.Scanner;

public class Program24ArrangeStringSequence {
    public static void main(String[]args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: ");   //dbAEtbe
        String s= sc.nextLine();
        String result= arrangeString(s);
        System.out.println("Arange String is : "+result); // ABEBdbte
    }
    public static String arrangeString(String s){
        String upper=""; String lower="";

        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);

            if(c>='A' && c<='Z') {
                upper = upper + c;  // uppercase-> same order
            }else if(c>='a' && c<='z') {
                lower = lower + c; // lowercase-> same order
            }
        }
        return upper+lower;
    }
}
