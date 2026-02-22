/**WAJP to print the sum of below series:
 1/2+1/4+1/6+1/8…+…𝒖𝒑𝒕𝒐 𝟏𝟎0�*/
package whilePartTwo;

import java.util.Scanner;

public class Program14SumOfSeriesOfEvenNumber {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number which you want to the sum: ");
        int n=sc.nextInt();
        double result= getSumSeries(n);
        System.out.print("Sum of series Number from 1 to " + n +" is: "+result);
    }
    public static double getSumSeries(int n){
        double sum=0;
        int i=1;
        while(i<=n){
            if(i%2==0)
            sum=sum+(1.0/i);
            i++;
        }
        return sum;
    }
}
