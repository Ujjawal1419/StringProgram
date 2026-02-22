package string;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Program15PrintAllSubStringUnique {
    static int count=0;
    public static void main(String[]args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: "); // abc,aaa,abcd,abgr, kuchh bhi ole skata hai
        String s=sc.nextLine();
        printAllSubstring(s);
    }
    public static void  printAllSubstring(String s){
        Set<String> unique=new LinkedHashSet<>();
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                String sub= s.substring(i,j+1);
                unique.add(sub);
            }
        }
        for(String x:unique)
            System.out.println(x);
    }
}
