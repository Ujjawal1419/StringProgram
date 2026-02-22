package whilePartTwo;

import java.util.Scanner;

public class Program11SumOfSeries {
    public  static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number which you want to the sum: ");
        int n= sc.nextInt();
        int sum=getSum(n);
        System.out.println("Sum of Series Number from 1 to " +n +" is: "+ sum);

    }
    public static int getSum(int n) {
        int sum = 0;
        int i = 1;
        while (i <= n) {
            sum = sum + i*(i+1)*(i+1);
            i++;
        }
        return sum;
    }
}
