package practice.geeksforgeeks;

import java.util.Scanner;

public class AddArrayElements {

    public static int arraySum(int[] arr) {
        // code here

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        arr = new int[a];
        for (int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }

        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }

        return total;

    }
    public static void main(String[] args) {







    }
}
