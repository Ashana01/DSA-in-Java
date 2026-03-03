package Arrays.com;

public class MaxElement {
    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 5, 10, 9};
        return;
    }
    static int max(int[] arr){
        int MaxVal = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>MaxVal){
                arr[i] = MaxVal;
            }
        }
        return MaxVal;
    }
}
