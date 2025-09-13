package geeksforgeeks50interviewquestions.arrays;

import java.util.Arrays;

public class FindSecondLargestNumber {
    public static void main(String[] args) {
        int[] arr = {12, 32, 43, 45, 32,21,31};
        Arrays.sort(arr);
        int secondMax = arr[0];
        for (int i = 0; i < arr.length - 1; i++){
            if (secondMax < arr[i]){
                secondMax = arr[i];
            }
        }

        System.out.println(secondMax);
    }
}
