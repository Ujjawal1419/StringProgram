/**
 * WAJP to print sum of all even numbers
 from 1 to 100.
 2+4+6+8+………upto 100
 */
package whilePartTwo;

import java.util.Scanner;

public class Program2SumAllEvenNumber {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number which you want to the sum: ");
        int n= sc.nextInt();
        int result=sumOfAllEvenNUmber(n);
        System.out.println("Sum of Even number from 1 to " +n +" is: "+ result);

    }
    public static int sumOfAllEvenNUmber(int n) {
        int sum = 0;
        int i = 1;
        while (i <= n) {
            if (i % 2 == 0)
                sum = sum + 1;
            i++;
    }
        return sum;

    }
}
