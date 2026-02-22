package string;

import java.util.Scanner;

public class Program32MaxFrequencyCharacter {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String: ");
        String s=sc.nextLine();
        char c=getMaxFrequencyCharacter(s);
        System.out.println("Max freq character is: "+c);
    }
    public static char getMaxFrequencyCharacter(String s) {
        int[] freq=new int[26];
        s =  s.toLowerCase();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>= 'a' && ch<= 'z'){
                freq[ch-'a']++;
            }
        }
        char c=' ';   int max=0;
        for(int i=0;i<26;i++){
            if(freq[i]>=max){
                max=freq[i];
                c=(char)(i+'a');

            }
        }
        return c;
    }
}
