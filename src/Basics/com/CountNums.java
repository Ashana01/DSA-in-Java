package Basics.com;

public class CountNums {
    public static void main(String[] args) {
        /*question is we have given a number:- 1385757879
        we need to find how many times 7 will occur in the given number*/
       int num = 125875778;
       int count = 0;
       while(num>0){
           int remainder = num % 10;
           if(remainder == 7){
               count++;
           }
           num = num/10;
       }
        System.out.println(count);
    }
}
