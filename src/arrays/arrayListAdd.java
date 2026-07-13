package arrays;
import java.util.ArrayList;
public class arrayListAdd {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        System.out.println(list+" "+list.size());
        list.add(10);
        System.out.println(list+" "+list.size());
        list.add(40);
        System.out.println(list+" "+list.size());
        list.add(34);
        System.out.println(list+" "+list.size());
        list.add(-90);
        System.out.println(list+" "+list.size());
        list.remove(1);
        System.out.println(list+" "+list.size());
    }
}
