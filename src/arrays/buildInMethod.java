package arrays;
import java.util.Arrays;
public class buildInMethod {
    public static void main(String[] args) {
        int[] arr = {50, 20, 10, 40, 30};
        System.out.println("Before Sorting:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        // Built-in sort method
        Arrays.sort(arr);
        System.out.println("\nAfter Sorting:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}