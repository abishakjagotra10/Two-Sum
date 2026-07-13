package Loops;
import java.util.Scanner;
public class tableOfn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Table of : ");
        int n = sc.nextInt();

        for(int i=1; i<=10;i++){
           int x = n*i;
            System.out.println(x);
        }

    }
}
