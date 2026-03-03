package SearchSort.com;

public class BinarySearching {
    public static void main(String[] args) {
        int[] arr = { 1, 5, 6, 9, 22, 34, 56};
        int target = 34;
        int ans = BinarySearch(arr, target);
        System.out.println(ans);
    }
    static int BinarySearch(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;
        while(start <= end){
            //Find the middle element;
            //int middle = (start + end)/2; this practice is not good for very large int value of start and end
            //as it will exceeds the range of the integer, therefore the better way to write this is:-
            int middle = start + (end - start )/2;
            if(target < arr[middle]){
                end = middle - 1;
            } else if (target > arr[middle]) {
                start = middle + 1;
            }
            else {
                return middle;
            }
        }
        return -1;
    }
}
