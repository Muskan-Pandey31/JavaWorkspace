package practice.arrays;

import java.util.Scanner;
import java.util.Arrays;

public class OneDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int indexSize = sc.nextInt();
        int[] arr = new int[indexSize];
        for (int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
    }
}
