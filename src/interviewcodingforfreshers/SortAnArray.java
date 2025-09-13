package interviewcodingforfreshers;

import java.util.Arrays;

public class SortAnArray {
    public static void main(String[] args) {
        int[] arr = {21, 31, 11, 51, 61, 6, 3};
        System.out.println(Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.binarySearch(arr, 31));
    }
}
