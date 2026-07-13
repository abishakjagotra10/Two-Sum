package Loops;
import java.util.Scanner;
public class ApMethod2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        // 4 7 10 13 16...upto nth terms
        int a = 4, d = 3;
        for(int i=1;i<=n;i++){
            System.out.print(a+" ");
            a+=d;
        }
    }
}
