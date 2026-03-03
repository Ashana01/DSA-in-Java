package SearchSort.com;

import java.util.Arrays;

public class MultiTarget {
    public static void main(String[] args) {
        //Here we create a new arr where we wrapped the rows and col values
        // because a method cannot return 2 values..
        //and we use arrays to string method to get the value instead of reference variable of an object;
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int target = 8;
        int[] ans = search(arr, target);
        System.out.println(Arrays.toString(ans));
    }
    static int[] search(int[][] arr, int target){
        for(int row = 0; row < arr.length; row++){
            for(int col = 0; col < arr[row].length; col++ ){
                if(arr[row][col] == target){
                    return new int[]{row, col};
                }
            }
        }
        return new int[]{-1, -1};
    }
}
