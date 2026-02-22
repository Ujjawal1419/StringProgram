package string;

import java.util.Scanner;

public class Program21WordCountSplitWithOutSpace {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter th String: "); // java      is      a programing           language
        String s= sc.nextLine();
        String[] str=s.split("\s+");
        System.out.println("Size is: "+str.length);
        for(String p:str)
            System.out.println(p);
    }
}
