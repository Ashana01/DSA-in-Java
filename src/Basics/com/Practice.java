import java.util.Scanner;
public class Practice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(system.in);
        System.out.println("Enter the num to reverse:");
        int num = sc.nextInt();
        int ans = 0;
        while(num>0){
           int rem = num % 10;
            ans = ans * 10 + rem;
            num = num/10;
        }
        System.out.println(ans + " ");
    }
}