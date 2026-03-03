package Basics.com;

import java.util.Scanner;

public class ArmstrongNum {
    public static void main(String[] args) {
        //eg:- 153, 1 5 3 --> cube --> 1 + 125 + 27 --> 153 (same num therefore it is armstrong no.)
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the num to check if its armstrong or not:");
        int n = sc.nextInt();
        System.out.println(IsArmstrong(n));
    }
    static boolean IsArmstrong(int n){
        int original = n;
        int sum = 0;
        while(n > 0){
            int rem = n % 10;
            n = n/10;
            sum = sum + (rem * rem * rem);

        }if(sum == original){
            return true;
        }
        return false;
    }
}
