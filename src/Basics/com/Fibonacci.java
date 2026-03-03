package Basics.com;

import java.util.Scanner;

public class Fibonacci{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the fibonacci num:");
        int num = sc.nextInt();
        int prev = 0;
        /* for(int i = 1; i <= num; i++){
            int result = prev + i;
            System.out.println(result + " ");
            prev++;
        }*/
        int i = 1;
        while(i <= num){
           int result = prev + i;
            System.out.println(result + " ");
            prev++;
            i++;
        }
    }
}
