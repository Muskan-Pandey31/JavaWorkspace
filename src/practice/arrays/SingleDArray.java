package practice.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class SingleDArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int[] arr = new int[x];
        System.out.println(x);
        for (int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();

        }
        System.out.println(Arrays.toString(arr));
    }
}
