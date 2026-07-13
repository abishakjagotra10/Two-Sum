package arrays;

public class secondmax {
    public static void main(String[] args) {
        int[] arr = {-12, 64, -14, 78, -16, -17, -28, -1, 22, -20};
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                max = Math.max(max,arr[i]);
            }
        }

        int smax = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if(arr[i]!= max){
                smax = Math.max(smax,arr[i]);
            }
        }
        System.out.println(max);
        System.out.println(smax);
    }
}
