package practice.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class TwoDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of the row");
        int row = sc.nextInt();
        System.out.println("Enter the size of the Column");
        int col = sc.nextInt();

        int[][] arr = new int[row][col];
        System.out.println("Size of the array is: "+arr.length);
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println("Enter the elements");
                arr[i][j] = sc.nextInt();
            }
        }

        // To show in the matrix form
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }
        //System.out.println(AccessingArrayElements.deepToString(arr));


    }
}
