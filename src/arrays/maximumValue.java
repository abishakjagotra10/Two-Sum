package arrays;
public class maximumValue {
    public static void main(String[] args) {
        int [] arr = {-12,34,-14,78,-16,-17,-28,-1,22,-20};
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}
