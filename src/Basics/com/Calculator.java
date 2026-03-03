package Basics.com;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Enter the first num a:");
            int a = sc.nextInt();

            System.out.println("Enter the second num b:");
            int b = sc.nextInt();

            System.out.println("Enter the operation you like to perform (+, -, *, /, %, x to exit)");
            char op = sc.next().trim().charAt(0);

            if (op == 'x' || op == 'X') {
                System.out.println("Exiting...");
                break;
            }

            if (op == '+') {
                System.out.println(a + b);
            } else if (op == '-') {
                System.out.println(a - b);
            } else if (op == '/') {
                System.out.println(a / b);
            } else if (op == '*') {
                System.out.println(a * b);
            } else if (op == '%') {
                System.out.println(a % b);
            } else {
                System.out.println("Invalid operator");
            }
        }
    }
}

