package practice.arrays;

import java.util.Scanner;
import java.util.Arrays;

public class BinarySearchInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        Arrays.sort(arr);

        for (int i = 0; i < arr.length; i++) {
            System.out.println(Arrays.binarySearch(arr, arr[i]));
        }
        System.out.println(arr);

        System.out.println("Enter the element to be searched!");
        int bv = sc.nextInt();

        System.out.println("Element found at index: " + Arrays.binarySearch(arr, bv));

    }
}
