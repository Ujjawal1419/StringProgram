// 1st method
package SubArray;

public class Program1PrintAll {
    static void main() {
        int [] arr={1,2,3,4};
       printAllSubArray(arr);
    }
    public static void printAllSubArray(int[] arr){
        int n= arr.length;
        System.out.println("All SubArray is: ");
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");
                }
                System.out.println(" ");
            }

        }

    }
}
