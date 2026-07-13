package conditionals;
import java.util.Scanner;
public class lengthBreadth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Length : ");
        int length = sc.nextInt();
        System.out.print("Enter breadth : ");
        int breadth = sc.nextInt();

        int area = length * breadth;
        int perimeter = 2 * (length + breadth);
        System.out.println("Area = "+ area);
        System.out.println("perimeter = "+ perimeter);

        if(area > perimeter){
            System.out.println("Area is greater than perimeter");
        } else if(perimeter > area){
            System.out.println("perimeter is greater than area");
        } else{
            System.out.println("Area and perimeter is equal");
        }
    }
}
