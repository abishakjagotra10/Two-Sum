package conditionals;
import java.util.Scanner;
public class threeDigitNUmber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        if(n>99 && n<1000){
            System.out.println("The Number is three digit number ");
        }
        else{
            System.out.println("The Number is not three digit number ");
        }
    }
}
