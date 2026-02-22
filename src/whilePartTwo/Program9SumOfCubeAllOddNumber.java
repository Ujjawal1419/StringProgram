/* *WAJP to print sum of cubes of all odd
numbers from 1 to 100.
 𝟏*1*1 +𝟑*𝟑*3+𝟓*5*5+⋯…𝒖𝒑𝒕𝒐 𝟏𝟎0*/
package whilePartTwo;

import java.util.Scanner;

public class Program9SumOfCubeAllOddNumber {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number which you want to the sum: ");
        int n= sc.nextInt();
        int sum=sumCubeOfAllOddNumber(n);
        System.out.println("Sum of Cube of all Odd number from 1 to " +n +" is: "+ sum);

    }
    public static int sumCubeOfAllOddNumber(int n) {
        int sum = 0;
        int i = 1;
        while (i <= n) {
            if(i%2 !=0)
                sum = sum + (i*i*i);
            i++;
        }
        return sum;

    }
}
