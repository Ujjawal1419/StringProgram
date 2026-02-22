package string;

import java.util.Scanner;

public class Program14PrintAllSubstring {
    static int count=0;
    public static void main(String[]args) {
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter the String: "); //abc madam abcd noon level
    String s=sc.nextLine();
    printAllSubstring(s);
    }
    public static void  printAllSubstring(String s){
        System.out.println("Print all subString: ");
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                String sub= s.substring(i,j+1);
                System.out.println(sub);
            }
        }
    }
}
