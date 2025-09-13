package interviewcodingforfreshers;

import java.util.Arrays;

public class SecondLargestNumber {
    public static void main(String[] args) {
        int[] arr = {21, 31, 61, 21, 51, 41};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int secondMax = arr[0];
        for (int i = 0; i <= arr.length - 2; i++) {
            if (secondMax < arr[i])
            secondMax = arr[i];
        }
        System.out.println(secondMax);
    }
}
