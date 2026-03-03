package Basics.com;

import java.util.Scanner;
public class conditionals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the salary");
        int salary = sc.nextInt();
        if(salary>=10000){
            salary = salary + 2000;
            System.out.println("Give bonus of 2000:" + salary);
        }
        else{
            salary= salary + 1000;
            System.out.println("Give a bonus of 1000:" + salary);
        }
    }
}