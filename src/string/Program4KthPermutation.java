package string;

import java.util.Scanner;

public class Program4KthPermutation {
    static int  count=0;
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: ");
        String s=sc.nextLine();
        System.out.print("Enter K: ");
        int k=sc.nextInt();
        permutation(s,k);
        System.out.println("Total Permutation is: "+count);

    }
    public static void permutation(String s,int k){
        printPermutation("",k,s);
    }
    public static void printPermutation(String prefix,int k,String remaining){
        if(remaining.length()==0){
            count++;
            if(count==k){
                System.out.println(prefix);
                return;
            }
        }
        for(int i=0;i<remaining.length();i++){
            char c=remaining.charAt(i);
            String left=remaining.substring(0,i)+remaining.substring(i+1);
            printPermutation(prefix+c,k,left);
        }
    }
}
