package Loops;
import java.util.Scanner;
public class sumDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum = 0;
        while (n != 0) {
            int ld = n % 10;   // Get last digit
            sum += ld;         // Add digit to sum
            n /= 10;           // Remove last digit
        }
        System.out.println("Sum of digits = " + sum);
    }
}
