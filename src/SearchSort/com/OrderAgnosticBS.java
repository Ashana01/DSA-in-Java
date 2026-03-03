package SearchSort.com;

public class OrderAgnosticBS {
    public static void main(String[] args) {
        int[] arr = {45, 35, 33, 23, 20, 18, 12, 9, 5, 3, 1};
        int target = 23;
        int ans = OrderAgnosticBS(arr, target);
        System.out.println(ans);
    }
    static int OrderAgnosticBS(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;
        //checks if the sorted array is in ascending or descending order:-
        boolean IsAsc;
        if( arr[start] < arr[end]){
              IsAsc = true;
        }else{
            IsAsc = false;
        }
        while(start <= end){
            //Find the middle element;
            //int middle = (start + end)/2; this practice is not good for very large int value of start and end
            //as it will exceeds the range of the integer, therefore the better way to write this is:-
            int middle = start + (end - start )/2;
            if(target == arr[middle]){
                return middle;
            }
            if (IsAsc){
                if(target < arr[middle]){
                    end = middle - 1;
                } else if (target > arr[middle]) {
                    start = middle + 1;
                }

            }else{
                if(target < arr[middle]){
                    start = middle + 1;
                } else if (target > arr[middle]) {
                    end = middle - 1;
                }

            }

        }
        return -1;
    }
}
