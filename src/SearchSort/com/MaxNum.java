package SearchSort.com;

public class MaxNum {
    public static void main(String[] args) {
        int[] arr = {5, 7, 3, 9, 4, 8};
        System.out.println(Max(arr));
    }

    static int Max(int[] arr) {
        int value = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > value) {
                value = arr[i];
            }
        }
        return value;
    }
}
