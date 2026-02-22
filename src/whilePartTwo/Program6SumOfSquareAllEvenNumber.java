/**
 * WAJP to print sum of squares of all even
 numbers from 1 to 100.
 𝟐*𝟐 +𝟒*4+𝟔*6+⋯…𝒖𝒑𝒕𝒐 𝟏𝟎0�
 */
package whilePartTwo;

import java.util.Scanner;

public class Program6SumOfSquareAllEvenNumber {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number which you want to the sum: ");
        int n= sc.nextInt();
        int sum=sumSquareOfAllEvenNUmber(n);
        System.out.println("Sum of Square of all Even number from 1 to " +n +" is: "+ sum);

    }
    public static int sumSquareOfAllEvenNUmber(int n) {
        int sum = 0;
        int i = 1;
        while (i <= n) {
            if(i%2==0)
            sum = sum + (i*i);
            i++;
        }
        return sum;

    }
}
