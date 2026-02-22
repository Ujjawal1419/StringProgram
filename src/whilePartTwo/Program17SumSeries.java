/**
 * WAJP to print the sum of below series:
 *  1/1+*1*1+1/2*2*2+1/3*3*3+1/4*4*4 ……𝒖𝒑𝒕𝒐 𝟏𝟎0�*/
package whilePartTwo;

import java.util.Scanner;

public class Program17SumSeries {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number which you want to the sum: ");
        int n=sc.nextInt();
        double result= getSumSeries(n);
        System.out.print("Sum of series Number from 1 to " + n +" is: "+result);
    }
    public static double getSumSeries(int n){
        double sum=0.0;
        int i=1;
        while(i<=n){
            sum=sum+(1.0/i*i*i);
            i++;
        }
        return sum;
    }
}
