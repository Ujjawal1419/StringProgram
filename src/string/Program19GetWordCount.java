package string;

import java.util.Scanner;

public class Program19GetWordCount {
    static void main() {
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter th String: "); // java      is      a programing           language
        String s= sc.nextLine();
        int count= getWordCount(s);
        System.out.println("Total Word count is: "+count);
    }


    public static int  getWordCount(String s){
        int count=0;
        for(int i=0;i<s.length();i++){
            char c= s.charAt(i);

            if(i==0 && c!=' ' || c!=' ' && s.charAt(i-1)==' ')
                count++;
        }
        return count;
    }
}
