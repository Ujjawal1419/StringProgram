/**
 * WAJP to print sum of all Odd numbers
 from 1 to 100.
 1+3+5+7+………upto 100
 */
package
whilePartTwo;

import java.util.Scanner;

public class Program3SumAllOddNumber {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number which you want to the sum: ");
        int n= sc.nextInt();
        int result=sumOfAllOddNUmber(n);
        System.out.println("Sum of Even number from 1 to " +n +" is: "+ result);

    }
    public static int sumOfAllOddNUmber(int n) {
        int sum = 0;
        int i = 1;
        while (i <= n) {
            if (i % 2 != 0)
                sum = sum + 1;
            i++;
        }
        return sum;

    }
}
