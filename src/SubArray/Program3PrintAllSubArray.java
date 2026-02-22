package SubArray;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Program3PrintAllSubArray {
    static void main() {
        int [] arr={1,2,3,2,3};
        printAllSubArray(arr);
    }
    public static void printAllSubArray(int[] arr){
        Set<List<Integer>> uniqueSubarrays= new LinkedHashSet<>();
        int n= arr.length;
        System.out.println("All SubArray is: ");
        for(int i=0;i<n;i++){
            List<Integer> subarray=new ArrayList<>();
            for(int j=i;j<n;j++){
               subarray.add(arr[j]);
                uniqueSubarrays.add(new ArrayList<>(subarray));
            }
        }
        for(List<Integer> l:uniqueSubarrays){
            System.out.println(l);
        }

    }
}
