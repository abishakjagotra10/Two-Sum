package conditionals;
import java.util.Scanner;
public class Quadrant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x : ");
        int x = sc.nextInt();
        System.out.print("Enter y : ");
        int y = sc.nextInt();

        if (x == 0 && y == 0) {
            System.out.println("The point is at the origin");
        } else if (y == 0) {
            System.out.println("The point lies on the X-axis");
        } else if (x == 0) {
            System.out.println("The point lies on the Y-axis");
        } else if (x > 0 && y > 0) {
            System.out.println("the point lies on the 1st Quadrant");
        } else if (x < 0 && y > 0) {
            System.out.println("the point lies on the 2st Quadrant");
        }  else if (x < 0 && y < 0) {
            System.out.println("the point lies on the 3st Quadrant");
        }  else {
            System.out.println("the point lies on the 4st Quadrant");
        }
    }
}
