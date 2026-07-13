package specialPatternPrinting;
import java.util.Scanner;
public class numberPyramidpalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){ //rowss
            for(int j=1; j<=n-i; j++){ //space
                System.out.print(" " + " ");
            }
            for(int j=1;j<=i; j++){ //star
                System.out.print(j + " ");
            }
            for(int j=i-1; j>=1; j--){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
