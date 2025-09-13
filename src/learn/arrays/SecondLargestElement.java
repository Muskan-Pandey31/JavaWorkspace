package learn.arrays;

import java.util.Arrays;

public class SecondLargestElement {

    static int getSecondLargestElement(int[] arr){
        int n = arr.length;
        Arrays.sort(arr);

        for (int i = n - 2; i >= 0; i--) {
            System.out.println(arr[i]);
        }

        return n;
    }

    public static void main(String[] args) {
        getSecondLargestElement(new int[] { 1, 2, 3, 4, 5, 6});

    }
}
