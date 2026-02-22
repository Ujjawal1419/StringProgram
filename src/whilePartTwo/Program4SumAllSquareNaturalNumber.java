/**
 * WAJP to print sum of squares of all
 natural numbers from 1 to 100.
 𝟏*1 +𝟐*𝟐+𝟑*3+⋯…𝒖𝒑𝒕𝒐 𝟏𝟎0
 */
package whilePartTwo;

import java.util.Scanner;

public class Program4SumAllSquareNaturalNumber {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number which you want to the sum: ");
        int n= sc.nextInt();
        int sum=sumSquareOfAllNatureNUmber(n);
        System.out.println("Sum of Square of All Natural number from 1 to " +n +" is: "+ sum);

    }
    public static int sumSquareOfAllNatureNUmber(int n) {
        int sum = 0;
        int i = 1;
        while (i <= n) {
                sum = sum + (i*i);
            i++;
        }
        return sum;

    }
}
