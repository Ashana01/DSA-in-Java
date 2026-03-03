package Basics.com;

public class check {
    public static void main(String[] args) {
        //check how many times number 7 will occure..
        int num = 1245794877;
        int count = 0;
        while (num>0){
            int rem = num % 10;
            if(rem==7){
                count++;
            }
            num = num/10;
        }
        System.out.println(count);
    }
}
