package string;

import java.util.Scanner;

public class Program13LargestUniqueSubstring {

    public static void main(String[]args){
//          String s="abcbadbceba";
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the String: ");  //pwwkew bbbbb abcabcbb dvdf abcddefgh defgh
        String s=sc.nextLine();
        String result= getLargestOfUniqueSubstring(s);
        System.out.println("unique Largest is: "+result);
    }
    public static String getLargestOfUniqueSubstring(String s){
        int[] index=new int[128];
        for(int i=0;i<128;i++) { // Arrays.fill(index,-1);
            index[i] = -1;
        }
        int left=0, maxLen=0, start=0;
        for(int rigth=0;rigth<s.length();rigth++) {
            char c = s.charAt(rigth);
            if (index[c]>=left) {
                left = index[c] + 1;
            }
            index[c]=rigth;
            int tempLength=rigth-left+1;

            if(tempLength>maxLen) {
                maxLen = tempLength;
                start = left;
            }
        }

        return s.substring(start,start+maxLen);
    }
}
