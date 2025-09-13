package learn.arrays;

import java.util.Arrays;

public class ThirdLargestElement {
    static int getThirdLargestElement(int[] arr){
        int n = arr.length;
        Arrays.sort(arr);
        return arr[n - 3];
    }

    public static void main(String[] args) {
        int[] arr = {75, 79, 39, 95, 46, 32, 21};
        System.out.println(getThirdLargestElement(arr));
    }
}
