package conditionals;
import java.util.Scanner;
public class youngestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the age of first person : ");
        int ram = sc.nextInt();
        System.out.print("Enter the age of second person ");
        int shyam = sc.nextInt();
        System.out.print("Enter the age of third person ");
        int ajay = sc.nextInt();

        if(ram<shyam){
            if(ram<ajay){
                System.out.println("ram is youngest");
            } else{
                System.out.println("ajay is youngest");
            }
        }
        else{
            if(shyam<ajay){
                System.out.println("shyam is youngest");
            } else{
                System.out.println("ajay is youngest");
            }
        }


    }
}
