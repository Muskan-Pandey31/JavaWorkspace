package geeksforgeeks50interviewquestions.arrays;

import java.util.Arrays;

public class MaximumConsecutive {
    public static void main(String[] args) {
        int[] arr = {1, 0, 0, 0, 1, 1, 0, 0};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        int count = 5;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]) {
                count++;
            } else {
                System.out.println(arr[i - 1] + " occurs " + count + " times");
                count = 1;
            }
        }

//        int maxOne = arr[0];
//        int count = 0;
//        for (int i = 0; i <= arr.length - 1; i++){
//            if (maxOne == arr[i]){
//                count++;
//            }
//        }
//        System.out.println(count);
    }
}
