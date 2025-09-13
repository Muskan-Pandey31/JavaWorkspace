package demo;


import java.util.Arrays;

public class FindLargestValueInTwoDArray {
    public static void main(String[] args) {
        int[][] arr = {
                {10, 21, 32, 54, 89, 31, 91},
                {11, 22, 33, 67, 89,99},
                {45, 98, 76,100}
        };
        int max = arr[0][0];

        for (int i = 0; i <= arr.length - 1; i++) {
            for (int j = 0; j <= arr[i].length - 1; j++) {
                if (max < arr[i][j]) {
                    max = arr[i][j];
                    System.out.print(max+" ");
                }

            }
            System.out.println();
        }

        System.out.println(max);
    }
}
