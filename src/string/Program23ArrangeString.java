package string;

import java.util.Scanner;

public class Program23ArrangeString {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: ");   //dbAEtbe
        String s= sc.nextLine();
        String result= arrangeString(s);
        System.out.println("Arrange String is : "+result); // ABEBdbte
    }
    public static String arrangeString(String s){
        String res="";

        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c>='A' && c<='Z')
                res=c+res;
            else
                res= res+c;
        }
        return res;
    }
}
