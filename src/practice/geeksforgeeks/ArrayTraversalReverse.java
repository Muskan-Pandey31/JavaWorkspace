package practice.geeksforgeeks;

import java.util.Arrays;

public class ArrayTraversalReverse {
    public static void arrayTraversalReverse(int[] arr) {
        // Code here
        for(int i = arr.length - 1; i >= 0; i--){
            System.out.print(arr[i] + " ");
        }
    }
    public static void main(String[] args) {
        arrayTraversalReverse(new int[]{54, 43, 2, 1, 5});

    }
}
