package string;

import java.util.Scanner;

public class Program26SortCharacterUpperCaseAndLowerCase {
    public static void main(String[] args){
//        String s="dEaBddeAa";
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: ");

        String s=sc.nextLine();
        String result= sortCharacter(s);
        System.out.println("Sorted character are: "+result);
    }
    public static String  sortCharacter(String s){
        int [] freqUpper= new int[26];
        int [] freqLower= new int [26];
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
          if(c>='A' && c<='Z')
              freqUpper[c-65]++;
          else
              freqLower[c-97]++;
        }
        String res="";
        for(int i=0;i<26;i++){
            while(freqUpper[i]>0) {
                res = res + (char) (i + 65);
                freqUpper[i]--;
            }
        }
        for(int i=0;i<26;i++) {
            while (freqLower[i] > 0) {
                res = res + (char) (i + 97);
                freqLower[i]--;
            }
        }
        return res;
    }
}
