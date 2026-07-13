package arrays;

public class product {
    public static void main(String[] args) {
        int [] arr = {12,13,14,15,16,17,18,19,20};
        int n = arr.length;
        int product = 1;
        for(int i=0; i<n; i++){
            product  *= arr[i];
        }
        System.out.println(product);
    }
}
