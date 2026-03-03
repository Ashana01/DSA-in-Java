package SearchSort.com;

public class SearchinRange {
    public static void main(String[] args) {
        int[] num = {1, 2, 3, 24, 54, 56, 66};
        int target = 24;
        boolean ans = search(num, target, 1,5);
        System.out.println(ans);
    }
    static boolean search(int[] num, int target, int start, int end){
        if(num.length==0){
            return false;
        }
        for(int index = start; index< end; index++){
            int element = num[index];
            if(element==target){
                return true;
            }
        }
        return false;
    }
}
