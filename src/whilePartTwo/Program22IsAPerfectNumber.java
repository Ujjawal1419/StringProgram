package whilePartTwo;

import java.util.Scanner;

public class Program22IsAPerfectNumber {
    public static void main(String[] args){
     Scanner sc= new Scanner(System.in);
     System.out.print("Enter Number: ");
     int n=sc.nextInt();
        if (PerfectNumber(n)) {
            System.out.println(n + " is a Perfect Number");
        } else {
            System.out.println(n + " is NOT a Perfect Number");
        }

    }
    public static boolean PerfectNumber(int num) {
        if(num<=1)
            return false;
        int sum=1;
        for(int i=2;i*i<=num;i++){
            if(num%i==0){
                sum=sum+i;
                if(i!=num/i){
                    sum=sum+num/i;
                }
            }
        }
        return sum==num;
    }
}
