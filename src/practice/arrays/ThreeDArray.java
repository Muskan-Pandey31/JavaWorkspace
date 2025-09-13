package practice.arrays;

import java.util.Scanner;
import java.util.Arrays;

public class ThreeDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of box");
        int box = sc.nextInt();
        System.out.println("Enter the size of row");
        int row = sc.nextInt();
        System.out.println("Enter the size of column");
        int col = sc.nextInt();
        int[][][] arr = new int[box][row][col];
        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr[i].length; j++){
                for (int k = 0; k < arr[i][j].length; k++){
                    System.out.println("Enter the elements");
                    arr[i][j][k] = sc.nextInt();
                }
            }
        }

        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr[i].length; j++){
                for (int k = 0; k < arr[i][j].length; k++){
//                  To show in the matrix form
                    System.out.print(arr[i][j][k] + "\t");                }
            }
            System.out.println();
        }

        System.out.println(Arrays.deepToString(arr));

    }
}
