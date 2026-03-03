package Basics.com;

import java.util.Scanner;

public class IsPrime {
    public static void main(String[] args) {
        //take input from user and check if the given no. is prime or not:-
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to check:-");
        int num = sc.nextInt();
        System.out.println(isPrime(num));
    }

    static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        int i = 2;
        while(i * i <= num){
         if(num % i ==0){
             return false;
         }i++;
        }
        return true;
    }
}
