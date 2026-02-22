/**WAJP to print the sum of below series:
 𝟏*1∗𝟐+𝟐*𝟐∗𝟑+𝟑*3∗𝟒……𝒖𝒑𝒕𝒐 𝟏𝟎0�*/
package whilePartTwo;

import java.util.Scanner;

public class Program12SumOfSeries {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number which you want to the sum: ");
        int n=sc.nextInt();
        int sum=getSum(n);
        System.out.println("Sum of series Number from 1 to " + n +" is: "+sum);

    }
    public static int getSum(int n){
        int sum=0;
        int i=1;
        while(i<=n){
            sum=sum+i*i*(i+1);
            i++;
        }
        return sum;
    }

}
