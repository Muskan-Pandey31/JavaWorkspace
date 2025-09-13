package geeksforgeeks50interviewquestions.arrays;

import java.util.Arrays;

import static java.lang.Integer.MIN_VALUE;

public class MaxProductOfAnArrayByUsingThreeElements {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 3, 5, 6};
        int n = arr.length;
        int maxProduct = MIN_VALUE;
        for (int i = 0; i < n - 2; i++) {
            for (int j = 0; j < n - 1; j++) {
                for (int k = 0; k < n; k++) {
                    maxProduct = (Math.max(maxProduct, arr[i] * arr[j] * arr[k]));

                }
            }
        }

        System.out.println(maxProduct);

    }
}
