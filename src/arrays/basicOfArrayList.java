package arrays;
import java.util.ArrayList;
public class basicOfArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(5); // int[]arr = new arr[6]
        arr.add(0, 10); // arr[0] = 10
        arr.add(1, 20);
        arr.add(2, 30);
        arr.add(3, 40);
        arr.add(4, 50);


        System.out.println(arr);
        arr.set(2,300); //set->modify/update
        System.out.println(arr);
        arr.add(90); // array ke peeche add kro
        System.out.println(arr);
    }
}
