package conditionals;
import java.util.Scanner;
public class leastOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st Number : ");
        int a = sc.nextInt();
        System.out.print("Enter 2nd Number ");
        int b = sc.nextInt();
        System.out.print("Enter 3rd Number ");
        int c = sc.nextInt();

        if(a<=b && a<=c){
            System.out.println(a+" is the least number ");
        } else if(b<=a && b<=c){
            System.out.println(b+" is the least number ");
        } else{
            System.out.println(c+" is the least number");
        }

    }
}
