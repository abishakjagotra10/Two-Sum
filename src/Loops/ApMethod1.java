package Loops;
import java.util.Scanner;
public class ApMethod1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        // 1 3 5 7 9 11....upto 'nth' term
        for (int i = 1; i <= 2 * n - 1; i = i + 2) {
            System.out.print(i + " ");
        }
    }
}