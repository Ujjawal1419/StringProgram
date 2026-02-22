/*WAJP to accept a input from user and print factorial of that number.
        i/p: 6
        o/p: 6!= 720*/
package whilePartTwo;

import java.util.Scanner;

public class Program19PrintFactorialNumber {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number which you want to the fact: ");
        int n=sc.nextInt();
        double result= getFactorial(n);
        System.out.print("Factorial of " + n +" is: "+result);
    }
    public static double getFactorial(int n){
       int fact=1;
       int i=1;
       while(i<=n){
           fact= fact*i;
           i++;
       }
       return fact;
    }
}
