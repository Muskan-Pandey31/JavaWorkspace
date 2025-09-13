package practice.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class FourDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of block");
        int block = sc.nextInt();
        System.out.println("Enter the size of box");
        int box = sc.nextInt();
        System.out.println("Enter the size of row");
        int row = sc.nextInt();
        System.out.println("Enter the size of column");
        int col = sc.nextInt();
        int[][][][] arr = new int[block][box][row][col];

        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr[i].length; j++){
                for (int k = 0; k < arr[i][j].length; k++){
                    for (int l = 0; l < arr[i][j][k].length; l++){
                        System.out.println("Enter the elements");
                        arr[i][j][k][l] = sc.nextInt();
                    }
                }
            }
        }

        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr[i].length; j++){
                for (int k = 0; k < arr[i][j].length; k++) {
                    for (int l = 0; l < arr[i][j][k].length; l++) {
//                  To show in the matrix form
                        System.out.print(arr[i][j][k][l] + "\t");
                    }
                    System.out.println();
                }
                System.out.println();
            }
            System.out.println();
        }

        System.out.println(Arrays.deepToString(arr));
    }
}
