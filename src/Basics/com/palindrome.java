package Basics.com;

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to check:");
        int num = sc.nextInt();
        System.out.println(IsPalindrome(num));
    }
    static boolean IsPalindrome(int num){
        int original = num;
        int ans = 0;
        while(num > 0){
            int rev = num % 10;
            ans = ans * 10 + rev;
            num = num/10;
        }
        if(ans == original){
            return true;
        }
        return false;
    }

}
