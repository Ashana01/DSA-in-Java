package Basics.com;
import java.util.Arrays;
public class ChangeValue {
    public static void main(String[] args) {
     /*   int num1 = 10;
        int num2 = 20;
        swap();
    }
    static void Swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;
    } **Not swapped again the same concept primitive pass by value doesnt change the original value**
    */
                int[] arr = {10, 20};

                System.out.println("Before swap: " + Arrays.toString(arr));

                swap(arr);   // pass the array

                System.out.println("After swap: " + Arrays.toString(arr));
            }

            static void swap(int[] arr) {
                int temp = arr[0];
                arr[0] = arr[1];
                arr[1] = temp;
            }
    }
