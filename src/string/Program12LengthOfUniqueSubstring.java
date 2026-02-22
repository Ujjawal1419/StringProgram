package string;

import java.util.Scanner;

public class Program12LengthOfUniqueSubstring {
    public static void main(String[]args){
//          String s="abcbadbceba";
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the String: "); //abcbadbceba   bcabcbb  pwwkew aaaaa   abcddefgh
        String s=sc.nextLine();
       int result= getLengthOfUniqueSubstring(s);
        System.out.println("unique Length is: "+result);
    }
    public static int getLengthOfUniqueSubstring(String s){
        int[] index=new int[128];
        for(int i=0;i<128;i++) // Arrays.fill(index,-1);
            index[i]=-1;
            int left=0, maxLen=0;
            for(int rigth=0;rigth<s.length();rigth++) {
                char c = s.charAt(rigth);
                if (index[c]>=left) {
                    left = index[c] + 1;
                }
                index[c]=rigth;
                int tempLength=rigth-left+1;

                if(tempLength>maxLen)
                    maxLen=tempLength;
            }

        return maxLen;
    }
}
