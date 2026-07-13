package arrays;

public class rollNumber {
    public static void main(String[] args) {
        int [] arr = {45,12,54,77,64,33,56,24,78,35};
        int n = arr.length;
        for(int i=0; i<n; i++){
            if(arr[i]<35){
                System.out.print(i + " ");
            }
        }

    }
}
