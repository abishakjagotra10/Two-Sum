package conditionals;
import java.util.Scanner;
public class fiveDigitNumber {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number : ");
            int n = sc.nextInt();

            if(n>10000 && n<100000){
                System.out.println("The Number is five digit number ");
            }
            else{
                System.out.println("The Number is not five digit number ");
            }
        }
    }
