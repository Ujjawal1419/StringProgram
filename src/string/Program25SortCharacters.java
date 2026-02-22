package string;

import java.util.Scanner;

public class Program25SortCharacters {
    public static void main(String[] args){
//        String s="bdeabae";
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: ");

        String s=sc.nextLine();
        String result= sortCharacter(s);
        System.out.println("Sorted character are: "+result);
    }
    public static String  sortCharacter(String s){
        int [] freq= new int[26];
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            freq[c-97]++;
        }
        String res="";
        for(int i=0;i<freq.length;i++){
            while(freq[i]>0){
                res=res+(char)(i+97);
                freq[i]--;
            }
        }
        return res;
    }
}
