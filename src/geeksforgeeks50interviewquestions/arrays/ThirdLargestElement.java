package geeksforgeeks50interviewquestions.arrays;

import java.util.Arrays;

public class ThirdLargestElement {
    public static void main(String[] args) {
        int[] arr = {12, 32, 43, 45, 32,21,31};
        Arrays.sort(arr);
        int thirdMax = arr[0];
        for (int i = 0; i < arr.length - 2; i++){
            if (thirdMax < arr[i]){
                thirdMax = arr[i];
            }
        }

        System.out.println(thirdMax);
    }
}
