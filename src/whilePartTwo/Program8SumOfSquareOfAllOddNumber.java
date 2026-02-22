/**WAJP to print sum of squares of all odd
 numbers from 1 to 100.
 𝟏*1 +𝟑*3+𝟓*5+⋯…𝒖𝒑𝒕𝒐 𝟏𝟎0*/
package whilePartTwo;

import java.util.Scanner;

public class Program8SumOfSquareOfAllOddNumber {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number which you want to the sum: ");
        int n= sc.nextInt();
        int sum=sumSquareOfAllOddNumber(n);
        System.out.println("Sum of Square of all Odd number from 1 to " +n +" is: "+ sum);

    }
    public static int sumSquareOfAllOddNumber(int n) {
        int sum = 0;
        int i = 1;
        while (i <= n) {
            if(i%2 !=0)
                sum = sum + (i*i);
            i++;
        }
        return sum;

    }
}
