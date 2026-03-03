package Basics.com;

public class Sum {
    public static void main(String[] args) {
        int addition = sum(5,8);
        System.out.println(addition); // calling part will also have return type mentioned

    }
    // No return type:-
    /*static void sum(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first num1:");
        int num1 = sc.nextInt();
        System.out.println("Enter the second num2:");
        int num2 = sc.nextInt();
        int sum = num1 + num2;
        System.out.println("The sum = " + sum);
    }*/
    // Will have some return type and parameters:-
    static int sum(int a, int b){
        return a+b; // here integer is the return type
    }
}
