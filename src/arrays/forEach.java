package arrays;
import java.util.Arrays;
public class forEach {
    public static void main(String[] args) {
        int[] arr = {50, 20, 10, 40, 30};
        for (int ele : arr) {
            System.out.print(ele+ " ");
        }

        Arrays.sort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

