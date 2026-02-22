// using only two loop 2nd method
package SubArray;

public class Program2PrintAllSubArray {
    static void main() {
        int [] arr={1,2,3,4,5,6};
        printAllSubArray(arr);
    }
//    public static void printAllSubArray(int[] arr){
//        int n= arr.length;
//        System.out.println("All SubArray is: ");
//        for(int i=0;i<n;i++){
//            String subarray="";
//            for(int j=i;j<n;j++){
//                subarray=subarray+arr[j]+" ";
//                System.out.println(subarray);
//            }
//
//        }
//
//    }


    public static void printAllSubArray(int[] arr){
        int n= arr.length;
        System.out.println("All SubArray is: ");
        for(int i=0;i<n;i++){
           StringBuilder subarray=new StringBuilder();        // string builder
            for(int j=i;j<n;j++){
                subarray.append(arr[j]).append(" ");
                System.out.println(subarray);
            }

        }

    }
}
