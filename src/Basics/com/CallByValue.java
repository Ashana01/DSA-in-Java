package Basics.com;

public class CallByValue {
    public static void main(String[] args){
        int a = 10;
        change(a);
    }
    static void change(int x){
         x = 20; //we are creating a new object instead of changing the original value..

    }

}
