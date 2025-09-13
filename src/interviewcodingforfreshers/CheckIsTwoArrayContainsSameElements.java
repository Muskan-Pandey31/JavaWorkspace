package interviewcodingforfreshers;

import java.util.Arrays;

public class CheckIsTwoArrayContainsSameElements {
    public static void main(String[] args) {
        int[] arr = {21, 32, 43, 61, 31};
        int[] arr1 = {21, 32, 43, 61, 31};
        if (Arrays.toString(arr).equals(Arrays.toString(arr1))){
            System.out.println("Both array contain same elements");

        } else {
            System.out.println("Both array contain different elements");

        }

    }
}
